# PR-P9-LIN

Operation: `CCDRFinitePath.line-in-cone-p9-74`; tasks: T3695, T3696, T3789.

Session 74 pre-registration (prompt section 0.8, two-commit protocol). Registered in commit 1 ("prereg: ...") before any evaluation of the selection
outcome; commit 1 contains only the principle files and the ledger. Base: 5878683 (Block A hygiene + gated Block B operations; no Block C-G code exists at
registration). Infrastructure known before this file (disclosed): the Session 69-73 carriers and frame (e1, e2 = colinear rank-one pair, f1 in V0(e1),
quadrangle v, w), k (46), Peirce (1, 10, 5), the native trilinear Phi and its so(10) invariance, the Block B outputs (Kaehler-Dirac, transports, CFS spin spaces).
Provenance (section 0.9): the line-in-cone idea was supplied by the external audit (G7) knowing that a point-plus-line stabiliser can give g; it carries
weight only where the path structure derives it. No value of the statistic below on competing configurations was computed before registration. This
file is never edited after its result is known.

Carrier: N bosonic frames x_j in the label alphabet A of PR-P7-LIN (rank-one members only); fermionic spin spaces S_j = im F_j, F_j = D(x_j, x_j) acting on
W (Block B cfs-spin-w-74). Kernel operator P(i, j) = pi_i F_j : S_j -> S_i (pi_i the trace-form orthogonal projection onto S_i), closed chain
A_ij = P(i, j) P(j, i) on S_i, Lagrangian L_ij = Tr A_ij^2 - (Tr A_ij)^2 / (2 dim S_i), action S = sum_{i != j} L_ij.
Candidate line: for a pair (i, j) the kernel defines the line span(x_i, x_j) only through A_ij; no interpolation or cone condition is added by P9.
Statistic: for N = 2, 3, 4, 5, 6 the complete enumeration of multisets of N frames from the rank-one alphabet, the minimisers of S and the relation
census (identical / colinear-decomposable / orthogonal / other) of every pair in every minimiser.
Verdict rule: the kernel construction "imposes the line condition" iff every minimiser at every tested N has only identical or colinear-decomposable
pairs and the colinear-decomposable relation occurs; "selects orthogonal" iff all minimiser pairs are orthogonal; otherwise mixed (record the census).
Scope: the stated alphabet and N only; no general P9 statement from one N. Tie-break: none.
