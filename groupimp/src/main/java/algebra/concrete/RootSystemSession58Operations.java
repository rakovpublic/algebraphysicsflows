package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.RootSystem;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** Session 58 (T1395, T1408): Weyl-group weight operations and exact characters (rows [Dynkin labels..., multiplicity]) of RootSystem. */
final class RootSystemSession58Operations {
    private RootSystemSession58Operations() {}
    static Map<List<Integer>,Integer> character(RootSystem x,RationalMatrix r) { if(r.columns()!=x.rank()+1) throw MathFailure.invalid("Character rows [Dynkin labels..., multiplicity]"); Map<List<Integer>,Integer> ch=new TreeMap<>(RootSystemSession58Operations::cmp);
        for(int i=0;i<r.rows();i++) { List<Integer> w=new ArrayList<>(); for(int j=0;j<x.rank();j++) w.add(integer(r.get(i,j))); ch.merge(w,integer(r.get(i,x.rank())),Integer::sum); } ch.values().removeIf(v->v==0); return ch; }
    static int cmp(List<Integer> a,List<Integer> b) { for(int i=0;i<a.size();i++) { int c=Integer.compare(a.get(i),b.get(i)); if(c!=0) return c; } return 0; }
    static RationalMatrix rows(Map<List<Integer>,Integer> ch) { if(ch.isEmpty()) throw MathFailure.undefined("Zero character"); List<Rational[]> o=new ArrayList<>(); for(Map.Entry<List<Integer>,Integer> e:ch.entrySet()) { Rational[] r=new Rational[e.getKey().size()+1]; for(int i=0;i<e.getKey().size();i++) r[i]=Rational.of(e.getKey().get(i)); r[r.length-1]=Rational.of(e.getValue()); o.add(r); } return new RationalMatrix(o.toArray(new Rational[0][])); }
    static RationalVector vec(int[] a) { Rational[] v=new Rational[a.length]; for(int i=0;i<a.length;i++) v[i]=Rational.of(a[i]); return new RationalVector(v); }
    static int[] w(RootSystem x,RationalVector v) { if(v.dimension()!=x.rank()) throw MathFailure.invalid("Weight of rank "+x.rank()); return ints(v); }
    static void register(RootSystemAlgebra a,ConcreteMathematics m) {
        a.binary("reflect-weight",a.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(x,v)->{ if(v.dimension()!=x.rank()+1) throw MathFailure.invalid("(Dynkin labels..., simple root index)"); int[] y=ints(v); return vec(x.reflectWeight(Arrays.copyOf(y,x.rank()),y[x.rank()])); });
        a.binary("dominant-conjugate",a.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(x,v)->vec(x.dominantConjugate(w(x,v))));
        a.binary("weight-multiplicity",a.algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(x,r)->{ if(r.rows()!=2) throw MathFailure.invalid("Rows [highest weight; weight]"); return nat(x.weightMultiplicity(w(x,r.row(0)),w(x,r.row(1)))); });
        a.binary("coroot-pairing",a.algebra(),m.rectangularMatrices.algebra(),m.rationals.algebra(),true,(x,r)->{ if(r.rows()!=2) throw MathFailure.invalid("Rows [weight; root in simple-root coordinates]"); return x.corootPairing(w(x,r.row(0)),w(x,r.row(1))); });
        a.binary("weight-congruence",a.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(x,v)->vec(x.congruence(w(x,v))));
        a.binary("irreducible-character",a.algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(x,v)->rows(x.character(w(x,v))));
        a.binary("character-product",a.algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(x,r)->{ int split=split(r); return rows(RootSystem.characterProduct(character(x,sub(r,0,split)),character(x,sub(r,split+1,r.rows())))); });
        a.binary("character-difference",a.algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(x,r)->{ int split=split(r); return rows(RootSystem.characterSum(character(x,sub(r,0,split)),character(x,sub(r,split+1,r.rows())),-1)); });
        a.binary("decompose-character",a.algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(x,r)->rows(x.decompose(character(x,r))));
        a.law("Characters are rows [Dynkin labels..., multiplicity]; character-product/difference take two characters separated by one all-zero row. decompose-character peels highest weights with Freudenthal multiplicities and is UNDEFINED for a virtual character with a negative irreducible multiplicity; weight-congruence returns the class of the weight in P/Q (Smith form of the Cartan matrix).");
    }
    static int split(RationalMatrix r) { for(int i=0;i<r.rows();i++) { boolean z=true; for(int j=0;j<r.columns();j++) z&=r.get(i,j).signum()==0; if(z) return i; } throw MathFailure.invalid("Separate the two characters by an all-zero row"); }
    static RationalMatrix sub(RationalMatrix r,int a,int b) { if(b<=a) throw MathFailure.invalid("Empty character"); Rational[][] o=new Rational[b-a][r.columns()]; for(int i=a;i<b;i++) for(int j=0;j<r.columns();j++) o[i-a][j]=r.get(i,j); return new RationalMatrix(o); }
}
