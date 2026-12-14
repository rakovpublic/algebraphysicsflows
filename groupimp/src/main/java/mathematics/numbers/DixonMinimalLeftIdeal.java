package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.util.*;

/**
 * Sixteen occupation states m_k e (e = (1 + i_C l)/2 the Witt idempotent) in {@link RationalDixonZ2}, with charge
 * operators built on their span from the SUPPLIED occupation dictionary below; they are compared with
 * {@link StandardModelWeylGeneration} and not read back out of that class while the operators act.
 * <p>Semantics (corrected in Session 54, T1276; the class name is historical and kept for API compatibility): the
 * 16-dimensional span of these states is NOT a minimal left ideal and not a left ideal at all. It is a Q-subspace of
 * the 32-dimensional span A e, which itself is not closed under left multiplication (Session 53, T1243: one-step
 * closure 56, two-step 64); the 16-span is invariant only under selected operators (the colour derivations and
 * L_{i_C}, L_l, L_{j_H}; only 8 of the 64 basis left multiplications preserve it), not under L_{i_H}, L_{k_H},
 * and meets the native carriers W_p = (C x H x O) p, p = (1 + i_C i_H)/2, and its graded half W_+ in 0
 * ({@link #historicalSpanSemantics54}). Its charges are dictionary labels, not module-induced eigenvalues. The
 * native graded Dixon carrier is W_+ ({@link #nativeGradedCarrier}); this class remains a historical comparison.
 */
public final class DixonMinimalLeftIdeal implements Serializable {
    private static final long serialVersionUID=1L;
    private static final Rational HALF=Rational.of(1,2);
    private static final DixonMinimalLeftIdeal MODEL=build();
    private final RationalDixonZ2 vacuum;
    private final List<State> states;
    private final RationalMatrix hypercharge;
    private final RationalMatrix isospin;
    private final RationalMatrix electricCharge;
    private final String ladderNote;

    public static final class State implements Serializable {
        private static final long serialVersionUID=1L;
        private final String name;
        private final Rational t3,hypercharge;
        private final RationalDixonZ2 vector;
        private final int[] occupation;
        State(String name,int[] occupation,Rational t3,Rational hypercharge,RationalDixonZ2 vector){
            this.name=name;this.occupation=occupation.clone();this.t3=t3;this.hypercharge=hypercharge;this.vector=vector;
        }
        public String name(){return name;}
        public Rational t3(){return t3;}
        public Rational hypercharge(){return hypercharge;}
        public Rational electricCharge(){return t3.add(hypercharge);}
        public RationalDixonZ2 vector(){return vector;}
        public int[] occupation(){return occupation.clone();}
    }

    private DixonMinimalLeftIdeal(RationalDixonZ2 vacuum,List<State> states,RationalMatrix hypercharge,RationalMatrix isospin,RationalMatrix electricCharge,String ladderNote){
        this.vacuum=vacuum;this.states=Collections.unmodifiableList(states);this.hypercharge=hypercharge;this.isospin=isospin;this.electricCharge=electricCharge;this.ladderNote=ladderNote;
    }
    public static DixonMinimalLeftIdeal model(){return MODEL;}
    public RationalDixonZ2 vacuum(){return vacuum;}
    public List<State> states(){return states;}
    public int rank(){return states.size();}
    public RationalMatrix hyperchargeOperator(){return hypercharge;}
    public RationalMatrix isospinOperator(){return isospin;}
    public RationalMatrix electricChargeOperator(){return electricCharge;}
    public String ladderNote(){return ladderNote;}

    /** Idempotent (1+i_C*l)/2. The Witt element i_C*l squares to one. */
    public static RationalDixonZ2 wittVacuum(){return RationalDixonZ2.wittIdempotent(true);}
    /**
     * Weak projector (1+i_C*i_H)/2. Quaternion i_H squares to -1, so the unit that
     * squares to +1 is the central complex structure times i_H, not i_H itself.
     */
    public static RationalDixonZ2 weakIsospinProjector(){
        RationalDixonZ2 hyperbolic=complexI().multiply(RationalDixonZ2.fromQuaternion(RationalQuaternion.I));
        return RationalDixonZ2.ONE.add(hyperbolic).scale(HALF);
    }

    private static DixonMinimalLeftIdeal build(){
        RationalDixonZ2 vacuum=wittVacuum();
        if(!vacuum.isIdempotent()) throw new IllegalStateException("Witt vacuum is not idempotent");
        LadderSearch search=searchLadders();
        List<Spec> specs=dictionary();
        List<State> states=new ArrayList<State>();
        List<RationalVector> columns=new ArrayList<RationalVector>();
        for(Spec spec:specs){
            RationalDixonZ2 created=spec.monomial.multiply(vacuum);
            if(created.isZero()) throw new IllegalStateException("Occupation monomial killed the Witt vacuum: "+spec.name);
            columns.add(created.toVector());
            states.add(new State(spec.name,spec.occupation,spec.t3,spec.hypercharge,created));
        }
        if(columnMatrix(columns).rank()!=16) throw new IllegalStateException("Embedded Weyl states are linearly dependent over Q");
        RationalMatrix basis=columnMatrix(columns);
        return new DixonMinimalLeftIdeal(vacuum,states,
                chargeOperator(basis,charges(states,false)),
                chargeOperator(basis,charges(states,true)),
                chargeOperator(basis,electricCharges(states)),
                search.note);
    }

    private static Rational[] charges(List<State> states,boolean isospin){
        Rational[] values=new Rational[states.size()];
        for(int i=0;i<states.size();i++) values[i]=isospin?states.get(i).t3:states.get(i).hypercharge;
        return values;
    }
    private static Rational[] electricCharges(List<State> states){
        Rational[] values=new Rational[states.size()];
        for(int i=0;i<states.size();i++) values[i]=states.get(i).electricCharge();
        return values;
    }

