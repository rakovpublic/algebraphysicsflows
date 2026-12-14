# Session 57 — T1361–T1390 — P1 (CDT–DA/O) derivation campaign: mathematical results

**Input:** `2f7d8f01533ddec4b522aac53fab366543f9313a` (tree `e6a2214cf0f8ea0936a8d5c57a7a584f27863ca9`, parent `194fb3f`), branch `ccdr-derivation-audit`.
**Scope:** P1 only. P2–P6 unchanged, independent, OPEN.
**Bottom line:** **SM NOT_DERIVED. 0/36 gates.** P1 stays OPEN. This session closes several *algebraic* nodes, all exact. The physical gates are not closed, because the bridge (scalar field), the hypercharge ray, the generations, BV, N and the RVM/KK action remain open.

Notation. Carrier: `CDTGluedCarrier.Four` (n = 32, real). Colour generators `col` (8). `J`, grading `Γ`, native Dirac `D0`. Weak span `W = (e1, e2, e3)`. Isotype projectors `P_s` (colour singlet, "leptonic") and `P_t` (colour triplet, "quark"). Sector projectors `π±`, `π3`, `π4`. Invariant form `h`. Native swap `S`. `T3R = J(π3 − π4)`. A = Comm(col, J, Γ, D0). **k** = h‑skew part of A. sym(X) = X + D0 X D0. All statements are over Q unless stated otherwise.

Implementation: `groupimp/src/main/java/mathematics/topology/Session57P1Derivation.java`. Registrations: `algebra/concrete/CCDRFinitePathSession57Operations.java`, prefix `CCDRFinitePath.`. Typed flows: `algebraflow/imp/DAOModuleFlow` (7 methods). Tests: `Task1361PlusSession57Test` (7 tests). Independent controls: `tools/session57/test_task1361_plus_independent.py`, which reads raw generator dumps in `docs/audit/evidence/session57/dumps/` and never reads a Java result row.

---

## Phase A — baseline and audit

### T1361 Baseline (PROVEN_AND_IMPLEMENTED, provenance record)
- Live `ls-remote` and fetch: `ccdr-derivation-audit` = `2f7d8f0`. There are no commits after Session56.
- Commit metadata: author and committer `Your Name <you@example.com>`, 2026‑12‑14T14:36:42+02:00, message `upd`, unsigned (`%G? = N`).
- GitHub: combined status `pending` with 0 statuses, 0 check runs, and no `.github/workflows`. Status: **CI_NOT_RUN**.
- The remote has other heads (e.g. `master` 2dda921), which this session did not touch.
- Source manifest: `docs/audit/evidence/session57/TASK1361_PLUS_SOURCE_MANIFEST.json`.

### T1362 Session56 evidence integrity (PROVEN_AND_IMPLEMENTED for the finding; the missing evidence is NOT reconstructed by invention)
- `git log --all -- docs/audit/evidence/session56` and `-- TASK1331_PLUS_SOURCE_MANIFEST.json` return nothing. No tree reachable from any ref contains these paths, and no `SESSION56_REPORT*` exists.
- They are nonetheless referenced by `TASK1331_PLUS_TASK_RECORDS.json`, `docs/audit/TASK1331_PLUS_VERIFICATION_SUMMARY.json` (log path `docs/audit/evidence/session56/logs/maven_targeted_final.txt`) and `docs/audit/TASK1331_PLUS_RESULT_REGISTRY.json`.
- Classification. **Never committed.** Whether they existed in an uncommitted working tree cannot be decided from Git. Options (1) and (3) of the task are indistinguishable from the repository alone. Option (4), "another path", was ruled out by searching for the filenames across the whole history.
- Reconstruction. The Session56 targeted gate was **re-run on the Session56 sources** as part of the Session57 targeted command: ConcreteAlgebrasTest 10, Task1342 3, Task1333 6, Task1301 14 = **33 tests, 0 failures**, matching the claim. The new log is `evidence/session57/logs/targeted_s57.log`.
- Additional finding. `Task1333ExactJetAdversarialTest` runs 6 tests in 0.003 s. This is consistent with tiny exact cases but is noted.
- Additional finding. `tools/task1331_plus_session56_controls.py` takes the structure constants (2, 2, 24) and the Clifford squares (1, 12, 1, 12) as **inputs**, so it does not independently reproduce them. Session57's controls recompute both from raw generators (T1364).
- Register: `docs/audit/evidence/session57/SESSION56_EVIDENCE_INTEGRITY.json`.

