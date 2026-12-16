# P8 — CST–Exceptional Jordan Pair bridge (Session 69, T2931–T2945)

Independent of P2/P5 and of P7: no CDT map or result is reused. Operation `CCDRFinitePath.cst-exceptional-jordan-69` [1 chain4 | 2 diamond | 3 antichain3]; flow `DAOModuleFlow.cstExceptionalJordan69`; test `Session69CausalPathsTest#p8CstOrderAutomorphismsLinksAndSelectors`.

| Node | Kind | Exact result | Status |
|---|---|---|---|
| P8.carrier | carrier/map | Albert fibre per element; restriction to induced subposets is a pair homomorphism (0 defects) | PROVEN_AND_IMPLEMENTED (T2931), PROVEN_COMPUTER_ASSISTED (T2936) |
| P8.order | causal operator | link operator: homomorphism iff each element has <= 1 past link (chain 0, diamond 6 defects); causal matrix never (30, 24); no derivations | NO_GO_SCOPED (T2933) |
| P8.automorphism | symmetry | |Aut| = 1, 2, 6 induce pair automorphisms (0 defects) | PROVEN_COMPUTER_ASSISTED (T2935) |
| P8.action | functional | no CST saturation functional | OPEN (T2938) |
| P8.selector | selector | two distinct Aut-invariant selections (all E00 / all E11) on every poset | UNDERDETERMINED (T2939) |
| P8.peirce | Peirce transition | fibrewise Albert split available; overlap compatibility untested | OPEN (T2940) |
| P8.interface | interface/horizon | not constructed | OPEN (T2942) |
| MAP P8.order-geometry -> Jordan rank | MAP | ordering fractions 1, 5/6, 0 vs Jordan rank 3 always | UNDERDETERMINED (T2941) |
| MAP P8 <-> P7 | MAP | no structure-preserving map constructed | OPEN (T2944) |
