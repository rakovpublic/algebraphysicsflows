package mathematics.representation;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 43 (T975; prompt Tasks 30-34). Exact classification of abelian charge families on a SUPPLIED or operator-DERIVED chiral
 * content, under perturbative anomaly cancellation and optional coupling (Dirac/Yukawa) and Majorana constraints.
 *
 * <p>Content: fields f with colour dimension dc in {1,3} (conj = +1 for 3, -1 for 3bar, 0 for singlet), weak dimension dw in {1,2},
 * chirality chi = +-1 and complex multiplicity m (all m copies carry the same charge q_f). Perturbative conditions (local, from the
 * triangle / 4D descent, Lie-algebra cubic invariants of su(3), su(2), u(1)):
 * <pre>
 *   [SU3]^2 U1 :  sum chi m dw T(dc) q = 0,   T(3)=1/2
 *   [SU2]^2 U1 :  sum chi m dc T(dw) q = 0,   T(2)=1/2
 *   grav^2 U1  :  sum chi m dc dw q = 0
 *   U1^3       :  sum chi m dc dw q^3 = 0     (cubic; solved exactly when the linear solution space has dimension <= 2)
 *   [SU3]^3    :  sum chi m dw conj = 0       (charge independent; reported)
 *   SU2 global :  sum_{dw=2} m dc  even        (Witten; a global, not perturbative, anomaly; reported as a parity)
 * </pre>
 * Couplings: sign_i q_i + sign_j q_j + sign_h s_h = 0 with scalar charges s_h as extra unknowns (h = -1: no scalar). Majorana
 * channel on field i: 2 q_i = 0. The linear system is solved exactly over Q; the cubic is restricted to the field-charge
 * solution space V: for dim V = 1 it is evaluated, for dim V = 2 the binary cubic is factored over Q (all rational rays are
 * returned), for dim V >= 3 the classifier reports whether the cubic vanishes identically on V (otherwise status OPEN).</p>
 *
 * <p>The classifier never inserts a charge dictionary: whether the content is supplied (control) or operator-derived is a property
 * of the caller's input and is recorded in the certificate header by the caller.</p>
 */
public final class ChargeFamilyClassifier {
    private ChargeFamilyClassifier() {}
    public static final int TRIVIAL=0, RAY_OK=1, PLANE_IDENTICALLY=2, BINARY_RAYS=3, HIGHER_IDENTICALLY=4, HIGHER_OPEN=5, NO_NONZERO=6, HIGHER_THREE_PLANES=7, HIGHER_PARTIAL_PLANES=8;