### T1363 Maven (see `TASK1361_PLUS_VERIFICATION_SUMMARY.json`)
- Toolchain: Temurin JDK 17.0.21.1 and Apache Maven 3.9.11, offline with a populated `~/.m2`.
- Targeted run (working tree): **40 tests, 0 failures/errors/skips** (33 Session56 + 7 new).
- Full `clean verify`, baseline and final: counts are recorded in the verification summary.
- A first baseline attempt was killed by a sandbox restart. Its partial log is kept as `baseline_full_verify_ATTEMPT1_KILLED.log` and is not counted.

### T1364 Independent reconstruction (PROVEN_COMPUTER_ASSISTED; Python exact, from raw generators)
| quantity | Session56 claim | Session57 independent |
|---|---|---|
| dim Comm(C), (C,J), (C,J,Γ), (C,J,Γ,D0) | 96/64/32/16 | **96/64/32/16** |
| dim k (h‑skew) | 8 | **8**; centre 2, derived 6, trace form negative definite |
| simple ideals | two 3‑dim | **two su(2)**, constants (2, 2, 24) recomputed |
| J² | −12·1 | **−12·1** |
| weak span / closure | 3 | **3**; commutes with C, J, Γ; does **not** commute with D0 |
| Higgs Clifford | F_sa = 4, squares 1,12,1,12 | **4**, q ≅ ⟨1,12,1,12⟩, classes [1,3,1,3], positive definite |
| centre of A | — | **4** (= span{P_s, P_t, JP_s, JP_t}) |

Discrepancy register: there is no numerical discrepancy. There is a methodological defect: the Session56 controls were not independent (T1362).

### T1365 Parameter domain (PROVEN_COMPUTER_ASSISTED on the scanned domain; scoped)
- Admissible domain: faces f ∈ {0..44} and α ∈ Q_{>0} with det g_E(σ) and det g_E(τ) both rational squares (the carrier is defined over Q only then). At α = 3/4, **29 of 45 faces** are admissible. The other 16 need Q(√6): the type‑changing faces, as in Session46.
- The `nativeScalarFieldTheorem` check was run independently on **216 distinct admissible carriers**: 29 faces at α = 3/4, plus 17 faces at each of 11 further admissible α ∈ {1/6, 3/2, 7/2, 7/16, 19/2, 19/4, 27/2, 29/12, 31/4, 31/16, 37/6}. Causal-type pairs found: (2,3) 117, (3,3) 52, (2,2) 52, (1,1) 12, (4,4) 12. **Failures: 0.**
- On types 1/4 the class of −J² is **2** (J² = −18 on f16–18, −9/8 on f12–14). Session56's "J² = −12" is therefore **face/type specific**, not general.
- **Commutant chain over a 40‑carrier sample** (Python exact, all 29 admissible faces at α = 3/4 plus face 5 at 11 further α):
  - Comm(C), Comm(C,J), Comm(C,J,Γ), Comm(C,J,Γ,D0) = 96/64/32/16 and centre(A) = 4 on **all 40**.
  - **Rank jump.** On the 31 **equal-type** carriers (σ, τ of the same causal type), k = 8 = su(2)_s ⊕ su(2)_t ⊕ u(1)², and the explicit basis spans k.
  - On the 9 **mixed-type** carriers (types 2|3: faces 4, 6, 7, 19, 20, 21, 30, 38, 43), **k = 4 is abelian** (centre 4, derived 0). There sym(e_i P) are not h‑skew and the D0‑compatible compact su(2) ideals are absent. skew Comm(C,J,Γ) is still 16 (centre 4, derived 12); Java `compact-commutant-decomposition` at face 19 agrees (`logs/s57run_f19.txt`).
  - Structure constant: on all 31 equal-type carriers [X3,X1] = **−2γ_σ** X2, e.g. 24, 36, 9/4, 32/3, 363/2. So the third constant is the Cayley–Dickson parameter again.
  - **Scope.** Every Session56/57 statement about k, the weak family, the Higgs orbit and the anomaly plane is proved on face 5 (equal type) and holds on equal-type faces where sampled. It does **not** hold on mixed-type faces. Commutant dimensions on the other 176 carriers of the 216 set and a general proof are OPEN.

