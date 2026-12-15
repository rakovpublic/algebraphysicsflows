package algebra.concrete;

import mathematics.analytic.NumberFieldMatrix;
import mathematics.analytic.NumberFieldSpectralCertificate;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.NumberFieldElement;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/**
 * Session 58 (T1391, T1393, T1399-T1401): exact matrices over a number field K = Q[x]/(m). Field-checked arithmetic (no silent coercion: matrices over
 * different fields are INVALID until one is explicitly embedded with map-field), Gaussian elimination over K, Weil restriction, intertwiner spaces over K,
 * and graded Clifford / finite spectral triple / KO real-structure certificates over K. Lists of square blocks use the vertical-stack convention.
 */
public final class NumberFieldMatrixAlgebra extends ConcreteAlgebra<NumberFieldMatrix> {
    public NumberFieldMatrixAlgebra(ConcreteMathematics m,NumberFieldAlgebra nf) {
        super(carrier("NumberFieldMatrix(K)",NumberFieldMatrix.class,"Rectangular matrix over an exact number field K = Q[x]/(m); lists of square blocks are vertically stacked",x->true),m.unit);
        binary("of-rational",nf.algebra(),m.rectangularMatrices.algebra(),algebra(),false,(x,a)->NumberFieldMatrix.of(x.field(),a));
        binary("from-coordinates",nf.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(x,a)->fromCoordinates(x.field(),a));
        unary("coordinates",algebra(),m.rectangularMatrices.algebra(),false,NumberFieldMatrixAlgebra::coordinates);
        binary("entry",algebra(),m.finiteVectors.algebra(),nf.algebra(),true,(a,ij)->{ int[] p=pair(ij); if(p[0]<0||p[1]<0||p[0]>=a.rows()||p[1]>=a.columns()) throw MathFailure.undefined("Entry index out of range"); return a.get(p[0],p[1]); });
        unary("field-generator",algebra(),nf.algebra(),false,a->a.field().generator());
        binary("scale",algebra(),nf.algebra(),algebra(),true,(a,s)->{ if(!s.field().equals(a.field())) throw MathFailure.invalid("Scalar outside the matrix field"); return a.scale(s); });
        binary("add",algebra(),algebra(),algebra(),true,NumberFieldMatrix::plus);
        binary("multiply",algebra(),algebra(),algebra(),true,NumberFieldMatrix::times);
        binary("commutator",algebra(),algebra(),algebra(),true,NumberFieldMatrix::commutator);
        binary("anticommutator",algebra(),algebra(),algebra(),true,NumberFieldMatrix::anticommutator);
        binary("power",algebra(),m.integers.algebra(),algebra(),true,(a,k)->a.power(k.intValueExact()));
        unary("transpose",algebra(),algebra(),false,NumberFieldMatrix::transpose);
        unary("trace",algebra(),nf.algebra(),true,NumberFieldMatrix::trace);
        unary("determinant",algebra(),nf.algebra(),true,NumberFieldMatrix::determinant);
        unary("inverse",algebra(),algebra(),true,NumberFieldMatrix::inverse);
        unary("rank",algebra(),m.naturals.algebra(),false,a->nat(a.rank()));
        unary("kernel-dimension",algebra(),m.naturals.algebra(),false,a->nat(a.kernelDimension()));
        unary("kernel-matrix",algebra(),algebra(),false,NumberFieldMatrix::kernelMatrix);
        binary("solve",algebra(),algebra(),algebra(),true,NumberFieldMatrix::solve);
        binary("change-basis",algebra(),algebra(),algebra(),true,NumberFieldMatrix::changeBasis);
        binary("map-field",algebra(),nf.algebra(),algebra(),true,NumberFieldMatrix::mapField);
        binary("galois-conjugate",algebra(),nf.algebra(),algebra(),true,NumberFieldMatrix::conjugate);
        unary("is-rational",algebra(),m.booleans.algebra(),false,NumberFieldMatrix::isRational);
        unary("to-rational",algebra(),m.rectangularMatrices.algebra(),true,NumberFieldMatrix::toRational);
        unary("restriction-of-scalars",algebra(),m.rectangularMatrices.algebra(),false,NumberFieldMatrix::restrictionOfScalars);
        unary("entrywise-field-trace",algebra(),m.rectangularMatrices.algebra(),false,NumberFieldMatrix::traceToRationals);
        binary("intertwiner-dimension",algebra(),algebra(),m.naturals.algebra(),true,(a,b)->nat(NumberFieldMatrix.intertwinerDimension(NumberFieldMatrix.blocks(a),NumberFieldMatrix.blocks(b))));
        binary("intertwiner-spanning-set",algebra(),algebra(),algebra(),true,(a,b)->{ List<NumberFieldMatrix> s=NumberFieldMatrix.intertwinerSpanningSet(NumberFieldMatrix.blocks(a),NumberFieldMatrix.blocks(b)); if(s.isEmpty()) throw MathFailure.undefined("Intertwiner space is zero"); return NumberFieldMatrix.stack(s); });
        binary("clifford-certificate",algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(st,g)->NumberFieldSpectralCertificate.clifford(NumberFieldMatrix.blocks(st),g));
        unary("even-spectral-triple-certificate",algebra(),m.rectangularMatrices.algebra(),true,st->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()<3) throw MathFailure.invalid("Stack [D; Gamma; h; algebra generators...]"); return NumberFieldSpectralCertificate.triple(b.get(0),b.get(1),b.get(2),null,b.subList(3,b.size())); });
        unary("odd-spectral-triple-certificate",algebra(),m.rectangularMatrices.algebra(),true,st->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()<2) throw MathFailure.invalid("Stack [D; h; algebra generators...]"); return NumberFieldSpectralCertificate.triple(b.get(0),null,b.get(1),null,b.subList(2,b.size())); });
        binary("twisted-spectral-triple-certificate",algebra(),nf.algebra(),m.rectangularMatrices.algebra(),true,(st,s)->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()<3) throw MathFailure.invalid("Stack [D; Gamma; h; algebra generators...]"); return NumberFieldSpectralCertificate.triple(b.get(0),b.get(1),b.get(2),s,b.subList(3,b.size())); });
        binary("real-structure-certificate",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(st,ko)->{ int k=small(ko); List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); boolean even=k%2==0; int need=even?4:3; if(b.size()<need) throw MathFailure.invalid(even?"Stack [U; D; Gamma; h; algebra...]":"Stack [U; D; h; algebra...]");
            return even?NumberFieldSpectralCertificate.realStructure(k,b.get(0),null,b.get(1),b.get(2),b.get(3),b.subList(4,b.size())):NumberFieldSpectralCertificate.realStructure(k,b.get(0),null,b.get(1),null,b.get(2),b.subList(3,b.size())); });
        binary("antilinear-real-structure-scan",algebra(),nf.algebra(),m.rectangularMatrices.algebra(),true,(st,s)->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()<4) throw MathFailure.invalid("Stack [U; D; Gamma; h; algebra...] and the automorphism sigma (image of the generator)");
            List<Rational[]> rows=new ArrayList<>(); for(int k=0;k<8;k+=2) { RationalMatrix r=NumberFieldSpectralCertificate.realStructure(k,b.get(0),s,b.get(1),b.get(2),b.get(3),b.subList(4,b.size())); for(int i=0;i<r.rows();i++) { Rational[] x=new Rational[r.columns()]; for(int j=0;j<x.length;j++) x[j]=r.get(i,j); rows.add(x); } }
            return new RationalMatrix(rows.toArray(new Rational[0][])); });
        // Session 59 (T1424): Galois-semilinear maps J = U o sigma (sigma = the automorphism given by the image of the generator; must be an involution)
        binary("semilinear-compose",algebra(),nf.algebra(),algebra(),true,(st,s)->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()!=2) throw MathFailure.invalid("Stack [U1; U2]"); return NumberFieldMatrix.semilinearCompose(b.get(0),b.get(1),s); });
        binary("semilinear-square",algebra(),nf.algebra(),algebra(),true,NumberFieldMatrix::semilinearSquare);
        binary("semilinear-inverse",algebra(),nf.algebra(),algebra(),true,NumberFieldMatrix::semilinearInverse);
        binary("galois-restriction",algebra(),nf.algebra(),m.rectangularMatrices.algebra(),true,NumberFieldMatrix::semilinearRestriction);
        binary("semilinear-fixed-dimension",algebra(),nf.algebra(),m.naturals.algebra(),true,(u,s)->nat(NumberFieldMatrix.semilinearFixedDimension(u,s)));
        binary("semilinear-intertwiner-dimension",algebra(),nf.algebra(),m.naturals.algebra(),true,(st,s)->{ List<NumberFieldMatrix> b=NumberFieldMatrix.blocks(st); if(b.size()%2!=0) throw MathFailure.invalid("Stack [A_1..A_m; B_1..B_m]"); int h=b.size()/2; return nat(NumberFieldMatrix.semilinearIntertwinerDimension(b.subList(0,h),b.subList(h,b.size()),s)); });
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,NumberFieldMatrix::equals);
        law("Semilinear maps (Session 59): U o sigma composes to the linear U1 sigma(U2); (U o sigma)^-1 = sigma(U^-1) o sigma; galois-restriction is the Q-matrix of v -> U sigma(v) on Res_{K/Q} K^n; the fixed space of U o sigma with U sigma(U) = 1 has Q-dimension n (Galois descent). A sigma-semilinear map is never treated as K-linear.");
        law("Arithmetic is field-checked: add, multiply, commutator, solve, intertwiner and certificate operations on matrices over different fields are INVALID_MEMBER (no implicit coercion); map-field applies an explicitly certified embedding (image of the generator must be a root of the source modulus).");
        law("intertwiner-dimension returns dim_K {X : X A_i = B_i X} computed from the Weil restriction over Q (dim_Q / [K:Q], divisibility checked); intertwiner-spanning-set returns a Q-basis, hence a K-spanning set.");
        law("Certificates: clifford rows check gamma_i gamma_j + gamma_j gamma_i = 2 g_ij exactly; even/odd spectral triple rows check Gamma^2 = 1, {Gamma, D} = 0, D h-self-adjoint, algebra Gamma-even and h-*-closed; real-structure rows check J^2 = eps, JD = eps' DJ, J Gamma = eps'' Gamma J for the stated KO dimension (Connes' sign table), order zero and first order. A linear U over a real field is never reinterpreted as antiunitary.");
    }
    static NumberFieldMatrix fromCoordinates(NumberFieldElement.Field k,RationalMatrix a) { int d=k.degree(); if(a.columns()%d!=0) throw MathFailure.invalid("Columns must be a multiple of [K:Q] = "+d);
        int c=a.columns()/d; NumberFieldElement[][] o=new NumberFieldElement[a.rows()][c]; for(int i=0;i<a.rows();i++) for(int j=0;j<c;j++) { Rational[] v=new Rational[d]; for(int q=0;q<d;q++) v[q]=a.get(i,j*d+q); o[i][j]=new NumberFieldElement(k,new RationalVector(v)); }
        return new NumberFieldMatrix(k,o); }
    static RationalMatrix coordinates(NumberFieldMatrix a) { int d=a.field().degree(); Rational[][] o=new Rational[a.rows()][a.columns()*d];
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { RationalVector v=a.get(i,j).coordinates(); for(int q=0;q<d;q++) o[i][j*d+q]=v.get(q); } return new RationalMatrix(o); }
    static int small(BigInteger k) { if(k.signum()<0||k.compareTo(BigInteger.valueOf(7))>0) throw MathFailure.invalid("KO dimension 0..7"); return k.intValue(); }
}
