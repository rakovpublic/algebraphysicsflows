# SESSION 133 Mathematical Derivations

Governing endpoint: `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`
Parent session: SESSION 132 (last operation T15864).
Session 133 starting operation: T15865.

---

## T15865: Exact Zero-Mode Coincidence and Ordinary vs. Lattice Chiral Leakage under Ginsparg-Wilson Relations

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/472..475` (T12012-T12015), providing the exact comparison between continuum chiral projections ($P_{L,R} = \frac{1 \mp \gamma}{2}$) and Ginsparg-Wilson lattice chiral projections ($\hat{P}_{L,R} = \frac{1 \mp \hat{\gamma}}{2}$, with $\hat{\gamma} = \gamma(I - a D)$).

### Theorem Statement
Let $D$ be a Ginsparg-Wilson Dirac operator on a finite-dimensional Euclidean space satisfying:
$$\gamma D + D \gamma = a D \gamma D, \quad D^\dagger = \gamma D \gamma.$$
Define the lattice modified chirality operator $\hat{\gamma} = \gamma(I - a D)$ and projectors:
$$P_L = \frac{I - \gamma}{2}, \quad P_R = \frac{I + \gamma}{2}, \quad \hat{P}_L = \frac{I - \hat{\gamma}}{2}, \quad \hat{P}_R = \frac{I + \hat{\gamma}}{2}.$$

Then:
1. **Zero-Mode Coincidence**:
   For any $v \in \ker D$, $\hat{\gamma} v = \gamma(I - a D) v = \gamma v$. Thus on the zero-mode kernel $\ker D$, the continuum and lattice chiral projectors coincide identically:
   $$P_L |_{\ker D} = \hat{P}_L |_{\ker D}, \quad P_R |_{\ker D} = \hat{P}_R |_{\ker D}.$$
2. **Ginsparg-Wilson Chiral Off-Diagonality**:
   $D$ is strictly off-diagonal between continuum and lattice projections:
   $$P_L D \hat{P}_L = 0, \quad P_R D \hat{P}_R = 0, \quad D = P_L D \hat{P}_R + P_R D \hat{P}_L.$$
3. **Ordinary Chiral Leakage**:
   Under ordinary (continuum) chirality, $D$ is NOT off-diagonal:
   $$P_L D P_L + P_R D P_R = \frac{1}{2} (\gamma D \gamma + D) = \frac{a}{2} \gamma D \gamma D \neq 0.$$
   The leakage norm vanishes if and only if $a = 0$ or $D = 0$.
4. **Modified Scalar Intertwiner**:
   The operator $I - \frac{a}{2} D$ intertwines $\gamma$ and $\hat{\gamma}$:
   $$\gamma \left(I - \frac{a}{2} D\right) = \left(I - \frac{a}{2} D\right) \hat{\gamma}.$$
5. **Universal Index Trace Relation**:
   $$\text{Tr}(\hat{\gamma} + \gamma) = 2 \cdot \text{index}(D) = 2 (n_L - n_R).$$

### Implementation and Verification
- Class: `mathematics.jordan.Session133OrdinaryLatticeChirality`
- Registered operation: `ordinary-lattice-chirality-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133OrdinaryLatticeChiralityTest` (3 JUnit tests pass).
- Independent verifier: `tools/verify_session133_ordinary_lattice_chirality.py` (12 exact rational cases verified, output in `T15865_EXACT.json`).

---

## T15866: Exact Transversal Splitting and Symmetry-Breaking Obstruction of Degenerate Occupancy Minimizers

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/2000..2003` (T13540-T13543). Investigates the codimension-1 degenerate stratum where two spatial extents coincide ($L_0 = L_1$) under directional perturbation $L(\epsilon) = (L_0, L_0 + \epsilon, L_2)$, proving transversal crossing, anti-symmetric selection, and the absence of a native physical tie-breaker.

### Theorem Statement
Consider a $d$-dimensional uniform box with extents $L = (L_0, L_0, L_2, \dots, L_{d-1})$ with $L_0 \le L_k$ for all $k \ge 2$, so that the unperturbed normalized occupancy tensor:
$$U_{ii}(0) = \frac{V(0) L_i^2}{S(0)}, \quad V(0) = \prod_{k=0}^{d-1} L_k, \quad S(0) = \sum_{k=0}^{d-1} L_k^2$$
satisfies $U_{00}(0) = U_{11}(0) = \min_k U_{kk}(0)$, with minimizer multiplicity $q_{sel}(0) \ge 2$ and $\text{argmin}(U(0)) \supseteq \{0, 1\}$.

Let $L(\epsilon) = (L_0, L_0 + \epsilon, L_2, \dots, L_{d-1})$ for rational $\epsilon$ with $|\epsilon| < L_0$.
1. **Transversal Splitting**:
   The eigenvalue difference $\Delta(\epsilon) = U_{11}(\epsilon) - U_{00}(\epsilon)$ satisfies:
   $$\Delta(\epsilon) = \frac{V(\epsilon)}{S(\epsilon)} \left[ (L_0 + \epsilon)^2 - L_0^2 \right] = \frac{V(\epsilon)}{S(\epsilon)} (2 L_0 \epsilon + \epsilon^2).$$
   At $\epsilon = 0$, the crossing is strictly transversal with exact positive rational derivative:
   $$\Delta'(0) = \left. \frac{d\Delta}{d\epsilon} \right|_{\epsilon=0} = \frac{2 L_0 V(0)}{S(0)} > 0.$$
2. **Symmetry-Reversing Selection**:
   For any $\epsilon > 0$, $L_0 < L_0 + \epsilon \implies U_{00}(\epsilon) < U_{11}(\epsilon)$, so axis 0 is strictly preferred over axis 1. When $L_0 < L_k$ for $k \ge 2$, $\text{argmin}(U(\epsilon)) = \{0\}$ uniquely.
   For any $\epsilon < 0$, $L_0 + \epsilon < L_0 \implies U_{11}(\epsilon) < U_{00}(\epsilon)$, so axis 1 is strictly preferred over axis 0. When $L_0 < L_k$ for $k \ge 2$, $\text{argmin}(U(\epsilon)) = \{1\}$ uniquely.
3. **Admission Obstruction (AD-224 / AD-226)**:
   Under `TriggerCascadeAdmission.declared`, an unperturbed state with $q_{sel} \ge 2$ yields `DECLARED_OCCUPANCY_TIE_UNRESOLVED`.
   - Adopting axis 0 breaks the $\mathbb{Z}_2$ reflection symmetry arbitrarily.
   - Adopting axis 1 breaks the $\mathbb{Z}_2$ reflection symmetry arbitrarily in the opposite direction.
   - Adopting both axes simultaneously violates Fundamental Invariant 2 ("Dimensional reduction is one dimension at a time").
   - Using projector completion removes $q_{sel} \ge 2 > q_{source} = 1$ dimensions, producing the Hard Core Tension (AD-228).
   Therefore, without an external convention, the CCDR native dynamics cannot pass through the degenerate occupancy stratum.

### Implementation and Verification
- Class: `mathematics.topology.DeclaredOccupancyTransverseSplitting`
- Registered operation: `declared-occupancy-transverse-splitting-s133` in `NativeLocalDynamicsAlgebra` and `Session107TypedGraph`.
- Tests: `Session133OccupancyTransverseSplittingTest` (2 JUnit tests pass).
- Independent verifier: `tools/verify_session133_transverse_splitting.py` (50 exact rational grid configurations verified, output in `T15866_EXACT.json`).
