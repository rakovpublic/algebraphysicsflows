package mathematics.topology;

import mathematics.numbers.Rational;
import mathematics.linear.SymmetricTensorSelection;
import java.io.Serializable;
import java.util.*;
import static mathematics.linear.SymmetricTensorSelection.*;

/** Conditional finite affine theorem, not a constructor for native evolution.
 * Uses only the established exact rational matrix owner. Inequality/nonlinear feasible
 * directions deliberately do not enter the affine iff. No caller-selectable native status.
 */
public final class ObservableIdentifiabilityCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String BALANCE="NativeLocalDynamics.balance-system", OP="NativeLocalDynamics.observable-identifiability";
    public enum Domain { AFFINE, INEQUALITY_OR_NONLINEAR_UNCHARACTERIZED }
    public static final class BalanceInput implements Serializable {
        private static final long serialVersionUID=1L;
        private final Rational[][] a; private final Rational[] b;
        public final String region, basis, reduction; public final Domain domain;
        public final List<String> rowSources; private final boolean sourceEnergyProjection;
        public BalanceInput(String region,Rational[][] a,Rational[] b,List<String> rowSources,String basis,String reduction,Domain domain){this(region,a,b,rowSources,basis,reduction,domain,false);}
        private BalanceInput(String region,Rational[][] a,Rational[] b,List<String> sources,String basis,String reduction,Domain domain,boolean projection){
            matrix(a); vector(b); text(region);text(basis);text(reduction);
            if(domain==null||a.length!=b.length||sources==null||sources.size()!=a.length)throw new IllegalArgumentException("one exact row/source per balance required");
            for(String s:sources)text(s);
            this.a=copy(a);this.b=b.clone();this.region=region;this.basis=basis;this.reduction=reduction;this.domain=domain;
            rowSources=Collections.unmodifiableList(new ArrayList<>(sources));sourceEnergyProjection=projection;
        }
        /** Actual quoted energy row, on an explicitly CONDITIONAL projection, not a recovered native state chart.
         * Coordinates are entropy S, G, boundary area, vacuum energy, matter energy. No identification E_m=S.
         */
        public static BalanceInput sourceEnergyProjection(String region){return new BalanceInput(region,new Rational[][]{{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ONE}},new Rational[]{Rational.ZERO},Collections.singletonList("CCDR_v7_10_EN.docx SHA256 05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb section2.1: d rho_vac/dt = -d rho_matter/dt; ENERGY,not entropy"),"(S,G,A_boundary,E_vac,E_matter)","Pointwise projection in common source-local forward time; full physical tangent domain,thermodynamic closure,measure and moving boundary NOT characterized",Domain.AFFINE,true);}
        public Rational[][] a(){return copy(a);} public Rational[] b(){return b.clone();}
        public boolean isValid(){try{new BalanceInput(region,a,b,rowSources,basis,reduction,domain,sourceEnergyProjection);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return region+";Q;"+Arrays.deepToString(a)+";"+Arrays.toString(b)+";"+rowSources+";"+basis+";"+reduction+";"+domain+";sourceEnergyProjection="+sourceEnergyProjection;}
    }
    public static final class Balance extends CertifiedResult {
        private static final long serialVersionUID=1L; public final BalanceInput input;
        private Balance(BalanceInput in,Map<String,Object> data){super(BALANCE,DerivationProvenance.CONDITIONAL,balanceStatus(in),Collections.singletonList(in.reduction),in.rowSources,immutableCertificate(data),h().put("finite Q matrix input",true).nc("complete physical tangent characterization").map());input=in;}
        public static Balance compute(BalanceInput in){if(in==null||!in.isValid())throw new IllegalArgumentException("valid balance input required");Balance p=new Balance(in,balanceData(in));return new Balance(in,executionCertificate(p,in.canonical(),in.region));}
        protected boolean check(){try{return input.isValid()&&executionValid()&&bound(this,input.canonical(),input.region)&&jsonWithoutCertificateField("execution").equals(new Balance(input,balanceData(input)).json());}catch(RuntimeException e){return false;}}
        public Balance withCertificate(Map<String,Object> c){Map<String,Object>d=new LinkedHashMap<>(c);d.remove("execution");Balance p=new Balance(input,d);return new Balance(input,executionCertificate(p,input.canonical(),input.region));}
    }
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L; public final Balance balance;private final Rational[] c;public final String observableSource;
        public Request(Balance balance,Rational[] c,String source){vector(c);text(source);if(balance==null||!balance.valid()||!balance.executionValid()||c.length!=balance.input.a[0].length)throw new IllegalArgumentException("actual consistent-shape balance parent required");this.balance=balance;this.c=c.clone();observableSource=source;}
        public Rational[] c(){return c.clone();}
        public boolean isValid(){try{new Request(balance,c,observableSource);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return balance.input.region+";parent="+balance.json()+";dObservable="+Arrays.toString(c)+";source="+observableSource;}
    }
    private final Request request;
    private ObservableIdentifiabilityCertificate(Request r,Map<String,Object> data){super(OP,DerivationProvenance.CONDITIONAL,observableStatus(r),Collections.singletonList(r.balance.input.reduction),Arrays.asList(r.observableSource,"Conditional affine row-space theorem over Q; not a native generator"),immutableCertificate(data),h().put("actual balance parent",true).nc("native observable closure on trajectories").map());request=r;}
    public static ObservableIdentifiabilityCertificate compute(Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("actual balance and observable required");ObservableIdentifiabilityCertificate p=new ObservableIdentifiabilityCertificate(r,data(r));return new ObservableIdentifiabilityCertificate(r,executionCertificate(p,r.canonical(),r.balance.input.region));}
    protected boolean check(){try{return request.isValid()&&executionValid()&&bound(this,request.canonical(),request.balance.input.region)&&jsonWithoutCertificateField("execution").equals(new ObservableIdentifiabilityCertificate(request,data(request)).json());}catch(RuntimeException e){return false;}}
    public ObservableIdentifiabilityCertificate withCertificate(Map<String,Object> c){Map<String,Object>d=new LinkedHashMap<>(c);d.remove("execution");ObservableIdentifiabilityCertificate p=new ObservableIdentifiabilityCertificate(request,d);return new ObservableIdentifiabilityCertificate(request,executionCertificate(p,request.canonical(),request.balance.input.region));}
    private static String balanceStatus(BalanceInput in){if(in.domain!=Domain.AFFINE)return "ADMISSIBLE_DIRECTIONS_NOT_CHARACTERIZED";return rank(in.a)==rank(augment(in.a,in.b))?"AFFINE_NONEMPTY":"AFFINE_INCONSISTENT";}
    private static Map<String,Object> balanceData(BalanceInput in){C c=c().put("field","Q").put("A",in.a).put("b",in.b).put("basis",in.basis).put("row_sources",in.rowSources).put("region",in.region).put("reduction_hypotheses",in.reduction).put("domain",in.domain.name()).put("source_energy_row",in.sourceEnergyProjection).put("native_law",false).put("full_source_model_characterized",false);
        if(in.domain!=Domain.AFFINE)return c.put("affine_iff_applicable",false).map();
        int ra=rank(in.a),rab=rank(augment(in.a,in.b));c.put("rank_A",ra).put("rank_augmented",rab).put("affine_iff_applicable",ra==rab);
        if(ra==rab)c.put("particular_generator",solve(in.a,in.b));
        else {for(Rational[] y:kernel(transpose(in.a)))if(dot(y,in.b).signum()!=0){c.put("inconsistency_left_annihilator",y).put("annihilator_b",dot(y,in.b));break;}}
        return c.map();}
    private static String observableStatus(Request r){String s=balanceStatus(r.balance.input);if(!"AFFINE_NONEMPTY".equals(s))return s;
        for(Rational[] v:kernel(r.balance.input.a))if(dot(r.c,v).signum()!=0)return "POINTWISE_NON_IDENTIFIABLE";return "POINTWISE_IDENTIFIABLE";}
    private static Map<String,Object> data(Request r){Balance p=r.balance;C c=c().put("field","Q").put("parent_operation",p.operation()).put("parent_hash",p.resultHash()).put("parent_payload",p.json()).put("region",p.input.region).put("c",r.c).put("observable_source",r.observableSource).put("native_trigger",false).put("trajectory_nonidentifiability_proved",false);
        if(!"AFFINE_NONEMPTY".equals(balanceStatus(p.input)))return c.put("identifiability_applied",false).map();
        c.put("identifiability_applied",true);Rational[] f=solve(p.input.a,p.input.b);c.put("particular_generator",f);
        for(Rational[] v:kernel(p.input.a))if(dot(r.c,v).signum()!=0){Rational cv=dot(r.c,v),cf=dot(r.c,f);Rational abs=cf.signum()<0?cf.negate():cf;Rational scale=abs.add(Rational.ONE).divide(cv.signum()<0?cv.negate():cv);Rational[] plus=f.clone(),minus=f.clone();for(int i=0;i<f.length;i++){plus[i]=f[i].add(v[i].multiply(scale));minus[i]=f[i].subtract(v[i].multiply(scale));}
            return c.put("kernel_witness",v).put("c_v",cv).put("F_plus",plus).put("F_minus",minus).put("derivative_plus",dot(r.c,plus)).put("derivative_minus",dot(r.c,minus)).put("witness_scope","Pointwise characterized affine projection only;not two physical trajectories or nonlinear feasible-direction witnesses").map();}
        Rational[] lambda=solve(transpose(p.input.a),r.c);return c.put("lambda",lambda).put("derivative",dot(lambda,p.input.b)).put("autonomous_observable_equation",false).map();}
    /** Particular solution by the established kernel engine on [A|-b]. No second elimination implementation. */
    private static Rational[] solve(Rational[][] a,Rational[] b){Rational[][] h=augment(a,b);for(int i=0;i<h.length;i++)h[i][bColumn(a)]=h[i][bColumn(a)].negate();for(Rational[] v:kernel(h))if(v[v.length-1].signum()!=0){Rational[] x=new Rational[v.length-1];for(int j=0;j<x.length;j++)x[j]=v[j].divide(v[v.length-1]);return x;}throw new IllegalStateException("no solution to consistent exact system");}
    private static int bColumn(Rational[][] a){return a[0].length;}
    private static Rational[][] augment(Rational[][] a,Rational[] b){Rational[][] o=zero(a.length,a[0].length+1);for(int i=0;i<a.length;i++){System.arraycopy(a[i],0,o[i],0,a[i].length);o[i][a[i].length]=b[i];}return o;}
    public static Rational[] chiCovector(Rational s,Rational g,Rational area){vector(new Rational[]{s,g,area});if(s.signum()<0||g.signum()<=0||area.signum()<=0)throw new IllegalArgumentException("S>=0,G>0,A>0 required");Rational four=Rational.of(4);return new Rational[]{four.multiply(g).divide(area),four.multiply(s).divide(area),four.multiply(g).multiply(s).negate().divide(area.multiply(area)),Rational.ZERO,Rational.ZERO};}
    private static boolean bound(CertifiedResult r,String input,String region){Map<?,?>e=(Map<?,?>)r.certificate().get("execution");return input.equals(e.get("input_canonical"))&&region.equals(e.get("region"));}
    static void text(String x){if(x==null||x.trim().isEmpty())throw new IllegalArgumentException("nonempty scoped identity/source required");}
    static void vector(Rational[] a){if(a==null||a.length<1||a.length>8)throw new IllegalArgumentException("vector dimension1..8 required");for(Rational x:a)if(x==null||x.numerator().bitLength()>256||x.denominator().bitLength()>256)throw new IllegalArgumentException("Q input bit budget256");}
    static void matrix(Rational[][] a){if(a==null||a.length<1||a.length>8)throw new IllegalArgumentException("matrix rows1..8 required");int n=a[0].length;for(Rational[]r:a){vector(r);if(r.length!=n)throw new IllegalArgumentException("rectangular matrix required");}}
}