---

## Phase B — native scalar field, commutant, weak selection

### T1366 Theorem (the Q(√3) connection) — PROVEN_AND_IMPLEMENTED (+ independent)
Let γ_σ be the Cayley–Dickson parameter of the native O_ε on simplex σ.
1. **J² = γ_σ · 1** on the whole carrier.
2. Closed form, derived independently in SymPy from the simplex Gram matrix. With the canonical time covector τ and n = G⁻¹τ:
   G(n,n) = −12/(12α+7) for causal types 2, 3 and −8/(8α+3) for types 1, 4.
   det g_E = (12α+7)/16 and (8α+3)/16 respectively.
   γ_σ lies in the same square class as G(n,n).
3. **Corollary.** Admissibility (det g_E a square) forces class(−γ) = class(12α+7)·… = **3** for types 2, 3 and **2** for types 1, 4, **for every admissible α**. Hence the "√3" of J/(2√3), the Q(√3) of the Session54 bridge on types 2, 3, and the square class of the causal type are **one and the same invariant**: the norm of the time normal. This is a proof, not a coincidence.
4. **Native field.** The centre of A is K·P_s ⊕ K·P_t with K = Q(J) = Q(√γ), an imaginary quadratic field (Q(√−3) on types 2, 3). Minimal polynomial of J on each isotype: x² − γ.
5. **Bridge.** K contains neither √−1 nor √(−γ) = √3. So the Q‑rational bridge obstruction (class(D·(−γ)) ≠ 1) is **not** removed by any native central scalar extension. It disappears only after adjoining √(−γ) externally.
   Status: **NO_GO (scoped)** for removing the bridge with the native centre field. It is **CONDITIONAL** over Q(√(−γ)).
   Falsifier: a native central element whose square has class −γ, or class(D·(−γ)) = 1 at some admissible (f, α).

### T1367 Rational complex structures — PROVEN_AND_IMPLEMENTED
- Every element of k is z + y_s + y_t, with z central (a·JP_s + b·JP_t) and y in the su(2) ideals.
- Since z·y is self-adjoint and h‑skewness is required, I² = −1 forces z·y = 0.
- The **rational complex structures in k** are therefore exactly y_s + y_t with each y ∈ su(2)_Q satisfying q(y) = 12x1² + x2² + 12x3² = 1 (q = −y² in the basis e1, e2, e3, an Ad‑invariant form).
- **Central** solutions: (aJP_s + bJP_t)² = γ(a²P_s + b²P_t) = −1 requires −1/γ to be a rational square. It is not (class 3 or 2), so **no rational central complex structure exists**. This is the obstruction.
- Witness: I = sym(e2) = e2 + D0 e2 D0 satisfies I² = −1 on all 32 dimensions, lies in A and is h‑skew. However it does **not** commute with the weak span or with k.
- No candidate is canonical. Over R, Ad(exp k) ≅ SO(3) × SO(3) acts transitively on the product of the two level sets q = 1, and no point is fixed. Over Q the solution set is the product of the rational points of these two ellipsoids (non-empty, e.g. y = e2).
- Status: classification **PROVEN_AND_IMPLEMENTED**. Canonical selection: **NO_GO (scoped to k)**.
- Relation to the 16‑dim `DAOColorU1Centralizer` J (J² = −1): that operator lives on a different carrier (the historical Dixon 16‑block). No structure-preserving map was constructed, so the symbols are **not** identified (OPEN).

