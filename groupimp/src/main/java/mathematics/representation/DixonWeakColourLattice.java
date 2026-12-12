package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 43 (T970; prompt Tasks 4, 7, 14, 17, 20, 27 partial). Colour / weak / abelian compatibility on the actual Dixon regular
 * module T = Q(i) (x) H (x) O (SparseAlgebra.dixon(), coordinate 16q + 2o + c).
 *
 * <p>Nothing is inserted: the octonion factor O_T, the quaternion factor and the complex unit are read off T; Der(O_T) is solved
 * from the table; colour is the stabiliser of the imaginary unit e_u inside Der(O_T); weak candidates are the left quaternion
 * multiplications L_{e_16q} (q = 1,2,3) and, for comparison with the historical audit, the adjoint ad_q = L_q - R_q.</p>
 *
 * <p>Results certified exactly: (a) L_H closes to su(2) with a single Casimir eigenvalue (every vector lies in a doublet),
 * whereas ad_H has Casimir spectrum {0 (16), 1 (48)} = 16 singlets + 16 triplets (the historical "1 + 3" falsification is
 * reproduced and is specific to the adjoint action); (b) colour commutes with L_H, R_H and the complex unit J = L_{e_1};
 * (c) the compact commutant of colour + L_H has dimension 96 and exactly one skew central element, which vanishes on the
 * colour singlets (a baryon-like u(1), not a hypercharge); (d) chirality is not native: Gamma_q = -J R_{e_16q} are commuting
 * involutions for q = 1,2,3, all conjugate by rational elements of the commutant (R_w, w = q_i + q_j), so the chiral split is a
 * choice on an Sp(1)_R orbit; (e) with Gamma = Gamma_3 and the chiral weak action W = L_H P+, the content and the skew centre of
 * the commutant of {colour, W, Gamma, J} (the operator-derived abelian family) are computed; every skew-central element acts by a
 * scalar charge (relative to J) on each content block.</p>
 */
public final class DixonWeakColourLattice {
    private DixonWeakColourLattice() {}

