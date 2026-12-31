package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107ConstructionTest.v;

/** Export actual typed operation results for a separate exact checker. */
public final class Session131A1ExchangeExport {
    private Session131A1ExchangeExport() {}
    private static List<String> z(RationalComplex a){return List.of(a.real.toString(),a.imaginary.toString());}
    private static Object vector(RationalComplex[] a){return Arrays.stream(a).map(Session131A1ExchangeExport::z).toList();}
    private static Object matrix(RationalComplex[][] a){return Arrays.stream(a).map(Session131A1ExchangeExport::vector).toList();}
    private static Object exchange(Session131A1ExchangeSquares.Exchange r){
        return Map.of("vector",matrix(r.vector()),"spin",matrix(r.spin()),"norm_squared",r.normSquared.toString(),
                "normalized_square",r.normalizedSquare,"forward",z(r.forwardCoefficient),"backward",z(r.backwardCoefficient));
    }
    public static void main(String[] args)throws Exception{
        if(args.length!=1)throw new IllegalArgumentException("output JSON path required");
        var m=new ConcreteMathematics();var owner=m.localCarrierDescent;
        var addresses=Session89Local.nativeEdgeAddresses();
        var rows=new ArrayList<Object>();
        for(int j:new int[]{0,1})for(int orientation=0;orientation<2;orientation++){
            int[] a=addresses[j];
            var p=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(a[0],a[1],a[2],orientation),
                    "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
            var r=Session105TypedGraph.transfer(m,owner.a1Actions(),p,Session107TypedGraph.NODES.get("a1-exchange-squares-s131").algebra,
                    Session131A1ExchangeSquares.Result.class);
            rows.add(Map.of("address",List.of(a[0],a[1],a[2],orientation),"source",vector(p.sourceSpinor()),
                    "target",vector(p.targetSpinor()),"old",exchange(r.oldExchange),"changed",exchange(r.changedVectorExchange)));
        }
        // Bivector action C_ab on S+, independent of the result's own sign/line certificates.
        var gamma=new RationalComplex[10][][];
        var q=Qi.zero(10,10);
        var cs=new ArrayList<Object>();
        for(int i=0;i<10;i++)gamma[i]=Session89Local.gamma32(Qi.unit(10,i));
        for(int i=0;i<10;i++)for(int j=0;j<10;j++){
            q[i][j]=Session89Local.q(Qi.unit(10,i),Qi.unit(10,j));
            if(i<j)cs.add(matrix(Session89Local.even(Qi.commutator(gamma[i],gamma[j]))));
        }
        var data=new LinkedHashMap<String,Object>();
        data.put("scope","Actual S89 exchanges on two supplied addresses in both orders; no native selection.");
        data.put("Q",matrix(q));data.put("bivectors_i_lt_j",cs);data.put("edges",rows);
        Files.writeString(Path.of(args[0]),Session111TargetGradesTest.json(data));
    }
}
