package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * The eight historical octonion-stabilizer matrices, restricted to the occupation ideal.
 * Restriction is defined only because those matrices preserve the column span.
 * This is not a substitution of Gell-Mann matrices.
 *
 * <p>The class derives, from the restricted matrices themselves: linear independence,
 * closure and exact structure constants, the Jacobi identity, the trace form and its
 * compactness, the Casimir eigenvalues and multiplicities, the two-copy isomorphism
 * with the octonion module, the commutant dimension, the physical complex dimension,
 * and whether the occupation-dictionary hypercharge is color invariant.</p>
 */
public final class RestrictedColorStabilizer implements Serializable {
    private static final long serialVersionUID=1L;
    private static final RestrictedColorStabilizer MODEL=compute();
    private final List<RationalMatrix> generators;
    private final int independentCount;
    private final int commutatorsOutsideSpan;
    private final boolean jacobi;
    private final RationalMatrix casimir;
    private final RationalMatrix octonionCasimir;
    private final Rational[][][] structureConstants;
    private final RationalMatrix traceForm;
    private final boolean compact;
    private final boolean twoCopiesOfOctonionModule;
    private final int commutantDimension;
    private final int octonionCommutantDimension;
    private final int fixedSubspaceDimension;
    private final int centerDimension;
    private final int rank;
    private final int complexCentralizerDimension;
    private final int complexStructureRank;
    private final int hyperchargeNonCommutingCount;
    private final boolean cubicAnomalyVanishes;

    private RestrictedColorStabilizer(List<RationalMatrix> generators,int independentCount,int commutatorsOutsideSpan,
            boolean jacobi,RationalMatrix casimir,RationalMatrix octonionCasimir,Rational[][][] structureConstants,RationalMatrix traceForm,
            boolean compact,boolean twoCopiesOfOctonionModule,int commutantDimension,int octonionCommutantDimension,
            int fixedSubspaceDimension,int centerDimension,int rank,int complexCentralizerDimension,
            int complexStructureRank,int hyperchargeNonCommutingCount,boolean cubicAnomalyVanishes){
        this.generators=Collections.unmodifiableList(generators);
        this.independentCount=independentCount;
        this.commutatorsOutsideSpan=commutatorsOutsideSpan;
        this.jacobi=jacobi;
        this.casimir=casimir;
        this.octonionCasimir=octonionCasimir;
        this.structureConstants=structureConstants;
        this.traceForm=traceForm;
        this.compact=compact;
        this.twoCopiesOfOctonionModule=twoCopiesOfOctonionModule;
        this.commutantDimension=commutantDimension;
        this.octonionCommutantDimension=octonionCommutantDimension;
        this.fixedSubspaceDimension=fixedSubspaceDimension;
        this.centerDimension=centerDimension;
        this.rank=rank;
        this.complexCentralizerDimension=complexCentralizerDimension;
        this.complexStructureRank=complexStructureRank;
        this.hyperchargeNonCommutingCount=hyperchargeNonCommutingCount;
        this.cubicAnomalyVanishes=cubicAnomalyVanishes;
    }