### T1368 Explicit compact commutant — PROVEN_AND_IMPLEMENTED on face 5; PROVEN_COMPUTER_ASSISTED on the 31 sampled equal-type carriers (+ independent)
- **k = su(2)_s ⊕ su(2)_t ⊕ u(1)_s ⊕ u(1)_t** with explicit rational basis X_i^s = sym(e_i P_s), X_i^t = sym(e_i P_t), JP_s, JP_t. The span is 8 and equals k.
- Brackets: [X1,X2] = 2X3, [X2,X3] = 2X1, [X3,X1] = −2γ_σ X2 (= 24 at face 5, α = 3/4), identical for s and t. Valid on equal-type faces; on mixed-type faces k is abelian (T1365). Cross brackets vanish. JP_s and JP_t are central. Both triples have negative-definite trace forms (compact).
- The two su(2) ideals are abstractly isomorphic but **natively distinguished**: support rank 8 vs 24, and the colour Casimir on the support is 0 vs 4/9. No native symmetry exchanges them.
- Action on the carrier (block real ranks): q+ 12, l+ 4, q−σ 6, q−τ 6, l−σ 2, l−τ 2.
- The weak span acts only on π+ (zero on π−). It has normalised Casimir −3/4 there, i.e. four real‑4 doublets, and it is **diagonal**: e_i = e_iP_s + e_iP_t on π+.
- skew Comm(C, J, Γ) has dimension 16, centre 4, derived 12, negative definite: u(2)⁴‑type, the left–right candidate (Java and Python).

### T1369 Inter-isotype Hom — PROVEN_AND_IMPLEMENTED (+ independent)
dim Hom(M_s+, M_t+), with M_s+ real rank 4 and M_t+ real rank 12:

| constraint | none | J | colour | colour+J | weak | weak+J |
|---|---|---|---|---|---|---|
| dim | 48 | 24 | **0** | **0** | 12 | 6 |

End_{C,J,weak}(M_s+) = 2 (= K).
**Theorem.** There is no nonzero colour-equivariant intertwiner between the isotypes, so the "both-isotype identification" used by the weak family is **not** a native module map. Weak+J intertwiners form a 6‑dim space (K‑dimension 3, the colour multiplicity), so there is a family and no canonical isometry. **NO_GO (scoped)** for a canonical identification.

### T1370/T1371 Weak family = one inner orbit — PROVEN_AND_IMPLEMENTED (+ independent; all t)
- K = sym(e2 P_t) ∈ k, K² = −P_K with P_K idempotent.
- U(t) = 1 + tK is invertible with U⁻¹ = 1 − P_K + (1 − tK)P_K/(1+t²), and **Ad U(t) e_i = g_{−t},i** exactly, where g_t is the Session56 graph with rotation R(t). For the proof for all t: (1+t²)·(both sides) are matrix polynomials of degree ≤ 2 in t, and they agree at 5 rational points (Python). Java checks t = 1/2, −3, 2/3, 0, ∞.
- **Correction.** The member t = ∞ (R = diag(−1, 1, −1), U = K + 1 − P_K) belongs to the family but is missing from the Session56 parametrisation.
- All invariants Tr(g_i g_j), Tr(D0 g_i D0 g_j), Tr(J g_i g_j) and Tr(h⁻¹ g_iᵀ h g_j) are constant along the family.
- **Theorem (T1371).** Every member is conjugate to the native weak span by an element of exp(k), which commutes with colour, J, Γ, D0 and h. Any selection functional built from (carrier, D0, Γ, h, colour, J, K) is therefore constant on the family.
  - The weak su(2) is **unique up to native automorphism**: PROVEN_AND_IMPLEMENTED.
  - Selecting a **point** of the family is **impossible** (NO_GO) and also physically void, since the points are gauge-equivalent.
  - The premise "the weak contains the diagonal / O‑linear gluing generator" (node 23) is still supplied by the construction, so the weak factor node stays CONDITIONAL.
  - Over R the graph algebras containing X = e2 form an SO(2) circle; over Q they are t ∈ Q ∪ {∞}.

