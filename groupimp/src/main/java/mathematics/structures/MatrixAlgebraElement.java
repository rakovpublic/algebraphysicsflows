package mathematics.structures;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.Objects;

/** Element of a generated unital matrix algebra A subset M_n(Q) (membership checked exactly). */
public final class MatrixAlgebraElement implements Serializable {
    private static final long serialVersionUID=1L;
    private final MatrixAlgebraStructure algebra; private final RationalMatrix matrix;
    public MatrixAlgebraElement(MatrixAlgebraStructure algebra,RationalMatrix matrix) {
        this.algebra=Objects.requireNonNull(algebra); this.matrix=Objects.requireNonNull(matrix);
        if(!algebra.contains(matrix)) throw MathFailure.undefined("Matrix does not lie in the generated algebra");
    }
    public static MatrixAlgebraElement unit(MatrixAlgebraStructure a) { return new MatrixAlgebraElement(a,RationalMatrix.identity(a.size())); }
    public MatrixAlgebraStructure algebra() { return algebra; }
    public RationalMatrix matrix() { return matrix; }
    void same(MatrixAlgebraElement b) { if(!algebra.equals(b.algebra)) throw MathFailure.undefined("Elements belong to different matrix algebras"); }
    public MatrixAlgebraElement add(MatrixAlgebraElement b) { same(b); return new MatrixAlgebraElement(algebra,matrix.add(b.matrix)); }
    public MatrixAlgebraElement multiply(MatrixAlgebraElement b) { same(b); return new MatrixAlgebraElement(algebra,matrix.multiply(b.matrix)); }
    public MatrixAlgebraElement scale(Rational q) { return new MatrixAlgebraElement(algebra,matrix.scale(q)); }
    @Override public boolean equals(Object o) { return o instanceof MatrixAlgebraElement&&algebra.equals(((MatrixAlgebraElement)o).algebra)&&matrix.equals(((MatrixAlgebraElement)o).matrix); }
    @Override public int hashCode() { return Objects.hash(algebra,matrix); }
    @Override public String toString() { return "MatrixAlgebra(dim="+algebra.dimension()+","+matrix+")"; }
}
