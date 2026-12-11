# CCDR Standard Model — Higgs and Flavour Derivation

Status: **the electroweak vacuum relations, the Higgs mass relation and the Yukawa mass relation are exact theorems *given supplied parameters*. The CKM unitarity and Jarlskog identities are exact *given supplied angles and phase*. The numerical Higgs parameters, Yukawa couplings, fermion masses, CKM angles, CP phase and the three-generation count are not derived from CCDR. The Two-Tier construction supplies no Higgs or flavour mechanism.**

This report separates the exact conditional mathematics from the empirical input.

---

## 1. Status table

| Item | Status | Basis |
|---|---|---|
| Higgs vacuum \(x_{\min}=v^2/2=-\mu^2/(2\lambda)\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | `StandardModelElectroweakSectorTest` |
| \(m_H^2=2\lambda v^2=-2\mu^2\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| \(m_W^2=g^2v^2/4\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| \(m_Z^2=(g^2+g'^2)v^2/4\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| \(m_\gamma=0\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| \(\sin^2\theta_W=g'^2/(g^2+g'^2)\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| Tree-level \(\rho=1\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` | same |
| \(m_f^2=y_f^2v^2/2\) | `PROVEN_FROM_SUPPLIED_COUPLINGS` | `StandardModelYukawaSectorTest` |
| \(y_f^2=2m_f^2/v^2\) | `PROVEN_FROM_SUPPLIED_COUPLINGS` | same |
| Mass-squared ratios independent of \(v\) | `PROVEN_FROM_SUPPLIED_COUPLINGS` | same |
| CKM unitarity | `EXACT_AUDIT_WITH_SUPPLIED_ANGLES` | `CkmMixingAuditTest` |
| Jarlskog identity | `EXACT_AUDIT_WITH_SUPPLIED_ANGLES` | same |
| Representative \(J=27648/830297\) | `EXACT_AUDIT_WITH_SUPPLIED_ANGLES` | same |
| Real mixing \(J=0\) | `EXACT_AUDIT_WITH_SUPPLIED_ANGLES` | same |
| Three generations | `CONDITIONALLY_DERIVED` | order-3 triality phase |
| Numerical \(\mu,\lambda,g,g'\) | `SUPPLIED` | not derived |
| Yukawa couplings and masses | `SUPPLIED` / `RECONSTRUCTED_FROM_EMPIRICAL_INPUT` | not derived |
| CKM angles and CP phase | `SUPPLIED` | not derived |
| Two-Tier Higgs/flavour mechanism | `NOT_IMPLEMENTED` | — |

---

## 2. Electroweak sector

`StandardModelElectroweakSector` works with a supplied Higgs potential

\[
V(x)=-\mu^2 x+\lambda x^2,\qquad \lambda>0,
\]

where \(x\) is the Higgs squared modulus. It proves exactly:

\[
x_{\min}=\frac{v^2}{2}=-\frac{\mu^2}{2\lambda},
\]

the minimum is stationary and stable, and

\[
m_H^2=2\lambda v^2=-2\mu^2,
\]
\[
m_W^2=\frac{g^2v^2}{4},\qquad
m_Z^2=\frac{(g^2+g'^2)v^2}{4},\qquad
m_\gamma=0,
\]
\[
\sin^2\theta_W=\frac{g'^2}{g^2+g'^2},\qquad
\rho=\frac{m_W^2}{m_Z^2\cos^2\theta_W}=1,
\]
\[
v^2=\frac{4m_W^2}{g^2}.
\]

These are exact algebraic consequences of the supplied potential and couplings. The parameters \(\mu,\lambda,g,g'\) are not derived from CCDR. The status is `PROVEN_FROM_SUPPLIED_PARAMETERS`, not `PHYSICALLY_DERIVED`.

The Two-Tier algebra does not contain a Higgs field, a Higgs potential or a symmetry-breaking mechanism. The finite Dirac operator has a Higgs direction only as an explicit ansatz (`higgsDirectionIsAnsatz()` returns `true`).

---

## 3. Yukawa sector

`StandardModelYukawaSector` works with a supplied Yukawa coupling \(y_f\) and the supplied vacuum expectation value \(v\). It proves exactly

\[
m_f^2=\frac{y_f^2v^2}{2},
\qquad
y_f^2=\frac{2m_f^2}{v^2},
\]

and that mass-squared ratios \(m_f^2/m_{f'}^2=y_f^2/y_{f'}^2\) are independent of \(v\). The round trip is exact.

The couplings \(y_f\) and the masses \(m_f\) are supplied or reconstructed from empirical data. No CCDR computation produces them.

---

## 4. CKM mixing and CP violation

`CkmMixingAudit` uses the standard parametrization with supplied angles \(\theta_{12},\theta_{23},\theta_{13}\) and phase \(\delta\). It verifies exactly:

- unitarity of the CKM matrix over \(\mathbb Q(i)\);
- the Jarlskog identity
  \[
  J=c_{12}c_{23}c_{13}^2s_{12}s_{23}s_{13}\sin\delta;
  \]
- the representative value
  \[
  J=\frac{27648}{830297};
  \]
- real mixing gives \(J=0\).

The angles and phase are supplied. The audit is a consistency check of the standard parametrization, not a derivation of the mixing matrix.

---

## 5. Three generations

`TrialityFlavorModule` records a conditional order-3 triality phase. The three-generation count is `CONDITIONALLY_DERIVED`: it follows if the order-3 phase is assumed. No CCDR computation fixes the number of generations or the triality phase.

The status is therefore weaker than a derivation. It is not used to claim that the Standard Model generation structure has been derived.

---

## 6. Two-Tier Higgs and flavour

The Two-Tier algebra has:

- no Higgs field;
- no Yukawa coupling;
- no flavour mixing;
- no CP phase;
- no generation count.

The crossed product is a nonassociative algebra with an exact associator obstruction. It does not supply a Higgs or flavour sector. The full embedding into the associative Tier 2 ring is `FALSIFIED`, so no Tier-2 flavour construction can be assumed either.

The derivation algebra of the crossed product has dimension 7, and the factor-wise derivation algebra has dimension 10. Neither is the Standard Model gauge algebra, and neither produces Higgs or flavour data.

---

## 7. What is genuinely derived

The following are exact mathematical statements, conditional on supplied parameters:

1. the electroweak vacuum and mass relations;
2. the tree-level \(\rho=1\) relation;
3. the Yukawa mass relation and its inverse;
4. CKM unitarity and the Jarlskog identity for the standard parametrization.

These are useful consistency checks. They are not derivations of the numerical values, and they do not establish that the Standard Model Higgs and flavour structure follows from CCDR.

---

## 8. What is not derived

- the Higgs mass parameter \(\mu\);
- the Higgs quartic coupling \(\lambda\);
- the gauge couplings \(g,g'\);
- the vacuum expectation value \(v\);
- the Yukawa couplings \(y_f\);
- the fermion masses \(m_f\);
- the CKM angles \(\theta_{12},\theta_{23},\theta_{13}\);
- the CP phase \(\delta\);
- the number of generations (only conditional triality);
- the origin of the three-generation structure.

All of these remain `SUPPLIED`, `RECONSTRUCTED_FROM_EMPIRICAL_INPUT`, or `UNRESOLVED`.

---

## 9. Verdict

The Higgs and flavour sector is **not derived from CCDR**. The exact relations are conditional on supplied parameters. The Two-Tier construction supplies no Higgs or flavour mechanism. The three-generation count is at best conditional.

This is the honest status. Any stronger claim would import the Standard Model as a hidden premise.

---

## 10. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelElectroweakSectorTest
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelYukawaSectorTest
mvn -f groupimp/pom.xml -q test -Dtest=CkmMixingAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=CCDRDerivationUpgradeTest
```
