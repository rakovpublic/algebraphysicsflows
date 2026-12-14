# Session 56 mathematical results (T1331–T1360)

All statements below are exact rational computations on the native carrier unless a line explicitly says otherwise. The carrier is
`CDTGluedCarrier.Four` obtained through `CDTChiralCompletion.ctx(face, alpha)` at `face = 5`, `alpha = 3/4`; it is a real
32-dimensional module with invariant form `h`, the colour operators, the carrier weak operators, the complex structure `J`, the grading
`Gamma`, the Dirac operator `D0`, and the two isotype projections `P_s`, `P_t`. No Standard-Model representation, quantum number, coupling or
generation count is supplied anywhere in this session.

Status labels used here are the labels of the task records: `PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`,
`CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

## 1. Baseline, independent verification, and the ExactJet audit (T1331–T1333)

### 1.1 Provenance

Session 56 starts on branch `ccdr-derivation-audit` at
`194fb3f1ac9e654e9c66b77d20df6e825c5c922b` (tree `401670858af28cc58913772bbef9ff7739af6173`, parent
`10e1b9b373389b871c68fb5e1fa9a8a3fc0ccd67`, message `upd`, author/committer `Your Name <you@example.com>`, unsigned). The working tree
was clean and equal to `origin/ccdr-derivation-audit` at the start. The commit is a Session 55 commit; Session 56 does not rewrite it.

### 1.2 Independent re-run of the Session 55 tree

The commit `194fb3f` was checked out in an isolated worktree and tested without using the Session 56 working tree:

| Check | Command | Result | Evidence |
|---|---|---|---|
| Session 55 JUnit | `mvn -B -Dtest=Task1301PlusSession55Test test` in `groupimp` | 14 tests, 0 failures, 0 errors, BUILD SUCCESS, 30.603 s | `docs/audit/evidence/session55-hsp/maven_session55_tree_rerun.txt` |
| Session 55 independent Python controls | `python -m unittest discover -s tools -p test_task1301_plus_independent.py -v` | 21 tests, OK, 66.214 s | `docs/audit/evidence/session56/logs/python_task1301_plus_independent.txt` |
| HSP dependency graph | `python tools/task1301_plus_controls.py` | exit 0, graph metrics printed | `docs/audit/evidence/session56/logs/python_task1301_plus_graph.txt` |

A first Maven attempt was run at the worktree root rather than in `groupimp`; it failed immediately with "no POM in this directory". That
failed run is retained as `docs/audit/evidence/session55-hsp/maven_session55_tree_failed_nopom.txt`. It establishes the scope of the
successful run and is not hidden.

The literal placeholders `{{FINAL_HEAD}}`, `{{VERIFICATION}}`, `{{PYTIME}}`, `{{BASELINE}}` and `{{VERIFICATION_LINE}}` in the Session 55
report, task records, result registry and independent-verification note were replaced with the measured facts above. No mathematical claim
of Session 55 was changed by this repair.

### 1.3 ExactJet and curvature adversarial tests

`Task1333ExactJetAdversarialTest` contains six tests; all pass (`OK (6 tests)` direct JUnit, and 6/6 in Maven). They check:

1. `reciprocalIsExactInTruncatedRing`: for `f = 2 + u0 + 3 u1 + e` and for `g = -5/3 + (2/7)u0 - u1`, `f * f^{-1} = 1` and
   `g * g^{-1} = 1` exactly in the truncated jet ring.
2. `zeroConstantTermIsRejected`: a jet with zero constant term and the zero jet are rejected by `reciprocal()`.
3. `derivativeLosesOneOrderAndStopsAtZero`: `d(u^3)/du = 3u^2`, `d^2(u^3)/du^2 = 6u`, `d^3(u^3)/du^3 = 6`, and the next derivative is
   identically zero.
4. `epsilonTruncationAndUnitPivotInverse`: `e^2 = 0`, `(1+e)(1-e) = 1`, and the exact 2x2 inverse of a unit-pivot matrix with parameters
   `2+u`, `v`, `v`, `2+e` multiplies back to the identity.
5. `singularAndNonSquareDataAreRejected`: a matrix with zero determinant at the base point is rejected; the determinant of
   `diag(2+u, 3)` is exactly 6; a non-square curvature matrix is rejected.
6. `roundSphereScalarCurvatureAndFlatControl`: for `R = 1, 2` the round sphere metric in stereographic coordinates gives scalar curvature
   `2/R^2` and zero Einstein tensor; the flat metric gives zero scalar curvature and zero Ricci tensor.

The audit found no defect in `ExactJet`. The tests target the failure modes on which the Session 55 geometry relies: truncation, exact
reciprocal series, derivative order loss, pivoting, cofactor determinants, singular input and a known non-flat curvature.

## 2. Native commutants, the square of J, and the compact commutant (T1334–T1342)

### 2.1 Definitions

For a list of operators `g` on the 32-dimensional carrier,

- `Comm(g) = {X : X y = y X for every y in g}` is computed as an exact rational nullspace;
- `Comm_h-skew(g) = {X in Comm(g) : h X + X^T h = 0}` is computed with the invariant form `h`;
- `span(g)` is the exact rank of the stacked coefficient matrix;
- `closed(g)` means that for every pair `a, b` in a basis of `g`, the commutator `[a,b] = ab - ba` lies in the span;
- the Killing form and the Lie centre are computed by `LieStructure` on the exact operator basis.

### 2.2 Exact output of `native-commutant-audit`

`nativeCommutantAudit56([5, 3/4])` returns the 4 x 8 matrix

```
row 0: [ 96,  64,  32,  16,   8,   2,  2,  2 ]
row 1: [320,  20,   4,   3,   3,   3,  3,  1 ]
row 2: [ 32,   4,  12,   1,   1,   1,-12,  1 ]
row 3: [148,   3,   2,   6,   8,   6,  1,  1 ]
```

The meaning of the entries is fixed by the operation Javadoc. The values used below are:

| Quantity | Value |
|---|---|
| `dim Comm(colour)` | 96 |
| `dim Comm(colour, J)` | 64 |
| `dim Comm(colour, J, Gamma)` | 32 |
| `dim Comm(colour, J, Gamma, D0)` | 16 |
| `dim` of its `h`-skew part | 8 |
| Lie centre of the compact commutant | 2 |
| number of simple ideals / number of 3-dimensional simple ideals | 2 / 2 |
| `dim Comm(weak)` on the full carrier | 320 |
| `dim Comm(colour, weak, J, Gamma)` | 20 |
| `dim Comm(colour, weak, J, Gamma, D0)` | 4 |
| `span(weak)` and its Lie dimension | 3 and 3 |
| `span(weak P_s)` and `span(weak P_t)` on the + isotype | 3 and 3 |
| full-carrier `n`, `rank P_s`, `rank P_t` | 32, 8, 24 |
| `dim Comm(weak P_s)` on the 16-dimensional + isotype | 148 |
| Killing rank / trace-form rank / derived dimension of the compact commutant | 6 / 8 / 6 |

### 2.3 J is not a complex structure over Q

Writing `I = 1_32`, the audit computes

```
J*J = -12 I,          J*J + I = -11 I.
```

Consequently `rank(J*J + I) = 32` on the full carrier. The first 16 x 16 block (the + isotype) gives `J^2 = -12 I_16`, hence
`rank(J^2 + I_16) = 16`. The audit flags `J^2` as scalar (coefficient `-12`) and `J^2 = -1` is false. The rescalings are:

```
(J/2)^2 = -3 I,          (J/(2 sqrt(3)))^2 = -I.
```

Only the second rescaling is a complex structure, and it requires adjoining `sqrt(3)` to `Q`. The native rational operator is therefore not
a `Q`-rational complex structure. This is a scoped `NO_GO`; it does not say that no complex structure exists after a field extension.

### 2.4 The compact commutant

The `h`-skew part of `Comm(colour, J, Gamma, D0)` is 8-dimensional. The audit certifies all of the following in one matrix identity pass:

- every basis element is `h`-skew: `h X + X^T h = 0`;
- every basis element commutes with every colour generator, with `J`, with `Gamma` and with `D0`;
- the basis is closed under the commutator;
- the Lie centre has dimension 2;
- there are two simple ideals, both of dimension 3;
- the derived algebra has dimension 6 (the two simple ideals);
- the Killing form has rank 6 and inertia `(0, 6, 0)` on the derived algebra;
- the trace form on the 8-dimensional basis has rank 8 (its leading principal minors are
  `-48, 6912, -663552, 5308416, -254803968, 14013981781917696/30625, -64229666085864971698176/937890625, 9249071916364555924537344/937890625`).

Thus the compact commutant is, as a real Lie algebra, `su(2) + su(2) + u(1)^2`: two 3-dimensional simple ideals and a 2-dimensional
centre. The 2-dimensional centre is the remaining compact direction. The value is computed by `LieStructure.centre`; the older
`SparseOperatorAlgebra.centre` routine returns 0 on the same basis and is not used for this row. This is recorded as an implementation
correction, not as a change of physics.

### 2.5 Weak algebra and isotypes

The eight weak generators on the full carrier have a faithful 3-dimensional image: `span(weak) = 3` and the abstract Lie dimension is 3.
On the + isotype the projections `W_s = weak P_s` and `W_t = weak P_t` both have span 3, and the weak algebra preserves both isotypes
(flag 1). The exact ranks of the isotype projections are `rank P_s = 8`, `rank P_t = 24` on the full carrier and `4`, `12` on the + isotype.
These values replace guessed 16/16 dimensions.

### 2.6 What Section 2 does not show

The computation identifies a compact operator algebra and its structure. It does not identify a Standard-Model gauge group, a
representation, a hypercharge, a coupling or a generation count. `J` is not a rational complex structure, and the 2-dimensional centre is
not a `u(1)_Y` derivation.

## 3. The conditional weak-algebra family (T1340, T1343–T1347)

### 3.1 Premise

The weak operators are defined on the full carrier. To compare them on the two isotypes one must identify the two 16-dimensional isotype
spaces. No native commuting operator in the audited carrier supplies that identification (the Session 54 result T1248 is retained). The
whole of Section 3 is therefore **CONDITIONAL** on the both-isotype (diagonal graph) premise.

### 3.2 Equal structure constants and a rational automorphism

On the + isotype put `W_{s,i} = W_i P_s` and `W_{t,i} = W_i P_t`. The audit checks:

```
W_{s,i} W_{t,j} = W_{t,j} W_{s,i} = 0       for all i, j,
f^s_{ij}{}^k = f^t_{ij}{}^k                 for all i, j, k,
```

where `[W_{s,i}, W_{s,j}] = sum_k f^s_{ij}{}^k W_{s,k}` and similarly for `t`. For every rational `t` define

```
cos(t) = (1 - t^2)/(1 + t^2),      sin(t) = 2t/(1 + t^2),
R(t) = [[cos, 0, sin], [0, 1, 0], [-sin, 0, cos]].
```

`R(t)` is an exact rational rotation about the middle generator. The audit verifies the automorphism identity

```
sum_{p,q} R(t)_{ip} R(t)_{jq} f_{pq}{}^k = sum_m f_{ij}{}^m R(t)_{mk}
```

for all `i, j, k`, and `R(t) e_1 = e_1`. The rotation therefore fixes the gluing generator `X = W_{s,1} + W_{t,1}`.

### 3.3 The graph closes exactly

Define

```
g_{t,i} = W_{s,i} + sum_j R(t)_{ij} W_{t,j}.
```

Using cross-annihilation and the automorphism identity,

```
[g_{t,i}, g_{t,j}]
 = [W_{s,i}, W_{s,j}] + sum_{p,q} R(t)_{ip} R(t)_{jq} [W_{t,p}, W_{t,q}]
 = sum_k f_{ij}{}^k W_{s,k} + sum_{p,q,k} R(t)_{ip} R(t)_{jq} f_{pq}{}^k W_{t,k}
 = sum_k f_{ij}{}^k (W_{s,k} + sum_m R(t)_{km} W_{t,m})
 = sum_k f_{ij}{}^k g_{t,k}.
