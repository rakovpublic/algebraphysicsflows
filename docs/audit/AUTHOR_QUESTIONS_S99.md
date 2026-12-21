# Author questions S99 (AD-212 onward)

Answered ADs are not reopened. Each question has a default.

| AD | question | default |
|---|---|---|
| AD-212 | Should a source-level nonlinear local update law for V_k between events (needed for native E1/E2 and a native vector field on I3) be supplied, or should I3 stay with ABSENT statuses? | Keep I3 ABSENT; do not supply a law (no fabricated dynamics). |
| AD-213 | Should directional saturation data chi_a (omega_a domain and normalisation, Q99-3.7.2w) be declared as source input, which would make q_sat and E3 computable? | NOT YET: q_sat stays DIRECTIONAL_SATURATION_DATA_ABSENT. |
| AD-214 | Is a native reset map on states (not only 'one direction is removed') part of the source, so that q_event^native can be computed from the spatial fibre rank? | NOT YET: q_event^native NOT_COMPUTABLE; comparator ranks stay EXTERNAL_COMPARATOR / BY_CONSTRUCTION. |
| AD-215 | Should the 276 LOCAL_DATA_ABSENT overlaps be attacked by extending local Q data beyond root vertices (needs a definition of Q at a non-root vertex)? | Investigate only; no assignment at non-root vertices. |
| AD-216 | Should the E8 graded-chirality test be extended beyond the 2A4 Z5-grading (other Kac-coordinate gradings), keeping the 4000 cap? | YES, investigate-only, same cap (AD-204). |
| AD-217 | Should the KK U(1) be admitted as a native action if a source passage defines the circle isometry, or remain SOURCE_CONDITIONAL? | Remain SOURCE_CONDITIONAL until a quoted passage exists. |
