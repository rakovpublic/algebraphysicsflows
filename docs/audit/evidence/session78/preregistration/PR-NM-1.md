# PR-NM-1 — selector tangent / normal representations, AD-14 branches, S11-ALG on the actual carrier

Operation: `CCDRFinitePath.selector-normal-78`; tasks: T4391, T4392, T4393, T4394, T4395, T4396, T4397, T4398, T4399, T4401, T4402, T4403.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definitions (fixed before computation)
- Cone C = pure spinors of W. T_e C = {d : q(e, d) = 0} at e = e1 (and along l). Quotient normal N_e = W / T_e C (canonical). The orthogonal normal (for the trace gram) is a chosen-metric version and is reported separately.
- q(e, .) : W -> A0* (covector-valued, S77). The dual action -X^T is used on q-values; no identification A0 = A0* is used without the invariant pairing B (which is so(10)-invariant but not k-centre-invariant).
- g'' = repository gDoublePrime (12); 6Y from the S77 primitive lattice normalisation (Session 70 Y; no comparator normalisation).
- AD-14 branches: X22-CFG (variations tangent to C) and X22-BG (ambient W-valued bosonic selector space, background pure, transverse normal fluctuations allowed). Neither is adopted.
- Native bosonic carrier test: configuration space, construction map, statistics, transformation law, nontrivial support. All five are needed.

## Competing outcomes
- TN-1: dim_C T_e C = 11, dim N_e = 5, ker q(e, .) = T_e C, N_e iso q(e, W) as Stab_k(e)-modules / TN-2: any mismatch.
- DB-N: N_e contains a colour-singlet weak doublet (exact 6Y reported) / DB-N0: none. DB-T: T_e C contains an acceptable doublet / DB-T0: none (only gauge-orbit directions and non-singlet content).
- CB-BG: under X22-BG the normal fluctuation is a candidate bosonic carrier, CONDITIONAL_ON[X22-BG, X20] / native (only if all five conditions hold natively) / NO_GO. CB-CFG: under X22-CFG tangent fluctuations provide a carrier / NO_GO_SCOPED.
- PJ-1: a unique g''-equivariant doublet projector exists on N_e, and S77 P_D pulls back through q(e, .) as the dual projector / PJ-2: non-unique or non-equivariant.
- X20: bosonic selector and fermionic matter are distinct native fields / the same module without a native statistics distinction (X20 stays an independent premise). X25 and X20 are never identified.
- Inventory fates (algebraic only): projected / vector-like / gauge-orbit (candidate Goldstone) direction / identified companion / unresolved.
