# PR-TAU-82 — A1 edge quotient pairing and the four-level transport ladder (AD-35)

Operations: `CCDRFinitePath.tau-pairing-82`, `CCDRFinitePath.tau-transport-82`. Tasks T5041–T5060.



* Edge data: pure x, y with dim(L_x ∩ L_y) = 3 (A1 edge), N = L_x ∩ L_y, g the native A0 form; τ_xy(ā, b̄) = g(a, b) on L_x/N × L_y/N.
* Levels judged independently: NATIVE_EDGE_PAIRING (canonical, well-defined, perfect, equivariant, inputs from registered P7 builders), NATIVE_PATH_TRANSPORT (canonical map between L_v/N_uv and L_v/N_vw compatible with reversal and composition), NATIVE_CONNECTION (coherent on the actual complex: cocycle/locality), NATIVE_HOLONOMY (well-defined loop transport supported by a native connection). Level 1 never promotes levels 2–4.
* Any choice of complement, basis, trivialisation or fold plane makes a map non-canonical. Any flatness/common-N requirement is a new premise (G6 fails; R1 to A3 if equivalent).
* Holonomy is reported undefined (not zero) wherever transport is undefined.
