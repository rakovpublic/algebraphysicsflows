# Source-grounded native architecture map

Baseline: `b306bac737bf05fafef3a4ba67ed00b2f6f10cc5` on the history of `ccdr-derivation-audit`.

## Actual execution chain

1. **Carrier:** `algebra.imp.Algebra<T>` is a final concrete class. Its membership predicate, builder and operation maps represent one actual carrier. It is not an interface.
2. **Concrete construction:** `algebra.concrete.ConcreteAlgebra<T>` constructs a carrier and supporting carriers, describes registrations and supplies native operation implementations. No `AlgebraBuilder` interface is required or introduced.
3. **Registration:** `algebra.concrete.OperationRegistration` is a final descriptor, not an interface. The existing `unary`, `binary` and `unaryFlat` helpers retain operand/result Algebra instances and scalar/list semantics. Different-result binary operations are native unsafe operations; this does not mean unchecked mathematics.
4. **Initialization:** `ConcreteMathematics` constructs the existing concrete algebras and installs their registrations into the original `MathTool`, through the existing `IMathToolInitializer` mechanism. New fields are `daoModules`, `twoTierOperators` and `ccdrFinitePaths`. There is no second registry or execution engine.
5. **Invocation:** `MathTool` resolves registered operation identifiers against the original carrier instances. `Algebra.buildAlgebraItem` provides native items. `ConcreteMathematics.flow(...)` creates the existing typed flow.
6. **Flows:** `algebraflow.imp.AlgebraFlow` implements `IAlgebraFlow`. The repaired `DAOModuleFlow` and `TwoTierFlow` are thin typed facades returning the existing interface, not implementations of an invented execute contract.
7. **Results:** Scalars and lists are wrapped as native `IAlgebraItem` results. `collectAlgebraItems()` retains typed mathematical objects; `collect()` is textual. Mathematical domain failures use the existing `MathFailure` mechanism. Decomposition and finite-path results separately retain verified properties and unresolved scientific claims.
8. **Tests:** Instantiate `ConcreteMathematics`, construct native items or typed flows, invoke registered operations and check actual returned matrices/identities. The existing runtime catalog test remains in place.

## Important method distinctions

- Items: `performAlgebraTransfer`, `performAlgebraFlatTransfer`, `performUnsafeOperation<K,V>` (K is result type, V is second operand).
- Flows: `performAlgebraTransfer`, `performFlatAlgebraTransfer`, `performAlgebraUnsafe`.
- Supporting-carrier operations in the DAO wrapper use full identifiers such as `DAOJointModule.factor-preserves-metric`.
- Native matrix type is `mathematics.linear.RationalMatrix`; rational scalars are `mathematics.numbers.Rational`.

## Source locations and repaired contracts

| Responsibility | Production source |
|---|---|
| Carrier and execution | `groupimp/src/main/java/algebra/imp/{Algebra,MathTool}.java` |
| Construction and registration | `groupimp/src/main/java/algebra/concrete/{ConcreteAlgebra,OperationRegistration,ConcreteMathematics}.java` |
| Flow contract | `groupimp/src/main/java/algebraflow/IAlgebraFlow.java`, `.../imp/AlgebraFlow.java` |
| DAO native operations | `.../algebra/concrete/DAOModuleDecompositionAlgebra.java` |
| Two-Tier native operations | `.../algebra/concrete/TwoTierAssociatorRegistration.java` |
| Six finite combinations and supplied RG | `.../algebra/concrete/CCDRFinitePathAlgebra.java` |
| Supplied-map operator descent | `.../algebra/concrete/RationalMatrixFamily.java` |
| Mathematical algorithms | `.../mathematics/numbers`, `.../mathematics/linear`, `.../mathematics/topology` |

The incompatible `implements Algebra`, `implements OperationRegistration`, assumed builders, wrong matrix imports and fake flow contracts were removed at their source. The public flow entry points and compatibility facades remain, but delegate to the real architecture.

## Exact primitives reused

Existing `Rational`, `RationalMatrix`, `RationalVector`, `RationalRowReduction`, `RationalAffineSpace` and rational spectral machinery remain authoritative. `RationalHomogeneousSystem` adds incremental row reduction for streamed constraints rather than introducing a second scalar/matrix library. `RationalOperatorDescent` composes existing exact operations and verifies its intertwining certificate.

## Scope boundary

Sharing software does not identify mathematical structures. CDT finite cochains, CST partial orders and CFS finite operator/measure data are distinct. DA/O inputs are never replaced by Two-Tier results. Six finite combinations are executable; no microscopic coupling, physical Weyl identification or continuum limit follows from their shared Java interface.