```

So `g_t = span{g_{t,1}, g_{t,2}, g_{t,3}}` is a 3-dimensional algebra with the same structure constants. This is an exact identity, not a
numerical closure test. The earlier report of `closure = 0` was produced by a stale compiled class; after recompilation the same code gives
`closed = 1` for every tested `t`. That earlier value is corrected as an implementation artefact, not a mathematical failure (F56-2).

### 3.4 Compactness and distinctness

For each tested `t`, the trace form `k_{ij} = Tr(g_{t,i} g_{t,j})` is negative definite: its leading principal minors alternate in sign.
The audit therefore certifies a compact 3-dimensional real algebra. The tested rational values are `t = 0, 1/3, 1/2, 1, 2` (five values in
the JUnit path; the six-value run adds `t = 3`). For each pair of distinct tested values, `span(g_t union g_s) > 3`, so the algebras are
pairwise distinct. The six-value output is:

```
row 0: [16, 3, 3, 1, 1, 1, 6, 6]
t = 0:   [0,   1,   0,   3, 1, 1, 1, 1]
t = 1/3: [1/3, 4/5, 3/5, 3, 1, 1, 1, 1]
t = 1/2: [1/2, 3/5, 4/5, 3, 1, 1, 1, 1]
t = 1:   [1,   0,   1,   3, 1, 1, 1, 1]
t = 2:   [2,  -3/5, 4/5, 3, 1, 1, 1, 1]
t = 3:   [3,  -4/5, 3/5, 3, 1, 1, 1, 1]
```

The five-value JUnit run has the same first five rows and `#parameters = #distinct = 5`. Since `t` ranges over the rational circle, the
family is infinite; the six computed points already show that the compact algebras containing `X` are not a single point.

