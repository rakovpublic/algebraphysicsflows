# Structural splitting of the actual Two-Tier associator Lie algebra

## Statement and status

This increment continues beyond the constrained-CFS and six-field-action work to the next independent algebraic dependency. It does **not** assume that the 282-dimensional ternary space is a gauge algebra.

Let A be the actual 128-dimensional rational `RationalDixonZ2` with its original multiplication. Let mu(a,b,c)=(ab)c-a(bc), N its common three-slot radical (the nucleus as a vector space), W=span im(mu), g=Der_Q(A), and h the Lie algebra of rational ternary tensor derivations of mu.

The exact finite certificate establishes:

- dim N=16, dim W=112, A=N direct-sum W;
- restriction g -> End_Q(W) is injective, of rank 26;
- dim h=282=16^2+26;
- consequently, as rational Lie algebras,

`h is isomorphic to gl_16(Q) direct-sum g`.

The existing separately certified binary calculation gives dim g=26, centre 2 and a semisimple derived part with four commuting 6-dimensional rational ideals. This new statement explains the extra **256 dimensions**, rather than identifying 282 by a dimension coincidence. It does not identify rational forms of all those binary ideals beyond the existing exact certificates or integrate a global gauge group.

The source is IMPLEMENTED. Finite computed dimensions/native execution are TESTED as recorded in the current progress/evidence checkpoint. The implication from the exact hypotheses to the Lie splitting is PROVED below. Independent human review and proof-assistant verification are UNREVIEWED/UNVERIFIED.

## 1. Complete radical and image calculation

The native multiplication has a checked signed XOR basis: e_i e_j=s(i,j)e_(i xor j). Thus

mu(e_i,e_j,e_k)=a(i,j,k)e_(i xor j xor k),

a(i,j,k)=s(i,j)s(i xor j,k)-s(j,k)s(i,j xor k).

For a fixed pair of other slots, different values of the free input index produce different output coordinates. Therefore no cancellation can hide a linear combination in a slot kernel. An input coordinate belongs to the common radical iff every associator with that coordinate in any slot vanishes. Scanning **all** basis triples is a complete rational kernel calculation here, not an inference from selected test vectors. The image is exactly spanned by coordinates reached by nonzero a(i,j,k).

The implementation checks these two coordinate supports are complementary. Their computed dimensions are 16 and 112; neither is a solver input. The radical projector P_N is explicitly returned as an existing RationalMatrix. No alternative multiplication table, approximate rank or new scalar type is used.

## 2. Every tensor derivation preserves both summands

For X in h and n in N,

0=X mu(n,b,c)=mu(Xn,b,c)+mu(n,Xb,c)+mu(n,b,Xc)=mu(Xn,b,c).

Repeating in the other slots shows Xn in N. Also, X mu(a,b,c) is a sum of associators, so XW is contained in W. As A=N direct-sum W, every X is block diagonal.

The tensor vanishes when any input is in N and its values lie in W. It is therefore just the tensor mu_W:W^3->W extended by zero. Conversely, any arbitrary P in End_Q(N) and any Q in stab(mu_W) yield a tensor derivation P direct-sum Q of A. The commutator is blockwise, hence

`h = gl(N) direct-sum stab(mu_W)`

as Lie algebras, not merely as vector spaces. These two ideals commute. The free gl(N) factor arises because the associator alone contains **no information** about linear operations on its common radical.

## 3. Identify the remaining image stabilizer, without equating binary and ternary operators

Ordinary product derivations preserve the associator by a parenthesis-respecting Leibniz expansion. Consequently restriction to W gives a Lie homomorphism r:g->stab(mu_W). The solver forms the exact linear restriction of every independently solved ordinary basis generator to W and computes its rank with the existing RationalHomogeneousSystem. Its computed rank equals dim g=26, so r is injective.

The full independently solved ternary kernel has dimension 282. Section 2 and dim gl(N)=256 give dim stab(mu_W)=26. The included 26-dimensional image r(g) is therefore the full stabilizer of mu_W. This is a dimension argument **after** explicit characteristic summands, Lie maps and injectivity have been constructed and checked, not identification by a matching dimension alone.

