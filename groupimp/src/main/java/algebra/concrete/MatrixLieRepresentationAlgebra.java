package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package A: rational matrix Lie algebras (derivation algebras, stabilisers), compactness certificates, simple ideals and Casimir spectra. */
public final class MatrixLieRepresentationAlgebra extends ConcreteAlgebra<MatrixLieAlgebra> {
    public MatrixLieRepresentationAlgebra(ConcreteMathematics m,NonAssociativeStructureAlgebra algebras,NonAssociativeBimoduleAlgebra modules) {
        super(carrier("MatrixLie(Q)",MatrixLieAlgebra.class,"Finite-dimensional Lie algebra of rational matrices closed under commutators (dim <= 80), with an optional invariant metric",l->l.dimension()>=0),m.unit);
        unary("closure",m.rectangularMatrices.algebra(),algebra(),true,st->MatrixLieAlgebra.closure("closure",blocks(st),null));
        MatrixLieRepresentationSession58Operations.register(this,m);
        binary("closure-with-metric",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(st,g)->MatrixLieAlgebra.closure("closure",blocks(st),g));
        unary("derivation-algebra",algebras.algebra(),algebra(),true,a->MatrixLieAlgebra.closure("Der",a.derivations(),null));
        unary("compact-derivation-algebra",algebras.algebra(),algebra(),true,a->{ List<RationalMatrix> d=a.derivations(); RationalMatrix id=RationalMatrix.identity(a.dimension()); List<RationalMatrix> skew=MatrixLieAlgebra.metricSkewSubspace(d,id); if(skew.isEmpty()) throw MathFailure.undefined("No coordinate-metric-skew derivations"); return MatrixLieAlgebra.closure("Der∩so",skew,id); });
        unary("dimension",algebra(),m.naturals.algebra(),false,l->nat(l.dimension()));
        unary("representation-dimension",algebra(),m.naturals.algebra(),false,l->nat(l.representationDimension()));
        unary("compact-certificate",algebra(),m.booleans.algebra(),true,MatrixLieAlgebra::compactCertificate);
        unary("killing-form",algebra(),m.rectangularMatrices.algebra(),true,l->{ if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra"); return l.killingForm(); });
        unary("trace-form",algebra(),m.rectangularMatrices.algebra(),true,l->{ if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra"); return l.traceForm(); });
        unary("center-dimension",algebra(),m.naturals.algebra(),true,l->nat(l.center().size()));
        unary("derived-dimension",algebra(),m.naturals.algebra(),true,l->nat(l.derivedAlgebra().size()));
        unary("module-commutant-dimension",algebra(),m.naturals.algebra(),true,l->nat(l.moduleCommutant().size()));
        unary("simple-ideal-summary",algebra(),m.rectangularMatrices.algebra(),true,l->{ List<MatrixLieAlgebra.SimpleIdeal> s=l.simpleIdeals(); if(s.isEmpty()) throw MathFailure.undefined("No simple ideals ([L,L] = 0)"); Rational[][] r=new Rational[s.size()][]; for(int i=0;i<s.size();i++) { MatrixLieAlgebra.SimpleIdeal x=s.get(i); r[i]=new Rational[]{Rational.of(x.dimension()),Rational.of(x.centroidDegree),Rational.of(x.compactType==null?0:1)}; } return new RationalMatrix(r); });
        binary("casimir-spectrum",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(l,k)->{ List<MatrixLieAlgebra.SimpleIdeal> s=l.simpleIdeals(); int i=small(k,0,Math.max(0,s.size()-1),"Ideal index"); if(s.isEmpty()) throw MathFailure.undefined("No simple ideals"); return spectrumRows(s.get(i).casimirSpectrum); });
        binary("stabilizer",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(l,v)->{ if(v.columns()!=l.representationDimension()) throw MathFailure.invalid("Vectors of the representation dimension"); return l.stabilizer(rowList(v)); });
        unary("as-algebra",algebra(),algebras.algebra(),true,l->{ if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra"); return l.asAlgebra(); });
        unary("as-module",algebra(),modules.algebra(),true,l->{ if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra"); return l.asModule(); });
        unary("carrier-embedding-branching",m.naturals.algebra(),m.ccdrFinitePaths.session98.extension,true,k->mathematics.jordan.AlgebraExtensionScopes.matrixLieBranching(k.intValueExact()));
        law("Session 98: carrier-embedding-branching records the E8 carrier subsystem embedding and the exact torus branching of 248 (types from invariants).");
        law("compact-certificate is true iff the supplied metric is positive definite (LDL^T), every basis matrix is metric-skew and the trace form is negative definite; without a metric it is false (no compactness is assumed).");
        law("simple-ideal-summary rows (dim, centroid degree, named compact type 0/1): ideals of [L,L] from the exact centroid decomposition; a compact type is named only with the certificate and centroid degree 1 for dims 3, 8, 10, 14, 15 (a labelled candidate, not a gauge selection).");
        law("casimir-spectrum rows (eigenvalue, multiplicity) of the Casimir of the trace form of the k-th simple ideal on the representation space, from exact factorisation of its minimal polynomial; the native octonion derivations give {0:1, 1/2:7} (g2 on O = 1 + 7) and the e1-stabiliser {0:2, 4/9:6} (su(3) on O = 1+1+3+3bar).");
    }
}
