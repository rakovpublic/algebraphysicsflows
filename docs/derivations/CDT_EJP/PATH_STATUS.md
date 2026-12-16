# P7 — CDT–Exceptional Jordan Pair bridge (Session 69, T2916–T2930)

Independent of P1/P4: nothing is imported from the CDT–DA/O or CDT–TwoTier paths. Operation `CCDRFinitePath.cdt-exceptional-jordan-69` [slices, length] (<= 16 vertices); flow `DAOModuleFlow.cdtExceptionalJordan69`; test `Session69CausalPathsTest#p7CdtFibreTransferSelectorAndAction`. Values below are for [3,2].

| Node | Kind | Exact result | Status |
|---|---|---|---|
| P7.carrier | carrier/map | Albert pair fibre per vertex, 6 vertices, 162 complex dims; vertex -> section map; section pair = direct product (identity 0 failures) | PROVEN_AND_IMPLEMENTED (T2916), PROVEN_COMPUTER_ASSISTED (T2917) |
| P7.incidence | causal operator | forward incidence: 24 homomorphism defects, 32 derivation defects | NO_GO_SCOPED (T2918) |
| P7.reversal | involution | vertex-permutation automorphism (0 defects); not kappa; not a derivation (18) | PROVEN_COMPUTER_ASSISTED (T2919) |
| P7.transfer | transfer | averaging fails product preservation 32/32 | NO_GO_SCOPED (T2920) |
| P7.action | action | trace and cubic norm density invariant under all 52 f4 derivations | PROVEN_COMPUTER_ASSISTED (T2929) |
| P7.selector | tripotent/saturation selector | asynchronous local E_kk (5 of 6 vertices): section tripotent, Peirce 5/80/77; no CDT-derived selector or chi_D^sat | PROVEN_COMPUTER_ASSISTED (T2923); OPEN (T2921, T2922) |
| P7.peirce | Peirce transition | per selected vertex 1/16/10 and rank-2 residual | PROVEN_COMPUTER_ASSISTED (T2924) |
| P7.interface | interface/horizon | per-vertex W_1/2 = bi-Cayley sector; boundary incidence untested | PARTIALLY_PROVEN (T2927) |
| P7.refinement | refinement | pullback 0 defects; midpoint defect 16 | PROVEN_COMPUTER_ASSISTED (T2928) |
| MAP P7.slice -> Jordan rank | MAP | slice dims 1, 2, 3 all give fibre rank 3 (section ranks 6, 12, 24); no structure-preserving map | UNDERDETERMINED (T2925, T2926) |

**SpatialDimensionBridge contract (T2858).** A 3->2 claim needs (i) an independently defined spatial carrier, (ii) a proved structure-preserving map from it to Jordan rank / Peirce sectors, (iii) naturality under local dynamics and refinement. None is available, so the bridge returns UNDERDETERMINED. Jordan rank 3 -> 2 is an algebraic fact only.