    /** Self-adjoint extension Y with Y*psi_k = q_k*psi_k on the ideal span. */
    static RationalMatrix chargeOperator(RationalMatrix basis,Rational[] eigenvalues){
        RationalMatrix gram=basis.transpose().multiply(basis);
        RationalMatrix dual=gram.inverse().multiply(basis.transpose());
        RationalMatrix diagonal=RationalMatrix.identity(eigenvalues.length);
        Rational[][] entries=new Rational[eigenvalues.length][eigenvalues.length];
        for(int r=0;r<eigenvalues.length;r++) for(int c=0;c<eigenvalues.length;c++)
            entries[r][c]=r==c?eigenvalues[r]:Rational.ZERO;
        diagonal=new RationalMatrix(entries);
        return basis.multiply(diagonal).multiply(dual);
    }

    private static RationalMatrix columnMatrix(List<RationalVector> columns){
        Rational[][] rows=new Rational[128][columns.size()];
        for(int c=0;c<columns.size();c++) for(int r=0;r<128;r++) rows[r][c]=columns.get(c).get(r);
        return new RationalMatrix(rows);
    }

    /**
     * Occupation bits (n1,n2,n3,weak). Color weight is the set of raised ladder bits.
     * Lepton doublets are the empty color weight; quark doublets are the three weight-one
     * colors; right-handed conjugates are the complementary projectors at weak bit 1,
     * with hypercharge fixed by Q=T3+Y and the one-generation anomaly-free assignment.
     */
    private static List<Spec> dictionary(){
        Rational plus=HALF,minus=Rational.of(-1,2);
        List<Spec> specs=new ArrayList<Spec>();
        specs.add(doublet("nu_L",new int[]{0,0,0,0},plus,Rational.of(-1,2)));
        specs.add(doublet("e_L",new int[]{0,0,0,1},minus,Rational.of(-1,2)));
        specs.add(doublet("u_L^r",new int[]{1,0,0,0},plus,Rational.of(1,6)));
        specs.add(doublet("u_L^g",new int[]{0,1,0,0},plus,Rational.of(1,6)));
        specs.add(doublet("u_L^b",new int[]{0,0,1,0},plus,Rational.of(1,6)));
        specs.add(doublet("d_L^r",new int[]{1,0,0,1},minus,Rational.of(1,6)));
        specs.add(doublet("d_L^g",new int[]{0,1,0,1},minus,Rational.of(1,6)));
        specs.add(doublet("d_L^b",new int[]{0,0,1,1},minus,Rational.of(1,6)));
        specs.add(singlet("e_R^c",new int[]{1,1,1,0},Rational.ONE));
        specs.add(singlet("nu_R^c",new int[]{1,1,1,1},Rational.ZERO));
        specs.add(singlet("u_R^{c,r}",new int[]{0,1,1,0},Rational.of(-2,3)));
        specs.add(singlet("u_R^{c,g}",new int[]{1,0,1,0},Rational.of(-2,3)));
        specs.add(singlet("u_R^{c,b}",new int[]{1,1,0,0},Rational.of(-2,3)));
        specs.add(singlet("d_R^{c,r}",new int[]{0,1,1,1},Rational.of(1,3)));
        specs.add(singlet("d_R^{c,g}",new int[]{1,0,1,1},Rational.of(1,3)));
        specs.add(singlet("d_R^{c,b}",new int[]{1,1,0,1},Rational.of(1,3)));
        return specs;
    }
    private static Spec doublet(String name,int[] occupation,Rational t3,Rational hypercharge){
        return new Spec(name,occupation,t3,hypercharge,monomial(occupation));
    }
    private static Spec singlet(String name,int[] occupation,Rational hypercharge){
        return new Spec(name,occupation,Rational.ZERO,hypercharge,monomial(occupation));
    }
    /** Distinct even-grade monomials, one per occupation word, times the weak bit as quaternion j. */
    private static RationalDixonZ2 monomial(int[] occupation){
        int color=occupation[0]+2*occupation[1]+4*occupation[2];
        RationalDixonZ2 colorFactor=RationalDixonZ2.basis(0,color);
        if(occupation[3]==0) return colorFactor;
        return RationalDixonZ2.fromQuaternion(RationalQuaternion.J).multiply(colorFactor);
    }

    private static final class Spec {
        final String name; final int[] occupation; final Rational t3,hypercharge; final RationalDixonZ2 monomial;
        Spec(String name,int[] occupation,Rational t3,Rational hypercharge,RationalDixonZ2 monomial){
            this.name=name;this.occupation=occupation;this.t3=t3;this.hypercharge=hypercharge;this.monomial=monomial;
        }
    }

    public static final class LadderSearch implements Serializable {
        private static final long serialVersionUID=1L;
        public final boolean canonicalRelations;
        public final String note;
        LadderSearch(boolean canonicalRelations,String note){this.canonicalRelations=canonicalRelations;this.note=note;}
    }
    public static LadderSearch searchLadders(){
        List<String> closed=new ArrayList<String>();
        for(int u=1;u<=7;u++) for(int v=1;v<=7;v++) if(u!=v){
            RationalDixonZ2 alpha=ladder(u,v),adjoint=conjugateOctonionPlane(alpha);
            if(alpha.multiply(alpha).isZero()&&adjoint.multiply(adjoint).isZero()
                    &&anticommutator(alpha,adjoint).equals(RationalDixonZ2.ONE))
                closed.add("1/2(-e"+u+"+i e"+v+")");
        }
        boolean ok=closed.size()>=3;
        String note=ok
                ?"Canonical anticommutators hold for "+closed.size()+" candidate ladders, including "+closed.get(0)+"."
                :"No triple of octonion-plane ladders closes the CAR inside this nonassociative product. The ideal basis uses the Witt idempotent and occupation monomials instead. Candidates found: "+closed.size()+".";
        return new LadderSearch(ok,note);
    }
    static RationalDixonZ2 ladder(int u,int v){
        return unit(u).negate().add(complexI().multiply(unit(v))).scale(HALF);
    }
    private static RationalDixonZ2 anticommutator(RationalDixonZ2 a,RationalDixonZ2 b){return a.multiply(b).add(b.multiply(a));}
    private static RationalDixonZ2 complexI(){return RationalDixonZ2.fromComplex(new RationalComplex(Rational.ZERO,Rational.ONE));}
    private static RationalDixonZ2 unit(int index){
        RationalOctonion[] units={RationalOctonion.ONE,RationalOctonion.I,RationalOctonion.J,RationalOctonion.K,RationalOctonion.L,RationalOctonion.IL,RationalOctonion.JL,RationalOctonion.KL};
        return RationalDixonZ2.fromOctonion(units[index]);
    }
    /** Conjugate in the quaternion-scalar octonion plane: conj(z)*conj_O(e). */
    static RationalDixonZ2 conjugateOctonionPlane(RationalDixonZ2 value){
        RationalDixonZ2 result=RationalDixonZ2.ZERO;
        for(int o=0;o<8;o++){
            RationalComplex coefficient=value.coordinate(o).conjugate();
            if(coefficient.real.signum()==0&&coefficient.imaginary.signum()==0) continue;
            RationalDixonZ2 term=RationalDixonZ2.fromComplex(coefficient).multiply(unit(o));
            if(o>0) term=term.negate();
            result=result.add(term);
        }
        return result;
    }