    private static Op lift8(RationalMatrix x8) { Op r=new Op(64); for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<8;p++) if(x8.get(o,p).signum()!=0) for(int c=0;c<2;c++) r.put(16*q+2*o+c,16*q+2*p+c,x8.get(o,p)); return r; }
    private static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    private static boolean allCommute(List<Op> a,List<Op> b) { for(Op x:a) for(Op y:b) if(!x.commutesWith(y)) return false; return true; }
    private static List<RationalMatrix> dense(List<Op> ops) { List<RationalMatrix> r=new ArrayList<>(); for(Op o:ops) r.add(o.dense()); return r; }

    /** Derived data shared by the certificate and the content table. */
    public static final class Data {
        public int derDim,stabDim; public List<Op> colour=new ArrayList<>(),lh=new ArrayList<>(),rh=new ArrayList<>(),ad=new ArrayList<>();
        public Op J,gamma,pPlus,pMinus,pTrip,pSing,yColour,p3,p3bar; public List<Op> w=new ArrayList<>();
        public RationalMatrix colourCasimir; public SortedMap<Rational,Integer> colourSpectrum;
    }
    private static final Map<Integer,Data> CACHE=new HashMap<>();
    /** Builds the derived operators for colour direction u (1..7). */
    public static synchronized Data data(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour stabiliser direction u in 1..7");
        Data d=CACHE.get(u); if(d!=null) return d; d=new Data();
        SparseAlgebra t=SparseAlgebra.dixon(); if(t.dimension()!=64) throw MathFailure.undefined("Unexpected Dixon dimension");
        int[] oi=new int[8]; for(int o=0;o<8;o++) oi[o]=2*o;
        SparseAlgebra oT=SparseAlgebra.fromProduct("O_T",8,(i,j)->{ Rational[] p=t.dense(oi[i],oi[j]); Rational[] r=new Rational[8]; for(int k=0;k<8;k++) r[k]=p[2*k];
            for(int k=0;k<64;k++) if(p[k].signum()!=0&&(k%2!=0||k>=16)) throw MathFailure.undefined("O_T not closed"); return r; });
        List<RationalMatrix> der=oT.derivations(); d.derDim=der.size();
        // stabiliser of e_u: coefficients c with sum c_k D_k e_u = 0
        SparseRationalSystem st=new SparseRationalSystem(der.size());
        for(int row=0;row<8;row++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<der.size();k++) if(der.get(k).get(row,u).signum()!=0) eq.put(k,der.get(k).get(row,u)); if(!eq.isEmpty()) st.add(eq); }
        for(Map<Integer,Rational> c:st.sparseNullspace()) { Rational[][] z=new Rational[8][8]; for(Rational[] r:z) Arrays.fill(r,Rational.ZERO); RationalMatrix x=new RationalMatrix(z);
            for(Map.Entry<Integer,Rational> e:c.entrySet()) x=x.add(der.get(e.getKey()).scale(e.getValue())); d.colour.add(lift8(x)); }
        d.stabDim=d.colour.size();
        for(int q=1;q<4;q++) { Op l=Op.of(t.leftMatrix(mathematics.representation.Echelon.unit(64,16*q))),r=Op.of(t.rightMatrix(mathematics.representation.Echelon.unit(64,16*q))); d.lh.add(l); d.rh.add(r); d.ad.add(l.subtract(r)); }
        d.J=Op.of(t.leftMatrix(mathematics.representation.Echelon.unit(64,1)));
        d.gamma=d.J.multiply(d.rh.get(2)).scale(Rational.of(-1)); Op id=Op.identity(64);
        d.pPlus=id.add(d.gamma).scale(Rational.of(1,2)); d.pMinus=id.subtract(d.gamma).scale(Rational.of(1,2));
        for(Op l:d.lh) d.w.add(l.multiply(d.pPlus));
        MatrixLieAlgebra su3=MatrixLieAlgebra.closure("su3_c",dense(d.colour),RationalMatrix.identity(64));
        d.colourCasimir=su3.casimir(su3.basis()); d.colourSpectrum=MatrixLieAlgebra.rationalSpectrum(d.colourCasimir);
        Rational lam=null; for(Rational r:d.colourSpectrum.keySet()) if(r.signum()!=0) lam=r; if(lam==null||d.colourSpectrum.size()!=2) throw MathFailure.undefined("Colour Casimir does not split singlets/non-singlets");
        d.pTrip=Op.of(d.colourCasimir).scale(Rational.ONE.divide(lam)); d.pSing=id.subtract(d.pTrip);
        // colour u(1): left multiplication by o_u on the octonion slot (commutes with the stabiliser of e_u)
        Rational[][] lu=new Rational[8][8]; for(int o=0;o<8;o++) { Rational[] p=oT.dense(u,o); for(int k=0;k<8;k++) lu[k][o]=p[k]; }
        d.yColour=lift8(new RationalMatrix(lu));
        Op k=d.yColour.multiply(d.J); d.p3=d.pTrip.multiply(id.add(k)).scale(Rational.of(1,2)); d.p3bar=d.pTrip.multiply(id.subtract(k)).scale(Rational.of(1,2));
        CACHE.put(u,d); return d;
    }

    /** Casimir (Killing-normalised) spectrum of the Lie closure of the generators: [closure dim, #eigenvalues, (eigenvalue, mult)...]. */
    private static Object[] closureSpectrum(List<Op> gens) {
        MatrixLieAlgebra g=MatrixLieAlgebra.closure("g",dense(gens),RationalMatrix.identity(gens.get(0).n));
        SortedMap<Rational,Integer> sp=MatrixLieAlgebra.rationalSpectrum(g.casimir(g.basis())); return new Object[]{g.dimension(),sp,g.compactCertificate(),g.center().size()}; }

    /** Content blocks: {dc, conj, dw, chi, multiplicity (complex), real dim} for P+/P- x {singlet, 3, 3bar}. */
    public static List<int[]> content(Data d) {
        List<int[]> out=new ArrayList<>(); Op[] chir={d.pPlus,d.pMinus}; Op[] col={d.pSing,d.p3,d.p3bar}; int[] dc={1,3,3},conj={0,1,-1};
        for(int a=0;a<2;a++) for(int b=0;b<3;b++) { Op p=chir[a].multiply(col[b]); int real=p.trace().numerator().intValueExact(); int dw=a==0?2:1; int cplx=real/2;
            if(real%2!=0||cplx%(dc[b]*dw)!=0) throw MathFailure.undefined("Content block not a whole number of multiplets");
            out.add(new int[]{dc[b],conj[b],dw,a==0?1:-1,cplx/(dc[b]*dw),real}); }
        return out;
    }

    /**
     * Certificate for colour direction u. Rows (8 columns):
     * 0: [dim Der(O_T), dim stab(e_u), dim su3 closure, flag compact, centre dim, #Casimir eigenvalues, rank of non-singlet projector, u];
     * 1: [dim L_H closure, #L_H Casimir eigenvalues, its eigenvalue (num), (den), dim ad_H closure, mult of ad Casimir 0, mult of ad Casimir != 0, flag(ratio ad/L = 8/3)];
     * 2: [flag colour~L_H, colour~R_H, L_H~R_H, colour~J, dim commutant(colour+L_H), dim centre of it, dim skew centre, flag(skew centre vanishes on colour singlets)];
     * 3: [flag Gamma^2 = 1, flag Gamma commutes with colour, L_H, J; flag W closes to su(2) (dim 3); W Casimir mult 0; W Casimir mult != 0; flag Gamma_1,Gamma_2,Gamma_3 rationally conjugate in the commutant; #chiral involutions tested; rank P+];
     * 4: [dim commutant(colour, W, Gamma, J), dim its skew centre, flag every skew-central element is a scalar multiple of J on each content block, #content blocks, 0,0,0,0];
     * 5..10: content blocks [dc, conj, dw, chi, multiplicity, real dim, 0, 0];
     * 11..: charge vectors of a basis of the skew centre on the six blocks (charge q with Z P = q J P), padded with 0.
     */
    public static RationalMatrix certificate(int u) {
        Data d=data(u);
        MatrixLieAlgebra su3=MatrixLieAlgebra.closure("su3_c",dense(d.colour),RationalMatrix.identity(64));
        int rankTrip=d.pTrip.trace().numerator().intValueExact();
        Object[] sl=closureSpectrum(d.lh),sa=closureSpectrum(d.ad),sw=closureSpectrum(d.w);
        @SuppressWarnings("unchecked") SortedMap<Rational,Integer> spL=(SortedMap<Rational,Integer>)sl[1],spA=(SortedMap<Rational,Integer>)sa[1],spW=(SortedMap<Rational,Integer>)sw[1];
        Rational eL=spL.size()==1?spL.firstKey():Rational.ZERO; int a0=spA.getOrDefault(Rational.ZERO,0),a1=64-a0; Rational eA=Rational.ZERO; for(Rational r:spA.keySet()) if(r.signum()!=0) eA=r;
        boolean ratio=eL.signum()!=0&&eA.divide(eL).equals(Rational.of(8,3));
        List<Op> j1=Collections.singletonList(d.J);
        boolean cL=allCommute(d.colour,d.lh),cR=allCommute(d.colour,d.rh),lr=allCommute(d.lh,d.rh),cJ=allCommute(d.colour,j1);
        List<Op> cg=new ArrayList<>(d.colour); cg.addAll(d.lh); List<Op> comm=SparseOperatorAlgebra.commutant(cg,64);
        List<Op> centre=SparseOperatorAlgebra.centre(comm,false),skew=SparseOperatorAlgebra.centre(comm,true);
        boolean singletZero=true; for(Op z:skew) singletZero&=z.multiply(d.pSing).isZero();
        Op id=Op.identity(64); boolean g2=d.gamma.multiply(d.gamma).equals(id); boolean gc=allCommute(Collections.singletonList(d.gamma),cg)&&d.gamma.commutesWith(d.J);
        // conjugacy of Gamma_1, Gamma_2, Gamma_3 by R_w with w = q_i + q_j (R_w^-1 = -R_w/2 on T since R_w R_w = R_{w^2} = -2 on the associative H slot)
        Op[] gam=new Op[3]; for(int q=0;q<3;q++) gam[q]=d.J.multiply(d.rh.get(q)).scale(Rational.of(-1));
        boolean conjOk=true; int tested=0;
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { if(i==j) continue; tested++; Op rw=d.rh.get(i).add(d.rh.get(j)); Op inv=rw.scale(Rational.of(-1,2));
            conjOk&=rw.multiply(inv).equals(id)&&allCommute(Collections.singletonList(rw),cg)&&(rw.multiply(gam[i]).multiply(inv).equals(gam[j])||rw.multiply(gam[j]).multiply(inv).equals(gam[i]))
                &&gam[i].multiply(gam[i]).equals(id)&&allCommute(Collections.singletonList(gam[i]),cg); }
        int rankPlus=d.pPlus.trace().numerator().intValueExact();
        int w0=spW.getOrDefault(Rational.ZERO,0);
        List<Op> cg2=new ArrayList<>(d.colour); cg2.addAll(d.w); cg2.add(d.gamma); cg2.add(d.J);
        List<Op> comm2=SparseOperatorAlgebra.commutant(cg2,64); List<Op> skew2=SparseOperatorAlgebra.centre(comm2,true);
        List<int[]> cont=content(d); Op[] chir={d.pPlus,d.pMinus}; Op[] col={d.pSing,d.p3,d.p3bar};
        List<Rational[]> charges=new ArrayList<>(); boolean scalar=true;
        for(Op z:skew2) { Rational[] ch=new Rational[8]; Arrays.fill(ch,Rational.ZERO); int k=0;
            for(int a=0;a<2;a++) for(int b=0;b<3;b++) { Op p=chir[a].multiply(col[b]); Op jp=d.J.multiply(p); Rational q=z.multiply(p).multiply(jp).trace().negate().divide(p.trace()); // J^2 = -1
                if(!z.multiply(p).equals(jp.scale(q))) scalar=false; ch[k++]=q; }
            charges.add(ch); }
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{Rational.of(d.derDim),Rational.of(d.stabDim),Rational.of(su3.dimension()),fl(su3.compactCertificate()),Rational.of(su3.center().size()),Rational.of(d.colourSpectrum.size()),Rational.of(rankTrip),Rational.of(u)});
        rows.add(new Rational[]{Rational.of((Integer)sl[0]),Rational.of(spL.size()),Rational.of(eL.numerator()),Rational.of(eL.denominator()),Rational.of((Integer)sa[0]),Rational.of(a0),Rational.of(a1),fl(ratio)});
        rows.add(new Rational[]{fl(cL),fl(cR),fl(lr),fl(cJ),Rational.of(comm.size()),Rational.of(centre.size()),Rational.of(skew.size()),fl(singletZero&&!skew.isEmpty())});
        rows.add(new Rational[]{fl(g2),fl(gc),fl((Integer)sw[0]==3),Rational.of(w0),Rational.of(64-w0),fl(conjOk),Rational.of(tested),Rational.of(rankPlus)});
        rows.add(new Rational[]{Rational.of(comm2.size()),Rational.of(skew2.size()),fl(scalar),Rational.of(cont.size()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});
        for(int[] c:cont) rows.add(new Rational[]{Rational.of(c[0]),Rational.of(c[1]),Rational.of(c[2]),Rational.of(c[3]),Rational.of(c[4]),Rational.of(c[5]),Rational.ZERO,Rational.ZERO});
        rows.addAll(charges);
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    /**
     * T975 applied to the operator-derived data (no supplied charges): fields = the six content blocks of the chiral split, restricted
     * to the span of the skew-central charge vectors (code-5 rows = annihilator of that span), classified under the perturbative anomaly
     * conditions. Returns the ChargeFamilyClassifier output.
     */
    public static RationalMatrix derivedChargeFamily(int u) {
        RationalMatrix cert=certificate(u); List<int[]> cont=content(data(u)); int F=cont.size(); int nz=cert.get(4,1).numerator().intValueExact();
        int first=5+F; Echelon span=new Echelon(F); for(int r=first;r<first+nz;r++) { Rational[] v=new Rational[F]; for(int f=0;f<F;f++) v[f]=cert.get(r,f); span.add(v); }
        // annihilator of the span
        SparseRationalSystem ann=new SparseRationalSystem(F); for(Rational[] v:span.basis()) { Map<Integer,Rational> e=new HashMap<>(); for(int f=0;f<F;f++) if(v[f].signum()!=0) e.put(f,v[f]); if(!e.isEmpty()) ann.add(e); }
        int width=Math.max(7,F+1); List<Rational[]> rows=new ArrayList<>();
        for(int[] c:cont) { Rational[] r=new Rational[width]; Arrays.fill(r,Rational.ZERO); r[0]=Rational.ONE; r[1]=Rational.of(c[0]); r[2]=Rational.of(c[1]); r[3]=Rational.of(c[2]); r[4]=Rational.of(c[3]); r[5]=Rational.of(c[4]); rows.add(r); }
        for(Map<Integer,Rational> a:ann.sparseNullspace()) { Rational[] r=new Rational[width]; Arrays.fill(r,Rational.ZERO); r[0]=Rational.of(5); for(Map.Entry<Integer,Rational> e:a.entrySet()) r[1+e.getKey()]=e.getValue(); rows.add(r); }
        return ChargeFamilyClassifier.classify(new RationalMatrix(rows.toArray(new Rational[0][])));
    }
}
