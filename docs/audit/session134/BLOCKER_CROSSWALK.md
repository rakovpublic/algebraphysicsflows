# Session 134 inherited blocker crosswalk

The immutable Session 120 ledger has 4,096 original obligations. This table preserves **all nine** blocker reasons inherited through Session 132, even though Session 133 promoted three of those rows to the *exclusive* scoped category. It does not count the three twice or claim their native blockers are solved.

| Pointer | ID | Original target | Inherited reason | Exclusive Session 134 status |
| --- | --- | --- | --- | --- |
| `/initial_obligations/240` | T11780 | compare source reset and spatial transport | MISSING_SOURCE_EQUATION | BLOCKED |
| `/initial_obligations/2000` | T13540 | compare geometric occupancy and area criteria at scope | MISSING_SOURCE_EQUATION | SCOPED (reason persists) |
| `/initial_obligations/2001` | T13541 | compare geometric occupancy and area criteria at scope | MISSING_SOURCE_EQUATION | SCOPED (reason persists) |
| `/initial_obligations/2002` | T13542 | compare geometric occupancy and area criteria at scope | MISSING_NATIVE_EVENT_TO_MARKING_MAP | SCOPED (reason persists) |
| `/initial_obligations/2004` | T13544 | derive internal right-action transport | MISSING_AUTHENTICATED_PRIMAL_MAP | BLOCKED |
| `/initial_obligations/2008` | T13548 | compare source parity and internal generators | MISSING_SOURCE_PARITY_MAP | BLOCKED |
| `/initial_obligations/2012` | T13552 | establish actual coupled-fold intertwiner | DEPENDENCY | BLOCKED |
| `/initial_obligations/2032` | T13572 | retain OP19 and OP20 residuals honestly | MISSING_SOURCE_EQUATION | BLOCKED |
| `/initial_obligations/2044` | T13584 | state source marking and coupled-fold theorem | MISSING_NATIVE_EVENT_TO_MARKING_MAP | BLOCKED |

**Exclusive item-level replay:** 3,968 not yet triaged + 122 scoped conditional/native target open + 6 blocked = 4,096; **0 fully discharged**. The source constructor inventory still lacks native state-to-measure/clock, first-hit law, occupancy orientation and signed event-to-marking map; later conditional comparisons do not fill those parent slots. Reproduce the row-level statuses and reason preservation with `python3 tools/verify_session134_original_queue_replay.py`. Original ledger SHA-256: `e050603e7554f19aab4035a94126b3f26f2f0ff0ef30509e7c87ad3d4ef2e4e1`.
