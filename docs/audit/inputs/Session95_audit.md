# Session 95 audit (T7211–T7380) and design for Session 96

**Audited:**
- `session95.bundle` → S95-FINAL2 `8bc660c5860e951c4042d91070f4a6a26eabc699` (tree `70677834…`), after S95-ARCH `1e03b8e1` (architecture fixes D1–D7).
- Prompt actually implemented: `SESSION95_PROMPT_T7211-T7380_CORRECTED.md` (adds Rules 128–135).

**Public head:** `54c554d083dc91f164cac0b6f8b5091051401801` ("upd", parent `b8f6c268`). Audit date: 20 Dec 2026.

## 1. Verdict

S95 is a clean, honest session:
- It built the three exact algebra layers and passed an architecture audit (Algebra → builder → registered op → MathTool → typed flow).
- It repaired the S94 artefacts: T7166 is classed HARD_CODED, and T7134 METHOD_INVALID with the Chamseddine–Connes sanity check passing (1 physical doublet).
- It closed several questions with real theorems:
  - certified Wedderburn decomposition on 17/17 components;
  - the invariant-plane variety rule;
  - INVARIANT_BLIND[SL5];
  - End_𝒯(L) = ℂ;
  - the H-ISO orbit theorem;
  - homogeneity w = 1;
  - the termination threshold.

The terminal is unchanged: STRICT = SPLIT_ALL = `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`.

**Three S95 results are method-limited and must be reopened** (P2, P3, P5 below):
- the trigger's mode→direction test;
- the occupancy tensor it used;
- the stage at which irreducibility is applied.

**The source already contains the selection rule S95 was missing.** CCDR v7.10 §3.7.2 states: fold \(n_k=e_{a^*}\), \(a^*=\arg\min_a U_a\), with \(U_a=\int(\rho+\tfrac{c_W}{G_k}W_k)\,\omega_a\), where \(\omega_a\) is read off the second-moment tensor \(M_{ab}\). Its frame-free completion is a self-adjoint eigenproblem, which is exactly what the external review asks for.

## 2. Reproduction

| Check | Result |
|---|---|
| Release hashes (RELEASE_S95.json) | 11/11 match |
| Bundle | verified; MERGE `e79b5d5b` → PREREG `5999b08f` → FLOW `b3432246` → FLOW2 `a2ed9a7c` (disclosed export-name fix) → RESULTS `cd176bbd` → VERIFY `e5b3c022` → FINAL `0377ebd1` → ARCH `1e03b8e1` → ARCH-RESULTS `425b06ea` → FINAL2 `8bc660c5` |
| Focused Maven (`Session95CriticalDerivationTest` + coverage) | 10 run, 0 failures |
| `check_independent95.py` | 49/49 |
| `verify_session95.py` at FINAL2 | **161/161**, mutants 62/62, rules 117–135 ±19 |
| `rule121_scan.py` | 0 literal arguments |
| Coverage assemble | OK |
| Public `54c554d0` vs FINAL2 | **Same 11 paths missing for the 4th session** (P1) |

## 3. Findings (binding on S96)