### 3.5 Conditional conclusion

Conditional on the both-isotype identification, the native gluing generator is contained in a one-parameter family of distinct compact
3-dimensional algebras with the same structure constants. Native data do not select one member. This is a scoped `NO_GO` for uniqueness,
not for existence, and the existence statement itself remains `CONDITIONAL` on the identification premise. No weak gauge group is derived.

## 4. The complete self-adjoint Higgs fluctuation space (T1348–T1351, T1354)

### 4.1 The space

The eight inner fluctuations `Phi_i` span an 8-dimensional space. The `h`-self-adjoint subspace

```
F_sa = {X in span(Phi_i) : h X = X^T h}
```

is computed to have dimension 4. It contains `D0`, and a trace-orthogonal basis of the remaining three directions `H_1, H_2, H_3` is
constructed. The exact Clifford certificate is

```
D0^2 = 1 I,     H_1^2 = 12 I,     H_2^2 = 1 I,     H_3^2 = 12 I,
{H_i, H_j} = 0 for i != j,     {D0, H_k} = 0.
```

The native normalisation is `c = (c_0, c_1, c_2, c_3) = (1, 12, 1, 12)`, not `(1,1,1,1)`. Rescaling the `H_k` to unit square would change
the numerical coefficients but not the degeneracy statement.

