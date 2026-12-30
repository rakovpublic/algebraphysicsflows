package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Certifies the specific prescribed affine line p_iso+t*u, not arbitrary integration or native time. */
public final class Session124LocalStraightJet {
 private Session124LocalStraightJet(){}
 public static final class Request implements Serializable {
  public final Session124LocalJetSupports.Result support;
  private final RationalComplex[] direction;
  public Request(Session124LocalJetSupports.Result s,RationalComplex[] u){
   need(s!=null&&s.valid()&&s.parents.sites().cardinality()==1,"one actual affine support address");
   Session110Polarization.checkSpinor(u);support=s;direction=u.clone();
  }
  public boolean valid(){return support.valid();}
  public RationalComplex[] direction(){return direction.clone();}
 }
 public enum Status { STRAIGHT_LINE_ON_OPEN_RANK_STRATUM, PURE_CONE_QUADRATIC_OBSTRUCTION, EDGE_RANK_OBSTRUCTION }
 public static final class Result implements Serializable {
  public final Request parents;public final Status status;
  public final int site,edgeIndex,parameterWitness,rankWitness,incidentEdges;
  public final String scope="FIXED_LABEL_OTHER_SITES_AFFINE_LINE_TEST; NO_NATIVE_FLOW_OR_GENERAL_CURVE_OBSTRUCTION";
  private final RationalComplex[] pureQuadratic;
  private Result(Request p){
   parents=p;site=p.support.parents.sites().nextSetBit(0);Session124ConfigurationJets.Result j=p.support.parents.parent;
   RationalComplex[][] labels=j.tangent.source.parents.labels();int n=labels[0].length;
   RationalComplex[] u=p.direction,L=Qi.zeros(16*n);System.arraycopy(u,0,L,site*16,16);
   Qi.solve(p.support.affineBasis(),L);
   RationalComplex[] point=Qi.column(labels,site);Session110Polarization.Tensor t=j.incidence.parent.parent.tensor;
   need(Qi.isZero(t.beta(point,point))&&Qi.isZero(t.beta(point,u)),"actual admitted pure-cone first jet");
   pureQuadratic=t.beta(u,u);List<Integer> edges=new ArrayList<>();
   for(int i=0;i<j.incidence.edges.size();i++){
    Session110Deformation.Edge e=j.incidence.edges.get(i);if(e.source==site||e.target==site)edges.add(i);
   }
   incidentEdges=edges.size();
   if(!Qi.isZero(pureQuadratic)){status=Status.PURE_CONE_QUADRATIC_OBSTRUCTION;edgeIndex=-1;parameterWitness=1;rankWitness=-1;return;}
   RationalComplex[][] base=ann(point),delta=ann(u);
   int bad=-1,at=-1,rank=-1;
   outer:for(int i:edges){
    Session110Deformation.Edge e=j.incidence.edges.get(i);RationalComplex[] w=Qi.column(labels,e.source==site?e.target:e.source);
    need(Qi.isZero(t.beta(point,w))&&Qi.isZero(t.beta(u,w)),"actual base and mixed edge polarization preserved for the entire line");
    RationalComplex[][] bottom=ann(w);need(Qi.rank(stack(base,bottom))==7,"actual base common annihilator dimension three");
    for(int k=1;k<=8;k++){
     int r=Qi.rank(stack(Qi.add(base,Qi.scale(delta,Qi.of(k,0))),bottom));
     if(r>7){bad=i;at=k;rank=r;break outer;}
    }
   }
   edgeIndex=bad;parameterWitness=at;rankWitness=rank;
   status=bad<0?Status.STRAIGHT_LINE_ON_OPEN_RANK_STRATUM:Status.EDGE_RANK_OBSTRUCTION;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[] pureQuadratic(){return pureQuadratic.clone();}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual supplied supported affine jet");return new Result(p);}
 static RationalComplex[][] ann(RationalComplex[] u){
  RationalComplex[] f=Session110Polarization.full(u);RationalComplex[][] a=Qi.zero(16,10);
  for(int j=0;j<10;j++){
   RationalComplex[] z=Session86Gauge.apply(Session86Gauge.cop(j),f);
   for(int i=0;i<16;i++)a[i][j]=z[Session84Base.ODD[i]];
  }return a;
 }
 private static RationalComplex[][] stack(RationalComplex[][] a,RationalComplex[][] b){RationalComplex[][] c=Arrays.copyOf(a,a.length+b.length);System.arraycopy(b,0,c,a.length,b.length);return c;}
}
