# Session 74 statistics audit (T3646-T3648, T3721, T3743, T3746)

Rule: W and W-bar are fermionic (H_F); A0 and every selector datum are bosonic. A result whose construction puts a bosonic field in W, or mixes W with A0 in one mass matrix, is statistics-inconsistent.

| Session 73 task | Graph node | Issue | Session 74 action |
|---|---|---|---|
| T3546, T3557 | SHARED.sh_i3_73 | PR-SH-1 used a W-valued selector Higgs in the spectral action | excluded from every STRUCT74 closure; replaced by PR-SH-2 (T3717-T3719) |
| T3547 | SHARED.sh_c73 | single-field quartic of a W-valued Higgs | excluded from every STRUCT74 closure |
| T3548 | SHARED.sh_mu2_73 | portal built with W-valued selectors in D_EJP | excluded from STRUCT74 |
| T3549 | SHARED.sh_orientation73 | orientation from the same action | replaced by SHARED.sh2_orientation74 |
| T3568 | SHARED.dt_trilinear73 | trilinear mass matrix with W-valued vevs | excluded; PR-DT-3 instead |
| T3569 | SHARED.higgs_lepton73 | A0 / lepton mixing in one matrix | re-scoped (no mass term between bosons and fermions) |
| T3524 | P9.L4.relation73 | continuum claim not computed | re-scoped to N = 2 |
| T3522 | P8.L4.relation73 | sign scope | re-scoped to sigma8 = +1 BD functionals |

Check: 0 STRUCT74 components reach an excluded node (Java `Session74TypedGraph.statisticsLeaks()` and this writer agree).
