package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual ordinary Spin action on supplied normal jets, not a physical source domain. */
public final class Session131LorentzJetAction {
    private Session131LorentzJetAction() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session113Lorentz.Weyl weyl;
        public final Session119SourceFoldJets.Result jets;
        private final RationalComplex[][] g;
        public Request(Session113Lorentz.Weyl weyl, Session119SourceFoldJets.Result jets, RationalComplex[][] g) {
            this.weyl = weyl;
            this.jets = jets;
            need(weyl != null && weyl.valid() && jets != null && jets.valid(), "actual supplied Weyl and parity jet parents");
            Session107TensorLaws.shape(g, 2, 2);
            need(Session88Clifford.det(g).equals(Qi.ONE), "actual determinant-one ordinary Spin input");
            this.g = Qi.copy(g);
            need(valid(), "identical ordinary chirality convention on both supplied parents");
        }
        public boolean valid() {
            return weyl.valid() && jets.valid() && Qi.equal(weyl.gamma5(), jets.gamma5());
        }
        public RationalComplex[][] spinInput() { return Qi.copy(g); }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final String scope = "SUPPLIED_CONSTANT_ORDINARY_SPIN_ON_FACTORED_LOCAL_NORMAL_JETS; no event normal, physical field, or Hilbert domain";
        private final RationalComplex[][] spin, charge;
        private final List<RationalComplex[][]> blocks;
        private Result(Request q) {
            parents = q;
            spin = q.weyl.spinLift(q.g);
            charge = q.weyl.chargeConjugation();
            var grading = q.jets.gamma5();
            need(Qi.equal(Qi.mul(spin, grading), Qi.mul(grading, spin)), "ordinary Spin preserves supplied spacetime chirality");
            need(Qi.equal(Qi.mul(charge, Qi.conj(spin)), Qi.mul(spin, charge)), "ordinary real structure intertwines Spin on the two signed jet spaces");
            var items = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k <= Math.min(1, q.jets.parents.order); k++) {
                var i = q.jets.inclusion(k);
                var r = q.jets.retraction(k);
                var applied = Qi.mul(spin, i);
                var block = Qi.mul(r, applied);
                need(Qi.equal(Qi.mul(i, block), applied), "exact signed Weyl coefficient block");
                items.add(block);
            }
            blocks = List.copyOf(items);
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] spin() { return Qi.copy(spin); }
        public RationalComplex[][] block(int degree) {
            need(degree >= 0 && degree <= parents.jets.parents.order, "actual derivative degree");
            return Qi.copy(blocks.get(degree & 1));
        }
        public Session119SourceFoldJets.Jet apply(Session119SourceFoldJets.Jet jet) {
            need(jet != null && jet.parent == parents.jets, "identical actual signed jet parent");
            var out = new ArrayList<RationalComplex[][]>();
            for (var d : jet.derivatives()) out.add(Qi.mul(spin, d));
            return parents.jets.jet(out);
        }
        /** Ordinary charge conjugation with coefficientwise conjugation of passive columns;
         * this is not the internal J or a physical charge-real domain. */
        public Session119SourceFoldJets.Jet charge(Session119SourceFoldJets.Jet jet,
                Session119SourceFoldJets.Result opposite) {
            var q = parents.jets;
            need(jet != null && jet.parent == q && opposite != null && opposite.valid()
                    && opposite.parents.orientation == -q.parents.orientation
                    && opposite.parents.order == q.parents.order, "actual opposite-sign same-order local jet target");
            var out = new ArrayList<RationalComplex[][]>();
            for (var d : jet.derivatives()) out.add(Qi.mul(charge, Qi.conj(d)));
            return opposite.jet(out);
        }
    }
    public static final class OppositeTraceRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Result from, to;
        public OppositeTraceRequest(Result from, Result to) {
            this.from = from;
            this.to = to;
            need(valid(), "same actual supplied Weyl parent and Spin element, opposite trace signs");
        }
        public boolean valid() {
            return from != null && to != null && from.valid() && to.valid()
                    && from.parents.weyl == to.parents.weyl && Qi.equal(from.parents.g, to.parents.g)
                    && from.parents.jets.parents.orientation == -to.parents.jets.parents.orientation;
        }
    }

    /** Exact one-element Hom. Zero proves that no full ordinary Spin intertwiner can exist. */
    public static final class OppositeTrace implements Serializable {
        private static final long serialVersionUID = 1L;
        public final OppositeTraceRequest parents;
        public final int elementLinearHomDimension;
        public final boolean fullLinearHomVanishesByThisElement;
        private final RationalComplex[][] antiLinear;
        private OppositeTrace(OppositeTraceRequest q) {
            parents = q;
            var a = q.from.block(0);
            var b = q.to.block(0);
            int n = a.length, m = b.length;
            var defect = Qi.zero(n*m, n*m);
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
                var x = Qi.zero(m, n);
                x[i][j] = Qi.ONE;
                var y = Qi.sub(Qi.mul(x, a), Qi.mul(b, x));
                for (int r = 0; r < m; r++) for (int c = 0; c < n; c++) defect[r*n+c][i*n+j] = y[r][c];
            }
            elementLinearHomDimension = n*m - Qi.rank(defect);
            fullLinearHomVanishesByThisElement = elementLinearHomDimension == 0;
            var from = q.from.parents.jets;
            var to = q.to.parents.jets;
            var image = Qi.mul(q.from.charge, Qi.conj(from.inclusion(0)));
            antiLinear = Qi.mul(to.retraction(0), image);
            need(n == m && Qi.rank(antiLinear) == n && Qi.equal(Qi.mul(to.inclusion(0), antiLinear), image), "ordinary charge is an exact anti-linear trace isomorphism");
            need(Qi.equal(Qi.mul(antiLinear, Qi.conj(a)), Qi.mul(b, antiLinear)), "anti-linear trace action comparison");
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] antiLinear() { return Qi.copy(antiLinear); }
    }

    /** Degree-zero trace compatibility for an explicitly supplied endpoint transfer. */
    public static final class EndpointTraceRequest implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session119SourceFoldJets.Result from,to;
        public final boolean antiLinear;
        private final RationalComplex[][] transfer;
        public EndpointTraceRequest(Session119SourceFoldJets.Result from,Session119SourceFoldJets.Result to,
                                    RationalComplex[][] transfer,boolean antiLinear){
            Session107TensorLaws.shape(transfer,4,4);
            this.from=from;this.to=to;this.transfer=Qi.copy(transfer);this.antiLinear=antiLinear;
            need(valid(),"actual signed trace parents with common convention and declared endpoint transfer");
        }
        public boolean valid(){return from!=null&&to!=null&&from.valid()&&to.valid()
            &&Qi.equal(from.gamma5(),to.gamma5());}
    }
    public static final class EndpointTrace implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { WHOLE_SOURCE_TRACE, PROPER_SOURCE_SUBSPACE, ZERO_SOURCE_TRACE }
        public final EndpointTraceRequest parents;
        public final Status status;
        public final int sourceSign,targetSign,complexDimension,imageDimension,killedDimension;
        private final RationalComplex[][] leakage;
        private final List<RationalComplex[]> sourceBasis,targetBasis,transportedSourceBasis;
        public final String scope="DEGREE-ZERO SUPPLIED ENDPOINT COMPARISON; no zero-mode equation, source parity selector or global domain";
        private EndpointTrace(EndpointTraceRequest p){
            parents=p;sourceSign=p.from.chirality(0);targetSign=p.to.chirality(0);
            var i=p.from.inclusion(0);
            var conveyed=Qi.mul(p.transfer,p.antiLinear?Qi.conj(i):i);
            leakage=Qi.mul(Qi.sub(Qi.identity(4),p.to.projector(0)),conveyed);
            var kernel=Qi.kernel(leakage);
            complexDimension=kernel.size();
            need(complexDimension==i[0].length-Qi.rank(leakage),"exact trace rank-nullity");
            status=complexDimension==0?Status.ZERO_SOURCE_TRACE:
                complexDimension==i[0].length?Status.WHOLE_SOURCE_TRACE:Status.PROPER_SOURCE_SUBSPACE;
            var source=new ArrayList<RationalComplex[]>();var target=new ArrayList<RationalComplex[]>();
            for(var k:kernel){
                var x=Qi.apply(i,p.antiLinear?Qi.conj(k):k);
                var y=Qi.apply(conveyed,k);
                need(Qi.equal(Qi.apply(p.from.projector(0),x),x)&&Qi.equal(Qi.apply(p.to.projector(0),y),y),
                    "actual source and target trace membership");
                source.add(x);target.add(y);
            }
            sourceBasis=List.copyOf(source);transportedSourceBasis=List.copyOf(target);
            var independent=new ArrayList<RationalComplex[]>();
            for(var y:target){
                independent.add(y);
                if(Qi.rank(Qi.columns(independent,4))<independent.size())independent.remove(independent.size()-1);
            }
            targetBasis=List.copyOf(independent);imageDimension=targetBasis.size();
            killedDimension=complexDimension-imageDimension;
            need(killedDimension==i[0].length-Qi.rank(conveyed),"every vector in the transfer kernel is compatible");
        }
        public boolean valid(){return parents.valid();}
        public RationalComplex[][] leakage(){return Qi.copy(leakage);}
        public List<RationalComplex[]> sourceBasis(){return sourceBasis.stream().map(RationalComplex[]::clone).toList();}
        public List<RationalComplex[]> targetBasis(){return targetBasis.stream().map(RationalComplex[]::clone).toList();}
        /** Images in source-basis order, retaining zeros and dependencies. */
        public List<RationalComplex[]> transportedSourceBasis(){return transportedSourceBasis.stream().map(RationalComplex[]::clone).toList();}
    }
    public static EndpointTrace compareEndpointTrace(EndpointTraceRequest p){
        need(p!=null&&p.valid(),"valid declared endpoint trace comparison required");return new EndpointTrace(p);
    }
    public record EndpointPathRequest(EndpointTrace first,EndpointTrace second) implements Serializable {
        public EndpointPathRequest {need(composable(first,second),"identical actual intermediate signed trace required");}
        private static boolean composable(EndpointTrace a,EndpointTrace b){
            return a!=null&&b!=null&&a.valid()&&b.valid()&&a.parents.to==b.parents.from;
        }
        public boolean valid(){return composable(first,second);}
    }
    public static final class EndpointPath implements Serializable {
        private static final long serialVersionUID=1L;
        public final EndpointPathRequest parents;
        public final EndpointTrace direct;
        public final int pathComplexDimension,middleSumRank,directOnlyCodimension;
        private final List<RationalComplex[]> pathSourceBasis;
        private final RationalComplex[] directOnlyWitness;
        public final String scope="ALL SUPPLIED DEGREE-ZERO TRACE CHECKS ALONG TWO TRANSFERS; no physical boundary composition";
        private EndpointPath(EndpointPathRequest p){
            parents=p;
            var a=p.first().parents;var b=p.second().parents;
            var matrix=Qi.mul(b.transfer,b.antiLinear?Qi.conj(a.transfer):a.transfer);
            direct=compareEndpointTrace(new EndpointTraceRequest(a.from,b.to,matrix,a.antiLinear^b.antiLinear));
            var m=p.first().leakage;var n=direct.leakage;
            if(a.antiLinear)m=Qi.conj(m);
            if(direct.parents.antiLinear)n=Qi.conj(n);
            var stacked=Qi.zero(m.length+n.length,m[0].length);
            for(int i=0;i<m.length;i++)stacked[i]=m[i].clone();
            for(int i=0;i<n.length;i++)stacked[m.length+i]=n[i].clone();
            var source=new ArrayList<RationalComplex[]>();
            for(var k:Qi.kernel(stacked)){
                var x=Qi.apply(a.from.inclusion(0),k);
                var y=Qi.apply(a.transfer,a.antiLinear?Qi.conj(x):x);
                var z=Qi.apply(b.transfer,b.antiLinear?Qi.conj(y):y);
                need(Qi.equal(Qi.apply(a.to.projector(0),y),y)&&Qi.equal(Qi.apply(b.to.projector(0),z),z),
                    "path witness meets the actual intermediate and terminal trace constraints");
                source.add(x);
            }
            pathSourceBasis=List.copyOf(source);pathComplexDimension=source.size();
            need(pathComplexDimension==m[0].length-Qi.rank(stacked)&&pathComplexDimension<=direct.complexDimension,
                "maximal path trace kernel is contained in the direct trace domain");
            var middle=new ArrayList<RationalComplex[]>(p.first().targetBasis);
            middle.addAll(p.second().sourceBasis);
            middleSumRank=middle.isEmpty()?0:Qi.rank(Qi.columns(middle,4));
            need(pathComplexDimension==p.first().killedDimension+p.first().imageDimension+p.second().complexDimension-middleSumRank,
                "first transfer kernel plus middle intersection agrees with the source path kernel");
            directOnlyCodimension=direct.complexDimension-pathComplexDimension;
            RationalComplex[] witness=null;
            for(var x:direct.sourceBasis){
                var y=Qi.apply(a.transfer,a.antiLinear?Qi.conj(x):x);
                if(!Qi.equal(Qi.apply(a.to.projector(0),y),y)){witness=x.clone();break;}
            }
            need((witness==null)==(directOnlyCodimension==0),"direct and path domains agree exactly in the absence of intermediate leakage");
            directOnlyWitness=witness;
        }
        public boolean valid(){return parents.valid()&&direct.valid()&&direct.parents.from==parents.first().parents.from
            &&direct.parents.to==parents.second().parents.to;}
        public List<RationalComplex[]> pathSourceBasis(){return pathSourceBasis.stream().map(RationalComplex[]::clone).toList();}
        public RationalComplex[] directOnlyWitness(){return directOnlyWitness==null?null:directOnlyWitness.clone();}
    }
    public static EndpointPath compareEndpointPath(EndpointPathRequest p){
        need(p!=null&&p.valid(),"valid actual endpoint path required");return new EndpointPath(p);
    }
    public static final class TraceRealityRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final List<OppositeTraceRequest> elements;
        public TraceRealityRequest(List<OppositeTraceRequest> elements) {
            need(elements != null && !elements.isEmpty() && elements.stream().allMatch(e -> e != null), "actual ordinary Spin test elements");
            this.elements = List.copyOf(elements);
            need(valid(), "common actual opposite signed trace and Weyl owners for the Spin tests");
        }
        public boolean valid() {
            if (elements.isEmpty() || !elements.get(0).valid()) return false;
            var first = elements.get(0);
            for (var e : elements) {
                if (!e.valid() || e.from.parents.weyl != first.from.parents.weyl
                        || e.from.parents.jets != first.from.parents.jets || e.to.parents.jets != first.to.parents.jets) return false;
            }
            return true;
        }
    }

    public static final class TraceReality implements Serializable {
        private static final long serialVersionUID = 1L;
        public final TraceRealityRequest parents;
        public final int testedRealCommutantDimension;
        public final boolean noProperSpinEquivariantRealTraceProjector;
        private final RationalComplex[][] fixedFrame;
        private final List<RationalComplex[][]> realActions;
        public final String scope = "SUPPLIED_ORDINARY_CHARGE_FIXED_TRACE; not the native internal J, physical source fold or Hilbert domain";
        private TraceReality(TraceRealityRequest p) {
            parents = p;
            var first = p.elements.get(0);
            var from = first.from.parents.jets;
            var to = first.to.parents.jets;
            var incl = from.inclusion(0);
            int n = incl[0].length;
            int dim = 2 * n;
            var doubled = Qi.zero(incl.length, dim);
            for (int r = 0; r < doubled.length; r++) for (int j = 0; j < n; j++) {
                doubled[r][j] = incl[r][j];
                doubled[r][n+j] = Qi.I.multiply(incl[r][j]);
            }
            var charge = first.from.charge;
            var chargeImage = Qi.mul(charge, Qi.conj(doubled));
            need(Qi.equal(Qi.mul(to.projector(0), chargeImage), chargeImage), "ordinary charge sends this trace to its actual opposite sign");
            fixedFrame = Qi.add(doubled, chargeImage);
            need(Qi.rank(fixedFrame) == dim && Qi.equal(Qi.mul(charge, Qi.conj(fixedFrame)), fixedFrame), "full ordinary charge-fixed real trace frame");
            need(!Qi.equal(Qi.mul(charge, Qi.conj(doubled)), doubled), "one signed projection does not preserve the charge-fixed trace");
            var js = Qi.fromRational(Qi.realify(Qi.scale(Qi.identity(n), Qi.I)));
            need(Qi.equal(Qi.mul(js, js), Qi.scale(Qi.identity(dim), Qi.of(-1,0))), "complex structure on the real trace coordinates");
            var acts = new ArrayList<RationalComplex[][]>();
            var width = dim * dim;
            var defect = Qi.zero(Math.multiplyExact(p.elements.size(), width), width);
            int row = 0;
            for (var e : p.elements) {
                var a = Qi.fromRational(Qi.realify(e.from.block(0)));
                need(Qi.equal(Qi.mul(e.from.spin, fixedFrame), Qi.mul(fixedFrame, a)), "actual ordinary Spin action on the charge-fixed trace");
                need(Qi.equal(Qi.mul(a, js), Qi.mul(js, a)), "real action retains the Weyl complex structure");
                acts.add(a);
                for (int i = 0; i < dim; i++) for (int j = 0; j < dim; j++) {
                    var x = Qi.zero(dim, dim);
                    x[i][j] = Qi.ONE;
                    var comm = Qi.sub(Qi.mul(x, a), Qi.mul(a, x));
                    for (int r = 0; r < dim; r++) for (int c = 0; c < dim; c++) defect[row+r*dim+c][i*dim+j] = comm[r][c];
                }
                row += width;
            }
            realActions = List.copyOf(acts);
            testedRealCommutantDimension = width - Qi.rank(defect);
            need(testedRealCommutantDimension >= 2, "identity and complex structure are independent real intertwiners");
            noProperSpinEquivariantRealTraceProjector = testedRealCommutantDimension == 2;
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] fixedFrame() { return Qi.copy(fixedFrame); }
        public RationalComplex[][] realAction(int element) { return Qi.copy(realActions.get(element)); }
    }

    /** The internal factor comes from the exact equipped lift retained by the Weyl parent. */
    public static final class FactoredRealityRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session113Lorentz.Weyl weyl;
        public final Session119SourceFoldJets.Result jets;
        public FactoredRealityRequest(Session113Lorentz.Weyl weyl, Session119SourceFoldJets.Result jets) {
            this.weyl = weyl;
            this.jets = jets;
            need(valid(), "actual S113 equipped Weyl and compatible S119 signed jets");
        }
        public boolean valid() {
            return weyl != null && weyl.valid() && jets != null && jets.valid() && Qi.equal(weyl.gamma5(), jets.gamma5());
        }
    }

    public static final class FactoredReality implements Serializable {
        private static final long serialVersionUID = 1L;
        public final FactoredRealityRequest parents;
        public final int chargeSquare, internalPlus, internalMinus, internalDimension;
        private final RationalComplex[][] gamma, chargeW, gammaF, chargeF;
        public final String scope = "SUPPLIED_FACTORED_S113_S119_EQUIPMENT; product grading is a comparison, not a native source-fold projector";
        private FactoredReality(FactoredRealityRequest p) {
            parents = p;
            gamma = p.weyl.gamma5();
            chargeW = p.weyl.chargeConjugation();
            gammaF = p.weyl.parents.lift.grading();
            chargeF = p.weyl.parents.lift.realStructure();
            internalDimension = gammaF.length;
            var id = Qi.identity(internalDimension);
            need(Qi.equal(Qi.mul(gammaF, gammaF), id), "actual internal grading involution");
            need(Qi.isZero(Qi.add(Qi.mul(chargeF, Qi.conj(gammaF)), Qi.mul(gammaF, chargeF))), "actual internal J reverses its grading");
            var square = Qi.mul(chargeF, Qi.conj(chargeF));
            chargeSquare = Qi.equal(square, id) ? 1 : -1;
            need(Qi.equal(square, Qi.scale(id, Qi.of(chargeSquare,0))), "actual internal J square is scalar sign");
            need(Qi.equal(Qi.mul(chargeW, Qi.conj(chargeW)), Qi.identity(gamma.length)), "ordinary charge square is +1");
            need(Qi.isZero(Qi.add(Qi.mul(chargeW, Qi.conj(gamma)), Qi.mul(gamma, chargeW))), "ordinary charge reverses spacetime chirality");
            internalPlus = Qi.rank(Qi.add(id, gammaF));
            internalMinus = Qi.rank(Qi.sub(id, gammaF));
            need(internalPlus + internalMinus == internalDimension && internalPlus == internalMinus, "actual internal J pairs the two eigenspaces");
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] charge(RationalComplex[][] coefficients) {
            Session107TensorLaws.shape(coefficients, gamma.length, internalDimension);
            return Qi.mul(chargeW, Qi.mul(Qi.conj(coefficients), Qi.transpose(chargeF)));
        }
        public RationalComplex[][] project(int degree, int orientation, boolean productGrading, RationalComplex[][] coefficients) {
            checkDegree(degree, orientation);
            Session107TensorLaws.shape(coefficients, gamma.length, internalDimension);
            var signed = Qi.mul(gamma, coefficients);
            if (productGrading) signed = Qi.mul(signed, Qi.transpose(gammaF));
            return Qi.scale(Qi.add(coefficients, Qi.scale(signed, Qi.of(((degree & 1) == 0 ? 1 : -1)*orientation,0))),
                    mathematics.numbers.Rational.of(1,2));
        }
        /** Number of real fixed vectors' degrees of freedom, not a selected physical mode count. */
        public int fixedRealDimension(int degree, int orientation, boolean productGrading) {
            checkDegree(degree, orientation);
            if (!productGrading || chargeSquare == -1) return 0;
            int plus = Qi.rank(Qi.add(Qi.identity(gamma.length), gamma));
            int minus = gamma.length - plus;
            return ((degree & 1) == 0 ? orientation : -orientation) == 1
                    ? plus * internalPlus + minus * internalMinus : plus * internalMinus + minus * internalPlus;
        }
        private void checkDegree(int degree, int orientation) {
            need(degree >= 0 && degree <= parents.jets.parents.order && (orientation == 1 || orientation == -1), "actual signed jet degree");
        }
    }

    public static final class FactoredGaugeReality implements Serializable {
        private static final long serialVersionUID = 1L;
        public final FactoredReality parents;
        public final int generatorCount, realSpanDimension, complexSpanDimension;
        private final List<RationalComplex[][]> generators;
        public final String scope = "ACTUAL_SUPPLIED_REPRESENTED_GAUGE_REAL_FORM; no physical gauge action or connection";
        private FactoredGaugeReality(FactoredReality p) {
            parents = p;
            var lift = p.parents.weyl.parents.lift;
            var h = lift.metric();
            generators = Session119SourceFoldJets.copy(lift.gauge());
            generatorCount = generators.size();
            need(generatorCount > 0, "actual represented gauge generator list");
            var d = p.internalDimension;
            var c = Qi.zero(d*d, generatorCount);
            var r = Qi.zero(2*d*d, generatorCount);
            for (int j = 0; j < generatorCount; j++) {
                var a = generators.get(j);
                need(Qi.isZero(Qi.commutator(a,p.gammaF)), "actual gauge preserves comparison product and ordinary parity");
                need(Qi.equal(Qi.mul(p.chargeF, Qi.conj(a)), Qi.mul(a,p.chargeF)), "actual gauge is joint-charge real");
                need(Qi.isZero(Qi.add(Qi.mul(Qi.adjoint(a),h),Qi.mul(h,a))), "actual gauge is skew for the internal metric");
                for (int u = 0; u < d; u++) for (int v = 0; v < d; v++) {
                    int i = u*d+v;
                    c[i][j] = a[u][v];
                    r[i][j] = Qi.of(a[u][v].real);
                    r[i+d*d][j] = Qi.of(a[u][v].imaginary);
                }
            }
            realSpanDimension = Qi.rank(r);
            complexSpanDimension = Qi.rank(c);
            need(realSpanDimension == complexSpanDimension, "the represented real gauge span intersects its imaginary multiple trivially");
        }
        public boolean valid() { return parents.valid(); }
        /** Imaginary multiples still preserve the two gradings, but reverse charge reality. */
        public RationalComplex[][] apply(int generator, boolean imaginaryMultiple, RationalComplex[][] coefficients) {
            need(generator >= 0 && generator < generatorCount, "actual represented gauge generator index");
            Session107TensorLaws.shape(coefficients, parents.gamma.length, parents.internalDimension);
            var a = generators.get(generator);
            if (imaginaryMultiple) a = Qi.scale(a,Qi.I);
            return Qi.mul(coefficients, Qi.transpose(a));
        }
    }

    public static FactoredGaugeReality compareGaugeReality(FactoredReality p) {
        need(p != null && p.valid(), "actual factored charge and grading data");
        return new FactoredGaugeReality(p);
    }

    public static FactoredReality compareFactoredReality(FactoredRealityRequest q) {
        need(q != null && q.valid(), "actual factored ordinary and internal charge data");
        return new FactoredReality(q);
    }

    public static TraceReality compareTraceReality(TraceRealityRequest q) {
        need(q != null && q.valid(), "actual ordinary Spin and opposite trace tests");
        return new TraceReality(q);
    }

    public static final class MovingFrameRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Result value;
        private final List<RationalComplex[][]> derivatives;
        /** Derivatives g^(1),...,g^(r) at the boundary, not Taylor coefficients. */
        public MovingFrameRequest(Result value, List<RationalComplex[][]> derivatives) {
            this.value = value;
            need(value != null && value.valid() && derivatives != null
                    && derivatives.size() == value.parents.jets.parents.order, "actual frame value and one derivative per positive degree");
            for (var d : derivatives) Session107TensorLaws.shape(d, 2, 2);
            this.derivatives = Session119SourceFoldJets.copy(derivatives);
        }
        public boolean valid() { return value.valid() && derivatives.size() == value.parents.jets.parents.order; }
    }

    public static final class MovingFrame implements Serializable {
        private static final long serialVersionUID = 1L;
        public final MovingFrameRequest parents;
        public final boolean preservesSignedJets;
        public final int firstLeakDegree;
        private final List<RationalComplex[][]> ordinaryDerivatives;
        private final List<List<RationalComplex>> binomial;
        public final String scope = "TRUNCATED_SUPPLIED_NORMAL_SPIN_FRAME_JET; no physical frame, connection, or varying spacetime domain";
        private MovingFrame(MovingFrameRequest p) {
            parents = p;
            var g = new ArrayList<RationalComplex[][]>();
            var s = new ArrayList<RationalComplex[][]>();
            var rows = new ArrayList<List<RationalComplex>>();
            g.add(p.value.parents.spinInput());
            g.addAll(p.derivatives);
            var jets = p.value.parents.jets;
            int first = -1;
            for (int l = 0; l < g.size(); l++) {
                var weights = new ArrayList<RationalComplex>();
                var choose = BigInteger.ONE;
                var det = Qi.ZERO;
                for (int j = 0; j <= l; j++) {
                    var w = new RationalComplex(new Rational(choose, BigInteger.ONE), Rational.ZERO);
                    weights.add(w);
                    var a = g.get(j);
                    var b = g.get(l-j);
                    det = det.add(w.multiply(a[0][0].multiply(b[1][1]).subtract(a[0][1].multiply(b[1][0]))));
                    choose = choose.multiply(BigInteger.valueOf(l-j)).divide(BigInteger.valueOf(j+1L));
                }
                need(det.equals(l == 0 ? Qi.ONE : Qi.ZERO), "declared two-spinor frame must have determinant one through the tested jet order");
                rows.add(List.copyOf(weights));
                var x = g.get(l);
                RationalComplex[][] inverseDerivative = {{x[1][1], x[0][1].negate()}, {x[1][0].negate(), x[0][0]}};
                var dual = Qi.adjoint(inverseDerivative);
                var spin = Qi.zero(jets.gamma5().length, jets.gamma5().length);
                for (int i = 0; i < x.length; i++) for (int j = 0; j < x[i].length; j++) {
                    spin[i][j] = x[i][j];
                    spin[i+x.length][j+x.length] = dual[i][j];
                }
                if ((l & 1) != 0 && !Qi.isZero(x)) {
                    need(!Qi.isZero(Qi.mul(spin,jets.inclusion(0))), "a nonzero odd frame derivative leaks already on value input");
                    if (first < 0) first = l;
                }
                s.add(spin);
            }
            need(Qi.equal(s.get(0),p.value.spin), "moving frame reuses the actual constant Spin value");
            firstLeakDegree = first;
            preservesSignedJets = first < 0;
            ordinaryDerivatives = List.copyOf(s);
            binomial = List.copyOf(rows);
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] ordinaryDerivative(int degree) {
            need(degree >= 0 && degree < ordinaryDerivatives.size(), "actual moving frame derivative degree");
            return Qi.copy(ordinaryDerivatives.get(degree));
        }
        public Session119SourceFoldJets.Jet apply(Session119SourceFoldJets.Jet jet) {
            var owner = parents.value.parents.jets;
            need(jet != null && jet.parent == owner && preservesSignedJets, "actual jet owner and admitted moving Spin frame");
            var input = jet.derivatives();
            var out = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k < input.size(); k++) {
                var y = Qi.zero(ordinaryDerivatives.get(0).length,jet.coefficientColumns);
                for (int j = 0; j <= k; j++) {
                    y = Qi.add(y,Qi.scale(Qi.mul(ordinaryDerivatives.get(k-j),input.get(j)),binomial.get(k).get(j)));
                }
                out.add(y);
            }
            return owner.jet(out);
        }
    }

    public static MovingFrame constructMovingFrame(MovingFrameRequest p) {
        need(p != null && p.valid(), "actual supplied determinant-one frame jet request");
        return new MovingFrame(p);
    }

    public static OppositeTrace compareTraces(OppositeTraceRequest q) {
        need(q != null && q.valid(), "actual opposite trace comparison request");
        return new OppositeTrace(q);
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual supplied Lorentz and parity jet request");
        return new Result(q);
    }
}