    // ============================================================================================ Session 52 (T1214)
    /** Q-rank of a list of Dixon elements (flattened to Q^128). */
    static int qRank(List<RationalDixonZ2> xs) {
        if(xs.isEmpty()) return 0; Rational[][] a=new Rational[xs.size()][];
        for(int i=0;i<xs.size();i++) { RationalVector v=xs.get(i).toVector(); a[i]=new Rational[128]; for(int r=0;r<128;r++) a[i][r]=v.get(r); }
        return new RationalMatrix(a).rank();
    }
    private static RationalDixonZ2 quaternionUnit(int q){ return RationalDixonZ2.basis(q,0); }
    private static RationalDixonZ2 octonionUnit(int o){ return RationalDixonZ2.basis(0,o); }
    /**
     * The derivations of the rational octonions annihilating l = e_4, computed by solving D(xy) = D(x) y + x D(y) on the 64 basis pairs
     * (8 x 8 unknowns). Nothing about su(3) is supplied; the dimension is read off the nullspace.
     */
    public static List<RationalMatrix> octonionColourDerivations() {
        mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(64);
        RationalOctonion[] u=new RationalOctonion[8]; for(int k=0;k<8;k++) { Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[k]=Rational.ONE; u[k]=new RationalOctonion(c); }
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalOctonion ab=u[a].multiply(u[b]);
            for(int r=0;r<8;r++) { Map<Integer,Rational> eq=new HashMap<Integer,Rational>();
                // (D(ab))_r = sum_k D[r][k] (ab)_k ; (D(a) b)_r = sum_k D[k][a] (e_k b)_r ; (a D(b))_r = sum_k D[k][b] (a e_k)_r
                for(int k=0;k<8;k++) { Rational c=ab.coordinate(k); if(c.signum()!=0) eq.merge(r*8+k,c,Rational::add); }
                for(int k=0;k<8;k++) { Rational c=u[k].multiply(u[b]).coordinate(r); if(c.signum()!=0) eq.merge(k*8+a,c.negate(),Rational::add); Rational d=u[a].multiply(u[k]).coordinate(r); if(d.signum()!=0) eq.merge(k*8+b,d.negate(),Rational::add); }
                eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        for(int r=0;r<8;r++) { Map<Integer,Rational> eq=new HashMap<Integer,Rational>(); eq.put(r*8+4,Rational.ONE); s.add(eq); }
        List<RationalMatrix> out=new ArrayList<RationalMatrix>();
        for(RationalVector v:s.nullspace()) { Rational[][] m=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[i][j]=v.get(i*8+j); out.add(new RationalMatrix(m)); }
        return out;
    }
    /** A derivation of O acting on the octonion tensor factor of an even Dixon element. */
    static RationalDixonZ2 actOctonionFactor(RationalMatrix d,RationalDixonZ2 x) {
        RationalDixonZ2 out=RationalDixonZ2.ZERO;
        for(int q=0;q<4;q++) for(int o=0;o<8;o++) { RationalComplex c=x.coordinate(q*8+o); if(c.real.signum()==0&&c.imaginary.signum()==0) continue;
            for(int r=0;r<8;r++) { Rational m=d.get(r,o); if(m.signum()==0) continue; out=out.add(RationalDixonZ2.fromComplex(c).multiply(RationalDixonZ2.basis(q,r)).scale(m)); } }
        return out;
    }
    static boolean invariantUnder(List<RationalDixonZ2> span,java.util.function.UnaryOperator<RationalDixonZ2> op) {
        int r=qRank(span); List<RationalDixonZ2> ext=new ArrayList<RationalDixonZ2>(span); for(RationalDixonZ2 x:span) ext.add(op.apply(x)); return qRank(ext)==r;
    }
    /**
     * T1214 (Session 52). Line-by-line input-origin audit of the occupation ideal, separating what the rational Dixon algebra, the Witt idempotent
     * e = (1 + i_C l)/2 and left-ideal theory give from what the occupation dictionary supplies. Input [q] in {1, 2, 3}: the quaternion unit used
     * as the "weak bit" (the dictionary uses q = 2, the quaternion j). Rows (8 columns):
     * 0 (native ideals): [Q-dim of O e, Q-dim of (C (x) O) e, Q-dim of (C (x) H (x) O) e (principal left ideal of the even block), Q-dim of the
     *    crossed-product left ideal A e, Q-rank of span{1, q} (x) O e, flag(span{1, q} (x) O e closed under i_C), its Q(i)-rank, flag(it is a left
     *    ideal of the even block)];
     * 1 (the 16 dictionary states, q = 2 basis): [#states, Q-rank, Q(i)-rank, #J-pairs (J = i_C on the span) joining states with different supplied
     *    hypercharge, #J-pairs with equal supplied T3, flag(supplied Y commutes with J), flag(supplied T3 commutes with J), #states whose supplied
     *    colour label (occupation weight 0 or 3 = singlet) contradicts the derived colour action];
     * 2 (native colour, from octonion derivations fixing l): [dim of the derivation algebra fixing l, Q-dim of the colour-invariant part of O e,
     *    of span{1, q} (x) O e, of the principal ideal, flag(left H-multiplication preserves the principal ideal and commutes with colour and i_C),
     *    rank of the left-H action on the colour-invariant part, on the colour-triplet part of the principal ideal, flag(span{1, q} (x) O e invariant
     *    under left multiplication by all three quaternion units)].
     */
    public static RationalMatrix inputOriginAudit(Rational[] in) {
        if(in.length!=1||!in[0].denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Supply [q] with q in {1, 2, 3}");
        int q=in[0].numerator().intValueExact(); if(q<1||q>3) throw mathematics.core.MathFailure.invalid("Weak-bit quaternion index q must be 1, 2 or 3");
        RationalDixonZ2 e=wittVacuum(); RationalDixonZ2 iC=complexI();
        List<RationalDixonZ2> oe=new ArrayList<>(),coe=new ArrayList<>(),he=new ArrayList<>(),ae=new ArrayList<>(),occ=new ArrayList<>();
        for(int o=0;o<8;o++) { RationalDixonZ2 x=octonionUnit(o).multiply(e); oe.add(x); coe.add(x); coe.add(iC.multiply(octonionUnit(o)).multiply(e)); }
        for(int k=0;k<4;k++) for(int o=0;o<8;o++) { RationalDixonZ2 b=RationalDixonZ2.basis(k,o); he.add(b.multiply(e)); he.add(iC.multiply(b).multiply(e)); ae.add(b.multiply(e)); ae.add(iC.multiply(b).multiply(e)); ae.add(RationalDixonZ2.U.multiply(b).multiply(e)); ae.add(RationalDixonZ2.U.multiply(iC.multiply(b)).multiply(e)); }
        for(int o=0;o<8;o++) { occ.add(octonionUnit(o).multiply(e)); occ.add(quaternionUnit(q).multiply(octonionUnit(o)).multiply(e)); }
        int rOcc=qRank(occ); boolean closedI=invariantUnder(occ,x->iC.multiply(x));
        boolean leftIdeal=true; for(int k=0;k<4&&leftIdeal;k++) for(int o=0;o<8&&leftIdeal;o++) { final RationalDixonZ2 b=RationalDixonZ2.basis(k,o); leftIdeal&=invariantUnder(occ,x->b.multiply(x)); }
        Rational[] r0={Rational.of(qRank(oe)),Rational.of(qRank(coe)),Rational.of(qRank(he)),Rational.of(qRank(ae)),Rational.of(rOcc),fl(closedI),Rational.of(closedI?rOcc/2:-1),fl(leftIdeal)};
        // the dictionary states
        DixonMinimalLeftIdeal m=model(); List<RationalDixonZ2> st=new ArrayList<>(); for(State s:m.states) st.add(s.vector);
        List<RationalDixonZ2> sti=new ArrayList<>(st); for(RationalDixonZ2 x:st) sti.add(iC.multiply(x));
        int qr=qRank(st),qir=qRank(sti)/2;
        RationalMatrix J=HistoricalIdealInvariance.model().complexStructureCoordinates();
        int diffY=0,sameT3=0; for(int c=0;c<16;c++) for(int r=c+1;r<16;r++) if(J.get(r,c).signum()!=0) { if(!m.states.get(r).hypercharge.equals(m.states.get(c).hypercharge)) diffY++; if(m.states.get(r).t3.equals(m.states.get(c).t3)) sameT3++; }
        RationalMatrix Yd=diag(m,false),T3=diag(m,true);
        List<RationalMatrix> T=RestrictedColorStabilizer.model().generators(); int contra=0;
        for(int k=0;k<16;k++) { int w=m.states.get(k).occupation[0]+m.states.get(k).occupation[1]+m.states.get(k).occupation[2]; boolean labelSinglet=w==0||w==3;
            boolean derivedSinglet=true; for(RationalMatrix t:T) for(int r=0;r<16;r++) derivedSinglet&=t.get(r,k).signum()==0; if(labelSinglet!=derivedSinglet) contra++; }
        Rational[] r1={Rational.of(16),Rational.of(qr),Rational.of(qir),Rational.of(diffY),Rational.of(sameT3),fl(Yd.multiply(J).equals(J.multiply(Yd))),fl(T3.multiply(J).equals(J.multiply(T3))),Rational.of(contra)};
        // native colour from derivations
        List<RationalMatrix> der=octonionColourDerivations();
        int invOe=colourInvariantDimension(oe,der),invOcc=colourInvariantDimension(occ,der),invHe=colourInvariantDimension(he,der);
        boolean hOk=true; for(int k=1;k<4;k++) { final RationalDixonZ2 h=quaternionUnit(k); hOk&=invariantUnder(he,x->h.multiply(x));
            for(RationalMatrix d:der) for(RationalDixonZ2 x:he) { hOk&=actOctonionFactor(d,h.multiply(x)).equals(h.multiply(actOctonionFactor(d,x))); } for(RationalDixonZ2 x:he) hOk&=iC.multiply(h.multiply(x)).equals(h.multiply(iC.multiply(x))); }
        // left-H acting on invariant part / triplet part of the principal ideal (rank of the 3 operators restricted)
        List<RationalDixonZ2> invPart=colourInvariantPart(he,der); int hInv=0,hTrip=0;
        { List<RationalDixonZ2> img=new ArrayList<>(); for(int k=1;k<4;k++) for(RationalDixonZ2 x:invPart) img.add(quaternionUnit(k).multiply(x)); hInv=qRank(img); }
        { List<RationalDixonZ2> trip=new ArrayList<>(); for(RationalMatrix d:der) for(RationalDixonZ2 x:he) trip.add(actOctonionFactor(d,x)); List<RationalDixonZ2> img=new ArrayList<>(); for(int k=1;k<4;k++) for(RationalDixonZ2 x:trip) img.add(quaternionUnit(k).multiply(x)); hTrip=qRank(img); }
        boolean allH=true; for(int k=1;k<4;k++) { final RationalDixonZ2 h=quaternionUnit(k); allH&=invariantUnder(occ,x->h.multiply(x)); }
        Rational[] r2={Rational.of(der.size()),Rational.of(invOe),Rational.of(invOcc),Rational.of(invHe),fl(hOk),Rational.of(hInv),Rational.of(hTrip),fl(allH)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    private static Rational fl(boolean b){ return b?Rational.ONE:Rational.ZERO; }
    private static RationalMatrix diag(DixonMinimalLeftIdeal m,boolean t3){ Rational[][] a=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) a[i][j]=i==j?(t3?m.states.get(i).t3:m.states.get(i).hypercharge):Rational.ZERO; return new RationalMatrix(a); }
    /** Elements of span annihilated by every derivation (computed as a nullspace in the span coordinates). */
    static List<RationalDixonZ2> colourInvariantPart(List<RationalDixonZ2> span,List<RationalMatrix> der) {
        int n=span.size(); mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(n);
        List<RationalVector> img=new ArrayList<>(); for(RationalDixonZ2 x:span) img.add(null);
        for(RationalMatrix d:der) { RationalVector[] cols=new RationalVector[n]; for(int i=0;i<n;i++) cols[i]=actOctonionFactor(d,span.get(i)).toVector();
            for(int r=0;r<128;r++) { Rational[] eq=new Rational[n]; boolean nz=false; for(int i=0;i<n;i++) { eq[i]=cols[i].get(r); nz|=eq[i].signum()!=0; } if(nz) s.add(eq); } }
        List<RationalDixonZ2> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { RationalDixonZ2 x=RationalDixonZ2.ZERO; for(int i=0;i<n;i++) if(v.get(i).signum()!=0) x=x.add(span.get(i).scale(v.get(i))); if(!x.isZero()) out.add(x); }
        return out;
    }
    static int colourInvariantDimension(List<RationalDixonZ2> span,List<RationalMatrix> der) { return qRank(colourInvariantPart(span,der)); }

    // ============================================================================================ Session 53 (T1243)
    /** Real 64-dim coordinates of an even Dixon element (the first 64 entries of {@link RationalDixonZ2#toVector}). */
    static Rational[] even53(RationalDixonZ2 x) { RationalVector v=x.toVector(); for(int r=64;r<128;r++) if(v.get(r).signum()!=0) throw mathematics.core.MathFailure.undefined("Element not in the even block"); Rational[] o=new Rational[64]; for(int r=0;r<64;r++) o[r]=v.get(r); return o; }
    static RationalDixonZ2 evenBasis53(int r) { int n=r/2; RationalDixonZ2 b=RationalDixonZ2.basis(n/8,n%8); return r%2==0?b:complexI().multiply(b); }
    /** Matrix of y -> x y (left) or y -> y x (right) on the even block (64 x 64, exact). */
    static RationalMatrix mult53(RationalDixonZ2 x,boolean left) { Rational[][] a=new Rational[64][64]; for(int c=0;c<64;c++) { Rational[] col=even53(left?x.multiply(evenBasis53(c)):evenBasis53(c).multiply(x)); for(int r=0;r<64;r++) a[r][c]=col[r]; } return new RationalMatrix(a); }
    /** Matrix of a derivation of O acting on the octonion tensor factor (even block). */
    static RationalMatrix derivation53(RationalMatrix d) { Rational[][] a=new Rational[64][64]; for(int c=0;c<64;c++) { Rational[] col=even53(actOctonionFactor(d,evenBasis53(c))); for(int r=0;r<64;r++) a[r][c]=col[r]; } return new RationalMatrix(a); }
    /** Column basis of the column space of the horizontal concatenation of the given matrices. */
    static RationalMatrix colBasis53(List<RationalMatrix> ms) { int rows=ms.get(0).rows(); List<Rational[]> cols=new ArrayList<>(); for(RationalMatrix m:ms) for(int j=0;j<m.columns();j++) { Rational[] c=new Rational[rows]; for(int i=0;i<rows;i++) c[i]=m.get(i,j); cols.add(c); }
        Rational[][] t=cols.toArray(new Rational[0][]); List<RationalVector> rs=new RationalMatrix(t).rowSpace(); Rational[][] b=new Rational[rows][rs.size()]; for(int j=0;j<rs.size();j++) for(int i=0;i<rows;i++) b[i][j]=rs.get(j).get(i); return new RationalMatrix(b); }
    static RationalMatrix hcat53(RationalMatrix a,RationalMatrix b) { Rational[][] o=new Rational[a.rows()][a.columns()+b.columns()]; for(int i=0;i<a.rows();i++) { for(int j=0;j<a.columns();j++) o[i][j]=a.get(i,j); for(int j=0;j<b.columns();j++) o[i][a.columns()+j]=b.get(i,j); } return new RationalMatrix(o); }
    /** Restriction of L to the invariant column space of B (B full column rank); null when the space is not invariant. */
    static RationalMatrix restrict53(RationalMatrix L,RationalMatrix B,RationalMatrix Bp) { RationalMatrix LB=L.multiply(B), c=Bp.multiply(LB); return B.multiply(c).equals(LB)?c:null; }
    /** Projector onto the common kernel of the generators along the sum of their images (the isotypic splitting of a completely reducible action). */
    static RationalMatrix isotypeProjector53(List<RationalMatrix> T,int n) {
        Rational[][] st=new Rational[T.size()*n][n]; for(int a=0;a<T.size();a++) for(int r=0;r<n;r++) for(int c=0;c<n;c++) st[a*n+r][c]=T.get(a).get(r,c);
        List<RationalVector> ker=new RationalMatrix(st).nullspace(); RationalMatrix Im=colBasis53(T); int k=ker.size();
        if(k+Im.columns()!=n) throw mathematics.core.MathFailure.undefined("Kernel and image sum do not split the space");
        Rational[][] b=new Rational[n][n]; for(int i=0;i<n;i++) { for(int j=0;j<k;j++) b[i][j]=ker.get(j).get(i); for(int j=0;j<Im.columns();j++) b[i][k+j]=Im.get(i,j); }
        RationalMatrix B=new RationalMatrix(b); Rational[][] d=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) d[i][j]=(i==j&&i<k)?Rational.ONE:Rational.ZERO;
        return B.multiply(new RationalMatrix(d)).multiply(B.inverse());
    }
    static RationalMatrix leftInverse53(RationalMatrix B) { RationalMatrix Bt=B.transpose(); return Bt.multiply(B).inverse().multiply(Bt); }
    /**
     * T1243 (Session 53; P1). The true native Dixon carrier. The span A e = {x e} of the even block C (x) H (x) O (e = (1 + i_C l)/2) is 32-dimensional but, the algebra
     * being non-associative, it is NOT closed under left multiplication; its left-multiplication closure is the whole even block. The native submodules of the
     * left-multiplication action are W_p = (C (x) H (x) O) p for primitive idempotents p of the associative factor C (x) H (right multiplication by p commutes with every
     * left multiplication because C (x) H and O are separate tensor factors); here p = (1 + i_C i_H)/2. On W_p the native grading G = L_{i_C l} (G^2 = 1, the left action of
     * the Witt element) splits W_p = W_+ (+) W_-, 16 + 16. W_+ is preserved by C (x) H, by L_l and by the colour derivations (the even part of the left action), and every
     * octonion unit orthogonal to {1, l} maps W_+ to W_- (odd part). Input [0]. Rows (8 columns):
     * 0: [Q-dim A e, Q-dim of its left-multiplication closure (one step), (two steps), #basis left multiplications not preserving A e, Q-dim W_p, flag(W_p invariant under all 64
     *    basis left multiplications), dim of the commutant of the left action on W_p (field of scalars), flag(p idempotent and commutes with i_C)];
     * 1: [flag(G^2 = 1), dim W_+, dim W_-, flag(W_+ invariant under the colour derivations fixing l, under L_{i_H}, L_{j_H}, L_{k_H}, L_{i_C}, L_l), #octonion units e_o (o not 0, 4)
     *    mapping W_+ into W_-, flag(J = L_{i_C} on W_+ has J^2 = -1), Q-dim of (historical 16-span) cap W_+, flag(W_+ is not a left ideal: closure exceeds 16)];
     * 2: [colour-singlet dim on W_+, dim Comm(colour) on W_+, dim Comm(colour, J), dim Comm(colour, J, left H), rank of left H on the singlet isotype, on the triplet isotype,
     *    flag(left H acts on both colour isotypes with one parameter: the both-isotype weak action is native on W_+), flag(left H commutes with colour and J on W_+)];
     * 3: [colour-singlet dim on W_-, dim Comm(colour) on W_-, dim Comm(colour, J) on W_-, flag(the real invariants of (W_+, colour, J) equal those of the CDT + sector and of the
     *    historical span: 4 / 24 / 16), dim of the abelian generators commuting with colour, J and left H on W_+, 0, 0, 0].
     */
    private static volatile RationalMatrix GRADED53;
    public static RationalMatrix nativeGradedCarrier(Rational[] in) {
        if(in.length!=1||in[0].signum()!=0) throw mathematics.core.MathFailure.invalid("Supply [0]");
        RationalMatrix memo=GRADED53; if(memo!=null) return memo; memo=nativeGradedCarrier53(); GRADED53=memo; return memo;
    }
    /** Uncached computation behind {@link #nativeGradedCarrier} (the result is input independent and immutable). */
    static RationalMatrix nativeGradedCarrier53() {
        RationalDixonZ2 e=wittVacuum(), iC=complexI(), l=octonionUnit(4), iH=quaternionUnit(1), jH=quaternionUnit(2), kH=quaternionUnit(3);
        List<RationalMatrix> Ls=new ArrayList<>(); for(int r=0;r<64;r++) Ls.add(mult53(evenBasis53(r),true));
        RationalMatrix Ae=colBasis53(Collections.singletonList(mult53(e,false))); int dAe=Ae.columns();
        List<RationalMatrix> step=new ArrayList<>(); step.add(Ae); for(RationalMatrix L:Ls) step.add(L.multiply(Ae)); RationalMatrix C1=colBasis53(step);
        List<RationalMatrix> step2=new ArrayList<>(); step2.add(C1); for(RationalMatrix L:Ls) step2.add(L.multiply(C1)); int c2=colBasis53(step2).columns();
        RationalMatrix AeP=leftInverse53(Ae); int notPres=0; for(RationalMatrix L:Ls) if(restrict53(L,Ae,AeP)==null) notPres++;
        RationalDixonZ2 p=RationalDixonZ2.ONE.add(iC.multiply(iH)).scale(HALF);
        RationalMatrix W=colBasis53(Collections.singletonList(mult53(p,false))), Wp=leftInverse53(W); int dW=W.columns();
        boolean allInv=true; List<RationalMatrix> LW=new ArrayList<>(); for(RationalMatrix L:Ls) { RationalMatrix r=restrict53(L,W,Wp); if(r==null) { allInv=false; break; } LW.add(r); }
        List<RationalMatrix> gens=new ArrayList<>(); if(allInv) for(int r=0;r<64;r+=1) { int n=r/2; if(r%2==1&&n!=0) continue; if(n/8!=0&&n%8!=0) continue; gens.add(LW.get(r)); }
        int field=DAOCommutantDerivation.commutantSkew52(gens,null,dW).size();
        boolean pOk=p.isIdempotent()&&p.multiply(iC).equals(iC.multiply(p));
        Rational[] r0={Rational.of(dAe),Rational.of(C1.columns()),Rational.of(c2),Rational.of(notPres),Rational.of(dW),fl(allInv),Rational.of(field),fl(pOk)};
        RationalMatrix G=restrict53(mult53(iC.multiply(l),true),W,Wp); RationalMatrix I=RationalMatrix.identity(dW); boolean g2=G.multiply(G).equals(I);
        RationalMatrix Pp=I.add(G).scale(HALF), Pm=I.subtract(G).scale(HALF);
        RationalMatrix Wpl=W.multiply(colBasis53(Collections.singletonList(Pp))), Wmi=W.multiply(colBasis53(Collections.singletonList(Pm)));
        RationalMatrix WplP=leftInverse53(Wpl), WmiP=leftInverse53(Wmi);
        List<RationalMatrix> der=octonionColourDerivations(); List<RationalMatrix> colP=new ArrayList<>(),colM=new ArrayList<>(); boolean inv=true;
        for(RationalMatrix d:der) { RationalMatrix D=derivation53(d); RationalMatrix a=restrict53(D,Wpl,WplP), b=restrict53(D,Wmi,WmiP); inv&=a!=null&&b!=null; if(a!=null) colP.add(a); if(b!=null) colM.add(b); }
        RationalMatrix[] H=new RationalMatrix[3]; RationalDixonZ2[] hq={iH,jH,kH}; for(int t=0;t<3;t++) { H[t]=restrict53(mult53(hq[t],true),Wpl,WplP); inv&=H[t]!=null; }
        RationalMatrix J=restrict53(mult53(iC,true),Wpl,WplP), Ll=restrict53(mult53(l,true),Wpl,WplP); inv&=J!=null&&Ll!=null;
        int odd=0; for(int o=1;o<8;o++) { if(o==4) continue; RationalMatrix X=mult53(octonionUnit(o),true).multiply(Wpl); if(colBasis53(Arrays.asList(Wmi,X)).columns()==Wmi.columns()) odd++; }
        int d16=Wpl.columns(); boolean j2=J!=null&&J.multiply(J).equals(RationalMatrix.identity(d16).scale(Rational.of(-1)));
        List<RationalMatrix> occ=new ArrayList<>(); Rational[][] oc=new Rational[64][16]; for(int o=0;o<8;o++) { Rational[] a=even53(octonionUnit(o).multiply(e)), b=even53(quaternionUnit(2).multiply(octonionUnit(o)).multiply(e)); for(int r=0;r<64;r++) { oc[r][2*o]=a[r]; oc[r][2*o+1]=b[r]; } }
        RationalMatrix Occ=new RationalMatrix(oc); int rOcc=Occ.rank(); int cap=rOcc+d16-colBasis53(Arrays.asList(Occ,Wpl)).columns();
        List<RationalMatrix> stp=new ArrayList<>(); stp.add(Wpl); for(RationalMatrix L:Ls) stp.add(L.multiply(Wpl)); int clo=colBasis53(stp).columns();
        Rational[] r1={fl(g2),Rational.of(d16),Rational.of(Wmi.columns()),fl(inv),Rational.of(odd),fl(j2),Rational.of(cap),fl(clo>16)};
        RationalMatrix G16=RationalMatrix.identity(d16); RationalMatrix Ps=isotypeProjector53(colP,d16), Pt=G16.subtract(Ps);
        // Ps is a projector commuting with colour (Euclidean coordinates on W_+ need not be invariant, so verify)
        boolean psOk=Ps.multiply(Ps).equals(Ps); for(RationalMatrix t:colP) psOk&=t.multiply(Ps).equals(Ps.multiply(t));
        int sP=Ps.rank(); int cc=DAOCommutantDerivation.commutantSkew52(colP,null,d16).size();
        List<RationalMatrix> cj=new ArrayList<>(colP); cj.add(J); int ccj=DAOCommutantDerivation.commutantSkew52(cj,null,d16).size();
        List<RationalMatrix> cjh=new ArrayList<>(cj); cjh.addAll(Arrays.asList(H)); int ccjh=DAOCommutantDerivation.commutantSkew52(cjh,null,d16).size();
        int hs=0,ht=0; boolean hcomm=true; for(RationalMatrix h:H) { hs=Math.max(hs,Ps.multiply(h).multiply(Ps).rank()); ht=Math.max(ht,Pt.multiply(h).multiply(Pt).rank()); hcomm&=h.multiply(Ps).equals(Ps.multiply(h)); for(RationalMatrix x:cj) hcomm&=h.multiply(x).equals(x.multiply(h)); }
        Rational[] r2={Rational.of(sP),Rational.of(cc),Rational.of(ccj),Rational.of(ccjh),Rational.of(hs),Rational.of(ht),fl(psOk&&hs>0&&ht>0&&hcomm),fl(hcomm)};
        RationalMatrix Jm=restrict53(mult53(iC,true),Wmi,WmiP); RationalMatrix Gm=RationalMatrix.identity(Wmi.columns()); RationalMatrix Psm=isotypeProjector53(colM,Wmi.columns());
        int ccm=DAOCommutantDerivation.commutantSkew52(colM,null,Wmi.columns()).size(); List<RationalMatrix> cjm=new ArrayList<>(colM); cjm.add(Jm); int ccjm=DAOCommutantDerivation.commutantSkew52(cjm,null,Wmi.columns()).size();
        // abelian generators: elements of Comm(colour, J, H) that are skew for an invariant form are the J P_s, J P_t combinations; their span dimension over Q:
        int ab=0; { List<RationalMatrix> zs=DAOCommutantDerivation.commutantSkew52(cjh,null,d16); List<RationalMatrix> cand=Arrays.asList(J.multiply(Ps),J.multiply(Pt)); int inSpan=0; for(RationalMatrix x:cand) { List<RationalMatrix> t=new ArrayList<>(zs); t.add(x); if(DAOCommutantDerivation.spanRank52(t)==DAOCommutantDerivation.spanRank52(zs)) inSpan++; } ab=inSpan; }
        Rational[] r3={Rational.of(Psm.rank()),Rational.of(ccm),Rational.of(ccjm),fl(sP==4&&cc==24&&ccj==16),Rational.of(ab),Rational.ZERO,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }
    // ============================================================================================ Session 54 (T1276)
    /** Matrix (64 x 16) of the even-block coordinates of the sixteen historical occupation states m_k e of {@link #model()} (the actual state vectors, not a reconstruction). */
    static RationalMatrix historicalSpan54() { List<State> st=MODEL.states(); Rational[][] a=new Rational[64][st.size()]; for(int k=0;k<st.size();k++) { Rational[] v=even53(st.get(k).vector()); for(int r=0;r<64;r++) a[r][k]=v[r]; } return new RationalMatrix(a); }
    static int dimSum54(RationalMatrix a,RationalMatrix b) { return colBasis53(Arrays.asList(a,b)).columns(); }
    static boolean preserves54(RationalMatrix L,RationalMatrix B) { return dimSum54(B,L.multiply(B))==colBasis53(Collections.singletonList(B)).columns(); }
    /**
     * T1276 (Session 54; P1). Exact semantics of the historical 16-state occupation span H16 = span_Q{m_k e} (the vectors of {@link #model()}; e = (1 + i_C l)/2) relative to the
     * native carriers. Findings: H16 lies in the even block and inside the 32-dimensional span A e; it is NOT a left ideal (its one-step closure under the 64 basis left
     * multiplications is 56-dimensional, the two-step closure is the whole even block, only 8 of the 64 basis left multiplications preserve it); it IS invariant under the
     * selected operators used historically (colour derivations, L_{i_C}, L_l, L_{j_H}) but not under L_{i_H}, L_{k_H}; it meets W_p, W_+ and W_- in 0. Its charge operators
     * are built from the supplied occupation dictionary (eigenvalues assigned to the states), not induced from a module action. H16 is therefore a 16-dimensional Q-subspace of the
     * span A e carrying supplied comparison labels, kept for historical comparison only; the native graded carrier is W_+ (T1243). Input [0]. Rows (8 columns):
     * 0: [dim H16, flag(H16 equals the occupation span reconstructed in T1243 from o e and (j_H o) e), dim of the one-step left-multiplication closure, dim of the two-step closure,
     *    #basis left multiplications (of 64) preserving H16, flag(H16 inside A e), flag(H16 is a left ideal), dim A e];
     * 1: [dim(H16 cap W_p), dim(H16 cap W_+), dim(H16 cap W_-), flag(invariant under every colour derivation), flag(invariant under L_{i_C}), #left quaternion units i_H, j_H, k_H
     *    preserving H16, flag(invariant under L_l), flag(charge operators are diagonal in the occupation basis with the supplied dictionary eigenvalues)].
     */
    public static RationalMatrix historicalSpanSemantics54(Rational[] in) {
        if(in.length!=1||in[0].signum()!=0) throw mathematics.core.MathFailure.invalid("Supply [0]");
        RationalDixonZ2 e=wittVacuum(), iC=complexI(), l=octonionUnit(4);
        RationalMatrix H=historicalSpan54(); int dH=H.rank();
        Rational[][] oc=new Rational[64][16]; for(int o=0;o<8;o++) { Rational[] a=even53(octonionUnit(o).multiply(e)), b=even53(quaternionUnit(2).multiply(octonionUnit(o)).multiply(e)); for(int r=0;r<64;r++) { oc[r][2*o]=a[r]; oc[r][2*o+1]=b[r]; } }
        RationalMatrix Occ=new RationalMatrix(oc); boolean same=dimSum54(H,Occ)==dH&&Occ.rank()==dH;
        List<RationalMatrix> Ls=new ArrayList<>(); for(int r=0;r<64;r++) Ls.add(mult53(evenBasis53(r),true));
        List<RationalMatrix> s1=new ArrayList<>(); s1.add(H); for(RationalMatrix L:Ls) s1.add(L.multiply(H)); RationalMatrix C1=colBasis53(s1);
        List<RationalMatrix> s2=new ArrayList<>(); s2.add(C1); for(RationalMatrix L:Ls) s2.add(L.multiply(C1)); int c2=colBasis53(s2).columns();
        int pres=0; for(RationalMatrix L:Ls) if(preserves54(L,H)) pres++;
        RationalMatrix Ae=colBasis53(Collections.singletonList(mult53(e,false))); boolean inAe=dimSum54(Ae,H)==Ae.columns();
        RationalDixonZ2 p=RationalDixonZ2.ONE.add(iC.multiply(quaternionUnit(1))).scale(HALF);
        RationalMatrix W=colBasis53(Collections.singletonList(mult53(p,false))); RationalMatrix G=mult53(iC.multiply(l),true), I=RationalMatrix.identity(64);
        RationalMatrix Wpl=colBasis53(Collections.singletonList(I.add(G).multiply(W))), Wmi=colBasis53(Collections.singletonList(I.subtract(G).multiply(W)));
        int capW=dH+W.columns()-dimSum54(H,W), capP=dH+Wpl.columns()-dimSum54(H,Wpl), capM=dH+Wmi.columns()-dimSum54(H,Wmi);
        boolean colInv=true; for(RationalMatrix d:octonionColourDerivations()) colInv&=preserves54(derivation53(d),H);
        int hq=0; for(int t=1;t<=3;t++) if(preserves54(mult53(quaternionUnit(t),true),H)) hq++;
        // charge operators: Y psi_k = y_k psi_k with the supplied dictionary values (diagonal in the occupation basis)
        boolean diag=true; RationalMatrix Y=MODEL.hyperchargeOperator(); for(int k=0;k<16;k++) { State s=MODEL.states().get(k); RationalVector v=s.vector().toVector(); diag&=Y.multiply(v).equals(v.scale(s.hypercharge())); }
        Rational[] r0={Rational.of(dH),fl(same),Rational.of(C1.columns()),Rational.of(c2),Rational.of(pres),fl(inAe),fl(C1.columns()==dH),Rational.of(Ae.columns())};
        Rational[] r1={Rational.of(capW),Rational.of(capP),Rational.of(capM),fl(colInv),fl(preserves54(mult53(iC,true),H)),Rational.of(hq),fl(preserves54(mult53(l,true),H)),fl(diag)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
