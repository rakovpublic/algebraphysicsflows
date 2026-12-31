# T15750 — conditional opposite-action transport (T13544-I)

The original acceptance contract is `docs/audit/session120/SESSION120_TASK_LEDGER.json#/initial_obligations/2004`. Its target is the actual internal right-action construction with the marked A1/folded-direction parents, not an arbitrary same-dimensional dual. This continuation supplies an exact conditional construction and converse, not an original closure.

## Actual registered owners

- `CCDRSession112Operations` registers `source-endomorphisms-s112`, consuming `Session112SourceAlgebra.Request`. Its `Result.right(X,b)` is multiplication `Xb`, with the dual on rows and an explicitly supplied algebra contract and source flag. The result does not select an equipped spectral representation.
- `CCDRFinitePathSession94Operations` registers `spectral-setup-94`, consuming `[]` and returning a certificate table. `Session94Spectral.spectralSetup94` checks row `7128`, in its own equipped realization, for both signs of `J²`. For `π(b)=diag(A_b,B_b)` on `W⊕Wbar`, the action on `W` uses **`B_b^T`**, not `A_b^T`. Neither the empty-input constructor nor the table supplies an authenticated morphism from the S112 flagged source carrier to the equipped opposite sector. Equal dimensions and the label “right action” are insufficient.

## Exact result

Let `ρ` be the source representation on a finite-dimensional complex space `V`, and let `α` be a **supplied** algebra homomorphism to the equipped algebra. Denote the equipped action on `Wbar` by `B`. In the ordinary Hermitian coordinates used by the equipped representation, `J=J_m K` with `K` coordinate conjugation, so `Jπ(b)^*J⁻¹=J_m π(b)^T J_m⁻¹`. The paired-block exchange gives `diag(B_b^T,A_b^T)` for either sign. Thus the transpose of the *opposite* block is the relevant endpoint. Transposing the source row action places it on dual columns as `ρ(b)^T`; this is order-reversing in multiplication.

For an actual supplied invertible `P:V→Wbar`, the equations `B_{α(b)}P=Pρ(b)` on all `b` are equivalent to

```
  B_{α(b)}^T F = F ρ(b)^T,     F = P^(−T).
```

Here the coordinate columns of `Wbar*` are identified with the `W` block using the paired-block coordinates of this equipped `J`; that identification is part of the equipment, not source geometry. To prove the equivalence, transpose `B_{α(b)}=Pρ(b)P⁻¹`; conversely transpose the dual equation and take `P=F^(−T)`. For a next primal map `Q` the dual-coordinate transports compose in the same order: `(QP)^(−T) = Q^(−T)P^(−T)`. This direction compares covectors by inverse pullback; ordinary pullback itself is contravariant. No unitarity assumption is used for this purely dual comparison, and no metric/star/J/domain compatibility of the *source* map is inferred. For a chosen different equipped metric, the adjoint/J inputs would need their own transport evidence.

The intertwining criterion also gives an immediate **kernel obstruction**: if `ρ(a)≠0` but `B_{α(a)}=0` for even one `a`, no invertible `P` is possible (and conversely an unmatched kernel in the other direction also obstructs). In S94's `LAM` and `LAMBAR` options, `piWb` kills the pure quaternion and matrix-factor inputs. For either option, any proposed `α` sending an element with nonzero source action entirely into these killed factors would therefore fail. This does not rule out the `CONJ` option or determine the image of an actual `α`. Even at equal dimensions, conjugate representations can have incompatible central characters; a scalar `i` versus `−i` forces every purported complex-linear intertwiner to vanish.

Independent Gaussian-rational controls (`tools/verify_session128_right_action.py`) verify two KO signs, both block placements, matrix-order reversal, composition, rejection of using `P` instead of `P^(−T)` or substituting the same-sector transpose, and two kernel/central-character mutations. They do not test a native source transition.

## Disposition

T13544-I: `BLOCKED_MISSING_AUTHENTICATED_PRIMAL_MAP`, with conditional construction `T15750`. T13542-III and T15747 remain open. No original obligation closed; no physical component derived and no author premise adopted. Next bounded action: read T13545-II at `/initial_obligations/2005`; trace a candidate actual map through the existing S112 source-algebra arrow and the equipped paired tail, or identify which α/P endpoint and source identity are absent before attempting physical composition. Do not add a placeholder native arrow.
