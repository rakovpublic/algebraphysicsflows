# Session 26 — Tasks T778– : mathematical results

Branch `ccdr-derivation-audit`. Start HEAD `affd74188a42c7ca7c574fd5e528fdf97a10ad54` (parent `744a759`, tree `73acacd`). Session 25 is committed verbatim in `affd741` (tree identity checked: applying the delivered Session 25 patch to `744a759` reproduces tree `73acacdab6b4bd2475763e00c1d594752bb4e00e`). Session 26 work is uncommitted on top of `affd741`.

Statuses: mathematical `PROVED`, `PROVED_UNDER_ASSUMPTIONS`, `EXACT_FINITE`, `NUMERICAL`, `CONJECTURE`, `OPEN`, `REFUTED`, `NO_GO`; implementation `IMPLEMENTED`, `TESTED`, `INDEPENDENTLY_VERIFIED`, `NOT_IMPLEMENTED`.

New registered operations (owner `CCDRFinitePathAlgebra`; DA/O facades in `DAOModuleFlow`, Two-Tier facade in `TwoTierFlow`):

| operation | signature / dispatch | task | flow |
|---|---|---|---|
| `cdt-quaternionic-structure-full-carrier-audit` | Vec→Mat, transfer | T778 | DA/O |
| `majorana-first-order-goursat-certificate` | Mat→Mat, one-operand | T779 | DA/O |
| `higgs-yukawa-fluctuation-rank-certificate` | Vec→Mat, transfer | T783 | DA/O |
| `dixon-module-axiom-commutant-certificate` | Vec→Mat, transfer | T788 | Two-Tier |

All four are TESTED (`Task778PlusSession26Test`) and INDEPENDENTLY_VERIFIED where stated (`tools/session26_controls.py`, `tools/test_task778_plus_independent.py`, pure Fractions, no shared code).

---

## T778 — The T749 quaternionic structure on the full carrier

**Definitions (from T733/T734/T749, re-read in source).** `Λ = Λ*(E_v)` (real, 16), right Clifford generators `r_a = (ε_a − ι^G_a)Γ_deg`, `ω_R` = antisymmetrised right volume, `ω_R² = det G < 0`. `O = span(1,u) ⊕ W`, `u = e7`, `L_u` = actual left multiplication, `σ` = octonion conjugation (`+1` on 1, `−1` on Im O). The complex matter module is `V = T ⊗_C O_u`, where `Λ ⊗_R O = (Λ ⊗_R C_u) ⊗_{C} O_u` and `i` is realised by `L_u`. T733 grades `T` by `γ_T = ω_R / s` with `s² = det G`; since `det G < 0`, `s` is imaginary and on `V` the grading is (up to a positive scalar) **`Γ = ω_R ⊗ L_u`**, `Γ² = −det G > 0`. `T_± ⊗ O_u` are the `±√(−det G)` eigenspaces of `Γ`. `j = r(n) ⊗ σ`.

**Theorem T778.1 (PROVED; EXACT_FINITE certificates on the actual 128-dimensional real carrier).**
1. `j² = −q` on all of `Λ ⊗ O` (`q = −G(n,n) > 0`).
2. `{j, ω_R ⊗ 1} = 0` (a grade-one generator anticommutes with the four-dimensional volume). This alone does **not** decide the action on `T_±`, because `ω_R ⊗ 1` is not the grading (it has no real eigenspaces).
3. On `Λ ⊗ span(1,u)`: `σ L_u = −L_u σ`, so `j` is `L_u`-antilinear and `[j, Γ] = 0`: **j preserves `T_+ ⊗ 1` and `T_− ⊗ 1`** and is a quaternionic structure there.
4. On `Λ ⊗ W`: `σ = −1`, so `j = −r(n) ⊗ 1` is `L_u`-**linear** and `{j, Γ} = 0`: **j maps `T_+ ⊗ W` onto `T_− ⊗ W` and vice versa.**
5. Hence `[j, Γ] ≠ 0` on the full carrier; `j` is neither linear nor antilinear on `V`, and is not a quaternionic structure on `V`.
6. Compact taste algebra on the full carrier: the `P_n ⊗ |·|²`-compact part of `Cl_R^0 ⊗ span(1, L_u)` is 8-dimensional (`u(2) ⊕ u(2)`, as in T749.1(d)). Its `j`-commutant is: on the line block, 6-dimensional with derived dimension 6 (`sp(1) ⊕ sp(1)`, the Session 25 line result, correct on the line); on the W block, 4-dimensional, derived 3 (`su(2)_n ⊕ u(1)`: rotations and `1 ⊗ L_u` commute with `j`, `L_u`-boosts and `ω_R ⊗ 1` anticommute); **on the full carrier, 3-dimensional: exactly the rotations about n, the vectorial (diagonal) `su(2)_n` acting identically on `T_+` and `T_−`.**
7. Real dimension of `L_u`-antilinear maps `O → O` commuting with `su(3)_u` is 2, and every such map vanishes on W. Hence no `su(3)_u`-equivariant antilinear operator on `Λ ⊗ O` is nonzero on `Λ ⊗ W`; in particular **there is no colour-equivariant global quaternionic structure on V** (an antilinear `su(3)`-equivariant map would send the `3`-isotypic part to a `3̄`-isotypic part, which V does not contain).

