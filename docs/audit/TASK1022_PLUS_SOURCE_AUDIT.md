# Session 45 (T1022+) — source and provenance audit

## Provenance correction (Session 44)

* Remote `origin/ccdr-derivation-audit` HEAD = `bb3d3f5213430403f544ec534bd0ce70140e0753`, parent `7c523e2` (Session 43).
* Tree `dcf6cbcea0b9bd3be03d984b9c1bcb4276b30b1b` is **identical** to the Session 44 local commit `0e73dee`: the Session 44
  source, tests, controls and report **are on the remote branch**.
* Commit metadata: author/committer placeholder `Your Name <you@example.com>`, message `upd`, unsigned (`%G? = N`).
* Therefore the Session 44 statements "committed locally / not pushed (no credentials)" (Session 44 report, ledgers,
  `TASK981_PLUS_*` headers, `AUTONOMOUS_RESEARCH_STATUS.json`) are **stale**. They are preserved verbatim as historical
  text; the CURRENT Session 45 sections state the correction.
* No history was rewritten. Session 45 is a single local commit on top of `bb3d3f5` as `Sprite <noreply@sprites.dev>`.
* CI: the repository has no workflow files; 0 check-runs and 0 statuses on `bb3d3f5` → **CI_NOT_RUN**.

## Source gap (original Tasks 8, 9 and CFS A–F)

The verbatim texts of original Tasks 8 and 9 and of the CFS items A–F are not present in the repository (searched all
`*.md`, `*.json`, `*.docx` text, ledgers, reports) nor in the session inputs. Session 44 recorded them only by number
(T983, T984, T1015–T1020). Session 45 uses the following reconstructed working definitions, chosen to be the
narrowest statements consistent with the Session 41–44 ledgers, and labels every result as holding for these
definitions:

| item | working definition | Session 45 |
|---|---|---|
| Task 8 | self-adjoint fibre / positivity cone of the native commutant over the minimal module | T1022 |
| Task 9 | CFS functional on the native polarisation variety | T1023 |
| CFS-A | constrained minimisation on the polarisation fibre (P3) | T1023 |
| CFS-B | critical cone / second-order stability | T1023 |
| CFS-C | vacuum (minimiser) selection | T1023 |
| CFS-D | coupling of the minimiser to gauge / chirality / charge module | T1029 |
| CFS-E | Two-Tier (P6) polarisation variety and coupled action | T1027 |
| CFS-F | continuum / regularisation control | not reached |

If the original wording differs, the computed objects remain valid; only the crosswalk mapping would change.

## Literature used

* G. Barnich, F. Brandt, M. Henneaux, *Local BRST cohomology in gauge theories*, Phys. Rep. 338 (2000) 439–569 —
  antifield-independent `H^{1,4}(s|d)` ≅ invariant polynomials; used only as a cited step in T1028 (scoped).
* J. Ambjørn, J. Jurkiewicz, R. Loll (AJL) — the analytic continuation `α → −α` is used only as a comparison;
  Session 45 uses the foliation-normal Wick rotation, which is computed from the actual simplex.
* Standard facts: Clifford/spin-factor Jordan algebras, Skolem–Noether, Cayley–Dickson doubling, spherical designs,
  Künneth and the Poincaré polynomials of `su(n)` cohomology (re-computed from the actual brackets, not assumed).

## No hardcoded SM data

No SM representation, charge, coupling or generation number is input anywhere. Colour is `stab(e_u)` computed from
`Der(O)`; weak is `L_H` or `W = L_H P_+` computed from the algebra; abelian families are commutant centres.
