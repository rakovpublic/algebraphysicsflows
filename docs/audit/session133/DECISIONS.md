# SESSION 133 Decisions Record

## Decision S133-D01: Preservation of Reconciled Git History and Session 132 Local State
- Reconciled remote tracking branch `origin/ccdr-derivation-audit` with local uncommitted/divergent Session 132 work via clean merge commit `d8111ee7ac291b4a5d5961e4a7a44aee47f2a202`.
- Preserved all Session 132 metadata and continuation files intact.

## Decision S133-D02: T15865 Formulation of Ginsparg-Wilson vs Ordinary Chirality
- Advanced original obligations `/initial_obligations/472..475` (T12012-T12015).
- Proved that Ginsparg-Wilson Dirac operators satisfy exact off-diagonality between continuum and lattice projections ($P_L D \hat{P}_L = 0$), but ordinary chiral leakage $\frac{a}{2} \gamma D \gamma D$ is strictly non-vanishing for $a > 0$ and $D \neq 0$.

## Decision S133-D03: T15866 Scoped Symmetry-Breaking Obstruction on Degenerate Strata
- Advanced original obligations `/initial_obligations/2000..2003` (T13540-T13543).
- Proved that on the codimension-1 degenerate occupancy stratum $L_0 = L_1$, directional perturbation yields strictly transverse eigenvalue crossing with positive rational derivative $\Delta'(0) = \frac{2 L_0 V(0)}{S(0)}$, but the unperturbed state strictly fails `TriggerCascadeAdmission` under AD-224 / AD-226 with `DECLARED_OCCUPANCY_TIE_UNRESOLVED`.
- Upstream CCDR I3 dynamics do not natively provide a symmetry-breaking mechanism.

## Decision S133-D04: T15867 Zero-Mode Preservation and Non-Zero Mode Pairing
- Advanced original obligations `/initial_obligations/476..483` (T12016-T12023).
- Proved that Ginsparg-Wilson spectral decomposition preserves all zero modes with identical continuum and lattice chiralities, while non-zero modes pair up into doublets under $D \hat{\gamma} + \gamma D = 0$, cancelling identically in $\text{Tr}_{(\ker D)^\perp}(\gamma + \hat{\gamma}) = 0$.

## Decision S133-D05: T15868 Locality Bounds and Invariant Component Preservation
- Advanced original obligations `/initial_obligations/484..487` (T12024-T12027).
- Proved that the overlap operator with polynomial sign certificate has strictly finite interaction range bounded by $\deg(P)$, identically preserves disconnected components (zero cross-component leakage), and evades the Nielsen-Ninomiya no-go obstruction.


