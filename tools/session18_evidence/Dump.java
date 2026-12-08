import mathematics.topology.*; import mathematics.linear.*; import java.util.*;
public class Dump { public static void main(String[] a) throws Exception {
  for(String s:a){ String[] p=s.split(","); int[] L=new int[p.length]; for(int i=0;i<p.length;i++) L[i]=Integer.parseInt(p[i]);
    FiniteCausalTriangulation t=FiniteCausalTriangulation.fromPeriodicLayers(L);
    List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
    RationalMatrix D=new CDTSpectralOperator(bs).getDiracOperator();
    int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns();
    StringBuilder sb=new StringBuilder(); sb.append(v+" "+e+" "+f+"\n");
    for(int i=0;i<D.rows();i++){ for(int j=0;j<D.columns();j++) sb.append(D.get(i,j).toString()).append(j+1<D.columns()?" ":"\n"); }
    java.nio.file.Files.write(java.nio.file.Paths.get("D_"+s.replace(",","_")+".txt"),sb.toString().getBytes());
  }}}
