# ZIP contents note (Campaign 32, pass 2)

Source tree of `algebraphysicsflows` (branch `ccdr-derivation-audit`, input `fe985c8`) with Campaign 32 passes 1 and 2 applied, uncommitted.
Excluded to keep the archive small: `.git`, `target/`, `__pycache__/`, and `docs/audit/evidence/` except the six JSON files read by tests
(task057/occupation-matrices.json, task060/compact-actions.json, task066/fixed-ten-support-optimum.json,
task072/{angular-family-descent,rotated-support-cap,sphere-position-descent}.json).
`verification/` holds the Maven clean-verify log (1874 tests, 253 suites, BUILD SUCCESS) and the Python unittest log (402 OK).
The exact change set is also delivered as `CCDR_math_campaign32b_from_fe985c8.patch.txt` (apply with `git apply` on fe985c8).
