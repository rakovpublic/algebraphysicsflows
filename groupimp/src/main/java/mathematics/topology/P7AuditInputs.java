package mathematics.topology;

import java.io.Serializable;
import mathematics.topology.S100Results.*;

/** Actual-parent inputs. These carry no selectors, callbacks or positive physical premises. */
public final class P7AuditInputs {
    private P7AuditInputs(){}
    public static final String A3="LocalCarrierAtlas.p7-a3-consume-descent";
    public static final String FERMION="LocalCarrierAtlas.p7-fermionic-consume-a3";
    public static boolean a3Operation(String op){return A3.equals(op)||"LocalCarrierAtlas.p7-a3-prerequisite-audit".equals(op);}
    public static boolean fermionOperation(String op){return FERMION.equals(op)||"LocalCarrierAtlas.p7-native-fermionic-audit".equals(op);}
    public static final class Descent implements Serializable {
        private static final long serialVersionUID=1L;
        public final LocalCarrierAtlas atlas;
        public final QExtensionResult q;
        public Descent(LocalCarrierAtlas atlas,QExtensionResult q){this.atlas=atlas;this.q=q;if(!isValid())throw new IllegalArgumentException("actual atlas and registered exact Q-descent parent required");}
        public boolean isValid(){return atlas!=null&&atlas.isValid()&&q!=null&&q.valid()&&q.executionValid()&&"LocalCarrierAtlas.p7-q-descent-presentation".equals(q.operation())&&atlas.id.equals(q.certificate().get("atlas"))&&mathematics.jordan.LocalCarrierDescentTheory.atlasCanonical(atlas).equals(((java.util.Map<?,?>)q.certificate().get("execution")).get("input_canonical"));}
        public String canonical(){return "P7DescentInput-v1\n"+new TypedJson().s("id",atlas.id).ii("complexes",atlas.complexes).i("total",atlas.totalComplexes).s("provenance",atlas.provenance).s("q_payload",q.json()).close();}
    }
    public static final class Fermion implements Serializable {
        private static final long serialVersionUID=1L;
        public final A3SelectorTheoremResult a3;
        public final FermionicRealizationResult reference;
        public Fermion(A3SelectorTheoremResult a3,FermionicRealizationResult reference){this.a3=a3;this.reference=reference;if(!isValid())throw new IllegalArgumentException("actual registered A3 and conditional five-way parents required");}
        public boolean isValid(){return a3!=null&&a3.valid()&&a3.executionValid()&&a3Operation(a3.operation())&&reference!=null&&reference.valid()&&reference.executionValid()&&"p7-fermionic-realization".equals(reference.operation())&&reference.provenance()==DerivationProvenance.CONDITIONAL;}
        public String canonical(){return "P7FermionInput-v1\n"+new TypedJson().s("a3_payload",a3.json()).s("reference_payload",reference.json()).close();}
    }
}
