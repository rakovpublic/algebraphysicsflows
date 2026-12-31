package mathematics.jordan;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Restriction of actual equipped parallel Hom to the actual assembled S122 operator. */
public final class Session131WilsonOperatorHom {
    private Session131WilsonOperatorHom() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session131ParallelConnectionHom.Result parent;
        public final int oddCompatible, evenCompatible, fullyCompatible;
        public final String scope = "ACTUAL_S122_GRADED_WILSON_INTERTWINERS_WITHIN_EQUIPPED_PARALLEL_HOM; no physical field, source fold or domain qualification";
        private final List<Rational[]> kernel;
        private Result(Session131ParallelConnectionHom.Result parent) {
            this.parent = parent;
            var a = parent.parents.from;
            var b = parent.parents.to;
            int na = a.dimension, nb = b.dimension;
            int width = Math.multiplyExact(2,Math.multiplyExact(na,nb));
            int c = parent.realDimension;
            var odd = ExactMatrices.zero(width,c);
            var even = ExactMatrices.zero(width,c);
            var full = ExactMatrices.zero(width,c);
            var joined = ExactMatrices.zero(Math.multiplyExact(2,width),c);
            var sourceOdd = variance(a.kinetic());
            var sourceEven = variance(Qi.scale(a.laplacian(),a.parents.wilsonWeight));
            var sourceFull = variance(a.operator());
            var targetOdd = b.kinetic();
            var targetEven = Qi.scale(b.laplacian(),b.parents.wilsonWeight);
            var targetFull = b.operator();
            var x = zero(c);
            for (int j = 0; j < c; j++) {
                x[j] = Rational.ONE;
                var h = global(parent.map(x),na,nb);
                x[j] = Rational.ZERO;
                var ko = defect(h,sourceOdd,targetOdd);
                var ke = defect(h,sourceEven,targetEven);
                var kd = defect(h,sourceFull,targetFull);
                need(Qi.equal(Qi.add(ko,ke),kd), "actual odd/even parts sum to assembled operator defect");
                var u = Qi.flattenRealified(ko);
                var v = Qi.flattenRealified(ke);
                var w = Qi.flattenRealified(kd);
                for (int i = 0; i < width; i++) {
                    odd[i][j] = joined[i][j] = u[i];
                    even[i][j] = joined[width+i][j] = v[i];
                    full[i][j] = w[i];
                }
            }
            oddCompatible = c - ExactMatrices.rank(odd);
            evenCompatible = c - ExactMatrices.rank(even);
            kernel = List.copyOf(ExactMatrices.nullspace(joined,c));
            fullyCompatible = kernel.size();
            need(fullyCompatible == c-ExactMatrices.rank(full), "on actual graded Hom the full operator square is exactly the intersection; no odd/even cancellation");
        }
        private RationalComplex[][] variance(RationalComplex[][] a) { return parent.parents.semilinear ? Qi.conj(a) : a; }
        public boolean valid() { return parent.valid(); }
        public List<RationalComplex[][]> map(Rational[] coordinates) {
            need(coordinates != null && coordinates.length == fullyCompatible,"actual full operator Hom coordinates");
            return parent.map(inParent(coordinates));
        }
        public boolean isIsometry(Rational[] coordinates) { return parent.isIsometry(inParent(coordinates)); }
        public RationalComplex[][] coefficientMap(Rational[] coordinates) {
            return global(map(coordinates),parent.parents.from.dimension,parent.parents.to.dimension);
        }
        private Rational[] inParent(Rational[] coordinates) {
            need(coordinates != null && coordinates.length == fullyCompatible,"actual full operator Hom coordinates");
            var out = zero(parent.realDimension);
            for (int j = 0; j < coordinates.length; j++) {
                need(coordinates[j] != null,"exact full operator Hom coefficient");
                for (int i = 0; i < out.length; i++) out[i] = out[i].add(kernel.get(j)[i].multiply(coordinates[j]));
            }
            return out;
        }
    }
    private static Rational[] zero(int n) { var v = new Rational[n];Arrays.fill(v,Rational.ZERO);return v; }
    private static RationalComplex[][] global(List<RationalComplex[][]> maps, int na, int nb) {
        var out = Qi.zero(nb,na);
        int i=0,j=0;
        for(var b:maps){Session120SingularFermionDescent.put(out,i,j,b);i+=b.length;j+=b[0].length;}
        need(i==nb&&j==na,"full actual source coefficient block map");
        return out;
    }
    private static RationalComplex[][] defect(RationalComplex[][] x,RationalComplex[][] a,RationalComplex[][] b) {
        return Qi.sub(Qi.mul(b,x),Qi.mul(x,a));
    }
    public static Result construct(Session131ParallelConnectionHom.Result parent) {
        need(parent!=null&&parent.valid(),"actual completed equipped parallel Hom parent");
        return new Result(parent);
    }
}
