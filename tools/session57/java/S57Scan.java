package mathematics.topology;
import mathematics.numbers.Rational;
public class S57Scan { public static void main(String[] a) throws Exception {
  for(int i=1;i<a.length;i++){ String[] q=a[i].split("/"); Rational al=q.length==1?Rational.of(Long.parseLong(q[0])):Rational.of(Long.parseLong(q[0]),Long.parseLong(q[1]));
    for(int face=0;face<45;face++){ String fn=a[0]+"/f"+face+"_a"+a[i].replace('/','_')+".json"; S57Dump.main(new String[]{""+face,a[i],fn}); } } } }