    private static int ii(Rational x) { if(!x.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integer entries required"); return x.numerator().intValueExact(); }

    /** Input rows (any width >= 7): [1, dc, conj, dw, chi, m, 0] field; [2, i, si, j, sj, h, sh] coupling; [3, i, 0, ...] Majorana;
     * [5, c_0, ..., c_{F-1}] linear restriction sum c_f q_f = 0 (e.g. the annihilator of an operator-derived charge span; width >= F+1).
     * Output row 0: [F, #scalars, linear rank, dim V, SU3^3, Witten parity, cubic status, #rays, #basis rows, #constraints];
     * then the rays (primitive integer field-charge vectors), then a primitive basis of V. */
    public static RationalMatrix classify(RationalMatrix in) {
        if(in.columns()<7) throw MathFailure.invalid("Rows need at least 7 columns");
        List<int[]> fields=new ArrayList<>(),couplings=new ArrayList<>(); List<Integer> majorana=new ArrayList<>(); List<Integer> linearRows=new ArrayList<>(); int scalars=0;
        for(int r=0;r<in.rows();r++) { int code=ii(in.get(r,0)); if(code==5) { linearRows.add(r); continue; } int[] row=new int[7]; for(int c=0;c<7;c++) row[c]=ii(in.get(r,c));
            if(code==1) { int dc=row[1],cj=row[2],dw=row[3],chi=row[4],m=row[5];
                if(!(dc==1&&cj==0||dc==3&&(cj==1||cj==-1))) throw MathFailure.invalid("Colour must be (1,0), (3,+1) or (3,-1)");
                if(dw!=1&&dw!=2) throw MathFailure.invalid("Weak dimension 1 or 2"); if(chi!=1&&chi!=-1) throw MathFailure.invalid("Chirality +-1"); if(m<1) throw MathFailure.invalid("Multiplicity >= 1");
                fields.add(new int[]{dc,cj,dw,chi,m}); }
            else if(code==2) { couplings.add(row); if(row[5]>=0) scalars=Math.max(scalars,row[5]+1); }
            else if(code==3) majorana.add(row[1]);
            else throw MathFailure.invalid("Row code 1 (field), 2 (coupling), 3 (Majorana) or 5 (linear restriction)"); }
        int F=fields.size(); if(F<1||F>40) throw MathFailure.invalid("1..40 fields");
        for(int[] c:couplings) { if(c[1]<0||c[1]>=F||c[3]<0||c[3]>=F) throw MathFailure.invalid("Coupling field index out of range"); if(Math.abs(c[2])>1||Math.abs(c[4])>1||Math.abs(c[6])>1) throw MathFailure.invalid("Coupling signs in {-1,0,1}"); }
        for(int i:majorana) if(i<0||i>=F) throw MathFailure.invalid("Majorana field index out of range");
        int N=F+scalars; SparseRationalSystem s=new SparseRationalSystem(N);
        Map<Integer,Rational> su3=new HashMap<>(),su2=new HashMap<>(),grav=new HashMap<>(); long su3cubed=0,witten=0;
        for(int f=0;f<F;f++) { int[] x=fields.get(f); int dc=x[0],cj=x[1],dw=x[2],chi=x[3],m=x[4];
            if(dc==3) su3.put(f,Rational.of((long)chi*m*dw,2)); if(dw==2) su2.put(f,Rational.of((long)chi*m*dc,2)); grav.put(f,Rational.of((long)chi*m*dc*dw));
            su3cubed+=(long)chi*m*dw*cj; if(dw==2) witten+=(long)m*dc; }
        for(Map<Integer,Rational> e:Arrays.asList(su3,su2,grav)) { e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); }
        for(int[] c:couplings) { Map<Integer,Rational> e=new HashMap<>(); e.merge(c[1],Rational.of(c[2]),Rational::add); e.merge(c[3],Rational.of(c[4]),Rational::add); if(c[5]>=0) e.merge(F+c[5],Rational.of(c[6]),Rational::add); e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); }
        for(int i:majorana) { Map<Integer,Rational> e=new HashMap<>(); e.put(i,Rational.ONE); s.add(e); }
        for(int r:linearRows) { if(in.columns()<F+1) throw MathFailure.invalid("Linear restriction rows need F+1 columns"); Map<Integer,Rational> e=new HashMap<>(); for(int f=0;f<F;f++) if(in.get(r,f+1).signum()!=0) e.put(f,in.get(r,f+1)); if(!e.isEmpty()) s.add(e); }
        int linearRank=s.rank();
        // field-charge projection of the solution space
        Echelon proj=new Echelon(F); List<Rational[]> V=new ArrayList<>();
        for(Map<Integer,Rational> z:s.sparseNullspace()) { Rational[] v=Echelon.zeros(F); for(Map.Entry<Integer,Rational> e:z.entrySet()) if(e.getKey()<F) v[e.getKey()]=e.getValue(); if(!SparseAlgebra.isZero(v)&&proj.add(v)) V.add(v); }
        int k=V.size(); Rational[] w=new Rational[F]; for(int f=0;f<F;f++) { int[] x=fields.get(f); w[f]=Rational.of((long)x[3]*x[4]*x[0]*x[2]); }
        int status; List<Rational[]> rays=new ArrayList<>();
        if(k==0) status=NO_NONZERO;
        else if(k==1) { if(cubic(w,V.get(0)).signum()==0) { status=RAY_OK; rays.add(primitive(V.get(0))); } else status=NO_NONZERO; }
        else if(k==2) { Rational[] a=V.get(0),b=V.get(1);
            // F(s,t) = A s^3 + B s^2 t + C s t^2 + D t^3
            Rational A=Rational.ZERO,B=Rational.ZERO,C=Rational.ZERO,D=Rational.ZERO;
            for(int f=0;f<F;f++) { Rational x=a[f],y=b[f],c=w[f]; A=A.add(c.multiply(x.pow(3))); B=B.add(c.multiply(Rational.of(3)).multiply(x.pow(2)).multiply(y)); C=C.add(c.multiply(Rational.of(3)).multiply(x).multiply(y.pow(2))); D=D.add(c.multiply(y.pow(3))); }
            if(A.signum()==0&&B.signum()==0&&C.signum()==0&&D.signum()==0) { status=PLANE_IDENTICALLY; rays.add(primitive(a)); rays.add(primitive(b)); }
            else { status=BINARY_RAYS; Set<String> seen=new HashSet<>();
                if(A.signum()==0) add(rays,seen,primitive(a));
                Polynomial p=new Polynomial(D,C,B,A); // in x = s/t with t = 1
                for(Rational x:p.rationalRoots()) { Rational[] v=new Rational[F]; for(int f=0;f<F;f++) v[f]=a[f].multiply(x).add(b[f]); if(!SparseAlgebra.isZero(v)) add(rays,seen,primitive(v)); } } }
        else { boolean zero=true;
            for(int al=0;al<k&&zero;al++) for(int be=al;be<k&&zero;be++) for(int ga=be;ga<k&&zero;ga++) { Rational t=Rational.ZERO; for(int f=0;f<F;f++) t=t.add(w[f].multiply(V.get(al)[f]).multiply(V.get(be)[f]).multiply(V.get(ga)[f])); zero=t.signum()==0; }
            status=zero?HIGHER_IDENTICALLY:HIGHER_OPEN;
            if(!zero) { List<List<Rational[]>> planes=vanishingPlanes(w,V,F); if(!planes.isEmpty()) { status=planes.size()>=3?HIGHER_THREE_PLANES:HIGHER_PARTIAL_PLANES; for(List<Rational[]> pl:planes) for(Rational[] b:pl) rays.add(primitive(b)); } } }
        int width=Math.max(10,F); List<Rational[]> out=new ArrayList<>();
        Rational[] h=pad(width); h[0]=Rational.of(F); h[1]=Rational.of(scalars); h[2]=Rational.of(linearRank); h[3]=Rational.of(k); h[4]=Rational.of(su3cubed); h[5]=Rational.of(witten%2); h[6]=Rational.of(status); h[7]=Rational.of(rays.size()); h[8]=Rational.of(V.size()); h[9]=Rational.of(couplings.size()+majorana.size()+linearRows.size());
        out.add(h); for(Rational[] r:rays) out.add(fit(r,width)); for(Rational[] v:V) out.add(fit(primitive(v),width));
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    /**
     * Candidate hyperplanes of V cut out by q_i = 0, q_i = q_j, q_i = -q_j; returns (as bases of V n H) those on which the cubic vanishes
     * identically, deduplicated. A nonzero cubic vanishing on three distinct hyperplanes through 0 equals c l1 l2 l3 (distinct linear forms
     * are coprime and each divides it), so three planes give the COMPLETE zero set; fewer leave a residual factor OPEN.
     */
    static List<List<Rational[]>> vanishingPlanes(Rational[] w,List<Rational[]> V,int F) {
        int k=V.size(); List<Rational[]> forms=new ArrayList<>(); Set<String> seen=new HashSet<>(); List<List<Rational[]>> out=new ArrayList<>();
        List<Rational[]> cand=new ArrayList<>();
        for(int i=0;i<F;i++) { Rational[] c=new Rational[F]; Arrays.fill(c,Rational.ZERO); c[i]=Rational.ONE; cand.add(c); }
        for(int i=0;i<F;i++) for(int j=i+1;j<F;j++) for(int sg=-1;sg<=1;sg+=2) { Rational[] c=new Rational[F]; Arrays.fill(c,Rational.ZERO); c[i]=Rational.ONE; c[j]=Rational.of(sg); cand.add(c); }
        for(Rational[] c:cand) { Rational[] l=new Rational[k]; for(int a=0;a<k;a++) { Rational t=Rational.ZERO; for(int f=0;f<F;f++) t=t.add(c[f].multiply(V.get(a)[f])); l[a]=t; }
            if(SparseAlgebra.isZero(l)) continue; Rational[] pl=primitive(l); if(!seen.add(Arrays.toString(pl))) continue;
            SparseRationalSystem s=new SparseRationalSystem(k); Map<Integer,Rational> e=new HashMap<>(); for(int a=0;a<k;a++) if(l[a].signum()!=0) e.put(a,l[a]); s.add(e);
            List<Rational[]> basis=new ArrayList<>(); for(Map<Integer,Rational> z:s.sparseNullspace()) { Rational[] v=new Rational[F]; Arrays.fill(v,Rational.ZERO); for(Map.Entry<Integer,Rational> en:z.entrySet()) for(int f=0;f<F;f++) v[f]=v[f].add(en.getValue().multiply(V.get(en.getKey())[f])); basis.add(v); }
            boolean zero=true; int m=basis.size();
            for(int al=0;al<m&&zero;al++) for(int be=al;be<m&&zero;be++) for(int ga=be;ga<m&&zero;ga++) { Rational t=Rational.ZERO; for(int f=0;f<F;f++) t=t.add(w[f].multiply(basis.get(al)[f]).multiply(basis.get(be)[f]).multiply(basis.get(ga)[f])); zero=t.signum()==0; }
            if(zero) { out.add(basis); forms.add(pl); } }
        return out;
    }
    private static void add(List<Rational[]> rays,Set<String> seen,Rational[] v) { if(seen.add(Arrays.toString(v))) rays.add(v); }
    static Rational cubic(Rational[] w,Rational[] v) { Rational t=Rational.ZERO; for(int f=0;f<v.length;f++) t=t.add(w[f].multiply(v[f].pow(3))); return t; }
    private static Rational[] pad(int n) { Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO); return r; }
    private static Rational[] fit(Rational[] v,int n) { Rational[] r=pad(n); System.arraycopy(v,0,r,0,v.length); return r; }
    /** Primitive integer representative with first nonzero entry positive. */
    public static Rational[] primitive(Rational[] v) {
        BigInteger l=BigInteger.ONE; for(Rational x:v) l=l.divide(l.gcd(x.denominator())).multiply(x.denominator());
        BigInteger[] z=new BigInteger[v.length]; BigInteger g=BigInteger.ZERO; for(int i=0;i<v.length;i++) { z[i]=v[i].multiply(Rational.of(l)).numerator(); g=g.gcd(z[i]); }
        if(g.signum()==0) return v.clone(); int sign=0; for(BigInteger x:z) if(x.signum()!=0) { sign=x.signum(); break; }
        Rational[] r=new Rational[v.length]; for(int i=0;i<v.length;i++) r[i]=Rational.of(z[i].divide(g).multiply(BigInteger.valueOf(sign))); return r;
    }
}
