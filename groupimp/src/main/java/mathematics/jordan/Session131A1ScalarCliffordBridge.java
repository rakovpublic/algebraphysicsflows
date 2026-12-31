package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Same-parent bridge from the existing S105 scalar vector to the actual A1 Clifford tensor. */
public final class Session131A1ScalarCliffordBridge {
    private Session131A1ScalarCliffordBridge() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1CliffordTensorExchange.Result clifford;
        public final Session89Local.KrasnovPair pair;
        public final ExteriorModuleFamily.ScalarYukawa scalar;
        public Request(Session131A1CliffordTensorExchange.Result c,Session89Local.KrasnovPair k,ExteriorModuleFamily.ScalarYukawa s){
            clifford=c;pair=k;scalar=s;need(valid(),"same actual A1 edge, adapted pair and existing scalar vector");
        }
        public boolean valid(){return clifford!=null&&pair!=null&&scalar!=null&&clifford.valid()&&pair.valid()&&scalar.valid()
                &&clifford.parent.parent==pair.parent.parents.edge&&scalar.parent==pair.parent.parents.family;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final List<Rational> radicands;
        public final int actualInfinitesimalChecks, weakFixes, colourFixes;
        public final String scope="ACTUAL_SAME_PARENT_S105_SCALAR_VECTOR_AND_A1_CLIFFORD_TENSOR; no selected scalar or native transport";
        private final RationalComplex[][][] scalarToNative,relativeScalar;
        private final List<RationalComplex[][][]> pulledTensors;
        private Result(Request p){
            parents=p;
            var cmp=p.pair.parent;
            radicands=List.copyOf(cmp.source.radicands());
            var k=Session94Field.fromRadicands(radicands);
            var f=Session94Field.fromRadicands(p.scalar.vector.radicands());
            var x=Session89Local.s105Full(cmp.parents.edge.sourceSpinor());
            var y=Session89Local.s105Full(cmp.parents.edge.targetSpinor());
            var l=Session88Clifford.Lof(x);
            var n=Session86Base.cap(l,Session88Clifford.Lof(y));
            var fs=new ArrayList<>(Session88Clifford.gs(n.vecs()));
            fs.addAll(l.vecs());fs=new ArrayList<>(Session88Clifford.gs(fs));
            need(fs.size()==5&&n.dim()==3,"actual adapted vacuum Witt basis");
            var creators=new ArrayList<RationalComplex[]>();var duals=new ArrayList<RationalComplex[]>();
            for(var a:fs){
                var b=Session89Local.sigma(a);
                creators.add(b);duals.add(Qi.scale(a,Qi.ONE.divide(Session89Local.q(a,b))));
            }
            var frame=cmp.fundamentalFrame();
            var w=k.mulM(k.lift(Qi.columns(creators,10)),frame);
            var wd=k.mulM(k.lift(Qi.columns(duals,10)),Session106Couplings.transpose(Session95Wedderburn.inv(k,frame)));
            scalarToNative=k.zeroM(10,10);
            for(int i=0;i<10;i++)for(int j=0;j<5;j++){
                scalarToNative[i][j]=w[i][j];scalarToNative[i][5+j]=wd[i][j];
            }
            var inverse=Session95Wedderburn.inv(k,scalarToNative);
            var jvec=ExteriorModuleFamily.extendField(f,k,p.scalar.reality());
            var sigmas=new ArrayList<RationalComplex[]>();
            for(int i=0;i<10;i++)sigmas.add(Session89Local.sigma(Qi.unit(10,i)));
            need(k.eqM(k.mulM(scalarToNative,jvec),k.mulM(k.lift(Qi.columns(sigmas,10)),Session106Couplings.bar(k,scalarToNative))),
                    "actual scalar conjugate reality transported to the compact vector reality");
            var t=cmp.intertwiner();var tr=Session106Couplings.transpose(t);
            var nb=new ArrayList<RationalComplex[][][]>();
            for(int i=0;i<10;i++)nb.add(k.lift(p.clifford.tensor(Qi.unit(10,i))));
            pulledTensors=new ArrayList<>();
            for(int i=0;i<10;i++){
                var b=k.zeroM(16,16);
                for(int j=0;j<10;j++)if(!k.isZero(scalarToNative[j][i]))b=k.addM(b,k.scaleM(nb.get(j),scalarToNative[j][i]));
                pulledTensors.add(k.mulM(tr,k.mulM(b,t)));
            }
            var vs=ExteriorModuleFamily.rebase(p.scalar.vector,k);
            var ss=ExteriorModuleFamily.rebase(cmp.source,k);
            need(p.scalar.vector.labels().equals(cmp.source.labels())&&vs.size()==ss.size(),"identical actual scalar and even-action labels");
            int checks=0;
            for(int g=0;g<ss.size();g++)for(int i=0;i<10;i++){
                var b=pulledTensors.get(i);var a=ss.get(g);
                var sum=k.addM(k.mulM(Session106Couplings.transpose(a),b),k.mulM(b,a));
                for(int j=0;j<10;j++)if(!k.isZero(vs.get(g)[j][i]))sum=k.addM(sum,k.scaleM(pulledTensors.get(j),vs.get(g)[j][i]));
                need(k.isZeroM(sum),"actual scalar vector and fermion pullback form the same invariant Clifford tensor");
                checks++;
            }
            actualInfinitesimalChecks=checks;
            relativeScalar=k.mulM(inverse,k.mulM(k.lift(p.clifford.relativeVector()),scalarToNative));
            need(k.eqM(k.mulM(relativeScalar,jvec),k.mulM(jvec,Session106Couplings.bar(k,relativeScalar))),"relative scalar exchange preserves the actual scalar reality");
            var defect=k.subM(relativeScalar,k.idM(10));
            var cw=k.zeroM(10,6);var ww=k.zeroM(10,4);
            for(int i=0;i<10;i++){
                for(int j=0;j<3;j++){cw[i][j]=defect[i][j];cw[i][3+j]=defect[i][5+j];}
                for(int j=0;j<2;j++){ww[i][j]=defect[i][3+j];ww[i][2+j]=defect[i][8+j];}
            }
            weakFixes=4-k.rank(ww);colourFixes=6-k.rank(cw);
            need(weakFixes==p.clifford.relativeWeakFixedDimension&&colourFixes==p.clifford.relativeColourFixedDimension,"same fixed subspaces in the actual S105 scalar coordinates");
        }
        public boolean valid(){return parents.valid();}
        public RationalComplex[][][] scalarToNative(){return Session106Couplings.cp(scalarToNative);}
        public RationalComplex[][][] relativeScalar(){return Session106Couplings.cp(relativeScalar);}
        public List<RationalComplex[][][]> pulledTensors(){return pulledTensors.stream().map(Session106Couplings::cp).toList();}
    }
    public static Result construct(Request p){need(p!=null&&p.valid(),"actual same-parent scalar Clifford bridge");return new Result(p);}
}
