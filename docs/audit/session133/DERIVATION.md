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

---

## T15867: Exact Zero-Mode Preservation and Non-Zero Mode Chiral Pairing under Ginsparg-Wilson Spectral Decomposition

### Mathematical Foundation and Scope
Addresses original obligations:
- `/initial_obligations/476..479` (T12016–T12019): "preserve zero modes under comparison" (Clauses I, II, III, IV).
- `/initial_obligations/480..483` (T12020–T12023): "retain nonzero paired modes" (Clauses I, II, III, IV).

### Theorem Statement
Let $D$ be a Ginsparg-Wilson Dirac operator with lattice spacing $a > 0$, continuum grading $\gamma$, and modified lattice grading $\hat{\gamma} = \gamma(I - a D)$ satisfying:
$$\gamma D + D \gamma = a D \gamma D, \quad \gamma^2 = \hat{\gamma}^2 = I, \quad D^\dagger = \gamma D \gamma.$$

1. **Zero-Mode Preservation (T12016–T12019)**:
   On the nullspace $\ker D$:
   $$\forall v \in \ker D: \quad \hat{\gamma} v = \gamma(I - a D) v = \gamma v.$$
   Consequently, the chiral projections coincide identically on all zero modes:
   $$P_L |_{\ker D} = \hat{P}_L |_{\ker D}, \quad P_R |_{\ker D} = \hat{P}_R |_{\ker D}.$$
   The topological index $\text{index}(D) = \dim(\ker D_L) - \dim(\ker D_R) = \text{Tr}_{\ker D}(\gamma) = \text{Tr}_{\ker D}(\hat{\gamma})$ is strictly preserved under the comparison between continuum and lattice descriptions.

2. **Non-Zero Mode Chiral Pairing (T12020–T12023)**:
   The operator $D$ satisfies the exact intertwining identity:
   $$D \hat{\gamma} + \gamma D = 0.$$
   For any eigenvector $w \in (\ker D)^\perp$ of lattice chirality $\hat{\gamma} w = \sigma w$ ($\sigma \in \{+1, -1\}$), its image $u = D w \neq 0$ is an eigenvector of continuum chirality with the OPPOSITE eigenvalue:
   $$\gamma u = \gamma D w = - D \hat{\gamma} w = - \sigma D w = - \sigma u.$$
   Furthermore, the non-zero mode contributions to the trace cancel identically:
   $$\text{Tr}_{(\ker D)^\perp}(\gamma + \hat{\gamma}) = 0.$$
   For physical traceless gradings ($\text{Tr}(\gamma) = 0$), $\text{Tr}_{(\ker D)^\perp}(\gamma) = 0$ and $\text{Tr}_{(\ker D)^\perp}(\hat{\gamma}) = 0$ separately.
   All non-zero modes occur in conjugate/parity doublets that do not contribute to the chiral index or anomalous divergence.

3. **Scoped Obstruction**:
   While the Ginsparg-Wilson pairing guarantees that non-zero lattice cutoff modes cannot generate spurious chiral anomalies at low energies, it does not provide a native 4D spacetime path-integral measure for anomalous chiral gauge theories without introducing a complex phase obstruction (Neuberger chiral gauge obstruction).

### Implementation and Verification
- Class: `mathematics.jordan.Session133GinspargWilsonSpectralPairing`
- Registered operation: `ginsparg-wilson-spectral-pairing-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133GinspargWilsonSpectralPairingTest` (3 JUnit tests pass in 3.5s).
- Independent verifier: `tools/verify_session133_spectral_pairing.py` (12 certified overlap instances verified, output in `T15867_EXACT.json`).

---

## T15868: Exact Locality Bounds and Invariant Component Preservation for Ginsparg-Wilson Dirac Operators

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/484..487` (T12024–T12027, S08.P09, "identify locality or nonlocality actually needed").

### Theorem Statement
Let $D = \frac{1}{a}(I + \gamma \epsilon(H))$ be a Ginsparg-Wilson Dirac operator on a discrete graph $\Gamma = (V, E)$ with polynomial sign certificate $\epsilon(H) = P(H)$, $\deg(P) = K$.
1. **Strict Range Boundedness**:
   For any vertices $v, w \in V$, the coupling block $D(v, w)$ is a polynomial in the matrix blocks of $H$. Consequently:
   $$\text{dist}_\Gamma(v, w) > K \implies D(v, w) = 0.$$
   The interaction range of $D$ is strictly bounded by $K = \deg(P)$.
2. **Invariant Component Preservation**:
   If $\Gamma_1, \Gamma_2 \subset V$ are disconnected subgraphs (no paths between them in $\Gamma$), then for all $v \in \Gamma_1, w \in \Gamma_2$:
   $$D(v, w) = 0 \quad \text{identically}.$$
   The overlap operator never leaks cross-component amplitudes across disconnected sectors.
3. **Evasion of the Nielsen-Ninomiya Obstruction**:
   The Nielsen-Ninomiya no-go theorem requires four premises: (1) exact continuum chiral symmetry $\{D, \gamma\} = 0$, (2) translation invariance, (3) Hermiticity $D^\dagger = \gamma D \gamma$, and (4) ultra-locality. The Ginsparg-Wilson operator evades premise (1) by replacing $\{D, \gamma\} = 0$ with $\{D, \gamma\} = a D \gamma D$, allowing single-species chiral fermions to exist with strictly bounded range and exact zero-mode index matching.

### Implementation and Verification
- Class: `mathematics.jordan.Session133OverlapLocalityBound`
- Registered operation: `overlap-locality-bound-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133OverlapLocalityBoundTest` (2 JUnit tests pass in 3.5s).
- Independent verifier: `tools/verify_session133_overlap_locality.py` (12 certified overlap instances verified, output in `T15868_EXACT.json`).

---

## T15869: Exact Boundary Overlap Modifications and Ginsparg-Wilson Defect Localization

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/488..491` (T12028–T12031, S08.P11, "establish boundary modifications").

