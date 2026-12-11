# Next-session checkpoint — Task 306+ (written at the end of Session 19)

## State
- Committed HEAD: `b57e61f86faaa5bd1d844f915c2f9c46e594f4ff` (branch `ccdr-derivation-audit`; contains Session 18 verbatim). Session 19 is an
  **uncommitted** delta delivered as `session19.patch` (base b57e61f; see `TASK242_PLUS_CHANGED_FILES.txt`). Commit only with a real identity.
- Start: fetch, record HEAD/tree/parent. If HEAD = b57e61f and the Session 19 files are absent: `git apply --index session19.patch`. If HEAD
  already contains them (compare `TASK242_PLUS_VERIFICATION_SUMMARY.json` source hashes), do not re-apply.
- Verify: Maven (expect 1 636 tests, 0 failures), Python (expect 289), catalog `--check` (2 188 ops / 83 builders), coverage `--check`
  (2 678 / 112 / 9). Toolchain: `/tmp/ccdr-java-toolchain/{jdk,maven}/bin`, export JAVA_HOME.

## Completed in Session 19 (do not repeat)
T242 (P5), T243 (P5), T244 (P2/P5), T245 (P4/P2), T246 (P5), T247 (P4 obstruction), T248 (P4/P2), T249 (P4), T250/T251 (P2/P4), T252 (P2/P5),
T253 mechanism + counterexamples, T254 (P4/P2), T256 zero-index (P4), T257 obstruction (P4), T258 (P4), T261 (P5), T262 minimality (P4),
T263/T264 (P4/P5 conditional), T265 no-go (P4), T267–T270 (P4/P2), T275/T277 fibre classification (P4), T280 free coefficient (P4),
T284/T285/T288/T289 (P4), T216.1′ correction (P4/P5). Details: `TASK242_PLUS_MATHEMATICAL_RESULTS.md`.

## Open, in priority order (first = next concrete derivation)
1. **T247/T248 → native simplicial overlap:** construct a Wilson–Dirac operator on a CDT triangulation with explicit frame (vielbein) data and
   spin cocycle; certify gap and index exactly on small foliated 2D triangulations; then T255 (uniform gap under refinement).
2. T253 sharp admissibility constant (prove defect < ε ⇒ gap) for 2D U(1)/U(N).
3. T266 first-order condition: choose and justify an associative subalgebra acting on V; T257 real structure on V ⊕ V̄ (KO sign table).
4. T278 CFS n = 2 (C⁴) support: Q_B vs Q_S, KKT/Hessian. T279.
5. T272/T273/T276/T281 Two-Tier carriers (keep the Dixon boundary nonassociative; additive fold only).
6. T275 SU(3)-fibre causal-set parity; T274 module decomposition.
7. Larger exact 4D tori (3⁴) and SU(2) instanton-type exact fields; T254 sharper constants.
8. T287, T290–T305 open edges (see substitution graph). Oscillating-crystallisation swap remains excluded. ν unchanged.
SM gates N1–N6: none satisfied on any path.


---
## Provenance correction (appended in Session 20, 2026-12-08)
The statement above that Session 19 is "uncommitted" is **out of date**. The live branch `ccdr-derivation-audit` contains commit
`a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343` (parent b57e61f, tree f00a08a6eb31dfe742d48fefe33e2ebb6a76a43b, author/committer the placeholder
identity `Your Name <you@example.com>`, 2026-12-08 23:02:21 +0200, message "upd"). It equals b57e61f + `session19.patch` byte-exactly and all
Session 19 file hashes match. **Do not re-apply `session19.patch`.** Session 19's scientific content is unchanged by this note.
See `docs/audit/TASK306_PLUS_SOURCE_AUDIT.md`.