### 4.2 Every field in the space satisfies D^2 = rho I

For `D = (1+s) D0 + y_1 H_1 + y_2 H_2 + y_3 H_3`, the Clifford relations give the exact identity

```
D^2 = rho I,
rho = (1+s)^2 c_0 + y_1^2 c_1 + y_2^2 c_2 + y_3^2 c_3
    = (1+s)^2 + 12 y_1^2 + y_2^2 + 12 y_3^2.
```

The audit tests a deterministic rational grid: `s` in `{-1/2, -1/3, 0, 1/3, 1/2}` and each `y_k` in `{-1/2, 0, 1/2}`, i.e.
`5 * 3^3 = 135` fields. All `135/135` satisfy `D^2 = rho I` exactly. The matrix entries of the audit are

```
row 0: [8, 4, 3, 135, 135, 1, 1, 12, 1, 12]
row 1: [2, -64, 1, 3, 0, 1, 1, 1, 32, 1]
row 2: [1/3, 1/2, 203/36, 11977/81, 203/36, 11977/81, 1, 1, 1, 1]
row 3: [3, 0, 0, 1, 1, -48, 1, 0, 0, 0]
```

### 4.3 The potential is radial and does not select a ray

With the spectral-action normalisation used in Session 54, and with `n = 32`, `f2 > 0`, `f0 > 0`,

```
Tr D^2 = n rho,     Tr D^4 = n rho^2,
V = -f2 Tr D^2 + (f0/2) Tr D^4
  = n (-f2 rho + (f0/2) rho^2)
  = 32 (-2 rho + rho^2/2)      for f2 = 2, f0 = 1.
```

`V` is bounded below because `f0 > 0`. Its stationary point is `rho* = f2/f0 = 2`, and