### T1372 Weak representation — PROVEN_AND_IMPLEMENTED (blind comparison afterwards)
- Weak acts on π+ only (16 real): four real‑4 doublets, i.e. the complex doublets (3,2) ⊕ (1,2) under colour × weak. π− (16 real) is weak-singlet: (3,1) ⊕ (3,1) ⊕ (1,1) ⊕ (1,1), splitting σ/τ.
- π± are exactly the Γ = ±1 eigenspaces (Γπ+ = π+, checked exactly), and D0 anticommutes with Γ and exchanges π+ and π−. The weak action is therefore **chiral with respect to the native internal grading Γ**: doublets are Γ = +1 and singlets are Γ = −1.
- **Blind comparison:** one SM family with ν_R. Reading Γ as 4D chirality (L/R) needs the KK identity together with the Pythagorean H (node 29), which is CONDITIONAL.

---

## Phase C — gauge algebra, colour, hypercharge, OP20

### T1373 Gauge algebra — PARTIALLY_PROVEN
- The D0‑commuting compact algebra k is **vector-like**: su(2)_s ⊕ su(2)_t act within isotypes and commute with D0.
- The largest compact algebra commuting with colour, J and Γ (not D0) is skew Comm(C, J, Γ), of dimension 16 (u(2)⁴‑type, centre 4, derived 12).
- Colour su(3) (8) commutes with everything in it. The **SM-like candidate** is g_A = su(3) ⊕ su(2)_w ⊕ span(T3R, B−L), of dimension 13. Its 13 generators are linearly independent as operators on the 32‑dim carrier, so the representation is faithful at the Lie-algebra level (span 13, checked exactly).
- Global group: the centre of the candidate acts on blocks through characters of J (T1375). The discrete kernel is identified with the Session52 Z6 *conditionally* on the hypercharge ray, so it is not re-derived.
- Whether the physical gauge algebra is g_A or the full 16 + 8 is not decided natively: **OPEN**.

### T1374 Colour — PROVEN_AND_IMPLEMENTED (+ independent)
- Colour dimension 8, Killing form negative definite.
- Normalisation declared: Killing Casimir = **4/9** on P_t, 0 on P_s. Tr_M(XY) = **(4/3)·Killing(X,Y)**.
- With the Killing normalisation, C₂(adj) = 1 and C₂ = 4/9 identify P_t as fundamental ⊕ antifundamental (the J‑complexification): q+ = 3·2 complex, plus the singlets on P_s.
- Casimir with respect to Tr_M: C_{Tr_M} = (3/4)·C_K = 1/3 on P_t. The historical "2/3" figure (Session52, trace form on a different 16‑dim block) was **not** re-derived here and must not be compared without the block's own trace normalisation. Cross-check: Tr_M/Killing = 4/3 = (4 complex fundamentals × 2 real)/(2N = 6), consistent with 4 copies of the fundamental in P_t.

### T1375 Central torus and B−L — PROVEN_AND_IMPLEMENTED
- The central torus of k is span(JP_s, JP_t), with characters given by J on each isotype.
- Linear anomaly conditions (colour², weak², gravitational) on aJP_t + bJP_s give a **unique** ray b/a = −3, i.e. **B−L = J(P_t/3 − P_s)**. Its cubic anomaly vanishes.
- B−L is central in k, commutes with D0 and is S‑even.
- T3R = J(π3 − π4) is not in k: it does not commute with D0, and it is S‑odd.

### T1376/T1377 Hypercharge ray — NO_GO (scoped)
- The whole plane span(T3R, B−L) is anomaly-free. The cubic Tr(ΓJ Y³) vanishes **identically** (all 4 coefficients are 0).
- The right-neutral rays Y = T3R + c·B−L are c = +1 (l−σ neutral) and c = −1 (l−τ neutral). They are **exchanged by S**, since S T3R S⁻¹ = −T3R and S B−L S⁻¹ = B−L.
- Candidates beyond the OP20 trace algebra, evaluated on this carrier:
  - (i) internal Clifford volume Γ: S‑even.
  - (ii) KO / real-structure data: S‑commuting (Session53).
  - (iii) D0 and the fluctuation space: S‑even.
  - (iv) the native scalar field K: S‑even, since S commutes with P_s, P_t and J. Γ and D0 also commute with S (all checked exactly).
  - Hochschild orientation, holonomy, η and derived non-product couplings were not constructed natively: OPEN.
