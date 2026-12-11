package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Bravais classification of a 3D lattice computed from its holohedry (the exact integral automorphism group of the metric).
 * Crystal system follows from the holohedry order (2,4,8,16,12,24,48); the conventional cell is built from lattice vectors
 * along the symmetry axes and the centring from the index of that cell in the lattice and its coset representative.
 */
public final class BravaisType implements Serializable {
    private static final long serialVersionUID=1L;
    public enum CrystalFamilySystem { TRICLINIC, MONOCLINIC, ORTHORHOMBIC, TETRAGONAL, TRIGONAL_RHOMBOHEDRAL, HEXAGONAL, CUBIC }
    private final CrystalFamilySystem system; private final String symbol; private final char centring; private final int holohedryOrder; private final Rational[][] conventional;
    BravaisType(CrystalFamilySystem system,String symbol,char centring,int order,Rational[][] conventional) { this.system=system; this.symbol=symbol; this.centring=centring; this.holohedryOrder=order; this.conventional=Cx.copy(conventional); }
    public CrystalFamilySystem system() { return system; }
    /** Pearson-style Bravais symbol: aP, mP, mS, oP, oS, oI, oF, tP, tI, hR, hP, cP, cI, cF. */
    public String symbol() { return symbol; }
    /** Centring letter of the conventional cell found (P, I, F, A, B, C, R). */
    public char centring() { return centring; }
    public int holohedryOrder() { return holohedryOrder; }
    /** Columns: conventional cell vectors in the input lattice basis (integral). */
    public RationalMatrix conventionalBasis() { return Cx.mat(conventional); }
    /** Number of lattice points per conventional cell = |det conventional|. */
    public Rational multiplicity() { return Cx.abs(Cx.det(conventional)); }
    public static final List<String> ALL_SYMBOLS=Collections.unmodifiableList(Arrays.asList("aP","mP","mS","oP","oS","oI","oF","tP","tI","hR","hP","cP","cI","cF"));

