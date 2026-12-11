# Session 17 — CCDR → Standard Model campaign, Tasks 161–196

Input: `ccdr-derivation-audit` @ `f78de6d58624809145233a05e132f5e6800234b2` (parent `214ab77`). Toolchain: Temurin 17.0.21.1, Maven 3.9.11
(offline `-o`), Python 3. No remote CI ran or is claimed. Proofs: `docs/audit/TASK161_PLUS_MATHEMATICAL_RESULTS.md`; audit:
`docs/audit/TASK161_PLUS_SOURCE_AUDIT.md`; verification: `docs/audit/TASK161_PLUS_VERIFICATION_SUMMARY.json`.

## 1. Reconciliation (Tasks 161–163)

- f78de6d = the Session 16 tested source tree + report (all 10 source/test files byte-identical). The Session 16 report described the pre-commit
  snapshot. Nothing is missing from the public branch.
- **f78de6d is not green:** `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest` fails (manifest not regenerated). The Session 16 full
  Maven verify never completed. Both are fixed/completed here.
- Session 16 registered **9** ops, not 10. `cdt-foliated-move-index-law` used hard-coded move tables; they are now reproduced by a generated op.
- Errata appended to `SESSION16_REPORT_Tasks123-160.md` (no history rewrite).

## 2. Principal results (grades in brackets)

**P1 CDT–DA/O (≈55% of the work).**
1. *Trace theorem* [P4]: for any finite D anticommuting with an involution G, Ind = tr G. Task 123's zero index holds on every finite complex, gauge
   field and fibre; every fixed-grading index is gauge-blind. A gauge-sensitive index requires a U-dependent grading.
2. *Grading classification* [P4]: all G with {G,D}=0 are classified; local gauge-covariant ones are ±ε⊗g_f with Ind = χ·tr g_f.
3. *Foliated move law in all d* [P2 d ≤ 9]: generated move sets; rank ⌊d²/4⌋; typed-invariant dims 4, 7, **10 (4D)**, 14, 18, 23, 28, 34.
   **For even d (incl. 4D) the closed periodic index vanishes**; odd d gives c(m)·T·χ. Uniform fibres give 0; the index is extensive in T.
   The 3D lead does not extend to 4D.
4. *Range-r* [P2]: automorphism-free [3,5,4] and [3,4,3] give 7/7 at r=3 with no extra directions; P(3,3,3)'s extra 5+5 = |Aut| − 1.
5. *Overlap no-go* [P4]: with real degree-preserving W, H(Ū) = ε conj(H(U)) ε, so every overlap index is C-even and cannot track a C-odd charge.
   Torus tests [P1] agree. Minimal extension: orientation-odd term on a closed oriented carrier.
6. *Wilson identity on arbitrary simplicial complexes* [P4/P5]: tr D_U⁴ = tr D⁴ + 8 Σ_f μ_f (N − Re tr hol_f) for any unitary representation, with an
   order-dependent multiplicity μ_f (1 only in 2D; up to 3 in 3D, 7 in 4D) — an anisotropic Wilson action.
7. *Higher moments* [P2]: tr D⁶…D¹⁰ add multi-plaquette, hol² and winding loops; *continuum YM* not derived [P3 obstruction].
8. *Canonical colour-commuting su(2)* [P4/P5]: on so(8) ⊖ g₂ (14-dim) the colour commutant is so(2) ⊕ u(2) with derived su(2) acting as a quark doublet;
   **no-go**: no canonical octonionic module gives lepton doublets (singlet sector ≤ 2-dim). Z₆ automatic, hypercharge free [P4].
9. *Conditional output* [P3]: with matter fibre exactly this module, bare couplings satisfy 1/g₃² : 1/g₂² = 2 : 3.

**Other paths.** P4: index and foliated law are algebra-blind; Wilson transfers to Two-Tier only as a matrix statement, with a G₂ 3-form correction to
the octonion triple trace [P4/P5]. P2: P(invertible) = 2/(N+2) exact for N ≤ 10, counts C_k(k!)² [P2]; U(1) links make Pf(A_U) = det(iK_U), a
gauge-sensitive but non-topological parity [P1/P3]. P3: **sign erratum** — minimisers need Q ≤ 0, strict chirality iff Q < 0 [P4]; no native selector
[P4]. P5: even real fibres trivialise unavoidably (exact tensor law with shuffle sign) [P4]. P6: Dixon boundary preserves the mirror symmetry [P3].

**Substitutions and directions.** Six foundation maps classified (CDT→CST and CST→CFS constructive; reverses partial/no canonical map); seven layer
pairs and Tasks 192–196 given restricted results (P3/P4); details in the results file and `TASK161_PLUS_SUBSTITUTION_GRAPH.json`.

## 3. Software

Five new registered operations in existing owners (`FiniteAlgebraFieldAction` → `CCDRFinitePathAlgebra` → `DAOModuleFlow`/`TwoTierFlow`); 13 new JUnit
tests (8 cover the 9 S16 public ops via typed flows, 5 cover the S17 ops); 9 independent Python controls; manifest/catalog/coverage regenerated
(2176 ops/83 builders; 2666 concepts/112 domains/9 extensions). Evidence scripts and logs: `tools/session17_evidence/`.

## 4. Verification

Full `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`: **1615 tests, 206 suites, 0 failures/errors/skips, BUILD SUCCESS, 25:48 min, exit 0**. Full Python discover: **266 tests OK (535 s), exit 0**. Both `--check`s pass. Details in `docs/audit/TASK161_PLUS_VERIFICATION_SUMMARY.json` (source hashes in `TASK161_PLUS_CHANGED_FILES.txt`); the final tree differs from the verified snapshot only by docs and non-test evidence scripts.

## 5. Gates and scientific verdict

No gate N1–N6 is satisfied on any of P1–P6 (`docs/audit/TASK161_PLUS_SIX_PATH_MATRIX.json`). The Standard Model is **not** derived. The
session sharpened the obstruction into proven statements: (i) finite fixed-grading indices are traces, hence gauge-blind; (ii) real overlap
constructions are C-even; (iii) the foliated index vanishes in 4D for closed slices; (iv) canonical octonionic modules cannot carry lepton
doublets. The positive finite results are the general Wilson identity (with its anisotropy) and the canonical quark-doublet su(2). The minimum
justified extensions are an orientation-odd (C-breaking) Dirac/Wilson ingredient and a non-canonical module multiplicity — both are inputs, not
derivations. ν = 0.00508 ± 0.0012 and the empirical programme are unchanged; the oscillating-crystallisation branch swap was not performed.