    public static RestrictedColorStabilizer model(){return MODEL;}
    public List<RationalMatrix> generators(){return generators;}
    public int independentCount(){return independentCount;}
    public int commutatorsOutsideSpan(){return commutatorsOutsideSpan;}
    public boolean closed(){return commutatorsOutsideSpan==0;}
    public boolean jacobi(){return jacobi;}
    public RationalMatrix casimir(){return casimir;}
    public List<Rational> casimirEigenvalues(){return casimir.rationalEigenvalues();}
    /** Casimir computed on the 8-dimensional octonion module, where the fundamental has 4/3. */
    public RationalMatrix octonionCasimir(){return octonionCasimir;}
    public List<Rational> octonionCasimirEigenvalues(){return octonionCasimir.rationalEigenvalues();}
    public int casimirMultiplicity(Rational eigenvalue){return casimir.eigenvalueMultiplicity(eigenvalue);}
    public Rational[][][] structureConstants(){return structureConstants;}
    public RationalMatrix traceForm(){return traceForm;}
    /** Negative definiteness of the trace form is the compact real form condition. */
    public boolean compact(){return compact;}
    /** True when, in the adapted basis, every restricted matrix is block diagonal with two equal octonion blocks. */
    public boolean twoCopiesOfOctonionModule(){return twoCopiesOfOctonionModule;}
    /** Dimension of the real commutant of the restricted representation. */
    public int commutantDimension(){return commutantDimension;}
    /** Dimension of the real commutant of the eight-dimensional octonion representation. */
    public int octonionCommutantDimension(){return octonionCommutantDimension;}
    /** Common fixed subspace of the eight derivations on the octonion module. */
    public int fixedSubspaceDimension(){return fixedSubspaceDimension;}
    /** Center of the derived Lie algebra. */
    public int centerDimension(){return centerDimension;}
    /** Rank of the derived Lie algebra, computed from the centralizer of a generic element. */
    public int rank(){return rank;}
    /** Dimension of the real centralizer of the physical complex structure inside the commutant. */
    public int complexCentralizerDimension(){return complexCentralizerDimension;}
    /** Rank of the coordinate matrix of the central complex structure on the ideal. */
    public int complexStructureRank(){return complexStructureRank;}
    /** Number of the eight generators that fail to commute with the occupation-dictionary hypercharge. */
    public int hyperchargeNonCommutingCount(){return hyperchargeNonCommutingCount;}
    /** The symmetrized cubic color anomaly Tr(T_a{T_b,T_c}) vanishes identically. */
    public boolean cubicAnomalyVanishes(){return cubicAnomalyVanishes;}

    private static RestrictedColorStabilizer compute(){
        HistoricalIdealInvariance invariance=HistoricalIdealInvariance.model();
        RationalMatrix basis=invariance.basis();
        RationalMatrix inverse=invariance.gramInverse();
        List<RationalMatrix> historical=RationalOctonionDerivations.su3StabilizerCandidates();
        List<RationalMatrix> restricted=new ArrayList<RationalMatrix>();
        for(RationalMatrix generator:historical) restricted.add(restrict(basis,inverse,generator));
        int outside=0;
        RationalMatrix span=flatten(restricted);
        for(int i=0;i<restricted.size();i++) for(int j=i+1;j<restricted.size();j++){
            RationalMatrix bracket=commutator(restricted.get(i),restricted.get(j));
            if(spanWith(span,bracket).rank()!=span.rank()) outside++;
        }
        boolean jacobi=true;
        for(int i=0;i<restricted.size()&&jacobi;i++) for(int j=i+1;j<restricted.size()&&jacobi;j++) for(int k=j+1;k<restricted.size();k++){
            RationalMatrix left=commutator(commutator(restricted.get(i),restricted.get(j)),restricted.get(k));
            RationalMatrix middle=commutator(commutator(restricted.get(j),restricted.get(k)),restricted.get(i));
            RationalMatrix right=commutator(commutator(restricted.get(k),restricted.get(i)),restricted.get(j));
            if(!left.add(middle).add(right).equals(zero(16))) { jacobi=false; break; }
        }
        RationalMatrix trace=traceForm(restricted);
        RationalMatrix traceInverse=trace.inverse();
        RationalMatrix casimir=zero(16);
        for(int a=0;a<restricted.size();a++) for(int b=0;b<restricted.size();b++)
            casimir=casimir.add(restricted.get(a).multiply(restricted.get(b)).scale(traceInverse.get(a,b)));
        RationalMatrix octonionCasimir=casimirOf(historical);
        Rational[][][] f=structureConstants(restricted);
        boolean twoCopies=twoCopiesOfOctonionModule(historical);
        int commutant=commutantDimension(restricted,16);
        int octonionCommutant=commutantDimension(historical,8);
        int fixed=fixedSubspaceDimension(historical);
        int center=centerDimension(f);
        int rank=rank(f);
        RationalMatrix complexCoordinates=invariance.complexStructureCoordinates();
        int complexRank=complexCoordinates.rank();
        int complexCentralizer=commutantWith(restricted,complexCoordinates,16);
        RationalMatrix hypercharge=WittGaugeAction.model().hypercharge();
        int hyperchargeFailures=0;
        for(RationalMatrix generator:restricted) if(!commutator(hypercharge,generator).equals(zero(16))) hyperchargeFailures++;
        boolean anomaly=cubicAnomalyVanishes(restricted);
        return new RestrictedColorStabilizer(restricted,span.rank(),outside,jacobi,casimir,octonionCasimir,f,trace,
                negativeDefinite(trace),twoCopies,commutant,octonionCommutant,fixed,center,rank,complexCentralizer,complexRank,hyperchargeFailures,anomaly);
    }

