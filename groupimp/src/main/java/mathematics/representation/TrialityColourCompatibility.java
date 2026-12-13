package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 47 (T1071; original Task 38; path P1). Extends the Session 43 {@link OctonionTriality} certificate (tri(O), its S3 slot action and the
 * 3-cycle theta with fixed algebra Der O = g2) by the question Session 43 left open: is triality compatible with the DERIVED colour algebra AND an
 * Abelian generator commuting with it (the native complex structure L_e / hypercharge candidates)?
 *
 * <p>Theorem (exact, scoped to the native rational octonions and the Session 43 3-cycle theta, and to theta composed with any inner automorphism by
 * the centraliser torus). Let su(3)_e = {D in Der O : D e = 0} (dim 8) embedded diagonally in tri(O) = so(8). theta fixes su(3)_e pointwise and
 * preserves its centraliser c in tri(O); c is 2-dimensional Abelian, contains the triples whose first slot is L_e and whose first slot is R_e, and
 * theta acts on c with order 3 and NO nonzero fixed vector. Hence no theta-invariant u(1) commutes with colour: a triality generation symmetry
 * cannot commute with any Abelian charge commuting with the native colour algebra, so it cannot be a flavour symmetry of a hypercharged
 * generation. Torus-twisted theta' = Ad(exp c) theta acts on c identically (c Abelian), so the obstruction is the same.</p>
 */
