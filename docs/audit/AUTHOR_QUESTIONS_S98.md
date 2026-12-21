# AUTHOR_QUESTIONS_S98 — proposed AD-200 onward (no answered AD is reopened)

| AD | question | default |
|---|---|---|
| AD-200 | Mode->fold (T7766-T7768): no native nonlinear ADM or box-quotient residual exists. Supply a source nonlinear update equation for the fold, or keep MODE_FOLD_MAP_ABSENT? | Keep MODE_FOLD_MAP_ABSENT; only declared test families branch. |
| AD-201 | Occupancy (T7783-T7786): the SIGNED branch has no stationary point and the trigger-surface direction is NOT_DEFINED. Supply an inner product and trigger surface, or keep NATIVE_ROUTE_UNDERDETERMINED? | Keep NATIVE_ROUTE_UNDERDETERMINED; the S50 extremum stays retired. |
| AD-202 | Cascade (T7802-T7803): no relaxation map or timing boundary rule. Supply a relaxation law, or keep the three timing branches separate with only tau_retrig < tau_relax conditional? | Keep separate; TIMING_ORDER_UNDERDETERMINED and RELAXATION_LAW_ABSENT stand. |
| AD-203 | Q gluing (T7830): 276 of 277 candidate morphisms are undecided because no local Q plane exists at the shared vertex. Supply local Q data at shared vertices, investigate-only? | Investigate-only; GLUING_ABSENT stands. |
| AD-204 | E8 (T7846-T7850): the 4000-candidate budget was reached with G_0 classes between 68 and 87. Raise the budget or require an exhaustive parametrisation proof first? | Keep PARTIAL; no completeness claim without a proof (C24). |
| AD-205 | Adapters (T7883): fold-avalanche is byte-identical and reproduced by the cascade FIXTURE, but the adapter still calls the legacy builder. Require re-routing through fold-cascade-recurrence in S99? | YES in S99, hash identity required. |

Pending carried: AD-195..199 (DEFAULT_PENDING_AUTHOR), AD-85 pending, AD-97 NOT YET.
