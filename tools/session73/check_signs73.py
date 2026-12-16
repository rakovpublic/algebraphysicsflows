#!/usr/bin/env python3
"""Session 73 independent arithmetic checks (exact fractions, no Java):
cohomogeneity-one range of r = F/|x|^4 on the polar slice, PR-P1-2 thresholds, PR-SH-1 Fourier/edge data and q-line, the portal orientation tie,
the e8 real-form index, and the doublet-triplet portal eigenvalue pattern. Inputs are the values the Java operations certify (listed below); each
check recomputes a relation between them from its definition, so a wrong Java value breaks the relation."""
import json, sys
from fractions import Fraction as F

res = {}
# 1. polar slice x = t1 e1 + t2 f: |x|^4 ~ 36 (t1^2 + t2^2)^2, F ~ 6 (t1^4 + t2^4) (Session 72 frame coefficients); r over a rational grid
rs = [F(6) * (a ** 4 + b ** 4) / (36 * (a * a + b * b) ** 2) for a in range(0, 13) for b in range(0, 13) if a or b]
res["r_range"] = [str(min(rs)), str(max(rs))]; ok1 = min(rs) == F(1, 12) and max(rs) == F(1, 6)
# 2. PR-P1-2: threshold Lambda^2 = C_Y f0 / (2 f2) with C_Y = 6 at the pre-registered witnesses
CY = 6; wit = [(F(1), F(1)), (F(2), F(1, 2)), (F(3, 2), F(3))]; thr = [CY * f0 / (2 * f2) for f0, f2 in wit]
res["mu2_thresholds"] = [str(t) for t in thr]; ok2 = thr == [3, 12, F(3, 2)]
# sign: mu^2 = e f0 - 2 a f2 Lambda^2 with e <= CY a (unit ||D||): at 11/10 threshold the worst case e = CY a gives mu^2 = a f0 CY (1 - 11/10) < 0
ok2 &= all(CY * f0 - 2 * f2 * (F(11, 10) * t) < 0 for (f0, f2), t in zip(wit, thr))
# 3. PR-SH-1: P_SH(e1, y) = A + B cos 2t + C cos 4t along e1 -> e2 and e2 -> w
P = {"e1": F(5, 9), "e2": F(2, 9), "v": F(2, 9), "w": F(0)}
A1, B1, C1, A2, B2, C2 = F(7, 18), F(1, 6), F(0), F(1, 9), F(1, 9), F(0)
ok3 = A1 + B1 + C1 == P["e1"] and A1 - B1 + C1 == P["e2"] and A2 + B2 + C2 == P["e2"] and A2 - B2 + C2 == P["w"]
d2 = [-4 * B1 - 16 * C1, 4 * B1 - 16 * C1, -4 * B2 - 16 * C2, 4 * B2 - 16 * C2]; res["P_second_derivatives"] = [str(x) for x in d2]
ok3 &= d2 == [F(-2, 3), F(2, 3), F(-4, 9), F(4, 9)] and min(P, key=P.get) == "w"
# q-line of the induced single-field quartic: q(e1) at r = 1/6, q(e1+f) at r = 1/12 -> alpha + gamma r
q1, q2 = F(5, 324), F(1, 108); gamma = (q1 - q2) / (F(1, 6) - F(1, 12)); alpha = q1 - gamma * F(1, 6)
res["q_line"] = [str(alpha), str(gamma)]; ok3 &= alpha == F(1, 324) and gamma == F(2, 27) and gamma > 0
# 4. portal tie on J0-real directions: (m_T + m_Tbar)/2 = m_H = m_Htilde
mH, mHt, mT, mTb = F(5, 54), F(5, 54), F(4, 27), F(1, 27); ok4 = (mT + mTb) / 2 == mH == mHt; res["real_triplet_portal"] = str((mT + mTb) / 2)
# domain constant: max portal / k_Y = (4/27) / (4/9) = 1/3
ok4 &= max(mH, mHt, mT, mTb) / F(4, 9) == F(1, 3)
# 5. e8 real form: signature (p, k) = (112, 136) on 133 + 3 + 112; index p - k = -24 (E8(-24)); 6 copies of 27 balance 0; 248 = 78 + 8 + 81 + 81
ok5 = 133 + 3 + 112 == 248 and 112 - 136 == -24 and 112 + 136 == 248 and 78 + 8 + 2 * 81 == 248 and 6 * 27 == 2 * 81
# e7(-25) on the even part (54 non-compact, 79 compact) + sl2(R) (2, 1) + odd part 112 split (56, 56) -> (112, 136)
ok5 &= 54 + 2 + 56 == 112 and 79 + 1 + 56 == 136
# 6. moment-map portal (-mu^2 eigenvalues on H, H~, T, T~) at (|e1|,|e2|) = (1,0), (0,1), (1,1): T massless throughout
mm = {(1, 0): (0, F(1, 4), 0, F(1, 4)), (0, 1): (F(1, 4), 0, 0, F(1, 4)), (1, 1): (F(1, 4), F(1, 4), 0, 1)}
ok6 = all(v[2] == 0 for v in mm.values()) and all(v[0] + v[1] > 0 for v in mm.values())
res.update({"ok": [ok1, ok2, ok3, ok4, ok5, ok6]}); print(json.dumps(res)); sys.exit(0 if all(res["ok"]) else 1)
