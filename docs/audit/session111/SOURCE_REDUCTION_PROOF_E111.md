# E111 static proof: joint native reduction and transported operator frames

Status at freeze: IMPLEMENTED_UNVERIFIED. All definitions/controls below precede the fresh E0 gate authorized by the user's27 December12:40 scope renewal. No D-cycle acceptance is relabelled current. This proof is conditional on the ACTUAL equipped source Clifford/Hermitian data and frozen first-order source plane already constructed in D111.

## 1. Native objects, not a target gauge ansatz

Let c_m and a_m be the existing native-Fock creation/annihilation maps, transported to the actual native bi-Cayley pair by Session110JordanBridge. Set gamma_(2m)=c_m+a_m and gamma_(2m+1)=i(c_m-a_m). The45 actual even generators Z_ab=gamma_a gamma_b act on the actual even native source16; their vector actions are V_ab=2(E_ab-E_ba). This normalization follows from the existing Clifford relations, not an input gauge/charge list.

The bridge's actual native pure spinor is its Fock vacuum column p=e_empty, mapping to the existing half-idempotent-derived native16-vector. The compact real ten-vector has canonical vacuum complex structure I determined by gamma(Ix)p=i gamma(x)p. The previous full-first-order-admitted source plane H is computed by D111, not chosen to be weak support. In the current branch it has real rank4 and is I-stable; P=H(H^tH)^-1H^t is its intrinsic orthogonal projector.

## 2. Complete joint source stabilizers and the phase distinction

Solve all45 real coefficients, with no target-gauge dimension used as request admission:

- plane preservation: (1-P)V H=0;
- ray: (Zp)_i p_j-(Zp)_j p_i=0;
- framed vector: Zp=0.

The full compact pure-ray stabilizer is the Spin double cover of U5. On its vacuum, the infinitesimal character is -1/2 Tr_C(V). Preserving the I-complex2-plane gives u2+u3, dimension13. Fixing the actual spinor vector additionally kills its determinant character, giving s(u2+u3), dimension12. These conclusions use actual vector framing; a projective source point alone gives13, not12.

The implementation computes both complete kernels. For every actual frozen gauge generator, it extracts all45 native coefficients from its already constructed ten-vector action, then checks BOTH source inclusion and equality of the full32-state action. Let C be the existing rank16 chiral bookkeeping map and R=C^dagger(CC^dagger)^-1. The physical extension of a native spin action z is

X(z)=R z C+J conjugate(R z C)J.

Checking actual gauge equality here is stronger than matching a dimension or list of charges. C remains a supplied-lift comparison; this does not source physical Weyl/J interpretation.

## 3. Primitive central generator and exact connected global group

Let m=dim_C H=2 and n=dim_C H^perp=3, derived from the source projectors. In the framed joint algebra the central action has m*a+n*b=0. Its primitive integral solution is (a,b)=(n/g,-m/g)=(3,-2), g=gcd(m,n). The real source matrix is Y=I(aP+b(1-P)). No target hypercharge tuple is supplied.

At group level, the fixed native spinor removes the determinant half-character in the Spin preimage of U5. The resulting group is SU5 acting on the Fock exterior algebra. Requiring H preservation gives exactly S(U2 x U3). The map

(SU2 x SU3 x U1) -> S(U2 x U3), (A,B,z) -> (z^3 A,z^-2 B)

has kernel {(z^-3 I2,z^2 I3,z):z^6=1}. The implementation derives and enumerates the six exponent classes from the source dimensions and determinant equations. Completeness follows because the first two outputs being identity force A,B scalar and z^6=1. The SU5 even-spinor action is faithful since it contains Lambda^4(C5), which is the dual defining module when det=1. This is the connected FRAMED source-pair group, not a claim that a native projective configuration supplies a preferred framing.

## 4. Intrinsic matrix factors without inserting the full NCG algebra

