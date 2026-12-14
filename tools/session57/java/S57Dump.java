package mathematics.topology;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.io.*; import java.util.*;
/** Session 57 audit tool (not production): dumps the RAW native generator matrices of the four-copy carrier (definitions, not result tables). */
public class S57Dump {
  static String op(Op o){ StringBuilder b=new StringBuilder("["); boolean first=true; for(Map.Entry<Integer,Rational> e:o.flat().entrySet()){ if(e.getValue().signum()==0) continue; if(!first) b.append(','); first=false; b.append('[').append(e.getKey()/o.n).append(',').append(e.getKey()%o.n).append(",\"").append(e.getValue()).append("\"]"); } return b.append(']').toString(); }
  static String list(List<Op> l){ StringBuilder b=new StringBuilder("["); for(int i=0;i<l.size();i++){ if(i>0) b.append(','); b.append(op(l.get(i))); } return b.append(']').toString(); }
  public static void main(String[] a) throws Exception {
    int face=Integer.parseInt(a[0]); String[] q=a[1].split("/"); Rational al=q.length==1?Rational.of(Long.parseLong(q[0])):Rational.of(Long.parseLong(q[0]),Long.parseLong(q[1]));
    String out=a[2];
    try {
      CDTChiralCompletion.Ctx c=CDTChiralCompletion.ctx(face,al); CDTGluedCarrier.Four f=c.f;
      Op h=CDTChiralCompletion.invariantForm(c);
      try(PrintWriter w=new PrintWriter(new FileWriter(out))){
        w.print("{\"face\":"+face+",\"alpha\":\""+al+"\",\"n\":"+f.n+",\"label\":"+f.g.label+",\"gamma_s\":\""+f.g.s.c.gamma+"\",\"gamma_t\":\""+f.g.t.c.gamma+"\"");
        w.print(",\"col\":"+list(f.col)+",\"weak\":"+list(f.weak)+",\"J\":"+op(f.J)+",\"Gamma\":"+op(f.gamma)+",\"D0\":"+op(f.d0));
        w.print(",\"Ps\":"+op(f.ps)+",\"Pt\":"+op(f.pt)+",\"piPlus\":"+op(f.piPlus)+",\"pi3\":"+op(f.pi3)+",\"pi4\":"+op(f.pi4)+",\"h\":"+op(h)+",\"fb\":"+list(c.fb)+",\"S\":"+op(c.S)+",\"T3R\":"+op(c.T3R)+"}");
      }
      System.out.println("OK "+face+" "+al);
    } catch(RuntimeException e){ System.out.println("FAIL "+face+" "+al+" "+e.getClass().getSimpleName()+": "+e.getMessage()); }
  }
}