- So no native S‑odd datum was found. The hypercharge ray stays **NO_GO (scoped to the listed candidate classes)**, and Session54's all-orders OP20 theorem stands.

---

## Phase D — chirality, generations, consistency

### T1378 Internal chirality — BLOCKED_WITH_EXACT_REASON
The internal grading Γ exists natively. Identifying it with 4D chirality needs the KK identity D² = D_M² + D_F² + X with {Γ, D} = 0, which is known (Session54), plus the Pythagorean H (node 29), which is CONDITIONAL. No native internal fibre geometry with a derived Dirac operator exists in P1. The blocker is node 25 (fibre freezing; NO_GO for Λ ≥ 0, Session53).

### T1379 Generations — NO_GO (scoped)
- The carrier contains exactly one family: End_{C,J,weak}(M_s+) = K, of rank 1 over K.
- All native indices computed so far (Hopf flux unit index, equivariant zero-flux index |·| ≤ 1, centroid scalar) give 1 or 0.
- Exactly three is **not** derived. The obstruction is that no native order‑3 datum exists: no free Z3 action, and the centroid Ω acts as a scalar (Session53).

### T1380 Anomalies — PROVEN_AND_IMPLEMENTED (+ independent)
On g_A (13 generators) the anomaly tensor d(X,Y,Z) = Tr(ΓJ X{Y,Z}) vanishes on all **1183** ordered triples. Also:
- gravitational Tr(ΓJ X) = 0 for all 13;
- colour³ = 0;
- Witten parity even (4 doublets);
- the cubic on span(T3R, B−L) vanishes identically.

Anomaly cancellation therefore follows **automatically** for one family and every ray in the plane. It imposes **no** restriction and so cannot select hypercharge.

### T1381–T1383 Higgs / EWSB / Yukawa — CONDITIONAL (on the truncated spectral potential V(ρ) and on A_n = H_w ⊕ C_R)
- g_A acts on F_sa by commutators, preserving F_sa and the Clifford form q (it acts by q‑isometries).
- The orbit of D0 has **dimension 3** = dim F_sa − 1. Hence **the minimum ellipsoid {ρ = ρ*} is a single gauge orbit**: the degeneracy is pure gauge and there is no physical moduli space.
- Stabiliser: span(e1 + T3R), a single u(1). Breaking pattern: su(2)_w ⊕ u(1)_{T3R} → u(1). There are no nonzero g_A‑fixed vectors.
- Hessian rank 1 (radial), 3 flat directions = 3 broken generators (Goldstone count).
- Including B−L: the unbroken rank in span(weak, T3R, B−L) is **2**. This leaves an extra massless U(1) unless B−L is broken by something absent from the native data.
- **Correction:** Session54's statement that "the vacuum ellipsoid contains the unbroken point" is withdrawn. D0 ∈ F_sa itself breaks su(2) ⊕ u(1)_{T3R}, and so does every point of the ellipsoid.
- **Yukawa (T1383):** every D ∈ F_sa has D² = ρ·1, so all fermion masses are **degenerate**. There is no hierarchy, one family, no mixing and no CP phase. Higher-order spectral terms are functions of D² = ρ·1 and cannot lift this on F_sa. Status: PROVEN_AND_IMPLEMENTED as a statement about F_sa. A physical mass hierarchy: NO_GO (scoped).

### T1384 BRST/BV — PARTIALLY_PROVEN
Anomaly coefficients on the derived algebra are zero (T1380), so no obstruction arises at ghost number 1 from the cubic term. Jet-space H^{1,4}(s|d) with antifield dependence for the 13‑dim algebra was not computed: **BLOCKED_WITH_EXACT_REASON** (no jet-complex engine for non-abelian antifields in the framework, Session53/54 B‑list).

---

## Phase E — compactification, RVM, couplings, N

