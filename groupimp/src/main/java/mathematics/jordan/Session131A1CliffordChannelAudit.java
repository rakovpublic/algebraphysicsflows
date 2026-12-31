package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Locate the actual Clifford tensor inside all existing same-family S105 channel Hom spaces. */
public final class Session131A1CliffordChannelAudit {
    private Session131A1CliffordChannelAudit() {}
    public record Channel(int firstColour,int firstWeak,int secondColour,int secondWeak,int scalarPiece,
                          int allowedDimension,boolean cliffordNonzero) implements Serializable {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1ScalarCliffordBridge.Result parent;
        public final List<Channel> channels;
        private final List<List<RationalComplex[][][]>> nonzeroPieces;
        public final int allowedNonzero,cliffordNonzero,allowedMissingFromClifford,gaugeTensorDimension;
        public final String scope="ACTUAL_S105_GAUGE_CHANNEL_HOM_COMPARISON; one given Clifford tensor, no freely selected coefficients or native coupling law";
        private Result(Session131A1ScalarCliffordBridge.Result p){
            parent=p;
            var k=Session94Field.fromRadicands(p.radicands);
            var s=p.parents.scalar;
            var tensors=p.pulledTensors();
            var rows=new ArrayList<Channel>();
            var pieces=new ArrayList<List<RationalComplex[][][]>>();
            int an=0,cn=0,missing=0,dim=0;
            int colour=s.parent.parents.colour.action.dimension;
            int weak=s.parent.parents.weak.action.dimension;
            int total=colour+weak;
            int[] offsets={0,total,colour,total+colour};
            var masks=Session106Generated.masks();
            for(var c:s.channels){
                var ii=indices(c.first,masks);var jj=indices(c.second,masks);
                int part=s.scalarPieces.indexOf(c.scalar);
                need(part>=0&&c.scalar.dimension==(part<2?colour:weak),"actual ordered S105 scalar summand");
                var out=k.zeroM(c.scalar.dimension,c.first.dimension*c.second.dimension);
                for(int a=0;a<c.scalar.dimension;a++){
                    var b=tensors.get(offsets[part]+a);
                    for(int i=0;i<ii.size();i++)for(int j=0;j<jj.size();j++)out[a][i*jj.size()+j]=b[ii.get(i)][jj.get(j)].clone();
                }
                var basis=new ArrayList<RationalComplex[][]>();
                var f=Session94Field.fromRadicands(c.product.radicands());
                for(var b:c.tensors.basis())basis.add(rectangularFlat(ExteriorModuleFamily.extendField(f,k,b)));
                int rank=k.rank(basis);
                need(rank==c.tensors.dimension,"actual channel Hom rank remains unchanged by the coefficient extension; channel "
                        +rows.size()+", rank "+rank+", prior "+c.tensors.dimension+", fields "+c.product.radicands()+" to "+p.radicands);
                boolean nonzero=!k.isZeroM(out);
                if(nonzero){
                    basis.add(rectangularFlat(out));
                    need(k.rank(basis)==rank,"restricted actual Clifford tensor lies in the actual channel Hom");
                    if(c.first==c.second)for(var a:out)for(int i=0;i<ii.size();i++)for(int j=0;j<ii.size();j++)
                        need(k.eq(a[i*ii.size()+j],a[j*ii.size()+i]),"actual restricted diagonal Clifford tensor is symmetric");
                    var piece=new ArrayList<RationalComplex[][][]>();
                    for(int a=0;a<total*2;a++)piece.add(k.zeroM(16,16));
                    for(int a=0;a<c.scalar.dimension;a++)for(int i=0;i<ii.size();i++)for(int j=0;j<jj.size();j++){
                        var b=piece.get(offsets[part]+a);var z=out[a][i*jj.size()+j];
                        b[ii.get(i)][jj.get(j)]=z.clone();b[jj.get(j)][ii.get(i)]=z.clone();
                    }
                    pieces.add(piece);cn++;
                }
                int allowed=c.first==c.second?c.symmetricGaugeDimension:rank;
                need(!nonzero||allowed>0,"actual Clifford channel has the allowed symmetry");
                if(allowed>0){an++;if(!nonzero)missing++;}
                dim+=allowed;
                rows.add(new Channel(c.first.colourDegree,c.first.weakDegree,c.second.colourDegree,c.second.weakDegree,part,allowed,nonzero));
            }
            for(int a=0;a<tensors.size();a++){
                var sum=k.zeroM(16,16);
                for(var piece:pieces)sum=k.addM(sum,piece.get(a));
                need(k.eqM(sum,tensors.get(a)),"all actual supported channel tensors reassemble the full Clifford tensor without overlap");
            }
            nonzeroPieces=List.copyOf(pieces);
            channels=List.copyOf(rows);allowedNonzero=an;cliffordNonzero=cn;allowedMissingFromClifford=missing;gaugeTensorDimension=dim;
        }
        public boolean valid(){return parent.valid();}
        public List<List<RationalComplex[][][]>> nonzeroPieces(){
            return nonzeroPieces.stream().map(a->a.stream().map(Session106Couplings::cp).toList()).toList();
        }
    }
    private static RationalComplex[][] rectangularFlat(RationalComplex[][][] a){
        int width=a[0].length;
        var out=new RationalComplex[a.length*width][];
        for(int i=0;i<a.length;i++)System.arraycopy(a[i],0,out,i*width,width);
        return out;
    }
    private static List<Integer> indices(ExteriorModuleFamily.Block block,List<Integer> masks){
        var ids=new ArrayList<Integer>();
        for(int i=0;i<masks.size();i++)if(Integer.bitCount(masks.get(i)&7)==block.colourDegree
                &&Integer.bitCount(masks.get(i)>>3)==block.weakDegree)ids.add(i);
        need(ids.size()==block.dimension,"actual exterior tensor block index set");
        return ids;
    }
    public static Result construct(Session131A1ScalarCliffordBridge.Result p){
        need(p!=null&&p.valid(),"actual scalar Clifford bridge and channel family");return new Result(p);
    }
}