```
V_min = -n f2^2 / (2 f0) = -64.
```

The gradient of `rho` in the four coordinates `(s, y_1, y_2, y_3)` has rank 1 at the chosen point, and the minimum set
`rho = rho*` has dimension `dim F_sa - 1 = 3` (codimension 1). It is an ellipsoid, not a ray. The central direction `y = 0`,
`1 + s = +/- sqrt(rho*)`, lies in the minimum set over `R` (it is not rational when `rho*` is not a rational square); the ellipsoid also
contains non-central points. Thus the potential selects neither a unique ray nor a non-central direction: the whole ellipsoid is degenerate. For reference, `V(D0) = -48`, which agrees with the formula at `rho = c_0 = 1`.

The audit's `row 3` also confirms that there are three positive `H` squares, no negative or zero ones, and that the potential is bounded
below. This is a much stronger statement than testing one selected field; it is still not a derivation of a physical Higgs field.

### 4.4 Equal-rho fields have equal spectral data

The two fields

```
A: s = 1/3, y = (1/2, 1/3, 1/4)
B: s = 1/3, y = (-1/2, -1/3, -1/4)
```

have the same `rho = 203/36`. The audit verifies `D_A^2 = D_B^2 = (203/36) I`, equality of the cutoff traces
`Tr(1 - D^2/L^2)^2` (the exact common value is `32 (1 - 203/36)^2 = 55778/81`), and equal potential
`V(A) = V(B) = 11977/81`. They are distinct fields with identical spectral data at this order. This is the mechanism by which the
degeneracy survives: the spectral action sees only `rho`.

### 4.5 Curvature and the scoped NO_GO

The potential in the audited space depends on `rho` only. A curvature-induced constant shift of `rho*` (Session 54 recorded such a shift;
Session 56 does not re-derive it) would not introduce a direction-dependent term, so it would still leave a radial potential and an ellipsoid
of minima. Therefore curvature does not lift the degeneracy in this space. This is a scoped `NO_GO` (B56-2 / F56-4). No breaking
direction, no Higgs mass and no physical scalar are derived.

## 5. Retained scoped results (T1352–T1357)

These tasks recheck earlier results against the Session 55 tree and the Session 56 audits. They are retained with their original scope; no
claim is upgraded.

### 5.1 OP20 and hypercharge (T1352, B56-1)

At face 5, `alpha = 3/4`, every product-geometry datum is `S`-even. The exact computation gives 330 `S`-odd words with zero non-zero
traces. Session 56 adds no `S`-odd datum. The hypercharge ray remains a scoped `NO_GO`; an `S`-odd invariant or a physical ambient
orientation coupled to an `S`-odd operator is still required.

### 5.2 External isometries are not gauge (T1353, B56-2)

The external `S^3` is physical space, not an internal fibre. Its isometry algebra is exactly `so(4) = su(2)_L + su(2)_R` as a global
symmetry; there are no metric components `g_{mu a} = A_mu^I K_I^a` on physical space and hence no gauge field. The scoped `NO_GO` of
B54-3/B55-3 is retained. A gauge interpretation requires an internal fibre, which native data do not select.

### 5.3 RVM curvature ratio (T1355)

Conditional on RVM variant A and dust, the ratio of the dynamical to the geometric curvature parameter is `1/(1 - 3 nu)`. With the OP11
prior `nu = 0.00508 = 127/25000`,

```
1 - 3 nu = 24619/25000,      1/(1 - 3 nu) = 25000/24619 = 1.0154758...
```

This is a numerical comparison with a supplied prior, not a fit and not a derivation of `nu`.

### 5.4 Curved radion (T1356, B56-10)

With internal curvature only, `V(x) = Lambda - a x + b x^n` has no stationary point for any `Lambda` when `b = 0`. With supplied flux and
`n = 2`, `a = 1`, `b = 1/8`, `Lambda = 1`, the radion-only potential has `x* = 4`, `V'' = 1/4`, `V* = -1` (AdS, or a dS window for other
`Lambda`). The flux quantum `Q` is supplied. Shape modes and full stability are not analysed; B56-8 remains `OPEN`.

### 5.5 R_c and N (T1357, B56-6)

