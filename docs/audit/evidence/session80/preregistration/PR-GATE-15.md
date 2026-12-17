# PR-GATE-15 — typed register and gate v15

Operation: `CCDRFinitePath.typed-graph-80`, `CCDRFinitePath.struct-gate-80`, `CCDRFinitePath.gate-antichain-80`, `CCDRFinitePath.premise-classes-80`; tasks: T4674, T4675, T4796, T4797, T4798, T4799, T4800, T4801, T4802, T4803, T4804, T4805, T4806, T4809, T4814.

Session 80 pre-registration (S80-PREREG; disclosure as in PR-SELP-1).

* v15 = v14 rebuilt fresh, every pre-Session-80 node unchanged (regression: no pre-80 node changes status in any column), plus Session 80 nodes: D-STRAT, Σ_SM, PR-NATSRC-1, PR-SELP-1, SP-1 … SP-9 (EXT premises with classes from the S80 table), X-TENSOR(F) (uniform), X-TENSOR({F_λ}) (sector-wise), MULT-F(m), MULT-F(3) ≡ X16 only through an explicit theorem edge with its alignment hypothesis.
* No hidden dependency may force MULT-F(3) from X-TENSOR(F): the family node depends on MULT-F(3) explicitly.
* Columns: author, all extensions, non-target-shaped (NTS), no extension, NTS + A3 (as v14), plus the D-STRAT column (strata classification status).
* The 54 physical N-gates are not touched: no Session 80 node feeds an N-gate.
* Premise classes: the S79 table (`Session79Premises`, `TASK4491_PLUS_PREMISE_CLASSES.json`) stays byte-identical; Session 80 classes live in a new table with reasons for every difference.