| ID | Finding | Consequence |
|---|---|---|
| **P1** | Public `54c554d0` equals FINAL2 except for the same omissions as before. Missing: `docs/prompts/SESSION93_…` and `SESSION94_…`, `docs/audit/inputs/Session92_audit.md`, the 7 `mathematics-coverage/` shards and `.gitattributes`. Wrong: old `.gitignore`, a tracked stale S92 `mathematics-coverage.json`, `pax_global_header`, 100 modes. The SESSION95 prompt did land. | S96-MERGE as before. `PUBLIC_FIX_S95_missing_paths.zip` (this folder) holds exactly the missing files plus a README; or `git push` from the bundle. |
| **P2** | **T7336 used the wrong test and a constant verdict.** `Session95Trigger.modes95` tests whether the extremal eigenvector of \(\Pi\,\mathrm{diag}(c)\,\Pi\) is proportional to \(\Pi e_a\). A diagonal strain mode \(\mathrm{diag}(v)\) always has the coordinate axes as principal directions; the fold axis is its extremal principal component, so "the mode is not ∝ one axis" does not mean "no direction". Also, `nativeE` is initialised to 0 and never assigned, so the `MODE_DIRECTION_MAP_ABSENT` verdict is constant. It passes the Rule 121 scan only because it is a variable, not a literal. The anisotropy samples `c_a = a²+1+2(a mod 2)` are supplied. | T7336 → `METHOD_INVALID[criterion; constant verdict]`. Rule 121 is extended with constant propagation. The mode→direction map is derived via principal decomposition (Block B). |
| **P3** | **S95's \(U_{ab}=\int y_a\,\partial_b\rho\) is not the source occupancy tensor.** Integration by parts gives \(U_{ab}=\oint y_a\rho\,n_b-\delta_{ab}\!\int\rho\). It is isotropic up to a boundary flux, so it carries almost no bulk anisotropy. The §3.7.2 rule (content weight \(w=\rho+\tfrac{c_W}{G_k}W_k\), second-moment \(M_{ab}\), argmin) was never implemented. | Implement \(U_{ab}=\int w\,\hat M_{ab}\) and its covariant completion (Block B). |
| **P4** | **The covariant completion and a fold-variational principle exist in closed form.** <br>(i) By Schur–Horn, \(\min_{\text{frames}}\min_a U_{aa}=\lambda_{\min}(U)\), with equality iff \(e_a\) is a \(\lambda_{\min}\)-eigenvector. The frame-free reading of §3.7.2 is therefore \(n_k\in\mathrm{Eig}_{\lambda_{\min}}(U)\). <br>(ii) Folding an ellipsoid \(x^TA^{-1}x\le1\) along a unit vector v leaves a quotient (shadow) of volume \(\omega_{n-1}\sqrt{\det A}\sqrt{v^TA^{-1}v}\) (checked numerically). The fold functional is a Rayleigh quotient on \(\mathbb{RP}^{n-1}\): its critical folds are exactly the eigenlines (a perfect Morse function), and the shortest axis is extremal. For boxes, the post-fold ratio \(\chi'/\chi=\sum l^{-1}/\sum_{b\ne a}l^{-1}\) is also maximised by the shortest axis. <br>(iii) Isotropy gives a degenerate \(\lambda_{\min}\), so no selection. Davis–Kahan bounds the stability of the selected line by \(\lVert\delta U\rVert/\mathrm{gap}\). | Block B's central theorem, the fold-direction theorem. The open part is the non-uniform-content case: compute the second-order fold tensor B and test \(B\propto U\), which is OP19 stated as a tensor identity. |
| **P5** | **Irreducibility is applied at the wrong stage.** T7306 tests irreducibility of the *final* \((A_F,H_F,J)\), and the CC comparator itself fails that test. CC 2008 imposes it at the initial (left–right) algebra stage, before order-one selection. In addition, the 0 survivors *without* irreducibility come from the separating-vector test failing on every census branch while CC passes it, so the CC representation is not in the native census. | T7306 → `METHOD_MISPLACED`. Layered A_LR comparator (AD-163). A census-completeness diagnosis identifies which simple factor has multiplicity below its dimension, and why CC is absent. STRICT unchanged. |
| **P6** | **The A3 destabiliser is \(P_Q\) itself.** The 1-PS \(\lambda=(3,3,-2,-2,-2)\) is the cocharacter of the flag \(Q\subset\mathbb C^5\), so a filtration selector of A3 is circular unless the parabolic is derived independently. Kempf's optimal destabilising flag, however, is canonical: it uses the unique invariant norm on SL5 cocharacters and the \(S_k\)-forced symmetric linearisation. On the 50 flag-unstable multi-line stars it may contain a canonical 2-plane. | A new Q-generator candidate (Block E). The cascade-history flag from Block B is a second, independent derived parabolic. |
| **P7** | **The chirality step reduces to one sign.** In §3.7.3 Step 4, the stabiliser of a vector \(n\in\mathbb R^4\) in \(SO(4)=(SU(2)_L\times SU(2)_R)/\mathbb Z_2\) is the twisted diagonal SU(2), not a left factor. The L/R labelling is the Hodge-star split \(\Lambda^2=\Lambda^2_+\oplus\Lambda^2_-\), which needs an orientation. So chirality reduces to \(\varepsilon_5\) times the time orientation. The native \(\mathbb Z_2\) is the reflection \(R_n=1-2nn^T\in O(U)\) along the fold eigenline, and \(\varepsilon\) is the choice of Pin lift \(\pm\gamma(n)\). | Block G: structural audit of §3.7.3 Steps 1–4 and classification of the odd native invariants that could fix \(\varepsilon_k\). |
| **P8** | **Text facts for AD-162.** CCDR v7.10 §3.3 (line 123): "In Randall–Sundrum-type embeddings \(G_5\sim G_4/k_{\rm RS}\)", so \(\gamma_5=G_4/G_5\sim k_{\rm RS}\), dimension \(L^{-1}\). The literal χ₅ display (lines 115–117: \(\int d^4x\), "A_4D of dimension L⁴") conflicts with line 123 (\(A\sim R^4\), \(V\sim R^5\)). This supports the S95 N8 resolution (AD-121). | `SOURCE_CONDITIONAL[5→4, RS embedding]`. Only dimensionless combinations (e.g. \(\gamma\ell_{\rm eff}\)) enter thresholds. The runaway obstruction is kept. |
| **P9** | E₈: S95 has |S| ≤ 4 support counts (1:50/1, 2:975/3, 3:9600/6, 4:51900/14), and the S96 brief reports that sizes 5–8 have been computed independently. Supports are not carriers. | AD-164 YES. Size 5–8 counts become independent regression expectations. Carrier tests (closure, semisimplicity, regularity, completeness, local flatness) are separate fields and verdicts. |

## 4. Decisions

The author answered the five S95 questions:

| AD | Answer |
|---|---|
| AD-161 | **NO** — the listed-edge union stays native; the clique closure is a labelled counterfactual with no unique Q |
| AD-162 | **YES** — text search only; RS \(G_5\sim G_4/k_{\rm RS}\) is SOURCE_CONDITIONAL[5→4], not a cascade law |
| AD-163 | **YES** — layered A_LR / off-diagonal-Dirac EXTERNAL_COMPARATOR; native irreducibility and STRICT preserved; three generations are CC's extra input |
| AD-164 | **YES** — sizes 5–8 as regression; graded-carrier tests implemented separately |
| AD-165 | **NO priority** — 3D CDT is an optional finite-cutoff comparator |

New questions AD-166–172 (defaults) are in `AUTHOR_DECISIONS_S96.json`:

| AD | Topic | Default |
|---|---|---|
| AD-166 | Covariant completion of §3.7.2 | YES as the frame-free *reading* of a source rule (status SOURCE_RULE_COVARIANT); never "derived dynamics" |
| AD-167 | c_W | Symbolic; eigen-results reported as functions of c_W with crossing loci |
| AD-168 | Fold orientation \(\varepsilon_k\) | Derived only if a unique lowest-order odd native invariant exists; else UNDERDETERMINED |
| AD-169 | Star barycentre operator \(\sum_iP_{N(y_i)}\) as a gapped Q generator | CANDIDATE; it generates Q, it is not an A3 selector (Rule 112 unchanged) |
| AD-170 | Kempf canonical flag | CANDIDATE_NATIVE (unique invariant norm; \(S_k\)-forced symmetric linearisation); never chosen to isolate A3 |
| AD-171 | OP19 as tensor identity \(B\propto U\) | Tested; no adoption |
| AD-172 | \(S^1/\mathbb Z_2\) in §3.7.3 | Allowed only with the native \(R_n\) reflection and a derived \(\varepsilon\); otherwise CONDITIONAL |

## 5. Session 96 design (T7381–T7550; next T7551)

| Block | Tasks | Count | Focus |
|---|---|---:|---|
| A | T7381–T7395 | 15 | Preflight, S96-MERGE (P1), errata P1–P9, AD-161–165 answers, rules 136–146, prereg |
| B ★ | T7396–T7430 | 35 | **Fold-direction theorem**: §3.7.2 tensor, covariant completion, fold functional, Morse on \(\mathbb{RP}^{n-1}\), gap and Davis–Kahan, isotropy, B vs U (OP19), cascade flag, \(R_n\), arrow 1 |
| C ★ | T7431–T7450 | 20 | Trigger completion: AD-162 text ledger, γ units, RS conditional, post-fold capacity by coarea, termination with derived ρ, χ_{k,r}, which region saturates first, ordering |
| D ★ | T7451–T7475 | 25 | Q carrier: native gluing (transition maps and cocycle), barycentre operator, fold-induced objects in 𝒯, \(\mathrm{Hom}(S_x,L)\), Kempf Q, comparisons |
| E ★ | T7476–T7495 | 20 | A3 via canonical filtrations: Kempf optimal 1-PS, Levi / associated graded, relative invariants, cascade-flag parabolic, degeneration test |
| F ★ | T7496–T7515 | 20 | Spectral: layered A_LR comparator, T-intertwiners, A(T), stage-correct irreducibility and separating vector, census diagnosis |
| G ★ | T7516–T7530 | 15 | Chirality from the oriented fold: §3.7.3 Steps 1–4, Pin lifts, Hodge split, \(\varepsilon_k\) classification, Γ on 16 |
| H | T7531–T7550 | 20 | E₈ carriers, integration chain v2, SST-96, verification, release |
