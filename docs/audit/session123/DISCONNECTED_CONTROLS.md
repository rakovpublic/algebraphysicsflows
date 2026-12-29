# Independent disconnected-source adverse controls

These are `TRIVIAL_WITNESS` mathematical controls, **not** extra members of the
original 16-configuration source catalog or selected physical sources. The actual
catalog has connected Gram graph in all 16 cases. The Java native-source
constructor's disconnected branch is therefore **not exercised by that catalog**.
The zero trace-kernel and generic zero-generator controls are also distinguished
from a native zero-dimensional ray algebra, which the catalog does not contain.

The controls use the SAME already independently reconstructed ten bit-Clifford
matrices, full 16-dimensional even module, exact Q(i) arithmetic and direct
full-Hom multiplication as `tools/session123/independent123.py`. No new production
engine or supplied physical choice is introduced. See the executed certificate
`evidence/DISCONNECTED_CONTROLS.json` and `VERIFICATION.json`.

## Witness 1: connectedness is essential to point = trace kernel

Take the orthogonal pure spinors `1` and `e0 wedge e1`, masks 0 and 3. Computing
all native ray and point equations gives dimensions 13 and 11. The entire linear
trace kernel has dimension 12 and its full cubic tensor vanishes. Thus the point
algebra is strictly smaller than the greatest trace-free algebra here. This is
an actual counterexample to dropping Theorem 3's Gram-connectivity hypothesis,
not a counterexample to Theorem 3. A common scalar ray character does not exist.

## Witness 2: zero linear trace need not imply zero cubic trace

Take the three pairwise orthogonal pure spinors with masks 0, 3 and 5. In the
existing Cartan basis `H_j=Gamma_j Gamma_(j+5)`, use coefficients
`(0,0,3/2,-1/2,0)`. Its source phases are exactly `(1,1,-2)`. On the FULL
48-dimensional Hom carrier the linear trace is zero, while the symmetrized cubic
trace is `-192 i`. This validates the need to compute the cubic tensor on the
full linear kernel rather than assuming cancellation from the linear test.
It is a finite mathematical control, not physical anomaly cancellation.

## Reproduce from the repository root

The following compact recipe reproduces the same two mathematical assertions.
The certificate additionally records the SHA256 of the full scratch script as
actually executed; that scratch-script hash is not a hash of this shortened
recipe.

```python
import sys
from fractions import Fraction as F
sys.path[:0] = ['tools/session123', 'tools/session122', 'tools/session120']
import independent123 as v
n = v.n
M, Z, mm = n.M, n.Z, n.mm

def p(mask):
    x = M(16, 1)
    x.d[n.EVEN.index(mask)][0] = Z(1)
    return x

def span(ps):
    return M(16, len(ps), [[x.d[i][0] for x in ps] for i in range(16)])

ps = [p(0), p(3)]
w = span(ps)
g, point = n.kernel(n.equations(ps)), n.kernel(n.equations(ps, True))
xs = [n.lin(n.SP, n.column(g, j)) for j in range(g.c)]
ys = [mm(w.H(), mm(x, w)) for x in xs]
linear, _ = v.tensors([v.hom(x, y) for x, y in zip(xs, ys)])
k = n.kernel(M(1, g.c, [[Z(z.i) for z in linear]]))
xk, yk = v.restricted(xs, k, 16), v.restricted(ys, k, 2)
_, cubic = v.tensors([v.hom(x, y) for x, y in zip(xk, yk)])
assert (g.c, point.c, k.c) == (13, 11, 12)
assert all(not z for a in cubic for row in a for z in row)

w = span([p(0), p(3), p(5)])
x = M(16, 16)
for j, t in enumerate([F(0), F(0), F(3, 2), F(-1, 2), F(0)]):
    x = x + n.SP[n.PAIRS.index((j, j + 5))].scale(Z(t))
y = mm(w.H(), mm(x, w))
n.eq(mm(x, w), mm(w, y), 'actual native source-ray invariance')
assert [y.d[j][j].i for j in range(3)] == [F(1), F(1), F(-2)]
linear, cubic = v.tensors([v.hom(x, y)])
assert linear == [Z()] and cubic[0][0][0] == Z(0, -192)
```
