# PR-DT-7 — protected-kernel principle and the anti-splitting test class

Operation: `CCDRFinitePath.anti-splitting-76`; tasks: T4051, T4052, T4053, T4054, T4057, T4060, T4072.

Session 76 pre-registration (prompt section 0.8: S76-PREREG commit, strict ancestor of every result commit; base ef08672, Session 75 history 082c1cb/4a80296a recovered exactly from session75.bundle and merged as second parent). Written before any Session 76 implementation code exists and before any statistic below is evaluated; never edited after its result is known (revisions are new files with new ids). Infrastructure known before registration (disclosed): the Session 69-75 carriers and frame (e1, e2 colinear pure pair, f1 orthogonal), k (46) and so(10) (45) actions on W = C^16, g'' (12), A0 = C^10 with rho_A0 and the invariant form B, the native trilinear Phi and q, the Session 75 sector spectra of P1, P2, (P1 - P2)^2 and (P1 + P2)^2 (1/4,1/4,0,1 on H, H~, T, T~), the Session 75 every-edge theorem, star stabilisers and pure-label alphabet, and the external Session 75 audit statements J1-J8. Provenance (section 0.9): every principle below is a test hypothesis, not a native constraint.

## Protected-kernel principle (verbatim intent of prompt T4053)
A light doublet is PROTECTED only if it lies in the kernel of every native mass operator for a native symmetry reason (gauge, accidental or shift symmetry) and that symmetry forbids a mass term to all relevant orders in the declared domain. A zero at quadratic order without such a symmetry is UNPROTECTED. Outcomes per carrier: PROTECTED, UNPROTECTED, CONDITIONAL, NO_GO_SCOPED, BLOCKED_WITH_EXACT_REASON.

## Anti-splitting operator classes (fixed before computation)
Sectors in repository order H (6Y=+3), H~ (-3), T (-2), T~ = L1 cap L2 (+2). P1 = rho_A0(D(e1,e1)), P2 = rho_A0(D(e2,e2)) (Session 74 normalisation). Mass convention: M^2 = mu^2 I - kappa S + M^2_other, S = (P1 - P2)^2.
- Class C1 (free algebra): every real polynomial in P1, P2 (and I) with unconstrained coefficients, plus every g''-equivariant operator on A0 built from q(x, .) moment maps of the line data (the commutant computed natively).
- Class C2 (native positive cone): nonnegative combinations of the positive edge-difference squares available from the star data, {(P_i - P_j)^2, (P_i + P_j)^2, P_i, P_i P_j}, with sign constraints only from T3999.
- Class C3 (single-term operators): S, (P1 + P2)^2, P1 P2, P1, P2 individually.
Claims tested: AS_univ: "in the class, m^2(T~) <= m^2(H) and m^2(T~) <= m^2(H~) for every allowed operator" (the intersection triplet is never heavier than the doublets); AS_both: "no allowed operator lifts both triplets strictly above both doublets".
Falsification rule: one explicit operator in a class violating a claim refutes that claim for that class only (FALSIFIED with scope); it does not refute anti-splitting tendencies of other classes. If a claim holds only on a restricted cone, the cone is native only if T3999 / native definitions derive it; otherwise CONDITIONAL_ON[X26.P7].
Stopping rule: exact sector eigenvalues; no change of the classes after the result.
