# S103 finite module and weight table

This is an analytic table for the **actually constructed finite objects**, not a physical Weyl spectrum. The verified typed machine export is `docs/audit/session103/continuation/certificates/intrinsic-completion.json` inside the source ZIP. Actual-action exhaustive branching and native periodic torus projectors now accompany the table. No physical hypercharge or family count is chosen.

## 1. Path-image algebra B and its canonical bimodule

B = M26(C) ⊕ M104(C) ⊕ M2(C). Write its simples W1,W2,W3 in that order.

| Class | Root simple dimension | Rank at each vertex in its component | Total dimension | Regular multiplicity | Tautological multiplicity |
|---|---:|---:|---:|---:|---:|
| W1 | 1 | 1 at 26 vertices | 26 | 26 | 1 |
| W2 | 4 | 4 at 26 vertices | 104 | 104 | 1 |
| W3 | 1 | 1 at 2 vertices | 2 | 2 | 5 |

The tautological **B–commutant bimodule**, not a selected basis in any multiplicity space, is

`(W1 ⊗ C) ⊕ (W2 ⊗ C) ⊕ (W3 ⊗ C^5)`.

The commutant unitary group is U1×U1×U5. For its maximal torus, use independent character coordinates `(a,b,c1,c2,c3,c4,c5)`. The full tautological module has:

| Weight | Multiplicity |
|---|---:|
| a | 26 |
| b | 104 |
| c_j, each j=1,…,5 | 2 |

These are ordinary integer characters of the **specified matrix group**. The total weight multiplicity is 140. The character and cocharacter lattices of this maximal torus are Z7 with the stated periods. No linear combination is selected as Y. The centre is the three block-scalar circles; the nonabelian U5 acts on the multiplicity factor, not on the two-vertex rank-one simple as an internal doublet.

The action on the complete tautological module is faithful. A matrix acting trivially on every defining block must be identity. Conjugation on the commutant algebra itself has scalar-circle kernel U1^3. Dual torus representations have the opposite weights; dualizing a left associative-algebra module gives a right module unless an anti-involution is specified. This variance caveat is not bypassed by the Lie-generator dual helper.

## 2. Root-unit group, a different action

For C⊕M4(C)⊕C the unitary units are U1×U4×U1. Use maximal-torus characters `(r,s1,s2,s3,s4,t)`, lattice Z6.

| Root sector | Root unit representation | Weights | Root tautological multiplicity |
|---|---|---|---:|
| Scalar line in the large component | Defining U1 character | r | 1 |
| Rank-four large-component sector | Defining U4 module | s1,s2,s3,s4 | 1 |
| Separate two-vertex sector's root fibre | Defining last-U1 character | t | 5 |

On the complete direct sum over vertices, repeat these root weights by 26,26,2 respectively. In the middle row the central U1 inside U4 acts with weight one on each of its four defining weights; this does not select a preferred decomposition 3+1 or 2+2. Dual unitary representations have negative weights, with the U4 conjugate defining module in the middle row. Root units act faithfully on the complete tautological module, while inner automorphisms of the algebra factor through PU4 and kill all scalar circles. The connected root algebra automorphism Lie algebra is su4; permutation of isomorphic scalar algebra summands is a separate disconnected algebra question and need not preserve the represented diagram/module.

## 3. Parameterized quadratic/Clifford branch

For the actual rank-four invariant-form witness after complexification:

| Algebra/group action | Simple modules constructed | Multiplicity in its displayed spinor module | Multiplicity in the algebra's regular module |
|---|---|---|---|
| Cl4(C)=M4(C) | S, dimension 4 | 1 | 4 |
| Cl0_4(C)=M2(C)⊕M2(C) | S+,S−, dimensions 2,2 | 1,1 in S | 2,2 |
| Spin4=SU2+×SU2− on S+ | (defining, trivial) | 1 | Not a finite group-algebra regular decomposition |
| Spin4 on S− | (trivial, defining) | 1 | Not applicable |

For a fixed orientation and the standard simply connected Spin4 maximal-torus periods, the half-spin character weights are `(+1,0),(-1,0)` and `(0,+1),(0,-1)`. Their complex duals are isomorphic as Spin modules (pseudoreal compact doublets), but this is **not** a claim about conjugation of a physical Weyl spectrum. Reversing the orientation exchanges the two rows. The pair is unordered before an orientation choice.

Each half-spin module kills the opposite SU2 factor. On the pair, Spin4 acts faithfully. Its central element −1, mapping to identity in SO4, acts as −I on spinors; an honest SO4 action therefore does not follow without Spin-lift data. All39 actual loop lifts are now explicit `U/t` matrices over displayed exact ordered algebraic extensions. Their coordinate signs are chosen only as mathematical witnesses; the free-graph sign torsor and source-preferred-lift absence remain explicit.

The rank-two volume projectors are in S, not in the original rank-four vector space. This construction is genuinely Q-free in the original-vector-subobject sense. It uses an **explicitly parameterized nonzero bilinear form**, not a source-selected normalized tensor. It introduces neither colour, a weak identification, Lorentz chirality, a physical index nor three families.
