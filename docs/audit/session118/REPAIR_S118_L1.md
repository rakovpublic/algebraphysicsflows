# S118 sole grouped repair — export snapshot, not mathematics

K0 source freeze: `25e697848e3e44d79f4d72c391bbd807d330c31c`, manifest SHA256 `65851d5bb03a92b1801f4e3069f95801651a00c8b772407c7b2f5c56ac0ebe3f`.
K0 raw evidence retained in commit `c59df52e6d0d5f7d1c45df6d491f4f6eced285d4`.

K0 Java: **5 PASS**. K0 independent: **FAIL**, after 101 matrix identities / 7,592 entry comparisons, 484 scalar/domain assertions and 1,679 semantic bindings. Those partial counters are not complete independent acceptance and are never pooled with a later epoch.

The new test put its local `vectorRows` array directly in a mutable export map, then deliberately mutated that array to99 to check the production result's defensive copy. Production correctly returned an unchanged fresh array and Java passed; the export map still referenced the mutated local array, so the independent check correctly rejected `[99,0,0]`. The actual derivative matrices had already matched the independent reconstruction. This was a test-export snapshot defect, not a producer or mathematical failure.

**Single repair:** clone all three local witness-index arrays at their export-map insertion. No production file, mathematical formula, assertion, independent driver or authority changes. The failed K0 export/logs/receipts remain unchanged.

The affected unit is the five-method new shared-export test class: a/b/c write the other portions of the single export and d serializes it. Re-running that class produces one coherent same-instance export; mixing accepted fields from K0 with new fields from another instance would obscure epoch and parent boundaries. No predecessor test or full suite is run. Existing `/tmp/s118-K0` build output can be reused because production bytes/roots are unchanged; changed test sources may be recompiled, which is not execution of those other tests.

L1 is frozen separately before its affected Java and combined independent invocations. The repair allowance is now exhausted. Any further failure is reported without another acceptance cycle. Final outcomes are in `VERIFICATION_S118.json`; this note is not a success receipt.