*Proof.* (1) `r(n)² = −q` and `σ² = 1`. (2) `r(n)` is grade one in a four-generator Clifford algebra. (3)–(4) `j Γ = r(n)ω_R ⊗ σL_u = −ω_R r(n) ⊗ σL_u`; on the line `σL_u = −L_uσ` gives `jΓ = Γj`; on W `σL_u = L_uσ` gives `jΓ = −Γj`. (6) Rotations `r(s)r(s')` (s, s' ⊥ n) commute with `r(n)`; boosts `r(n)r(s)` anticommute with `r(n)`; `ω_R` anticommutes with `r(n)`; `L_u` anticommutes with σ on the line and commutes on W. A compact element `Σ x_k ⊗ c_k` (`c_k ∈ {1, L_u}`) commutes with `j` on both blocks only if its `L_u`-boost, `ω_R ⊗ 1` and `1 ⊗ L_u` components vanish (they have opposite `j`-parity on the two blocks), leaving the rotations. (7) Schur: `i·1_W ∈ su(3)`-envelope commutes with an equivariant map, contradicting antilinearity unless the map is 0 on W. Exact verification: Java (two vertex types, also the Euclidean failure case) and an independent Fraction computation with the actual Cayley–Dickson octonions and a different exterior basis order (three vertex types incl. `t² = −7/12`). ∎

**Classification of W_Q (answer to item 10).** The Session 25 statement "j commutes with `ω_R ⊗ L_u` (hence preserves T±) and W_Q is natively available" is **REFUTED on the full carrier** (the line-model computation was generalised to all of `O_u`; the T749 certificate only uses `span(1,u)`). What survives:

* **Q_T (taste-factor form).** `j_T := j|_{T⊗1}` is a quaternionic structure on the taste factor `T_± ⊗ 1 ≅ T_±`. Its commutant in the compact taste algebra is `sp(1) ⊕ sp(1) ≅ H ⊕ H` (unitary part). Extending by the native tensor factorisation `V = T ⊗_C O_u` as `X ↦ X ⊗ 1_{O_u}` gives a well-defined real form of the taste algebra on all of V. It commutes with colour, preserves the grading, the colour decomposition and the order-zero representation π_C. This is precisely the algebra implemented as `H ⊕ H` (`s25TasteBasis(false)`), so **all Session 25 W_Q numbers (T750, T756, T757) remain valid under principle Q_T**, which replaces Q: "the taste gauge algebra commutes with the quaternionic structure of the colour-singlet line". Status: PROVED_UNDER_ASSUMPTIONS (foliation, Q_T).
* **Q_full (commute with j on V): NO_GO.** It leaves only the vectorial `su(2)_n`; no chiral weak algebra, no W_Q. The grading is not redefined to rescue it.
* No combined chirality is introduced: the T733 grading is kept.

**Consequences.** T756 (W_Q charges/unimodularity) and T757 (W_Q Higgs dimensions) survive verbatim under Q_T, since their inputs never used the global `j`. T758's assumption "Q" is replaced by "Q_T"; the claim "W_Q is natively available as a real form from the native j" is withdrawn. `W_U` does not use `j` and is unaffected (T749.1 stands). The `cdt-foliation-compact-real-form-certificate` metadata and javadoc now state that its j-rows are line-model only.

Implementation: `cdt-quaternionic-structure-full-carrier-audit` — TESTED, INDEPENDENTLY_VERIFIED (`session26_controls.t778`). Paths: P1; the CDT foliation datum is shared with P4, the octonion statement is DA/O only.

---

## T779 — General first-order maximality theorem (T750-general)

**Setting.** `V = T ⊗ O_u`, `T = T_+ ⊕ T_−` (2+2), `O_u = C·1 ⊕ W` (1+3). `π_V(a) = a ⊗ 1` for `a ∈ A ⊂ End T` (A = `M2(C) ⊕ M2(C)` for W_U, `H ⊕ H` for W_Q, block diagonal), `π_V̄(b) = 1 ⊗ b` for `b = (λ, m) ∈ B = C ⊕ M3(C)`. For nonzero M define `K_M = {(a,b) : M(a⊗1) = (1⊗b)M}` (a unital real subalgebra; complex in W_U). Domains: (D1) complex-symmetric `M = Mᵀ`, (D2) Hermitian `M = M*`; real-symmetric M is `D1 ∩ D2`. The argument below uses only that `ker M` is the annihilator of `Im M` for a nondegenerate pairing in which `T_+ ⊥ T_−` and `T ⊗ 1 ⊥ T ⊗ W` (bilinear transpose pairing for D1, Hermitian pairing for D2), so it applies to both domains separately. Notation: `N_A = {a : M(a⊗1) = 0}`, `N_B = {b : (1⊗b)M = 0}`, `p_A, p_B` the projections of `K_M`.

**Lemma T779.1 (Goursat; PROVED).** `dim K_M = dim p_A(K_M) + dim N_B = dim p_B(K_M) + dim N_A`. (`K_M ∩ (A⊕0) = N_A`, `K_M ∩ (0⊕B) = N_B`; rank–nullity for the two projections.)

**Lemma T779.2 (closed forms; PROVED).** Let `U ⊂ O_u` be the smallest subspace with `Im M ⊂ T ⊗ U`, `u_1 = dim pr_1 U ∈ {0,1}`, `u_W = dim pr_W U`, and `K_T = {t ∈ T : t ⊗ O_u ⊂ ker M}`. Then `dim_C N_B = (1 − u_1) + 3(3 − u_W)`; in W_U `dim_C N_A = 2(dim K_T∩T_+ + dim K_T∩T_−)`; in W_Q `dim_R N_A = 4([T_+ ⊂ K_T] + [T_− ⊂ K_T])` (a nonzero quaternion is invertible).

**Theorem T779.3 (PROVED, all ranks, domains D1 and D2 separately).**
* **W_U:** `dim_R K_M ≤ 32`, with equality **iff** `M = c φφᵀ` (D1) resp. `c φφ*` (D2) with `φ ∈ T_+ ⊗ 1` or `φ ∈ T_− ⊗ 1` (chirality-pure colour-singlet rank one; isotropic φ allowed in D1). Every other M has `dim_R K_M ≤ 28`, attained (rank two on `T_−⊗1`; coloured Segre `t⊗w`).
* **W_Q:** `dim_R K_M ≤ 24`, equality iff the same Segre condition; every other M has `dim_R K_M ≤ 23`, attained exactly by rank two on `T_± ⊗ 1` (`a_− = λ·1` with λ real).
* Consequently the star-closed algebras obey the same strict separation: `K*_M ≤ 28 < 30` (W_U) and `≤ 23 < 24` (W_Q) for non-Segre M. The equality locus is **exactly the two mirror Segre families** `P(T_+)⊗1 ∪ P(T_−)⊗1` (one projective line each), not a larger family.

*Proof (W_U, complex dimensions).* By T779.1, `dim K ≤ 8 + dim N_B`. If `u_W ≥ 1` then `dim N_B ≤ 7`; if moreover `u_W = 1, u_1 = 0` then `Im M ⊂ T ⊗ w` and symmetry forces `M = M_T ⊗ wwᵀ`, so `p_A = {a : M_T a ∈ C M_T}`, which is a proper subspace (taking `a = P_+` and `a = E_12` forces `M_T = 0`); hence `dim K ≤ 7 + 7 = 14`. If `u_W = 1, u_1 = 1`, `N_B = 6` and `dim K ≤ 14`; `u_W ≥ 2` gives `≤ 12`. If `u_W = 0`, then `Im M ⊂ T ⊗ 1`, `M = M_T ⊗ e_1e_1ᵀ`, `p_B(K) ⊂ B` and `dim K ≤ 10 + dim N_A`, `dim N_A = 2(k_+ + k_−)` with `k_± = dim K_T ∩ T_±`, `K_T = ker M_T ≠ T`. `dim K ≥ 15` forces `k_+ + k_− = 3`, i.e. `K_T` is split of dimension 3 (one full chirality block plus a line), so `M_T` has rank one with image the annihilator of `K_T`, which lies in a single chirality: `M = cφφᵀ`, `φ ∈ T_∓`. Conversely for such φ, `p_A = M2 ⊕ {a_− : a_−ᵀφ ∈ Cφ}` (dim 4+3) and `N_B = M3` (9): `dim K = 16`. *(W_Q, real dimensions.)* `dim K ≤ 8 + dim N_B`; `u_W ≥ 1` gives `N_B ≤ 14` and `dim K ≤ 22`. If `u_W = 0`, `dim K ≤ 20 + dim N_A`, `N_A ∈ {0,4}` (8 would force M = 0); `N_A = 4` means M is supported on one `T_∓ ⊗ 1`; rank one gives `p_A = H ⊕ {q ∈ H : qᵀφ ∈ Cφ}` with the latter of real dimension 2 (q ↦ qφ is an R-isomorphism `H → C²`), so `dim K = 6 + 18 = 24`; rank two gives `a_− ∈ H ∩ C·1 = R·1`, `dim K = 5 + 18 = 23`; `N_A = 0` gives `≤ 20`. ∎

**Remark (symmetry is essential; PROVED).** For arbitrary (non-symmetric) M the same argument gives equality for every `M = (s⊗1)(ξ⊗1)ᵀ` with `ξ ∈ T_±` and **arbitrary** `s ∈ T`; the symmetric condition collapses s onto ξ.

**Representation-theoretic content.** The bound avoids enumeration: it is the Goursat decomposition plus the orbit-type of `ker M` under the block algebra. Maximality is upper semicontinuous and invariant under `M ↦ (1⊗β)ᵀ… ` changes by invertibles of A and B (both closed under transpose and adjoint), so it is a well-defined invariant of the orbit (T780).

Implementation: `majorana-first-order-goursat-certificate` checks, for any supplied real symmetric M, the Goursat identities, the closed forms of `N_A`, `N_B`, the Segre flag and the theorem bound. TESTED on all 136 coordinate rank-one channels `e_ie_iᵀ`, `(e_i+e_j)(e_i+e_j)ᵀ` (6 Segre, all others ≤ 28/23), on rank two, the identity, a generic integer channel and a non-basis `t_−` Segre direction; INDEPENDENTLY_VERIFIED on a disjoint family by the Session 25 Fraction first-order routine. The proof (not the tests) is the certificate of the general statement.

---

## T780 — Is the Majorana selection principle derived?

1. *Existence vs nonzero term.* The rank-one symmetric forms exist on any nonzero V; a nonzero Majorana term `D_M ≠ 0` remains an input (no functional forces it). Unchanged.
2. *Rank/symmetry classes.* Under `GL(T_+)×GL(T_−)×GL(1)×GL(W)` (the units of A_C and B), complex-symmetric forms on V split by: chirality type (pure / mixed, T750.2), octonion support `(u_1, u_W)`, and rank of each block. T779 shows that `dim K_M` depends only on these orbit data and is maximal precisely on the closed orbit `{cφφᵀ : φ ∈ T_± ⊗ 1}`.
3. *Bilinear vs Hermitian.* T779 holds in both domains separately; the Hermitian equality locus is the same set of lines. Real-bilinear = intersection.
4. *Intrinsic and invariant (PROVED).* `dim K_M` is invariant under all transformations `M ↦ (α⊗β)ᵀ M (α⊗β)` with α, β invertible in A, B (conjugates K_M), integer-valued and upper semicontinuous. No coefficient, potential or target-specific functional enters.
5. *Equivalent algebraic form (PROVED via T779).* "K_M is maximal" ⇔ "Im M is a B-semi-invariant line (`(1⊗b)M = χ(b)M` for a character χ of B) and M is chirality pure". The first clause is a colour-singlet condition, the second is KO-6 purity (T750.2, PROVED). Rank one is then automatic from the singlet line being one-dimensional in `O_u` and chirality purity plus maximality.
6. *Derived or axiom?* Not derived from CCDR: nothing in the native module forces the Majorana channel to be B-semi-invariant. **Minimal additional axiom:** "the Majorana channel is invariant up to a character under the colour algebra B" (colour-singlet axiom), equivalent to first-order maximality given KO-6. Status: maximality principle **PROVED equivalent** to the colour-singlet axiom (+ KO-6 purity); the axiom itself remains an input (CONJECTURE that a native reason exists; none found).
7. *Polynomial functional.* `−dim K_M` is not polynomial; the equivalent closed condition "rank of the map `b ↦ (1⊗b)M` modulo `C·M` is zero on M3" is polynomial (vanishing of minors), but it is the singlet condition itself, so it adds no derivation.
8. *Rank one independent of maximality?* Within singlet chirality-pure channels the only alternative is rank two on `T_∓ ⊗ 1` (K = 28/23). No independent invariant selects rank one; it is maximality (equivalently, maximal residual algebra `C ⊕ C` on `T_∓`). OPEN for a native principle.

---

## T781 — Scope of the order-zero classification (T755)

**Category classified (PROVED, exact).** Objects: real representations π of `A ⊕ B` on `H = V ⊕ V̄` that are (i) block diagonal for `V ⊕ V̄`; (ii) on each block, each simple summand acts either by its **native operator** (taste blocks `M2/H` on `T_± ⊗ O_u`, `C` on `T ⊗ 1`, `M3` on `T ⊗ W`) or by zero; (iii) unital and faithful. Then each summand has four placements (V, V̄, both, none): `4⁴ = 256` exhausts the category, and the support-orthogonality argument (central idempotents of a direct-sum algebra must map to orthogonal projections) is a proof in this category. The two survivors are the J-mirror pair.

**Omitted (stated precisely, OPEN):** (a) multiplicities (a summand acting on several copies), (b) non-native embeddings (e.g. `M2` acting on `T_+ ⊗ U` for a proper `U ⊂ O_u`, or `M3` through `W̄`), (c) off-diagonal representations mixing V and V̄, (d) unitary basis changes that are not block diagonal. Basis changes that are block diagonal and preserve the native operators do not create new classes. Within (a)–(d) uniqueness of π_C up to Σ is not claimed.

**Simultaneous tests.** In the classified category, order zero, grading (taste chirality, block-diagonal), J-compatibility (`J(v,w) = (w̄, v̄)`) and faithfulness hold for both survivors; first order is the T779 analysis. **π_C is derived up to Σ within this category only.** P1 ledger: "π_C" is replaced by "native-placement axiom (ii)" + Σ.

---

## T782 — Anomaly, unimodularity and global form re-derived

**W_Q (under Q_T; PROVED_UNDER_ASSUMPTIONS).** `K*_Q = H(T_+) ⊕ C ⊕ M3(C)` where the C acts as `diag(z, z̄)` on `(t_−, t_−^⊥)` and as z on the singlet (shared). Unitary centre: phases θ (the C) and ψ (`iψ·1_3`); `H` contributes no centre. Gauge action `π_V(X) + conj(π_V̄(X))` gives, by hand, `(Q, L, u, d, ν, e) = (−ψ, −θ, θ−ψ, −θ−ψ, 0, −2θ)` — identical to the Java centre computation. Anomalies from the actual multiplicities (`Q`: 3 colours × 2 tastes, etc.): su(3)²: `2Q−u−d ≡ 0`; grav: `6Q+2L−3u−3d−ν−e ≡ 0`; su(2)²: `3Q + L = −(θ + 3ψ)`. Unimodularity: `Im tr_{V⊕V̄} π(X) = 4·tr a + 4·tr b = 4θ + 12ψ = 4(θ + 3ψ)`. **The anomaly functional and the unimodularity functional are proportional as linear forms**, so the subspaces are equal (not only of equal dimension). Ray `θ = 3, ψ = −1`: primitive `(1,−3,4,−2,0,−6)`; cubic `6·1 + 2·(−27) − 3·64 − 3·(−8) − 0 + 216 = 0`. ν is neutral for every centre element (output).

**Global kernel (newly recomputed from the derived ray).** Elements of `SU(3)×SU(2)×U(1)` acting trivially on the six sectors are central by Schur: `(ω^k, (−1)^l, e^{2πin/N})`. The conditions on the sectors give exactly 6 solutions forming a cyclic group: **Z6** (independent Fraction enumeration, `session26_controls.t782_wq`). This is a recomputation on the derived representation; T722's fixed-lattice operation is no longer the only evidence.

**W_U (PROVED_UNDER_ASSUMPTIONS).** Centre dimension 4, effective rank 3; the trivially acting central element has nonzero trace, so unimodularity is vacuous on the effective charge space and A is needed (Session 25 result re-run unchanged by `nativeHyperchargeUnimodularityCertificate(0)` in the full suite).

**Survival under T778.** W_Q results survive under Q_T; they do not follow from the global j (which gives only the vectorial su(2)). Hypercharge ray is **not** unconditional: it depends on {foliation, Q_T or W_U+A, π_C-category, colour-singlet axiom (T780)}.

---

## T783 — Higgs/Yukawa rank classification

**Fluctuation map.** Domain: Yukawa pairs `Y = (Y_l, Y_q) ∈ Hom(T_+, T_−)²`, `D_Y = Y_l ⊗ P_1 + Y_q ⊗ P_W + h.c.`; codomain: `Hom(T_+ ⊗ O_u, T_− ⊗ O_u)` (colour-diagonal). `F(Y) = span_R{P_− a[D_Y, b] P_+ : a, b ∈ π_V(K*_M) + R·1}` for the Segre channel `t_− ⊗ 1`.

**Theorem T783.1 (PROVED).** Since `K*` is a direct sum, `P_− a[D,b]P_+ = a_−(Y b_+ − b_− Y)`, and `F = span{a_− Y h}` with `a_−` in the `T_−` part and `h` in the `T_+` part.
* **W_U:** `a_− ∈ C ⊕ C` (diagonal), `h ∈ M2(C)`: `dim_R F_U = 4(ρ_1 + ρ_2)`, `ρ_k = rank_C [row_k Y_l ; row_k Y_q] ∈ {0,1,2}`. Values `{4, 8, 12, 16}` all occur; generic (open dense) 16; `ρ_k ≤ 1` is the vanishing of a 2×2 determinant.
* **W_Q:** `a_− ∈ span_R{1, I}`, `I = diag(i, −i)`, `h ∈ H`: `F_Q = YH + IYH`, a sum of two right-H-submodules of real dimension 4, so `dim_R F_Q ∈ {4, 8}`. **`dim F_Q = 4` iff `IY = Y h_0` for some `h_0 ∈ H`** (then `h_0² = −1`). Equivalently, Y is in the `SU(2)_{T_+}`-orbit of the Cartan-commuting locus (`Y_l, Y_q` both diagonal). The rank-drop locus is a real algebraic subvariety of codimension 6 in `C^8 ≅ R^16` (diagonal pairs, 8 real, plus the 2-dimensional orbit `SU(2)/U(1)`); the generic value is 8.
* **Gauge invariance.** The condition is invariant under `SU(2)_{T_+}` (`h_0 ↦ u⁻¹h_0u`) and the `T_−` torus; so **Y_C is a genuine gauge-invariant algebraic condition, not merely a coordinate choice** — but it is a closed non-generic condition, not derived. Cartan commutation is sufficient, and necessary only up to gauge.
* **Mirror.** Under Σ (`J π_C J⁻¹`) the same computation runs on V̄ with conjugate data; dimensions are identical.
* **Independence of the two W_U doublets.** In W_U the two rows give independent `M2(C)`-modules (`ρ_1`, `ρ_2`); they merge only on the determinant locus. A single doublet is selected natively in neither W_U nor W_Q; in W_Q it needs Y_C (up to gauge).
Yukawa coefficients remain free inputs.

Implementation: `higgs-yukawa-fluctuation-rank-certificate` computes `F` exactly on the 16×16 module and compares with both closed forms (`4(ρ_1+ρ_2)` and the linear `h_0` system). TESTED (generic, aligned, the W_U value 12, complex blocks, the gauge-rotated Cartan locus giving 4 although Y is not Cartan-commuting); INDEPENDENTLY_VERIFIED by the reduced 2×2 model in `session26_controls.t783_reduced` (different route).

---

## T784 — Multi-fibre generation mechanisms (partial)

**Theorem T784.1 (local systems; PROVED).** Let K triangulate `Σ × S¹` and let `ℒ` be a flat bundle of rank r (holonomy representation ρ of `π_1`). Kähler–Dirac zero modes with values in ℒ are `H^*(K; ℒ)`. For `Σ` simply connected (`S³`): `H^p = H^*(S³) ⊗ H^*(S¹; ρ(γ))`, multiplicities `(k, k, 0, k, k)` with `k = dim ker(ρ(γ) − 1)`. A multiplicity 3 occurs iff the holonomy is chosen with a three-dimensional fixed space — an inserted datum. For `Σ = L(3,1)` (free `C3` quotient of `S³`), `H^1(L(3,1); R) = 0`: Betti numbers `(1,1,0,1,1)` for `L(3,1) × S¹`; real twisted cohomology by a nontrivial character of `C3` vanishes. **NO_GO (scoped):** free `C3` actions on the spatial `S³` and flat twists do not produce a native threefold multiplicity; any 3 comes from a chosen rank or holonomy. Gluing/refinement-stable multiplicities remain cohomological and hence topological. Other mechanisms (holonomy of the native spin/taste/octonion bundle, triality on decorated complexes) OPEN.

---

## T785 — Simplicial overlap and chiral index (structural theorem)

**Theorem T785.1 (PROVED).** Let K be any finite simplicial complex with any positive inner product on cochains (e.g. induced from T749's `G_n`/`P_n` on vertex fibres; a global inner product is any positive one — Hodge theory needs no compatibility), γ = `(−1)^deg`, and let D be any self-adjoint operator anticommuting with γ (the KD operator `d+δ`, or a gauge-covariant `d_A + d_A^*`). Let W be Hermitian, commuting with γ **and with D** (e.g. `W = f(D²)`), and m real with `m − W > 0` on `ker D` (e.g. `f(0) = 0`, m > 0); put `H = γ(iD + W − m)`. Then H is Hermitian and invertible, `D_ov = 1 + γ ε(H)` satisfies the Ginsparg–Wilson relation `γD_ov + D_ovγ = D_ov γ D_ov`, and `ind D_ov = tr(γ|_{ker D}) = χ(K)`, independent of the gauge background.

*Proof.* `(γ(iD − m'))* = (−iD − m')γ = γ(iD − m')` for γ-even `m' = m − W`. On `ker D`, `H = −(m − W)γ` with `m − W > 0` there, contributing `Tr ε = −tr γ|_{ker D}`. On each pair `(v, γv)` with `Dv = λv ≠ 0`, H has the off-diagonal form `[[0, −iλ−μ],[iλ−μ, 0]]` (μ = m − W(λ²) real), trace 0, determinant `−(λ² + μ²) < 0`: eigenvalues of opposite sign, `Tr ε = 0`. So `Tr ε(H) = −χ_γ`, and `ind = (1/2)(Tr γ − Tr ε(H)) = tr γ|_{ker D} = Σ(−1)^p b_p = χ(K)`. ∎

**Consequences.** For CDT `Σ × S¹`, every Wilson-free (or `W = f(D²)`) native overlap has index 0 in every gauge background. A background-dependent index (as on hypercubic lattices) requires a γ-even Wilson term **not commuting with D**; the hypercubic one (`(r/2)Σ∇*∇` against `γ_μ∇_μ`) is of that type. A native simplicial replacement, its locality and the mirror question remain OPEN. T753's zero-index theorem is thereby extended to this whole overlap class; it is **not** extended to overlaps with non-commuting Wilson terms. Topological index ≠ mirror-freeness (unchanged).

---

## T786 — c = 1 overlap inequality

Not advanced beyond Session 25. Exact restatement: on hypercubic 2D/4D U(1)/SU(2) fields with `H² = 1 + ΣP` (T716.1), the conjecture is `−λ_min(ΣP) ≤ ε = max_p ‖1 − U_p‖`; it has content only for `ε < 1` (since `ΣP ≥ −1`). Status CONJECTURE; no new counterexample search was run (random search is not the method; no certified counterexample exists).

---

## T787 — P1 integration after the T778 correction

Coherent carrier: `H = V ⊕ V̄`, `V = T ⊗_C O_u` from the CDT vertex fibre (T733), J of T735, grading `Γ = ω_R ⊗ L_u` (T733/T778), operator family `D_M + D_Y`.

| input | Session 26 status |
|---|---|
| H2 | content-free (T751), unchanged |
| W | W_U PROVED_UNDER_ASSUMPTIONS (foliation); **W_Q only under Q_T** (taste-factor form). Global-j W_Q REFUTED (T778) |
| Majorana channel | KO-6 purity PROVED; maximality ⇔ colour-singlet axiom (T779/T780, PROVED equivalence); axiom is an input |
| π_C | derived up to Σ **within the native-placement category** (T781) |
| A / U | W_Q: anomaly ≡ unimodularity as linear functionals (T782, PROVED); W_U: A needed |
| global form | Z6 recomputed from the derived ray (T782) |
| Higgs | W_U: `dim F = 4(ρ_1+ρ_2)`; W_Q: 8 generic, 4 iff Y in the SU(2)-orbit of the Cartan locus (T783). One doublet needs W_Q(Q_T) + Y_C |
| N = 3 | NO_GO at scope (T741, T752, T784.1) |
| index | NO_GO for native gradings and for all overlaps with D-commuting Wilson term (T753, T785.1) |

Minimal assumption set for the conditional one-generation algebra on P1: {CDT foliation (native datum), Q_T (or W_U + A), native-placement category + Σ, colour-singlet axiom (+ nonzero D_M), Y_C (single Higgs only)}. No SM representation, hypercharge or generation number is an input of any operation; the Segre channel enters T756 as the output of T779 under the colour-singlet axiom. **P1 status: conditional partial derivation; not complete.** No N-gate is promoted (definitions unchanged; generation and index blockers remain).

---

## P4 — T788: what the Session 25 "module axiom" actually is

**Module notions distinguished.** For the nonassociative Dixon algebra D: (i) derivations `Der(D)`; (ii) automorphisms; (iii) left/right multiplications `L_x, R_x`; (iv) representations of an *external* Lie algebra g on a vector space; (v) Eilenberg D-bimodules (split null extension `D ⊕ M` in the variety of D); (vi) nucleus modules; (vii) "g acts on D as a g-module algebra" ⇔ g acts by derivations. The coefficientwise `su(3)_u` action is of type (iv) on the underlying space of D. It is a derivation only on `su(3)_u ∩ so(4)_α` (dim 3 for α-odd u; T759 lift-defect formula, unchanged). It is not a D-bimodule structure (it is a Lie algebra action, not an action of D) and not type (vii) beyond those 3 generators.

**Theorem T788.1 (EXACT_FINITE on the actual `RationalDixonZ2`, all α-odd units u = 4..7; PROVED structure).** The Session 25 axiom ("commute with `R_u`, `R_U`, i, κ, `L_H`, `R_H`") is the condition of lying in the commutant 𝒞 of these operators. On the 128-dimensional carrier: `L_H, R_H, i, κ` act as `1 ⊗ a` on the (quaternion, complex-part) factor and generate `M8(R)` there; `R_u, R_U` and colour act as `y ⊗ 1` on the (Z2-block, octonion) factor. By the double commutant theorem 𝒞 = `{y ⊗ 1 : y ∈ comm(r_u, r_U)}`. Exactly: `r_u² = −1`, `r_U² = +1`, `r_u r_U = −r_U r_u`, so `⟨r_u, r_U⟩ ≅ M2(R)` (dim 4) and **𝒞 ≅ M8(R)** (dim 64, centre R). The Z2-grading-preserving part has dim 32. Coefficientwise colour lies in 𝒞 with real type `2·1 ⊕ [3]` on `R^8` (4 fixed vectors on `R^16`), centraliser dim 6 (`M2(R) ⊕ C`).

**Corollary T788.2 (classification and uniqueness; PROVED).** Axiom-compatible su(3) actions are Lie homomorphisms `su(3) → gl(8, R) = Lie(𝒞^×)`, i.e. real 8-dimensional representations up to `𝒞^×`-conjugacy: exactly three classes — trivial, `2·1 ⊕ [3]_R` (the coefficientwise class) and the adjoint 8. **The coefficientwise extension is unique up to conjugation in 𝒞^× among nontrivial non-adjoint actions** (finite-dimensional real representations of a semisimple Lie algebra are determined by their character; Whitehead/Weyl). The adjoint class is a genuinely different axiom-compatible action. The axiom is therefore sufficient to define a representation category (real 𝒞-modules), but it is much weaker than a D-bimodule condition: it fixes nothing about the product beyond the listed operators.

Finite Dixon only; the Hahn completion (T790) is not claimed. Implementation: `dixon-module-axiom-commutant-certificate` (TwoTierFlow; TESTED for u = 7, all four units computed in development).

## T789, T790 (P4) — not advanced this session

The real structure/order-zero/first-order checks on `Λ ⊗ D` and the Hahn completion remain OPEN. Note for T789: T778 shows that the octonion-conjugation trick fails on the colour triplet of the DA/O carrier; no analogous claim is made for the Dixon carrier.

## P2, P3, P5, P6 (T791–T794) — not advanced this session

Statuses carried from Session 25 (T762 order-form signatures are examples, not a universal CST no-go; T764's (8,8) spin space is algebraic, not a CFS minimiser). T780's colour-singlet reduction and T779's bound are internal DA/O algebra facts and would apply to P2/P3 only after a native carrier with the same `T ⊗ O_u` structure is constructed (no transfer made).

## Foundation and construction swaps (T795–T816)

Not advanced except: **T811 (SSM → LGT/overlap):** by T785.1 a module-to-link map feeding a Wilson-free (or D-commuting Wilson) KD overlap carries index χ(K) only; a nonzero background index needs extra non-commuting data. All other edge statuses are carried unchanged (6 foundation, 16 construction edges; see `TASK778_PLUS_SUBSTITUTION_GRAPH.json`).

## T817 — Integration note

New common facts: none transferred across DA/O and Two-Tier. T785.1 is foundation-geometric (any finite complex) and applies to P1 and P4 identically as a CDT statement. T778–T783 are DA/O-only; T788 is Two-Tier-only. The most promising alternative if P1 stalls on Q_T remains W_U (no j needed), at the cost of keeping A as an input.
