package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact weak mass-block ranks under the extra common Clifford family premise. */
public final class Session131A1CliffordMassRanks {
    private Session131A1CliffordMassRanks() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1GeneratedCliffordFamily.Result parent;
        private final RationalComplex[][][] weak,coefficient;
        public Request(Session131A1GeneratedCliffordFamily.Result p,RationalComplex[][][] h,RationalComplex[][][] y){
            parent=p;need(p!=null&&p.valid(),"actual generated Clifford family parent");
            var k=Session94Field.fromRadicands(p.radicands);
            int nw=p.parents.couplings.parents.scalars.parent.parents.weak.action.dimension;
            Session106Couplings.shape(k,h,nw,1);need(!k.isZeroM(h),"supplied nonzero weak profile, not a chosen vacuum");
            Session106Couplings.shape(k,y,p.familyDimension,p.familyDimension);
            need(k.eqM(y,Session106Couplings.transpose(y)),"actual full-Clifford common symmetric coefficient");
            weak=Session106Couplings.cp(h);coefficient=Session106Couplings.cp(y);
        }
        public boolean valid(){return parent.valid();}
    }
    public record BlockRank(int channel,int gaugeRank,int ambientRank,int familyRank) implements Serializable {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final List<BlockRank> ranks;
        public final int commonRank;
        public final String scope="ACTUAL_GENERATED_WEAK_MASS_EVALUATION_ON_SUPPLIED_PROFILE_UNDER_EXTRA_CLIFFORD_COVARIANCE; no physical spectrum, vacuum, or coupling selection";
        private final List<RationalComplex[][][]> massBlocks;
        private Result(Request q){
            parents=q;var p=q.parent;
            var k=Session94Field.fromRadicands(p.radicands);
            var y=p.parents.couplings;var scalar=y.parents.scalars;var f=scalar.parent;
            var cfield=Session106Couplings.field(y.parents.family);
            var sfield=Session94Field.fromRadicands(scalar.vector.radicands());
            var eps=ExteriorModuleFamily.extendField(sfield,k,scalar.reality());
            int n=f.fundamental.dimension,nc=f.parents.colour.action.dimension,nw=n-nc;
            var raw=k.zeroM(2*n,1);
            for(int j=0;j<nw;j++)raw[nc+j][0]=q.weak[j][0].clone();
            var h=k.addM(raw,k.mulM(eps,Session106Couplings.bar(k,raw)));
            need(k.eqM(h,k.mulM(eps,Session106Couplings.bar(k,h))),"weak profile satisfies the actual scalar reality");
            for(int i=0;i<2*n;i++)if(i%n<nc)need(k.isZero(h[i][0]),"supplied scalar profile stays in the actual weak real subspace");
            var ev=y.parents.family.evaluations();
            var inverted=new ArrayList<RationalComplex[][][]>();
            for(var m:ev)inverted.add(Session95Wedderburn.inv(k,ExteriorModuleFamily.extendField(cfield,k,m)));
            var embedded=p.embedSymmetric(q.coefficient);
            commonRank=k.rank(q.coefficient);
            var rr=new ArrayList<BlockRank>();var mm=new ArrayList<RationalComplex[][][]>();
            for(int idx:Session131A1CliffordCoefficientAdmission.indices(p,true)){
                var t=y.tensors.get(idx);var ch=t.gaugeParent;var rawGauge=ExteriorModuleFamily.extendField(cfield,k,t.gauge());
                int piece=scalar.scalarPieces.indexOf(ch.scalar);int off=piece==2?nc:n+nc;
                int ia=f.blocks.indexOf(ch.first),ib=f.blocks.indexOf(ch.second),da=ch.first.dimension,db=ch.second.dimension;
                var gauge=k.zeroM(da,db);
                for(int a=0;a<da;a++)for(int b=0;b<db;b++)for(int j=0;j<nw;j++)
                    gauge[a][b]=k.add(gauge[a][b],k.mul(rawGauge[j][a*db+b],h[off+j][0]));
                var gRank=k.rank(gauge);
                int c=ch.first.colourDegree;
                need(gRank==(c==0||c==nc?1:nc),"actual nonzero weak profile gives full colour multiplicity in the selected channel");
                var factored=Session106Couplings.kron(k,gauge,embedded.get(idx));
                var ambient=k.mulM(Session106Couplings.transpose(inverted.get(ia)),k.mulM(factored,inverted.get(ib)));
                int rank=k.rank(ambient);
                need(rank==gRank*commonRank,"actual ambient weak mass-block rank factors through common symmetric family coefficient");
                mm.add(ambient);rr.add(new BlockRank(idx,gRank,rank,rank/gRank));
            }
            ranks=List.copyOf(rr);massBlocks=List.copyOf(mm);
        }
        public boolean valid(){return parents.valid();}
        public List<RationalComplex[][][]> massBlocks(){return massBlocks.stream().map(Session106Couplings::cp).toList();}
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual weak profile and Clifford family coefficient");return new Result(q);}
}