### Theorem Statement
Let $D$ be a Ginsparg-Wilson Dirac operator on graph $\Gamma = V$, and let $V = \Omega \cup \Omega^c$ be a spatial partition with boundary $\partial \Omega$. Let $D_\Omega = \Pi_\Omega D \Pi_\Omega$ and $\gamma_\Omega = \Pi_\Omega \gamma \Pi_\Omega$.
1. **Boundary Defect Identity**:
   The boundary Ginsparg-Wilson defect $\Delta_{\partial} = \{D_\Omega, \gamma_\Omega\} - a D_\Omega \gamma_\Omega D_\Omega$ satisfies:
   $$\Delta_{\partial} = a D_{\Omega, \Omega^c} \gamma_{\Omega^c} D_{\Omega^c, \Omega} \quad \text{identically}.$$
2. **Bulk Interior Vanishing**:
   For any vertices $v, w \in \Omega$ having no direct hopping across the boundary ($\Pi_{\Omega^c} D v = 0$), the defect block is strictly zero:
   $$\Delta_{\partial}(v, w) = 0.$$
   Bulk Ginsparg-Wilson chirality holds without defect throughout the domain interior.

### Implementation and Verification
- Class: `mathematics.jordan.Session133BoundaryOverlapModification`
- Registered operation: `boundary-overlap-modification-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133BoundaryOverlapModificationTest` (2 JUnit tests pass in 4.2s).
- Independent verifier: `tools/verify_session133_boundary_overlap.py` (12 certified overlap instances verified, output in `T15869_EXACT.json`).

---

## T15870: Exact Unitary Equivalence and Invariant Laws between Bulk and Folded Overlap Operators

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/492..495` (T12032–T12035, S08.P12, "compare bulk and folded overlap laws").

### Theorem Statement
Let $D$ be a bulk Dirac operator on $2k$ vertices. Let $U$ be the canonical folding unitary permutation matrix mapping the folded half-space system with doubled fiber $k \times (2q)$ to the bulk space.
1. **Exact Unitary Isomorphism**:
   $$D_{\text{bulk}} = U D_{\text{folded}} U^\dagger, \quad \gamma_{\text{bulk}} = U \Gamma_{\text{folded}} U^\dagger.$$
2. **Equivalence of Ginsparg-Wilson Laws**:
   $$\{D_{\text{bulk}}, \gamma_{\text{bulk}}\} = a D_{\text{bulk}} \gamma_{\text{bulk}} D_{\text{bulk}} \iff \{D_{\text{folded}}, \Gamma_{\text{folded}}\} = a D_{\text{folded}} \Gamma_{\text{folded}} D_{\text{folded}}.$$
3. **Trace and Modified Grading Invariance**:
   $$\text{Tr}(D_{\text{folded}}) = \text{Tr}(D_{\text{bulk}}), \quad \hat{\Gamma}_{\text{folded}} = \Gamma_{\text{folded}}(I - a D_{\text{folded}}).$$

### Implementation and Verification
- Class: `mathematics.jordan.Session133BulkFoldedOverlapComparison`
- Registered operation: `bulk-folded-overlap-comparison-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133BulkFoldedOverlapComparisonTest` (2 JUnit tests pass in 3.6s).
- Independent verifier: `tools/verify_session133_bulk_folded.py` (12 certified overlap instances verified, output in `T15870_EXACT.json`).

---

## T15871: Parameter-Chamber Topological Index Invariance and Spectral Gap Stability

### Mathematical Foundation and Scope
Addresses original obligations `/initial_obligations/496..499` (T12036–T12039, S08.P13, "determine parameter-chamber index invariance").

### Theorem Statement
Let $H(\lambda)$ be a family of $G$-self-adjoint Hamiltonians parameterized by $\lambda \in \mathcal{C}$ within an open chamber $\mathcal{C}$ where the spectral gap $\Delta(\lambda) = \inf |\text{spec}(H(\lambda))| > 0$ does not close.
1. **Locally Constant Homotopy Invariant**:
   The sign involution $\epsilon(H(\lambda))$ varies continuously within the chamber. Because the index $\text{index}(D) = \frac{1}{2} \text{Tr}(\hat{\gamma} + \gamma)$ is integer-valued ($\in \mathbb{Z}$), it is strictly locally constant on every connected chamber:
   $$\frac{\partial}{\partial \lambda} \text{index}(D(\lambda)) = 0.$$
2. **Topological Phase Transitions**:
   Index jumps and spectral flow crossings occur if and only if the system crosses a chamber boundary where the spectral gap closes ($\det H(\lambda) = 0$).

### Implementation and Verification
- Class: `mathematics.jordan.Session133ParameterChamberIndexInvariance`
- Registered operation: `parameter-chamber-index-invariance-s133` in `CCDRSession120Operations` and `Session107TypedGraph`.
- Tests: `Session133ParameterChamberIndexInvarianceTest` (2 JUnit tests pass in 4.2s).
- Independent verifier: `tools/verify_session133_parameter_chamber.py` (12 certified overlap instances verified, output in `T15871_EXACT.json`).




