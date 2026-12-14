package mathematics.topology;
public class S57AlphaScan { public static void main(String[] a) throws Exception {
  int face=Integer.parseInt(a[1]);
  for(int p=1;p<=40;p++) for(int q=1;q<=40;q++){ if(java.math.BigInteger.valueOf(p).gcd(java.math.BigInteger.valueOf(q)).intValue()!=1) continue;
    String al=p+"/"+q; S57Dump.main(new String[]{""+face,al,a[0]+"/f"+face+"_a"+p+"_"+q+".json"}); } } }
