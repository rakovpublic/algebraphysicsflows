package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact membership/extension in the extra full-Clifford coefficient subspace, not native admission. */
public final class Session131A1CliffordCoefficientAdmission {
    private Session131A1CliffordCoefficientAdmission() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1GeneratedCliffordFamily.Result parent;
        public final boolean weakOnly;
        private final List<RationalComplex[][][]> supplied;
        public Request(Session131A1GeneratedCliffordFamily.Result p,boolean weak,List<RationalComplex[][][]> y){
            parent=p;weakOnly=weak;
            need(p!=null&&p.valid()&&y!=null&&y.size()==indices(p,weak).size()&&!y.isEmpty(),"assigned actual S106 channel order, either full list or weak restriction");
            var k=Session94Field.fromRadicands(p.radicands);
            var ix=indices(p,weak);
            var rows=new ArrayList<RationalComplex[][][]>();
            for(int j=0;j<ix.size();j++){
                var a=y.get(j);
                Session106Couplings.shape(k,a,p.familyDimension,p.familyDimension);
                var t=p.parents.couplings.tensors.get(ix.get(j));
                if(t.coefficients.symmetry==Session106Couplings.Symmetry.SYMMETRIC)
                    need(k.eqM(a,Session106Couplings.transpose(a)),"supplied coefficient lies in its original symmetric gauge channel");
                rows.add(Session106Couplings.cp(a));
            }
            supplied=List.copyOf(rows);
        }
        public boolean valid(){return parent!=null&&parent.valid()&&!supplied.isEmpty();}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final boolean commonSymmetric, compatible, uniqueFullCliffordExtension;
        public final List<Integer> coefficientMismatch;
        public final String scope="ADDITIONAL_FULL_CLIFFORD_COVARIANCE_WITH_TRIVIAL_COMMON_FACTOR; no native interaction admission";
        private final RationalComplex[][][] candidate;
        private final List<RationalComplex[][][]> extension;
        private Result(Request q){
            parents=q;
            var p=q.parent;var ix=indices(p,q.weakOnly);var k=Session94Field.fromRadicands(p.radicands);
            var coeff=p.coefficientScales();
            candidate=k.scaleM(q.supplied.get(0),k.div(k.one(),coeff.get(ix.get(0))));
            commonSymmetric=k.eqM(candidate,Session106Couplings.transpose(candidate));
            var bad=new ArrayList<Integer>();
            for(int i=0;i<ix.size();i++)if(!k.eqM(k.scaleM(candidate,coeff.get(ix.get(i))),q.supplied.get(i)))bad.add(ix.get(i));
            coefficientMismatch=List.copyOf(bad);
            compatible=commonSymmetric&&bad.isEmpty();
            uniqueFullCliffordExtension=compatible; // Any one nonzero channel multiplier recovers the common matrix.
            extension=compatible?p.embedSymmetric(candidate):List.of();
        }
        public boolean valid(){return parents.valid();}
        public RationalComplex[][][] normalizedCandidate(){return Session106Couplings.cp(candidate);}
        public List<RationalComplex[][][]> extension(){return extension.stream().map(Session106Couplings::cp).toList();}
    }
    public static List<Integer> indices(Session131A1GeneratedCliffordFamily.Result p,boolean weak){
        var c=p.parents.couplings;var ix=new ArrayList<Integer>();
        for(int i=0;i<c.tensors.size();i++)if(!weak||c.parents.scalars.scalarPieces.indexOf(c.tensors.get(i).gaugeParent.scalar)>=2)ix.add(i);
        return List.copyOf(ix);
    }
    public static Result construct(Request p){need(p!=null&&p.valid(),"actual generated Clifford coefficient comparison inputs");return new Result(p);}
}
