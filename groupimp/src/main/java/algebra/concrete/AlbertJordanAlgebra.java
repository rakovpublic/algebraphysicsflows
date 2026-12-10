package algebra.concrete;
import mathematics.linear.AlbertJordanElement;

public final class AlbertJordanAlgebra extends ConcreteAlgebra<AlbertJordanElement>{
    public AlbertJordanAlgebra(ConcreteMathematics m){
        super(carrier("AlbertJordan(Q)",AlbertJordanElement.class,"Exceptional Hermitian 3x3 division-octonion Jordan algebra",a->true),m.unit);
        closed("add",false,AlbertJordanElement::add);closed("jordan",false,AlbertJordanElement::jordan);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,AlbertJordanElement::scale);
        unary("from-coordinates",m.finiteVectors.algebra(),algebra(),true,AlbertJordanElement::new);
        unary("from-diagonal",m.finiteVectors.algebra(),algebra(),true,AlbertJordanElement::diagonal);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,AlbertJordanElement::coordinates);
        unary("unit",m.unit,algebra(),false,u->AlbertJordanElement.unit());
        unary("trace",algebra(),m.rationals.algebra(),false,AlbertJordanElement::trace);
        unary("cubic-determinant",algebra(),m.rationals.algebra(),false,AlbertJordanElement::determinant);
        unary("quadratic-adjoint",algebra(),algebra(),false,AlbertJordanElement::adjoint);
        unary("inverse",algebra(),algebra(),true,AlbertJordanElement::inverse);
        unary("cubic-residual",algebra(),algebra(),false,AlbertJordanElement::cubicResidual);
        unary("left-action-matrix",algebra(),m.rectangularMatrices.algebra(),false,AlbertJordanElement::leftMatrix);
        binary("trace-form",algebra(),algebra(),m.rationals.algebra(),false,(a,b)->a.jordan(b).trace());
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,AlbertJordanElement::equals);
        law("Herm_3(O_Q), coordinate convention (a,b,c,x[8],y[8],z[8]), A01=x,A02=y,A12=z. A circle B=(AB+BA)/2 uses only pairwise native octonion products, never assumes octonionic matrix associativity.");
        law("Cubic norm abc-a*N(z)-b*N(y)-c*N(x)+2*Re((x*z)*conj(y)); adjoint and inverse use the cubic characteristic identity. Left-action matrices are linear multiplication maps, NOT an associative Jordan embedding.");
    }
}
