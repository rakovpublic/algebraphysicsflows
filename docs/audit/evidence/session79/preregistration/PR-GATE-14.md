# PR-GATE-14 — gate engine v14: antichain propagation, NTS column, Session 78 regression

Operation: `CCDRFinitePath.gate-antichain-79`; tasks: T4500, T4501, T4502, T4628, T4636, T4642, T4646, T4647.

Session 79 pre-registration (prompt section 0.9: S79-PREREG commit, strict ancestor of every result commit; first parent a9c0ceb5 = live public HEAD, second parent 92b6ccbb = verified Session 78 bundle tip). Written before any Session 79 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids (errata). Infrastructure known before registration (disclosed): Session 69-78 objects (W = C^16 bi-Cayley Peirce-1/2 triple with the covector-valued quadratic q / polarisation B, k = so(10)+u(1) (46), A0 = C^10, frame e1, e2, l = span(e1, e2), g'' (12), the S77 6Y lattice, the S78 normal carrier N_e, the S78 Whitney transport), the external Session 78 audit findings M1-M10 and the expectations and competing outcomes written in the prompt (including the prompt's statement that full-W pure planes are a concrete competing outcome). Provenance (section 0.10): each principle is a test hypothesis, not a native constraint. AD-13 structural mode applies.

## Definitions
- For every node n and enabled extension set E, A(n) = the set of all inclusion-minimal sets S of EXT inputs such that n is DERIVED/CONDITIONAL when exactly S is enabled. Propagation: INPUT x -> {{x}}; PROVED node with all_of D and any_of alternatives: A = min( product over d in D of A(d) (pairwise unions) x union over alternatives of product over the alternative); failing leaves give the empty antichain. min removes non-minimal sets; canonical form = sorted tuples.
- Completeness: A(n) equals the set of minimal sets found by brute force over all subsets of the (finite) EXT inputs in the cone of n (monotone Boolean function; antichain of minimal true points). Checked exactly per STRUCT node on the cones (brute force where the cone has <= 20 EXT inputs; otherwise by the monotone-DNF identity).
- Columns: author (adopted EXT only), all extensions, NTS = all EXT except those classified TARGET_SHAPED by PR-TS-1 (X14, X21.Pk, X16.Pk, H1, Y1 and any premise so classified, each with a written argument).
- Regression: the all-extensions column of gate v14 evaluated on the Session 78 graph (no S79 nodes) must reproduce the Session 78 STRUCT table (statuses and blocker sets) exactly.
## Competing outcomes
- G14-a: regression exact / G14-b: any difference (reported per component, classified as engine difference).
- NT-a: NTS column contains a non-TARGET_SHAPED sufficient antichain for a component / NT-b: none (component NO_GO or BLOCKED in NTS).
- X14 must never be an NTS witness (mutation test).
