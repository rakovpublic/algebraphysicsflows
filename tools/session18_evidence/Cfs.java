import mathematics.numbers.*; import mathematics.linear.*; import java.util.*;
public class Cfs { public static void main(String[] a){
  int neg=0,pos=0,zer=0,qbneg=0,tot=0; Random r=new Random(18); String exNeg=null,exPos=null;
  for(int t=0;t<Integer.parseInt(a[0]);t++){ int k=2+r.nextInt(3); Rational[][] tab=new Rational[k][5];
    for(int i=0;i<k;i++){ int vx=r.nextInt(7)-3,vy=r.nextInt(7)-3,vz=r.nextInt(7)-3; int n2=vx*vx+vy*vy+vz*vz; if(n2==0){vz=1;n2=1;} int aa=r.nextInt(3)-1; if(aa*aa>n2) aa=0;
      tab[i]=new Rational[]{Rational.of(1+r.nextInt(3)),Rational.of(aa),Rational.of(vx),Rational.of(vy),Rational.of(vz)}; }
    FiniteCausalFermionSystem m=FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(tab));
    RationalMatrix g=m.hermitianMirrorEnergyGap(); int s=g.get(0,3).signum(); tot++;
    if(s<0){neg++; if(exNeg==null) exNeg=Arrays.deepToString(tab)+" -> "+g;} else if(s>0){pos++; if(exPos==null) exPos=Arrays.deepToString(tab)+" -> "+g;} else zer++;
    if(g.get(1,3).signum()<0) qbneg++; if((s<0)!=(g.get(1,3).signum()<0)) System.out.println("MISMATCH "+g); if(s<0) System.out.println("neg pair QS="+g.get(0,3)+" QB="+g.get(1,3)); }
  System.out.println("Q_S<0 "+neg+" Q_S>0 "+pos+" Q_S=0 "+zer+" Q_B<0 "+qbneg+" of "+tot);
  System.out.println("neg example "+exNeg); System.out.println("pos example "+exPos);
}}
