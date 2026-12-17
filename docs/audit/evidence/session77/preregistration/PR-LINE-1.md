# PR-LINE-1 — one projective line per star (A3) from the CCDR hard core

Operation: `CCDRFinitePath.hard-core-line-77`; tasks: T4171, T4184, T4292.

Session 77 pre-registration (prompt section 0.9: S77-PREREG commit, strict ancestor of every result commit; base d286177 with the verified Session 76 bundle tip 202e9853 merged as second parent). Written before any Session 77 implementation code exists and before any statistic below is evaluated; never edited after its result is known (revisions are new files with new ids). Infrastructure known before registration (disclosed): Session 69-76 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k (46), so(10) (45), g'' (12/13), e1, e2 colinear pure pair, f1 orthogonal, joint Peirce sectors of (e1, e2) with dims 2,3,3,6,1,1 (S69), A0 = C^10, q, Phi, the S75 every-edge theorem and star stabilisers, the S76 torsor data, commutant and Z6 kernel); toolchain/infrastructure probes reproduced only these previously certified facts. Provenance (section 0.10): every principle below is a test hypothesis, not a native constraint; AD-13 structural mode applies (no action, sign, minimiser, regulator or induced action).

## Native reduction object (fixed before computation)
The only native rank / filtration object on labels is the Jordan rank (Peirce/qRank) filtration of the triple W: rank 2 (generic, Q != 0) ⊃ rank 1 (pure) ⊃ 0. "One dimension at a time" = one rank-reduction step per face: the face values pass from Jordan rank <= 2 to Jordan rank <= 1 (every interpolated value on the face pure). No label-span or isotropic-intersection map is introduced.

## Outcomes
- (i) one reduction step on every face of a star => exactly one projective line per star (A3);
- (ii) => a weaker condition (A1 only; multi-line stars admissible);
- (iii) no implication / no native reduction object.
Test: exact enumeration of vertex stars of the strips [3,3], [4,3], [4,4] (interior hexagon stars and boundary stars) with the centre fixed (WLOG by transitivity of k on the pure cone) and neighbour labels from the alphabet of points on the 10 weight lines through the centre (two points per line plus the centre), counting admissible stars by the number of distinct lines. Map hard core -> star algebra and its kernel are stated.
