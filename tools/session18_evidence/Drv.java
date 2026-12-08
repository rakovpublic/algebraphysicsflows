import mathematics.topology.*;
public class Drv { public static void main(String[] a) throws Exception {
  String w=a[0]; long t=System.currentTimeMillis();
  switch(w){
   case "wov": System.out.println(FiniteAlgebraFieldAction.cdtWilsonOverlapIndexCertificate(Integer.parseInt(a[1]),Integer.parseInt(a[2]),Integer.parseInt(a[3]),Integer.parseInt(a[4]),Integer.parseInt(a[5]))); break;
   case "ord": System.out.println(FiniteAlgebraFieldAction.wilsonOrderingAverageCertificate(Integer.parseInt(a[1]))); break;
   case "rank": System.out.println(FiniteAlgebraFieldAction.cdtFoliatedMoveRankTheorem(Integer.parseInt(a[1]))); break;
   case "su2": System.out.println(FiniteAlgebraFieldAction.octonionColourSu2RepresentationCertificate()); break;
   case "census": System.out.println(FiniteCausalSet.pauliJordanModularCensus(Integer.parseInt(a[1]))); break;
   case "u1": { int[] p=new int[a.length-3]; for(int i=0;i<p.length;i++) p[i]=Integer.parseInt(a[i+3]); System.out.println(FiniteCausalSet.u1GaugedPauliJordanCertificate(p,Integer.parseInt(a[1]),Integer.parseInt(a[2]))); break; }
  }
  System.out.println("ms="+(System.currentTimeMillis()-t));
}}