public final class TrialityColourCompatibility {
    private TrialityColourCompatibility() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static Rational[] pack(RationalMatrix[] t) { Rational[] v=new Rational[192]; for(int s=0;s<3;s++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) v[64*s+8*i+j]=t[s].get(i,j); return v; }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static RationalMatrix[] br(RationalMatrix[] x,RationalMatrix[] y) { return new RationalMatrix[]{br(x[0],y[0]),br(x[1],y[1]),br(x[2],y[2])}; }
    static RationalMatrix[] comb(List<RationalMatrix[]> b,Rational[] c) { Rational[] w=Echelon.zeros(192); for(int j=0;j<b.size();j++) if(c[j].signum()!=0) w=SparseAlgebra.add(w,SparseAlgebra.scale(pack(b.get(j)),c[j])); return unpack(w); }
    static RationalMatrix[] unpack(Rational[] v) { RationalMatrix[] t=new RationalMatrix[3]; for(int s=0;s<3;s++) { Rational[][] a=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) a[i][j]=v[64*s+8*i+j]; t[s]=new RationalMatrix(a); } return t; }
    static Rational[] slot0(RationalMatrix m) { Rational[] v=new Rational[64]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) v[8*i+j]=m.get(i,j); return v; }

    /**
     * Input [e] (imaginary unit index 1..7). Rows (8 columns):
     * 0: [dim tri(O), order of theta, dim fixed(theta), dim su(3)_e, flag(theta fixes su(3)_e pointwise), dim centraliser c of su(3)_e in tri(O),
     *     flag(c Abelian), flag(theta c = c)];
     * 1: [order of theta on c, dim of theta-fixed vectors in c, flag(c contains a triple with first slot L_e), flag(c contains one with first slot R_e),
     *     flag(theta moves the L_e triple), flag(no-go: no nonzero theta-fixed element of c), trace of theta on c, flag(theta|c satisfies t^2 + t + 1 = 0)].
     */
    public static RationalMatrix certificate(Rational[] in) {
        if(in.length!=1||!in[0].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Supply [e] with e an imaginary unit index 1..7");
        int e=in[0].numerator().intValue(); if(e<1||e>7||in[0].numerator().bitLength()>4) throw MathFailure.invalid("e must be an imaginary unit index 1..7");
        OctonionTriality.Data d=OctonionTriality.data(); int n=d.basis.size();
        int[] th=null; for(int[] m:d.slotMaps) if(m[0]==1&&m[1]==2&&m[2]==0) th=m; if(th==null) throw MathFailure.undefined("No 3-cycle slot map");
        RationalMatrix T=OctonionTriality.slotMatrix(d,th),I=RationalMatrix.identity(n); int ord=0; RationalMatrix P=T; for(int k=1;k<=12;k++) { if(P.equals(I)) { ord=k; break; } P=P.multiply(T); }
        int fix=T.subtract(I).nullspace().size();
        List<RationalMatrix> der=d.o.derivations(); int nd=der.size(); List<RationalMatrix[]> su3=new ArrayList<>();
        SparseRationalSystem s=new SparseRationalSystem(nd); for(int k=0;k<8;k++) { Rational[] row=new Rational[nd]; for(int t=0;t<nd;t++) row[t]=der.get(t).get(k,e); s.add(row); }
        for(RationalVector v:s.nullspace()) { Rational[][] a=new Rational[8][8]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO); RationalMatrix D=new RationalMatrix(a); for(int t=0;t<nd;t++) if(v.get(t).signum()!=0) D=D.add(der.get(t).scale(v.get(t))); su3.add(new RationalMatrix[]{D,D,D}); }
        boolean fixSu3=true; for(RationalMatrix[] x:su3) { Rational[] c=d.span.coordinates(pack(x)); fixSu3&=c!=null&&Arrays.equals(arr(T.multiply(new RationalVector(c))),c); }
        // centraliser of su(3)_e in tri(O): coefficients c with [sum c_j b_j, x] = 0 for all x in su3
        SparseRationalSystem cs=new SparseRationalSystem(n);
        for(RationalMatrix[] x:su3) { List<Rational[]> cols=new ArrayList<>(); for(RationalMatrix[] b:d.basis) cols.add(pack(br(b,x))); for(int k=0;k<192;k++) { Rational[] row=new Rational[n]; boolean nz=false; for(int j=0;j<n;j++) { row[j]=cols.get(j)[k]; nz|=row[j].signum()!=0; } if(nz) cs.add(row); } }
        List<RationalVector> cv=cs.nullspace(); int nc=cv.size(); List<RationalMatrix[]> c=new ArrayList<>(); for(RationalVector v:cv) c.add(comb(d.basis,arr(v)));
        boolean abel=true; for(int i=0;i<nc;i++) for(int j=i+1;j<nc;j++) { RationalMatrix[] z=br(c.get(i),c.get(j)); for(RationalMatrix m:z) abel&=m.equals(m.scale(Rational.ZERO)); }
        Echelon ec=new Echelon(n); for(RationalVector v:cv) ec.add(arr(v));
        Rational[][] tc=new Rational[nc][nc]; boolean pres=true;
        for(int j=0;j<nc;j++) { Rational[] im=arr(T.multiply(cv.get(j))); Rational[] co=ec.coordinates(im); if(co==null) { pres=false; break; } for(int i=0;i<nc;i++) tc[i][j]=co[i]; }
        int ordc=0,fixc=-1; Rational trc=Rational.ZERO; boolean cyclo=false;
        if(pres&&nc>0) { RationalMatrix M=new RationalMatrix(tc),Ic=RationalMatrix.identity(nc); RationalMatrix Q=M; for(int k=1;k<=12;k++) { if(Q.equals(Ic)) { ordc=k; break; } Q=Q.multiply(M); } fixc=M.subtract(Ic).nullspace().size(); trc=M.trace(); cyclo=M.multiply(M).add(M).add(Ic).equals(Ic.scale(Rational.ZERO)); }
        // L_e, R_e as first slots inside c
        RationalMatrix Le=d.o.leftMatrix(Echelon.unit(8,e)),Re=d.o.rightMatrix(Echelon.unit(8,e));
        Echelon e0=new Echelon(64); for(RationalMatrix[] x:c) e0.add(slot0(x[0]));
        Rational[] cl=e0.coordinates(slot0(Le)),cr=e0.coordinates(slot0(Re));
        boolean moves=false; if(cl!=null) { RationalMatrix[] tL=new RationalMatrix[3]; Rational[] w=Echelon.zeros(192); for(int j=0;j<nc;j++) if(cl[j].signum()!=0) w=SparseAlgebra.add(w,SparseAlgebra.scale(pack(c.get(j)),cl[j])); Rational[] co=d.span.coordinates(w); RationalMatrix[] img=comb(d.basis,arr(T.multiply(new RationalVector(co)))); moves=!img[0].equals(Le); }
        Rational[] r0={R(n),R(ord),R(fix),R(su3.size()),fl(fixSu3),R(nc),fl(abel),fl(pres)};
        Rational[] r1={R(ordc),R(fixc),fl(cl!=null),fl(cr!=null),fl(moves),fl(fixc==0),trc,fl(cyclo)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational[] arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
}
