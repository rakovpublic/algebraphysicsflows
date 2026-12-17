# PR-PROJ-80 — projector algebra, collapse order and history independence (AD-26)

Operation: `CCDRFinitePath.projector-collapse-80`; tasks: T4671, T4776, T4777, T4778, T4779, T4780, T4781, T4782, T4783, T4784, T4785, T4786, T4787, T4788.

Session 80 pre-registration (S80-PREREG; disclosure as in PR-SELP-1).

## Statements tested (exact rational arithmetic)
* For mutually orthogonal non-zero vectors u_1 … u_r, P_i = u_i u_i† / (u_i† u_i): P_fold = Σ P_i is the orthogonal projector onto span(u_i) (idempotent, Hermitian, rank r); P_res = Π (I − P_i) = I − Σ P_i; P_fold P_res = 0; the product P_1 … P_r = 0 for r > 1 and is therefore not the fold projector.
* For non-orthogonal independent u_i: P_span = U (U† U)^{-1} U†; Σ P_i is not idempotent; dependent directions give a rank drop exposed by the Gram matrix.
* Residual product: Π (I − P_i) is a projector when the P_i commute; for non-commuting P_i an explicit counterexample shows (I − P_1)(I − P_2) is not idempotent and order-dependent.
* Collapse events modelled as applications of residual projectors: disjoint/commuting supports give order-independent results; overlapping non-commuting supports give order-dependent intermediate and final states.
* Simultaneous two-direction collapse (orthogonal directions) equals both sequential orders; hence "one direction at a time" is **not** implied by the projector algebra. The hard core (AD-26) is preserved as an axiom; it is not re-labelled a theorem.
* Graph-level history independence: the typed-graph status evaluation is independent of node insertion order (tested by evaluating permuted builds).

## Competing outcomes
* HC-a: the algebra forbids simultaneous collapse (one-at-a-time is a theorem) / HC-b: it does not (one-at-a-time is an axiom only).
