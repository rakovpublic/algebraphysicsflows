# PR-TS-1 — premise-class criteria and anti-laundering rule (AD-22)

Operation: `CCDRFinitePath.premise-classes-79`; tasks: T4503, T4510, T4540, T4566, T4586, T4609, T4630.

Session 79 pre-registration (prompt section 0.9: S79-PREREG commit, strict ancestor of every result commit; first parent a9c0ceb5 = live public HEAD, second parent 92b6ccbb = verified Session 78 bundle tip). Written before any Session 79 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids (errata). Infrastructure known before registration (disclosed): Session 69-78 objects (W = C^16 bi-Cayley Peirce-1/2 triple with the covector-valued quadratic q / polarisation B, k = so(10)+u(1) (46), A0 = C^10, frame e1, e2, l = span(e1, e2), g'' (12), the S77 6Y lattice, the S78 normal carrier N_e, the S78 Whitney transport), the external Session 78 audit findings M1-M10 and the expectations and competing outcomes written in the prompt (including the prompt's statement that full-W pure planes are a concrete competing outcome). Provenance (section 0.10): each principle is a test hypothesis, not a native constraint. AD-13 structural mode applies.

## Classes (exactly one per non-native premise)
- AUTHOR_DEFINITION: fixed by explicit author decision (e.g. X23a, AD-2). Not native.
- CONVENTION: a representative choice within a PROVED single orbit, all outputs equivariant and representative-independent (proof required, else not CONVENTION).
- GENERIC: stated uniformly for an arbitrary compact group and representation, formulated before the comparator is read, containing no SM datum (no group dimension, charge, multiplicity, the number 3, or orbit/relation chosen by its stabiliser type).
- TARGET_SHAPED: anything else, including any restriction chosen because it yields the desired SM stabiliser, charges, multiplicity or representation content.
Default: TARGET_SHAPED. A premise is upgraded only by meeting the written tests below; no upgrade after Commit 1 (AD-22).

## Tests
- AUTHOR_DEFINITION A1-def: the premise is a definition, not a selection among admissible configurations; A2-def: the decision predates S79 (AD record); A3-def: it contains no SM datum, otherwise a dual label counts as TARGET_SHAPED.
- CONVENTION C1: single orbit proved; C2: every reported output equivariant; C3: the choice carries no information (all representatives give the same reported invariants).
- GENERIC G1: uniform formulation for every compact (G, V); G2: no SM datum; G3: formulated before the comparator read (prior formulation in an earlier session or this preregistration); G4: counterfactual panel - the same schema applied to (SU(5), C^5), (SO(10), R^10), (E6, 27), (Spin(8), 8_s), (SU(3), C^3) is well defined and yields that group's own data (not SM data); G5: uniform choice rules (no stabiliser-type-dependent clause); G6: primacy - the premise is not introduced after (and because of) a failed derivation of the target.

## Anti-laundering (AD-22)
- R1 renaming/splitting: renaming a premise "definition", "generic axiom", "convention" or "carrier", or splitting it into parts, does not change its class; parts inherit the class of the whole unless each part passes the tests independently.
- R2 JOINTLY_TARGET_SHAPED: a set of individually GENERIC premises whose conjunction is selected to produce the target (and fails the G4 panel jointly) is reported JOINTLY_TARGET_SHAPED and treated as TARGET_SHAPED for D-AX.
- R3 hidden data: an SM datum entering through a parameter, an alphabet, a chosen orbit or a chosen representative is TARGET_SHAPED.
- R4: every class is re-derived by the independent Python check (tools/session79/check_independent79.py) from the written criteria, not copied from Java.
- R5 ratification: author ratification cannot convert TARGET_SHAPED into GENERIC; unratified classes are reported PROVISIONAL_CLASS.
- Universal schema and target-specific instantiation are classified separately for SEL-B, X-GAUGE and X-TENSOR.

## Competing outcomes
- TS-a: every premise of some sufficient antichain for S1-S11 (resp. S1-S5, S7-S11) is GENERIC / CONVENTION / AUTHOR_DEFINITION (D-AX resp. D-AX-1F reachable) / TS-b: every sufficient antichain contains a TARGET_SHAPED premise (D-AX not reached; the irreducible premise is named with proof).
