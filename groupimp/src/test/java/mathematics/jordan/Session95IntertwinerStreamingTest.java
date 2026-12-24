package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import java.math.BigInteger;
import org.junit.Test;
import static org.junit.Assert.*;

/** Same existing exact echelon algorithm; no retained redundant equation list in production. */
public class Session95IntertwinerStreamingTest {
    private static Session94Field field(){return new Session94Field(Collections.<BigInteger>emptyList());}
    private static RationalComplex[][][] diag(Session94Field k,int...x){RationalComplex[][][] a=k.zeroM(x.length,x.length);for(int i=0;i<x.length;i++)a[i][i]=k.of(Qi.of(x[i],0));return a;}
    private static List<RationalComplex[][][]> tuple(RationalComplex[][][]...a){return Arrays.asList(a);}
    // Prior implementation, bounded to small test fixtures; never a second production engine.
    private static List<RationalComplex[][][]> materialized(Session94Field k,List<RationalComplex[][][]> a,List<RationalComplex[][][]> b,int ns,int nt){List<RationalComplex[][]> rows=new ArrayList<>();for(int g=0;g<a.size();g++)for(int i=0;i<nt;i++)for(int j=0;j<ns;j++){RationalComplex[][] row=new RationalComplex[nt*ns][];for(int t=0;t<row.length;t++)row[t]=k.zero();for(int t=0;t<ns;t++)row[i*ns+t]=k.add(row[i*ns+t],a.get(g)[t][j]);for(int t=0;t<nt;t++)row[t*ns+j]=k.sub(row[t*ns+j],b.get(g)[i][t]);rows.add(row);}Session94Kato.Ech e=new Session94Kato.Ech(k);for(RationalComplex[][] row:rows)e.add(row);List<RationalComplex[][][]> out=new ArrayList<>();for(RationalComplex[][] v:k.kernel(e.rows.toArray(new RationalComplex[0][][]),ns*nt)){RationalComplex[][][] x=k.zeroM(nt,ns);for(int i=0;i<nt;i++)for(int j=0;j<ns;j++)x[i][j]=v[i*ns+j];out.add(x);}return out;}
    private static List<RationalComplex[][][]> check(Session94Field k,List<RationalComplex[][][]> a,List<RationalComplex[][][]> b,int ns,int nt){String before=Arrays.deepToString(a.toArray())+Arrays.deepToString(b.toArray());List<RationalComplex[][][]> expected=materialized(k,a,b,ns,nt),actual=Session95Wedderburn.intertwinerBasis(k,a,b,ns,nt);assertEquals(expected.size(),actual.size());for(int i=0;i<actual.size();i++){assertTrue(k.eqM(expected.get(i),actual.get(i)));for(int g=0;g<a.size();g++)assertTrue(k.eqM(k.mulM(actual.get(i),a.get(g)),k.mulM(b.get(g),actual.get(i))));}assertEquals(before,Arrays.deepToString(a.toArray())+Arrays.deepToString(b.toArray()));return actual;}
    @Test public void exactZeroFreeRectangularAndScalarBranchesMatchOldEquations(){Session94Field k=field();assertEquals(0,check(k,tuple(diag(k,1,2)),tuple(diag(k,3)),2,1).size());assertEquals(1,check(k,tuple(diag(k,1,2)),tuple(diag(k,1)),2,1).size());assertEquals(6,check(k,Collections.emptyList(),Collections.emptyList(),3,2).size());RationalComplex[][][] e=k.zeroM(2,2);e[0][1]=k.one();assertEquals(1,check(k,tuple(diag(k,1,2),e),tuple(diag(k,1,2),e),2,2).size());}
    @Test public void radicalCoefficientsAndRectangularSpacesStayExactWithoutInputMutation(){Session94Field k=Session94Field.fromRadicands(Collections.singletonList(Rational.of(2)));RationalComplex[][][] a=k.zeroM(3,3),b=k.zeroM(2,2);RationalComplex[] root=k.sqrt(Rational.of(2));a[0][0]=root;a[1][1]=k.neg(root);a[2][2]=root;b[0][0]=root;b[1][1]=k.neg(root);assertEquals(3,check(k,tuple(a),tuple(b),3,2).size());}
    @Test public void redundantGeneratorTuplesDoNotChangeTheKernel(){Session94Field k=field();RationalComplex[][][] d=diag(k,1,2,3,4);List<RationalComplex[][][]> many=new ArrayList<>();for(int i=0;i<128;i++)many.add(d);List<RationalComplex[][][]> actual=Session95Wedderburn.intertwinerBasis(k,many,many,4,4);assertEquals(4,actual.size());List<RationalComplex[][][]> once=check(k,tuple(d),tuple(d),4,4);for(int i=0;i<4;i++)assertTrue(k.eqM(once.get(i),actual.get(i)));}
}