- **T1385 KK spectrum:** BLOCKED_WITH_EXACT_REASON. No native internal geometry: an internal sphere or Berger metric would be supplied, not derived. The fibre is not frozen (Session53 NO_GO for Λ ≥ 0).
- **T1386 common CCDR–RVM–KK action:** OPEN. Its components exist separately (Session49–53) with supplied coefficients. A single native action was not constructed.
- **T1387 couplings:** the gauge kinetic normalisation follows from Tr_M on the carrier: Tr_M|colour = (4/3)·Killing, and the weak and T3R traces from the same Tr_M.
  - The coupling ratio g₃ = g₂ holds under the *product spectral action* (CONDITIONAL on node 29), as in Session53.
  - One-family β coefficients follow from the derived rep and the single Higgs orbit. They are **one-family only**, since three families are not derived: CONDITIONAL.
- **T1388 N:** BLOCKED_WITH_EXACT_REASON. N = 2π²R_c³/ℓ³ has no native ℓ, and P1 has no continuum limit (Session53: N is a continuum-limit variable).

---

## Phase F — graph and gates

### T1389 P1 graph (PROVEN_AND_IMPLEMENTED, `p1-derivation-graph-57`)
- 37 nodes (Session54's 30 plus 7 new) and 66 edges, conjunctive semantics, acyclic.
- Status counts: derived 12, conditional 13, no-go 7, blocked/open 5.
- New nodes and statuses:
  - 30 native scalar field: derived.
  - 31 commutant decomposition: derived.
  - 32 weak uniqueness up to automorphism: derived.
  - 33 Higgs vacuum orbit: conditional.
  - 34 B−L and anomaly plane: derived.
  - 35 hypercharge mixing c: NO_GO (scoped).
  - 36 mass degeneracy: derived.
- Minimum unresolved vertex cut: **6** = {BRST/BV, Higgs, Yukawa/flavour, gauge couplings, slice size N, RVM/KK matching}. Non-derived ancestors of the 4D action: **24**, of which **7 are NO_GO**.
- **Bottleneck:** node 2 (CDT–DA/O bridge), with 21 non-derived descendants. Closed nodes: 5. The derived nodes 31, 32 and 34 are **not closed**, because they descend from the bridge NO_GO.
- 36-gate table: `TASK1361_PLUS_PROOF_DEPENDENCIES.json`. **0/36 passed.**

### T1390 Integrated P1 effective theory (what is actually derived)
- **Derived** (exact, on the native carrier). The scalar-field theorem holds on every admissible (f, α). Everything else is proved on face 5, α = 3/4 and holds on the sampled equal-type faces, but **not** on mixed-type faces:
  - the scalar field K = Q(√γ) and its class rule;
  - k = su(2)² ⊕ u(1)² with explicit basis;
  - colour fundamental + singlet content;
  - the weak span, unique up to native automorphism;
  - one family's colour×weak content (3,2)+(1,2)+2(3,1)+2(1,1) (blind comparison: SM + ν_R);
  - B−L;
  - the anomaly-free plane (all anomalies vanish);
  - the Higgs field space F_sa = 4 with Clifford norm;
  - mass degeneracy.
- **Conditional:**
  - the 4D chirality identification (node 29);
  - the Higgs vacuum being a single orbit with u(1) stabiliser (truncated potential);
  - couplings and β coefficients (product spectral action, one family);
  - the bridge over Q(√(−γ)).
- **Numerical:** none new.
- **Falsified or corrected:**
  - k = su(2)² ⊕ u(1)² is **not** a property of P1 in general: mixed-type faces have abelian k = u(1)⁴ (F57‑6);
  - "vacuum contains the unbroken point" (S54);
  - "J² = −12" as a general statement (only types 2, 3 have class 3, with face-dependent values);
  - incomplete family parametrisation (t = ∞);
  - non-independent S56 controls.
- **Exact remaining blockers:**
  - bridge over Q (needs √(−γ));
  - native S‑odd datum (hypercharge ray);
  - order‑3 datum (generations);
  - B−L breaking (extra U(1));
  - internal fibre geometry and freezing;
  - non-abelian jet BV;
  - native ℓ / N;
  - common RVM–KK action.
- **Physical assumptions not derived:** the KK/Pythagorean identification of Γ with 4D chirality; the spectral-action truncation; the inner-fluctuation algebra A_n; the both-isotype premise (node 23).