We obtain h=gl(N) direct-sum r(g), and r:g->r(g) is a Lie isomorphism. Concretely the two component maps on X in h are

`X -> (X restricted to N, X restricted to W)`.

To reconstruct an element, put an arbitrary N operator beside r(D). The embedded copy of g need not be the original ordinary derivation acting on N: subtracting its N block gives the pure-W representative. This distinction prevents the false claim that the original ordinary g and free gl(N) necessarily commute as embedded subalgebras. The **pure-W** representative commutes with the free N block.

### Derived structural invariants (proof consequences, not a second numerical solve)

Using the separately certified reductive splitting g=Z(g) direct-sum [g,g], dim Z(g)=2 and dim[g,g]=24, the theorem immediately gives

- `dim Z(h)=1+2=3`,
- `[h,h] = sl_16(Q) direct-sum [g,g]`, dimension255+24=279,
- the solvable radical of h is its3D centre,
- h is reductive; its derived part has the split rational sl_16 ideal plus the existing four6D rational ideals,
- the Killing form of h has rank279 and nullspace equal to its centre, by the nondegeneracy of the semisimple derived factors in characteristic zero.

These values follow from explicit Lie direct sums and standard bracket identities for gl_16, not from matching282 to a familiar dimension. In particular h has a large split semisimple component and is not itself a compact gauge Lie algebra under real extension. Identifying any Abelian Lie direction with a global circle requires a group integration/lattice choice not supplied here.

## 4. Real extension, compactness and selection limitations

All defining equations and splitting maps are rational. Tensoring with R is exact, so

`h_R = gl_16(R) direct-sum g_R`.

The earlier su(3) obstruction applies to the ordinary g_R, not to h_R: the gl_16(R) factor has many large subalgebras. Even with the supplied standard positive coordinate metric on N, its skew subalgebra is so(16), dimension 120, not a uniquely selected Standard Model group. A different physical metric/complex structure/grading requirement can restrict this space, but those are additional conditions to derive and verify.

The common radical's **16 rational coordinates are not 16 complex chiral Weyl states**. Its dimension does not derive a generation, charges, chirality or physical matter. Similarly the 256 free tensor-preserving operators are not 256 derived gauge bosons. Requiring preservation of the binary product removes that arbitrary freedom; the full binary space remains the separately computed 26D g.

No global compact group, centre lattice, physical representation or gauge dynamics is selected by this splitting. Those remain UNRESOLVED for all three Two-Tier spacetime paths. No DA/O physical result follows from this separate construction.

## 5. Implementation and adversarial evidence

- `TwoTierAssociatorOperatorAlgebra.associatorRadicalProjector`: scans the actual ternary tensor in every slot using the previously verified XOR support; outputs P_N.
- `associatorSplittingCertificate`: verifies complement, ordinary restriction rank and full dimension equality. It fails explicitly if any hypothesis is false; it does not input 16,112,26 or282 as expected solver dimensions.
- Native registrations `TwoTierTensorOperators.associator-radical-projector` and `associator-splitting-certificate` use original Algebra/ConcreteAlgebra/MathTool/typed AlgebraFlow and return Mat(Q).
- `TwoTierAssociatorExactTest.ternaryStabilizerSplitsIntoFreeRadicalEndomorphismsAndBinaryImageAction`: checks projector/ranks, every ternary basis operator's two off-diagonal blocks, all radical-coordinate associators in all three slots, native items/flows, and the negative witness that P_N is ternary-preserving but **not** an ordinary derivation.
- The same test class cross-certifies the presentation-based ordinary basis against the independent full binary kernel. Existing native full-product and every-basis-triple checks remain intact.

Adversarial boundary: a false complement or nonfaithful restriction would invalidate the theorem's computed specialization; the code rejects those cases rather than reporting success. The general proof makes no associativity assumption about A. Finite exact tests do not replace the proof or select a physical gauge theory.