`R_c` is a free scale evolved by the Friedmann equation. `N = 2 pi^2 R_c^3 / l^3` requires a supplied cell size `l` and is a definition,
not a normalisation condition. HSP does not fix `R_c` or `N`; B55-7 is retained as `BLOCKED_WITH_EXACT_REASON`.

## 6. Verification, evidence and limitations

### 6.1 Executed checks on the Session 56 tree

| Check | Result | Evidence |
|---|---|---|
| Targeted Maven: `ConcreteAlgebrasTest`, `Task1342PlusSession56Test`, `Task1333ExactJetAdversarialTest`, `Task1301PlusSession55Test` | 33 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS | `docs/audit/evidence/session56/logs/maven_targeted_final.txt` |
| Direct JUnit of the two Session 56 test classes | 9 tests, OK | `docs/audit/evidence/session56/logs/junit_session56.txt` |
| Independent Session 55 Python controls | 21 tests, OK | `docs/audit/evidence/session56/logs/python_task1301_plus_independent.txt` |
| Independent Session 56 symbolic controls | OK (Jacobi, automorphism, graph compactness, Higgs identity/minimum) | `docs/audit/evidence/session56/logs/python_session56_controls.txt` |
| HSP graph metrics | exit 0 | `docs/audit/evidence/session56/logs/python_task1301_plus_graph.txt` |
| Runtime catalogue | 3852 operations, 142 algebra builders | `ConcreteMathematics` count; catalogue manifest test |
| Catalogue rows | 3849 -> 3852 operations (+3); tsv non-empty rows 3850 -> 3853 including the header | `groupimp/src/test/resources/mathematics/concrete-catalog.tsv` |

The targeted Maven run is the declared gate. A full `mvn clean verify` was also attempted; its log is recorded in
`docs/audit/evidence/session56/logs/maven_full_final.txt`, and the result of that run is reported in the verification summary. The full run
is not used to upgrade any claim.

### 6.2 Independent controls

`tools/task1331_plus_session56_controls.py` is a separate symbolic implementation. It uses `sympy`, not the Java result tables, and checks:

- the Jacobi identity for the structure constants;
- that `R(t)` is an automorphism fixing the gluing generator;
- that the graph closes and has a negative-definite trace form;
- the Higgs identity and minimum with `c = (1, 12, 1, 12)`.

The script prints `Session 56 independent controls: OK` and exits 0. The Python controls for Session 55 are a separate module and were
re-run independently on the Session 55 tree (21/21 OK).

### 6.3 Failed runs and limitations

- The first Session 55 Maven attempt failed for a missing POM at the worktree root; it is retained as failed-run evidence.
- An earlier full Maven run (`maven_initial.log`) was interrupted after the targeted run gave the gate; it is retained as
  `maven_initial_interrupted_stale.txt`, not as a successful full-suite result.
- The full `clean verify` run on the final tree is recorded in `maven_full_final.txt`; if it is incomplete or fails, the targeted 33-test
  gate above still stands, and the failure is reported rather than hidden.
- CI was not run: GitHub has no workflow for this branch and reports 0 statuses and 0 check runs (`CI_NOT_RUN`).
- No physical Standard Model ingredient is derived. The six paths P1–P6 remain independent; only P1 is audited here, and it remains
  `OPEN`. The gate count remains `0/36`.

### 6.4 Summary of new exact results

1. `J^2 = -12 I` on the native carrier; `J` is not a `Q`-rational complex structure (scoped `NO_GO`).
2. The compact `h`-skew commutant is 8-dimensional with Lie algebra `su(2) + su(2) + u(1)^2` (centre 2, two simple 3-dimensional ideals,
   derived 6, Killing rank 6, trace-form rank 8).
3. Conditional on the both-isotype identification, the compact 3-dimensional algebras containing the gluing generator form an infinite
   rational family with equal structure constants; native data do not select one (scoped `NO_GO` for uniqueness).
4. The complete self-adjoint Higgs fluctuation space is 4-dimensional; `D^2 = rho I` for all 135 tested rational fields, with
   `c = (1, 12, 1, 12)`. The potential is radial, bounded below, has a 3-dimensional ellipsoid of minima and does not select a ray. The
   earlier `closure = 0` weak-algebra claim was a stale-class artefact and is corrected.

No statement above is a Standard Model derivation.