The actual source complex projectors recover E=H_(complex), dim2, and F=H^perp_(complex), dim3. On any basis of E, with induced positive Hermitian metric g_E, use K=g_E^-1 epsilon, epsilon=[[0,1],[-1,0]]. Then K conjugate(K)=-1/det(g_E). The real endomorphisms A satisfying AK=K conjugate(A) form a four-real-dimensional unital star-closed algebra. No nonzero element is singular: a one-complex-dimensional kernel invariant under K conjugation would contradict its negative scalar square. Thus the intrinsic algebra is H. Basis/volume-phase changes conjugate this algebra; a nonzero scalar multiplying K does not change it. The actual traceless weak compact action is checked in this algebra.

End_C(F) is intrinsically M3(C); its actual traceless compact action has real rank8. The complementary3 is NOT a family count. These factors do not by themselves derive the EXTRA central C summand, its full left/right bimodule embedding, native family-three or the original AD150 property. No claim of a source-derived complete C+H+M3 algebra is made.

## 5. Actual native arrows and EXISTING operator Frame

A rational rotor in a source coordinate plane is s=c+s0*gamma_a gamma_b, where c=(1-t^2)/(1+t^2), s0=2t/(1+t^2). Its vector action O is the corresponding double-angle rotation, not a chosen target gauge. Arbitrary supplied finite words and actual successive parent results are admitted. These are concrete Spin arrows, not all native P7/history arrows.

Extend the actual native s_even to U=R s_even C+J conjugate(R s_even C)J. Then C U=s_even C, U commutes with Gamma and is J-real. It need not preserve the OLD kinetic metric. Reuse the EXISTING Session107FluctuationMap.Frame producer with frame input U^-1. It produces

pi'=U pi U^-1, r'=U r U^-1, G'=U^-dagger G U^-1,
J'=U J conjugate(U^-1), Gamma'=U Gamma U^-1, D'=U D U^-1.

The existing576 labelled physical generating squares are checked. E111 adds defensive accessors for the actual transported algebra/right/grading arrays to this same existing producer; it does not introduce another Lift, frame engine, dispatcher or tensor solver.

The native source data become p'=s_even p, H'=O H, I'=O I O^-1. The actual pure-spinor annihilation equation for I' is independently checked, and both joint stabilizers are recomputed on p',H'. In particular an arrow may take H outside the OLD frozen admission locus while landing in the correct transported locus. This resolves the mistaken fixed-lift-invariance requirement without selecting a new physical algebra.

For the actual vector tensor S(Ov)=s_even^-t S(v)s_even^-1. Using C U=s_even C and transported G proves

F_beta^(G')(Ov)=U F_beta^G(v) U^-1.

The implementation checks this on ALL ten raw source columns, not just an admitted weak block. It also checks the entire nine-component generic symmetric-family operator. By linearity, the full operator constraint and physical scalar images transport; an old fixed-sector coordinate decomposition is NOT reused as though the new lift remained in that sector frame.

For an actual previous result, incoming U_delta and total U satisfy U_total=U_delta U_previous. The preceding algebra and kinetic metric are used in the composition checks. Controls include a noncommuting two-step word and its actual inverse arrow. Identity of matrices is not used to prove private parent identity; that evidence remains Java only.

## 6. Scope and remaining source obligations

This advances gauge reduction and native covariance on the actual given source pair, but two source-selection dependencies remain explicit:

1. H was derived by imposing first-order membership for a supplied frozen algebra/lift. Reconstructing its stabilizer does not independently select H and cannot be used circularly to derive that original algebra/lift.
2. A native pure RAY does not supply the spinor phase framing needed to pass from13 to12. The implementation computes both readings and adopts neither as the physical source by default.

The exclusive physical interaction law, admission/exclusion of higher Clifford channels, original native real-structure/spacetime Weyl functor, native family-three/commonB, full P7/history/global section, AD229 induction and original-stage AD150 remain unproved. No cosmological/numerical/dynamical gate is added. Existing author decisions/working axioms and operational q_source remain unchanged; AD238 is not allocated.
