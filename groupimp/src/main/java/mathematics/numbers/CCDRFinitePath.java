package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.topology.*;
import java.io.Serializable;
import java.util.*;

/** Six finite input combinations, sharing native execution but NOT mathematical conclusions.
 * Combining two verified finite ingredients is NOT a derivation of their coupling.
 * No DA/O result is transferred into the Two-Tier algebra or conversely.
 */
public final class CCDRFinitePath implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Spacetime { CDT, CST, CFS }
    public enum AlgebraicRoute { DAO, TWO_TIER }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Spacetime spacetime;
        public final AlgebraicRoute route;
        public final Map<String,Rational> finiteObservables;
        public final int algebraInputDimension,commutantDimension,invariantBlockCount,ordinaryDerivationDimension,associatorOperatorDimension;
        public final String couplingStatus="UNRESOLVED",continuumStatus="UNRESOLVED",physicalSMStatus="UNRESOLVED";
        public final String scope="Finite component computations only; no induced spacetime-to-gauge coupling";
        private Result(CCDRFinitePath input,Map<String,Rational> observables,int dim,int commutant,int blocks,int derivations,int ternary) {
            spacetime=input.spacetime; route=input.route; finiteObservables=Collections.unmodifiableMap(new LinkedHashMap<>(observables));
            algebraInputDimension=dim; commutantDimension=commutant; invariantBlockCount=blocks; ordinaryDerivationDimension=derivations; associatorOperatorDimension=ternary;
        }
    }
    private final Spacetime spacetime;
    private final AlgebraicRoute route;
    private final FiniteCausalTriangulation cdt;
    private final FiniteCausalSet cst;
    private final FiniteCausalFermionSystem cfs;
    private final DAOJointModuleDecomposition dao;
    private final TwoTierAssociatorOperatorAlgebra twoTier;
    private CCDRFinitePath(Spacetime s,FiniteCausalTriangulation cdt,FiniteCausalSet cst,FiniteCausalFermionSystem cfs,DAOJointModuleDecomposition dao,TwoTierAssociatorOperatorAlgebra twoTier) {
        spacetime=s; this.cdt=cdt; this.cst=cst; this.cfs=cfs; this.dao=dao; this.twoTier=twoTier;
        if((dao==null)==(twoTier==null)) throw new IllegalArgumentException("Exactly one independent algebraic input required");
        route=dao!=null?AlgebraicRoute.DAO:AlgebraicRoute.TWO_TIER;
        if((s==Spacetime.CDT && cdt==null) || (s==Spacetime.CST && cst==null) || (s==Spacetime.CFS && cfs==null)) throw new IllegalArgumentException("Typed spacetime input required");
    }
    public static CCDRFinitePath dao(FiniteCausalTriangulation t,DAOJointModuleDecomposition a) { return new CCDRFinitePath(Spacetime.CDT,t,null,null,Objects.requireNonNull(a),null); }
    public static CCDRFinitePath dao(FiniteCausalSet t,DAOJointModuleDecomposition a) { return new CCDRFinitePath(Spacetime.CST,null,t,null,Objects.requireNonNull(a),null); }
    public static CCDRFinitePath dao(FiniteCausalFermionSystem t,DAOJointModuleDecomposition a) { return new CCDRFinitePath(Spacetime.CFS,null,null,t,Objects.requireNonNull(a),null); }
    public static CCDRFinitePath twoTier(FiniteCausalTriangulation t,TwoTierAssociatorOperatorAlgebra a) { return new CCDRFinitePath(Spacetime.CDT,t,null,null,null,Objects.requireNonNull(a)); }
    public static CCDRFinitePath twoTier(FiniteCausalSet t,TwoTierAssociatorOperatorAlgebra a) { return new CCDRFinitePath(Spacetime.CST,null,t,null,null,Objects.requireNonNull(a)); }
    public static CCDRFinitePath twoTier(FiniteCausalFermionSystem t,TwoTierAssociatorOperatorAlgebra a) { return new CCDRFinitePath(Spacetime.CFS,null,null,t,null,Objects.requireNonNull(a)); }
    public Result analyze() {
        Map<String,Rational> observables=new LinkedHashMap<>();
        if(spacetime==Spacetime.CDT) {
            CDTGeometryInvariants geometry=new CDTGeometryInvariants(cdt);
            observables.put("vertices",Rational.of(cdt.vertexCount())); observables.put("triangles",Rational.of(cdt.triangleCount()));
            observables.put("EulerCharacteristic",geometry.getEulerCharacteristic());
            observables.put("timelikeEdges",Rational.of(cdt.timelikeEdgeCount()));
        } else if(spacetime==Spacetime.CST) {
            CSTInvariantExpansion geometry=new CSTInvariantExpansion(cst);
            observables.put("cardinality",Rational.of(geometry.getCardinality())); observables.put("relations",Rational.of(cst.relationCount()));
            observables.put("longestChain",Rational.of(geometry.computeLongestChain())); observables.put("orderingFraction",cst.orderingFraction());
        } else {
            CFSOperatorExpansion operators=new CFSOperatorExpansion(cfs,0);
            observables.put("action",operators.computeCausalAction()); observables.put("traceConstraint",cfs.traceConstraintValue());
            observables.put("boundedness",cfs.boundednessFunctional());
            observables.put("weightHessianTrace",operators.computeHessian().get(0).trace());
        }
        if(route==AlgebraicRoute.DAO) {
            DAOJointModuleDecomposition.Result result=dao.analyze();
            if(!result.invarianceVerified || !result.directSumVerified) throw new IllegalStateException("DA/O finite module checks failed");
            return new Result(this,observables,dao.getDimension(),dao.commutant().size(),result.subspaces.size(),-1,-1);
        }
        if(!twoTier.areOrdinaryDerivationsLieClosed() || !twoTier.isLieClosed()) throw new IllegalStateException("Two-Tier operator Lie closure failed");
        return new Result(this,observables,TwoTierAlgebra.DIMENSION,-1,-1,twoTier.ordinaryDerivations().size(),twoTier.solve().size());
    }
    /** Finite geometric operator, with a framework-specific definition, never copied across paths. */
    public RationalMatrix finiteOperator() {
        if(spacetime==Spacetime.CDT) return new CDTSpectralOperator(cdt).getDiracOperator();
        if(spacetime==Spacetime.CST) return new CSTDiscreteOperator(cst).getDiscreteOperator();
        return new CFSOperatorExpansion(cfs,0).computeHessian().get(0);
    }
}
