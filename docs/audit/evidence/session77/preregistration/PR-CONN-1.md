# PR-CONN-1 — composite connection from canonical transporters (AD-8 test)

Operation: `CCDRFinitePath.composite-connection-77`; tasks: T4196, T4197, T4198, T4199, T4200, T4201, T4202, T4206, T4212, T4213, T4179.

Session 77 pre-registration (prompt section 0.9: S77-PREREG commit, strict ancestor of every result commit; base d286177 with the verified Session 76 bundle tip 202e9853 merged as second parent). Written before any Session 77 implementation code exists and before any statistic below is evaluated; never edited after its result is known (revisions are new files with new ids). Infrastructure known before registration (disclosed): Session 69-76 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k (46), so(10) (45), g'' (12/13), e1, e2 colinear pure pair, f1 orthogonal, joint Peirce sectors of (e1, e2) with dims 2,3,3,6,1,1 (S69), A0 = C^10, q, Phi, the S75 every-edge theorem and star stabilisers, the S76 torsor data, commutant and Z6 kernel); toolchain/infrastructure probes reproduced only these previously certified facts. Provenance (section 0.10): every principle below is a test hypothesis, not a native constraint; AD-13 structural mode applies (no action, sign, minimiser, regulator or induced action).

## Fixed definitions
h = stab_k(p1), p1 = (e1, l), l = span(e1, e2). Native invariant forms on k: tr_W(XY), tr_A0(XY), tr_{W+A0}. m = orthogonal complement of h. Complement uniqueness = dim Hom_h(m, h) = 0 (then every Ad(H)-invariant complement equals m) and independence of the form. Symmetric-pair test [m, m] ⊂ h for (k, h), (k, u(5)), (u(5), h).
Native edge path: the X23a affine segment x(t) = (1 - t) x_v + t x_w normalised by the native hermitian form, decorated with the star line; a native map of the complex into K/G'' exists only where every star has exactly one line (A3) and edges are A1-admissible.
Canonical connection: Nomizu canonical connection of the reductive pair (k, h, m); horizontal lift of exp(tA) o is exp(tA) exp(-t A_h).

## Outcomes
- CONN-NATIVE: native map + native edge paths + unique transport in T_ij + gauge law + pull-back curvature/holonomy all derived => S10 NATIVE(derivation_mode=COMPOSITE) — but only if the needed premises (A1, A3) are themselves native.
- CONN-COND: transport defined only under non-native premises (A1, A3 NONE): CONDITIONAL_ON[those premises] (reported separately from X17-min).
- CONN-ABELIAN: the pull-back curvature lands in the centre of h (abelian holonomy): composite route cannot supply the non-abelian g'' gauge field (NO_GO_SCOPED for non-abelian content).
- CONN-OBS: endpoint data do not determine transport (exact non-uniqueness obstruction).