    public static BravaisType classify(Lattice lattice) {
        Rational[][] g=lattice.g(); List<Rational[][]> h=lattice.holohedryArrays(); int n=h.size();
        switch(n) {
            case 2: return new BravaisType(CrystalFamilySystem.TRICLINIC,"aP",'P',n,Cx.id(3));
            case 4: { Rational[] b=axes(h,2).get(0); List<Rational[]> plane=perpendicularPlane(g,b);
                Rational[][] c=Cx.cols(plane.get(0),b,plane.get(1)); if(Cx.det(c).signum()<0) c=Cx.cols(plane.get(1),b,plane.get(0));
                int idx=index(c); if(idx!=1 && idx!=2) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"monoclinic conventional-cell index "+idx+" is not 1 or 2");
                return new BravaisType(CrystalFamilySystem.MONOCLINIC,idx==1?"mP":"mS",idx==1?'P':centringLetter(c),n,c); }
            case 8: { List<Rational[]> a=axes(h,2); Rational[][] c=oriented(Cx.cols(a.get(0),a.get(1),a.get(2))); int idx=index(c);
                if(idx!=1 && idx!=2 && idx!=4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"orthorhombic conventional-cell index "+idx+" is not 1, 2 or 4");
                char l=idx==1?'P':idx==4?'F':centringLetter(c); String s=idx==1?"oP":idx==4?"oF":l=='I'?"oI":"oS";
                return new BravaisType(CrystalFamilySystem.ORTHORHOMBIC,s,l,n,c); }
            case 16: { Rational[] cax=axes(h,4).get(0); List<Rational[]> two=axes(h,2); Rational[][] best=null;
                for(Rational[] x:two) for(Rational[] y:two) { if(x==y || Cx.form(x,g,cax).signum()!=0 || Cx.form(y,g,cax).signum()!=0 || Cx.form(x,g,y).signum()!=0) continue;
                    Rational[][] c=oriented(Cx.cols(x,y,cax)); if(best==null || index(c)<index(best)) best=c; }
                int idx=index(best); if(idx>2) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"tetragonal cell search failed");
                return new BravaisType(CrystalFamilySystem.TETRAGONAL,idx==1?"tP":"tI",idx==1?'P':'I',n,best); }
            case 12: case 24: { int order=n==12?3:6; Rational[] cax=axes(h,order).get(0); Rational[][] rot=null;
                for(Rational[][] w:h) if(Cx.det(w).signum()>0 && rotationOrder(w)==3) { rot=w; break; }
                Rational[] a=null; for(Rational[] x:axes(h,2)) if(Cx.form(x,g,cax).signum()==0 && (a==null || lattice.lengthSquared(x).compareTo(lattice.lengthSquared(a))<0)) a=x;
                Rational[] b=Cx.mul(rot,a); if(Cx.form(a,g,b).signum()>0) b=Cx.mul(rot,b); // choose the image at 120 degrees
                Rational[][] c=oriented(Cx.cols(a,b,cax)); int idx=index(c);
                if(n==24) { if(idx!=1) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"hexagonal cell is not primitive"); return new BravaisType(CrystalFamilySystem.HEXAGONAL,"hP",'P',n,c); }
                if(idx!=3) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"rhombohedral hexagonal-setting index is not 3");
                return new BravaisType(CrystalFamilySystem.TRIGONAL_RHOMBOHEDRAL,"hR",'R',n,c); }
            case 48: { List<Rational[]> a=axes(h,4); Rational[][] c=oriented(Cx.cols(a.get(0),a.get(1),a.get(2))); int idx=index(c);
                // Session 27 (T818): the cubic conventional cell spanned by the three 4-fold axes has index 1 (cP), 2 (cI) or 4 (cF);
                // any other index is an internal failure and is no longer silently reported as face-centred.
                if(idx!=1 && idx!=2 && idx!=4) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"cubic conventional-cell index "+idx+" is not 1, 2 or 4");
                if(idx==2 && centringLetter(c)!='I') throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"index-2 cubic cell is not body-centred");
                return new BravaisType(CrystalFamilySystem.CUBIC,idx==1?"cP":idx==2?"cI":"cF",idx==1?'P':idx==2?'I':'F',n,c); }
            default: throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Unexpected holohedry order "+n);
        }
    }
    static int rotationOrder(Rational[][] w) {
        Rational[][] r=Cx.det(w).signum()>0?w:Cx.scale(w,Rational.of(-1)); Rational[][] p=r; for(int k=1;k<=6;k++) { if(Cx.eq(p,Cx.id(3))) return k; p=Cx.mul(p,r); }
        throw MathFailure.invalid("not a crystallographic rotation");
    }
    /** Distinct (up to sign) primitive integral axes of proper parts of elements whose rotation order is exactly k. */
    static List<Rational[]> axes(List<Rational[][]> group,int k) {
        List<Rational[]> out=new ArrayList<>(); Set<String> seen=new HashSet<>();
        for(Rational[][] w:group) { Rational[][] r=Cx.det(w).signum()>0?w:Cx.scale(w,Rational.of(-1)); if(rotationOrder(r)!=k) continue;
            List<mathematics.linear.RationalVector> ns=Cx.mat(Cx.sub(r,Cx.id(3))).nullspace(); if(ns.size()!=1) continue;
            Rational[] a=Cx.primitive(Cx.arr(ns.get(0))); Rational[] m=Cx.scale(a,Rational.of(-1));
            if(seen.add(Cx.key(a)) && seen.add(Cx.key(m))) out.add(a); }
        if(out.isEmpty()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"no "+k+"-fold axis found");
        return out;
    }
    /** Integral basis of the plane sublattice {x in Z^3 : x^T G b = 0}. */
    static List<Rational[]> perpendicularPlane(Rational[][] g,Rational[] b) {
        Rational[] row=Cx.primitive(Cx.mul(g,b)); Rational[][] m={row};
        List<mathematics.linear.IntegerVector> k=Cx.toInt(m).kernelBasis(); if(k.size()!=2) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"plane lattice rank "+k.size());
        Rational[][] u=Lattice.reductionMatrix(planeGram(g,Cx.fromInt(k.get(0)),Cx.fromInt(k.get(1))));
        Rational[] x=Cx.add(Cx.scale(Cx.fromInt(k.get(0)),u[0][0]),Cx.scale(Cx.fromInt(k.get(1)),u[1][0])),y=Cx.add(Cx.scale(Cx.fromInt(k.get(0)),u[0][1]),Cx.scale(Cx.fromInt(k.get(1)),u[1][1]));
        return Arrays.asList(x,y);
    }
    private static Rational[][] planeGram(Rational[][] g,Rational[] x,Rational[] y) { return new Rational[][]{{Cx.form(x,g,x),Cx.form(x,g,y)},{Cx.form(y,g,x),Cx.form(y,g,y)}}; }
    static Rational[][] oriented(Rational[][] c) { return Cx.det(c).signum()<0?Cx.scale(c,Rational.of(-1)):c; }
    static int index(Rational[][] c) { return Cx.abs(Cx.det(c)).numerator().intValueExact(); }
    /** Centring letter from the coset representative of the lattice in the conventional cell (index 2). */
    static char centringLetter(Rational[][] c) {
        Rational[][] ci=Cx.inv(c); Rational h=Rational.of(1,2);
        for(int j=0;j<3;j++) { Rational[] v=Cx.frac(Cx.col(ci,j)); if(Cx.isInteger(v)) continue;
            boolean a=v[0].equals(h),b=v[1].equals(h),cc=v[2].equals(h);
            if(a&&b&&cc) return 'I'; if(!a&&b&&cc) return 'A'; if(a&&!b&&cc) return 'B'; if(a&&b&&!cc) return 'C'; }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"unrecognized centring vector");
    }
    @Override public boolean equals(Object o) { return o instanceof BravaisType && symbol.equals(((BravaisType)o).symbol) && centring==((BravaisType)o).centring && Cx.eq(conventional,((BravaisType)o).conventional); }
    @Override public int hashCode() { return symbol.hashCode()*31+Cx.hash(conventional); }
    @Override public String toString() { return symbol+"("+system+", |H|="+holohedryOrder+", conventional="+Cx.str(conventional)+")"; }
}