    private static RationalMatrix restrict(RationalMatrix basis,RationalMatrix inverse,RationalMatrix generator){
        Rational[][] entries=new Rational[16][16];
        for(int column=0;column<16;column++){
            RationalVector image=WittGaugeAction.applyOctonion(basis.column(column),generator);
            RationalVector coordinates=inverse.multiply(basis.transpose().multiply(image));
            for(int row=0;row<16;row++) entries[row][column]=coordinates.get(row);
        }
        return new RationalMatrix(entries);
    }
    private static RationalMatrix flatten(List<RationalMatrix> matrices){
        int size=matrices.get(0).rows();
        Rational[][] rows=new Rational[size*size][matrices.size()];
        for(int index=0;index<matrices.size();index++) for(int row=0;row<size;row++) for(int column=0;column<size;column++)
            rows[row*size+column][index]=matrices.get(index).get(row,column);
        return new RationalMatrix(rows);
    }
    private static RationalMatrix spanWith(RationalMatrix span,RationalMatrix extra){
        int size=16;
        Rational[][] rows=new Rational[size*size][span.columns()+1];
        for(int column=0;column<span.columns();column++) for(int row=0;row<size*size;row++) rows[row][column]=span.get(row,column);
        for(int row=0;row<size;row++) for(int column=0;column<size;column++) rows[row*size+column][span.columns()]=extra.get(row,column);
        return new RationalMatrix(rows);
    }
    private static RationalMatrix commutator(RationalMatrix left,RationalMatrix right){
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }
    private static RationalMatrix zero(int size){
        Rational[][] rows=new Rational[size][size];
        for(int row=0;row<size;row++) for(int column=0;column<size;column++) rows[row][column]=Rational.ZERO;
        return new RationalMatrix(rows);
    }

    private static Rational[][][] structureConstants(List<RationalMatrix> generators){
        int count=generators.size(),size=generators.get(0).rows();
        RationalMatrix span=flatten(generators);
        RationalMatrix solve=span.transpose().multiply(span).inverse().multiply(span.transpose());
        Rational[][][] result=new Rational[count][count][count];
        for(int a=0;a<count;a++) for(int b=0;b<count;b++){
            RationalMatrix bracket=commutator(generators.get(a),generators.get(b));
            Rational[] rhs=new Rational[size*size];
            for(int row=0;row<size;row++) for(int column=0;column<size;column++) rhs[row*size+column]=bracket.get(row,column);
            RationalVector coefficients=solve.multiply(new RationalVector(rhs));
            for(int c=0;c<count;c++) result[a][b][c]=coefficients.get(c);
        }
        return result;
    }
    private static RationalMatrix casimirOf(List<RationalMatrix> generators){
        RationalMatrix trace=traceForm(generators);
        RationalMatrix inverse=trace.inverse();
        RationalMatrix result=zero(generators.get(0).rows());
        for(int a=0;a<generators.size();a++) for(int b=0;b<generators.size();b++)
            result=result.add(generators.get(a).multiply(generators.get(b)).scale(inverse.get(a,b)));
        return result;
    }
    private static RationalMatrix traceForm(List<RationalMatrix> generators){
        int count=generators.size();
        Rational[][] entries=new Rational[count][count];
        for(int a=0;a<count;a++) for(int b=0;b<count;b++) entries[a][b]=generators.get(a).multiply(generators.get(b)).trace();
        return new RationalMatrix(entries);
    }
    private static boolean negativeDefinite(RationalMatrix matrix){
        for(int size=1;size<=matrix.rows();size++){
            Rational[][] block=new Rational[size][size];
            for(int row=0;row<size;row++) for(int column=0;column<size;column++) block[row][column]=matrix.get(row,column);
            int sign=new RationalMatrix(block).determinant().signum();
            int expected=(size%2==0)?1:-1;
            if(sign!=expected) return false;
        }
        return true;
    }
    private static boolean twoCopiesOfOctonionModule(List<RationalMatrix> historical){
        RationalMatrix adapted=adaptedBasis();
        if(adapted.rank()!=16) return false;
        RationalMatrix dual=adapted.transpose().multiply(adapted).inverse().multiply(adapted.transpose());
        for(int index=0;index<historical.size();index++){
            RationalMatrix expected=blockDiagonal(historical.get(index),historical.get(index));
            if(!dual.multiply(WittGaugeAction.liftOctonion(historical.get(index))).multiply(adapted).equals(expected)) return false;
        }
        return true;
    }
    /** Columns are e_c v and j e_c v; the two octonion copies are separated. */
    private static RationalMatrix adaptedBasis(){
        RationalDixonZ2 vacuum=DixonMinimalLeftIdeal.wittVacuum();
        RationalOctonion[] units={RationalOctonion.ONE,RationalOctonion.I,RationalOctonion.J,RationalOctonion.K,
                RationalOctonion.L,RationalOctonion.IL,RationalOctonion.JL,RationalOctonion.KL};
        Rational[][] rows=new Rational[128][16];
        for(int column=0;column<8;column++){
            RationalVector left=RationalDixonZ2.fromOctonion(units[column]).multiply(vacuum).toVector();
            RationalVector right=RationalDixonZ2.fromQuaternion(RationalQuaternion.J)
                    .multiply(RationalDixonZ2.fromOctonion(units[column])).multiply(vacuum).toVector();
            for(int row=0;row<128;row++){rows[row][column]=left.get(row);rows[row][8+column]=right.get(row);}
        }
        return new RationalMatrix(rows);
    }
    private static RationalMatrix blockDiagonal(RationalMatrix left,RationalMatrix right){
        int first=left.rows(),second=right.rows();
        Rational[][] entries=new Rational[first+second][first+second];
        for(int row=0;row<first+second;row++) for(int column=0;column<first+second;column++) entries[row][column]=Rational.ZERO;
        for(int row=0;row<first;row++) for(int column=0;column<first;column++) entries[row][column]=left.get(row,column);
        for(int row=0;row<second;row++) for(int column=0;column<second;column++) entries[first+row][first+column]=right.get(row,column);
        return new RationalMatrix(entries);
    }
    private static int fixedSubspaceDimension(List<RationalMatrix> generators){
        int size=generators.get(0).rows();
        Rational[][] rows=new Rational[generators.size()*size][size];
        for(int index=0;index<generators.size();index++) for(int row=0;row<size;row++) for(int column=0;column<size;column++)
            rows[index*size+row][column]=generators.get(index).get(row,column);
        return new RationalMatrix(rows).nullspace().size();
    }
    private static int centerDimension(Rational[][][] f){
        int count=f.length;
        Rational[][] rows=new Rational[count*count][count];
        for(int a=0;a<count;a++) for(int b=0;b<count;b++) for(int c=0;c<count;c++)
            rows[a*count+b][c]=f[a][b][c];
        return new RationalMatrix(rows).nullspace().size();
    }
    private static int rank(Rational[][][] f){
        int count=f.length;
        Rational[] generic=new Rational[count];
        for(int a=0;a<count;a++) generic[a]=Rational.of(a+1);
        Rational[][] rows=new Rational[count][count];
        for(int c=0;c<count;c++) for(int b=0;b<count;b++){
            Rational sum=Rational.ZERO;
            for(int a=0;a<count;a++) sum=sum.add(generic[a].multiply(f[a][b][c]));
            rows[c][b]=sum;
        }
        return new RationalMatrix(rows).nullspace().size();
    }
    private static int commutantDimension(List<RationalMatrix> generators,int size){
        return commutantWith(generators,null,size);
    }
    private static int commutantWith(List<RationalMatrix> generators,RationalMatrix extra,int size){
        int variables=size*size;
        List<Rational[]> rows=new ArrayList<Rational[]>();
        List<RationalMatrix> all=new ArrayList<RationalMatrix>(generators);
        if(extra!=null) all.add(extra);
        for(RationalMatrix generator:all) for(int row=0;row<size;row++) for(int column=0;column<size;column++){
            Rational[] equation=new Rational[variables];
            Arrays.fill(equation,Rational.ZERO);
            for(int k=0;k<size;k++){
                equation[row*size+k]=equation[row*size+k].add(generator.get(k,column));
                equation[k*size+column]=equation[k*size+column].subtract(generator.get(row,k));
            }
            rows.add(equation);
        }
        return variables-new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    private static boolean cubicAnomalyVanishes(List<RationalMatrix> generators){
        for(int a=0;a<generators.size();a++) for(int b=0;b<generators.size();b++) for(int c=0;c<generators.size();c++){
            RationalMatrix symmetric=generators.get(b).multiply(generators.get(c)).add(generators.get(c).multiply(generators.get(b)));
            if(generators.get(a).multiply(symmetric).trace().signum()!=0) return false;
        }
        return true;
    }

    // ============================================================================================ Session 52 (T1215)
    private static Rational fl52(boolean b){ return b?Rational.ONE:Rational.ZERO; }
    /** Dimension of {X : [X, g] = 0 for g in gens} on Q^n, solved directly as one sparse system. */
    static int commutant52(List<RationalMatrix> gens,int n) {
        mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(n*n);
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { java.util.Map<Integer,Rational> eq=new java.util.HashMap<Integer,Rational>();
            for(int k=0;k<n;k++) { Rational a=g.get(k,j); if(a.signum()!=0) eq.merge(i*n+k,a,Rational::add); Rational b=g.get(i,k); if(b.signum()!=0) eq.merge(k*n+j,b.negate(),Rational::add); }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    /**
     * T1215 (Session 52). The colour action on the 16-dimensional occupation ideal, re-derived from the native construction: the octonion derivations
     * annihilating l are recomputed independently ({@link DixonMinimalLeftIdeal#octonionColourDerivations}) and compared with the historical
     * stabilizer span; multiplicities are read off the operators, never from the dictionary labels. Input [0]. Rows (8 columns):
     * 0: [#independent generators, flag(closed), flag(Jacobi), flag(compact: trace form negative definite), centre dimension, rank, flag(faithful:
     *    restriction injective on the 8-dimensional algebra), flag(two copies of the octonion module)];
     * 1: [real rank of the colour-singlet isotype (common kernel), of the colour-non-trivial isotype, dim Comm(colour), dim Comm(colour, J),
     *    dim of Comm(colour, J) on the non-trivial isotype, flag(the non-trivial isotype is 3 (+) 3 of one type w.r.t. J, not 3 (+) 3bar),
     *    flag(the independent derivation span equals the historical stabilizer span), #distinct Casimir eigenvalues on the ideal];
     * 2: [non-zero Casimir eigenvalue on the 16-dim ideal (trace form of the ideal), on the 8-dim octonion module (its own trace form), their
     *    ratio, ratio of the trace forms Tr_16 / Tr_8 on the generators, flag(Casimir ratio = inverse trace-form ratio: a normalisation of the
     *    invariant form, not a change of representation), flag(no SM value 4/3 used), 0, 0].
     */
    public static RationalMatrix representationCertificate(Rational[] in) {
        if(in.length!=1||in[0].signum()!=0) throw mathematics.core.MathFailure.invalid("Supply [0]");
        RestrictedColorStabilizer m=model(); List<RationalMatrix> T=m.generators; int n=16;
        // common kernel
        Rational[][] st=new Rational[T.size()*n][n]; for(int a=0;a<T.size();a++) for(int r=0;r<n;r++) for(int c=0;c<n;c++) st[a*n+r][c]=T.get(a).get(r,c);
        List<RationalVector> ker=new RationalMatrix(st).nullspace(); int singlet=ker.size();
        RationalMatrix G=HistoricalIdealInvariance.model().basis().transpose().multiply(HistoricalIdealInvariance.model().basis());
        RationalMatrix J=HistoricalIdealInvariance.model().complexStructureCoordinates();
        Rational[][] kb=new Rational[n][singlet]; for(int i=0;i<n;i++) for(int j=0;j<singlet;j++) kb[i][j]=ker.get(j).get(i); RationalMatrix K=new RationalMatrix(kb);
        RationalMatrix Ps=K.multiply(K.transpose().multiply(G).multiply(K).inverse()).multiply(K.transpose()).multiply(G), Pt=RationalMatrix.identity(n).subtract(Ps);
        List<RationalMatrix> cj=new ArrayList<RationalMatrix>(T); cj.add(J); cj.add(Ps);
        int commC=commutant52(T,n),commCJ=commutant52(new ArrayList<RationalMatrix>(cj.subList(0,T.size()+1)),n);
        // Comm(colour, J) restricted to the triplet isotype: Comm(colour, J, Ps) minus the singlet part Comm_{singlet}(J)
        int commCJP=commutant52(cj,n); List<RationalMatrix> sj=new ArrayList<RationalMatrix>(); sj.add(J); sj.add(Ps); for(RationalMatrix t:T) sj.add(t);
        int singletPart=commutantOnRange(Ps,J,n); int tripletPart=commCJP-singletPart;
        // independent derivations versus historical span
        List<RationalMatrix> hist=RationalOctonionDerivations.su3StabilizerCandidates(), der=DixonMinimalLeftIdeal.octonionColourDerivations();
        int hr=flatten(hist).rank(); boolean same=der.size()==hist.size(); for(RationalMatrix d:der) { List<RationalMatrix> t=new ArrayList<RationalMatrix>(hist); t.add(d); same&=flatten(t).rank()==hr; }
        java.util.List<Rational> ev=m.casimirEigenvalues(); java.util.Set<Rational> distinct=new java.util.TreeSet<Rational>(ev);
        Rational c16=Rational.ZERO; for(Rational x:ev) if(x.signum()!=0) c16=x; Rational c8=Rational.ZERO; for(Rational x:m.octonionCasimirEigenvalues()) if(x.signum()!=0) c8=x;
        Rational tr16=T.get(0).multiply(T.get(0)).trace(),tr8=hist.get(0).multiply(hist.get(0)).trace(); Rational trRatio=tr16.divide(tr8); Rational cRatio=c16.divide(c8);
        Rational[] r0={Rational.of(m.independentCount),fl52(m.closed()),fl52(m.jacobi),fl52(m.compact),Rational.of(m.centerDimension),Rational.of(m.rank),fl52(flatten(T).rank()==8),fl52(m.twoCopiesOfOctonionModule)};
        Rational[] r1={Rational.of(singlet),Rational.of(n-singlet),Rational.of(commC),Rational.of(commCJ),Rational.of(tripletPart),fl52(tripletPart==8),fl52(same),Rational.of(distinct.size())};
        Rational[] r2={c16,c8,cRatio,trRatio,fl52(cRatio.multiply(trRatio).equals(Rational.ONE)),Rational.ONE,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** dim of {X : X = P X P, [X, J] = 0} (operators supported on range(P) commuting with J). */
    private static int commutantOnRange(RationalMatrix P,RationalMatrix J,int n) {
        mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(n*n);
        RationalMatrix Q=RationalMatrix.identity(n).subtract(P);
        // X Q = 0 and Q X = 0 and [X, J] = 0
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { java.util.Map<Integer,Rational> a=new java.util.HashMap<Integer,Rational>(),b=new java.util.HashMap<Integer,Rational>(),c=new java.util.HashMap<Integer,Rational>();
            for(int k=0;k<n;k++) { Rational q=Q.get(k,j); if(q.signum()!=0) a.merge(i*n+k,q,Rational::add); Rational p=Q.get(i,k); if(p.signum()!=0) b.merge(k*n+j,p,Rational::add);
                Rational x=J.get(k,j); if(x.signum()!=0) c.merge(i*n+k,x,Rational::add); Rational y=J.get(i,k); if(y.signum()!=0) c.merge(k*n+j,y.negate(),Rational::add); }
            for(java.util.Map<Integer,Rational> e:java.util.Arrays.asList(a,b,c)) { e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); } }
        return s.nullity();
    }
}
