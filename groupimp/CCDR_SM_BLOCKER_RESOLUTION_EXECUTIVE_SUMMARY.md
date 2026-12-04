# CCDR Standard Model — Blocker Resolution Executive Summary

**Verdict: the Two-Tier obstruction is `FALSIFIED`, not resolved into a derivation. No Standard Model content is derived from CCDR.**

## The result in one paragraph

The Two-Tier scheme required a faithful multiplicative embedding of the nonassociative Dixon crossed product \(A=(\mathbb C\otimes\mathbb H\otimes\mathbb O)\rtimes\mathbb Z_2\) into an associative ring. The exact associator \([i,j,l]=(ij)l-i(jl)=2kl\neq0\) makes such an embedding impossible: an injective multiplicative map into an associative algebra would force \(A\) to be associative. The obstruction is a theorem, not an implementation gap. The surviving alternatives — the quaternion slice, the faithful but non-multiplicative regular representation, the trivial associator quotient, and the factor-wise derivation algebra — do not produce the Standard Model.

## Exact results established

| Result | Value |
|---|---|
| Full embedding | `FALSIFIED` |
| Octonion associator span | 7 |
| Full associator span | 112 |
| Nucleus | 16 |
| Centre / commutant | 2 / 2 |
| Left+right generator span | 254 |
| Associator ideal | 128 (whole algebra) |
| E3 quotient | 0 |
| \(\operatorname{Der}(\mathbb O)\) | 14 (\(g_2\)) |
| \(\operatorname{Der}(\mathbb H)\) | 3 (\(su(2)\)) |
| \(\operatorname{Der}(\mathbb O\rtimes\mathbb Z_2)\) | 7 |
| Factor-wise derivations | 10 |
| Colour stabilizer | 8 |

Every crossed-product derivation annihilates \(u\), so restriction to the even block gives a 7-dimensional image in \(\operatorname{Der}(\mathbb O)\). The colour \(su(3)\) of dimension 8 cannot lie in that image, so it does not extend by fixing \(u\).

## Status by sector

- **Gauge:** compact \(g_2\) and colour \(su(3)\) are exact finite results. The 16-state Standard Model module is supplied content, not a derivation. The historical joint representation is falsified. The Standard Model gauge group is `UNRESOLVED`.
- **Higgs / flavour:** electroweak and Yukawa relations are exact given supplied parameters. Numerical parameters, couplings, masses, CKM angles and CP phase are supplied. Three generations are only conditional on an assumed triality phase.
- **Dynamics:** finite Dirac data are exact (\(D^2=I\), no zero modes, no massless pole, trivial heat kernel). There is no continuum limit, curvature expansion or derived dynamics.
- **Six paths:** CDT-Dixon `PARTIALLY_IMPLEMENTED`; CST-Dixon and CFS-Dixon `FINITE_TOY_ONLY`; all three Two-Tier paths have finite toy bridges (`FINITE_TOY_ONLY`), while the full Tier-1-to-Tier-2 multiplicative embedding is `FALSIFIED`.

## Verification

`mvn -f groupimp/pom.xml clean test` → **1050 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS**, with 6 build-environment warnings and no test failures.

## What this means

The programme has produced exact finite theorems, exact consistency checks and decisive falsifications. It has not produced a Standard Model derivation or a new physical prediction that follows from CCDR without Standard Model input. Reporting otherwise would import the Standard Model as a hidden premise.

## Read next

- `CCDR_SM_BLOCKER_RESOLUTION_REPORT.md` — full master report.
- `CCDR_SM_TWO_TIER_OBSTRUCTION_INVESTIGATION.md` — mathematical investigation.
- `CCDR_SM_ARCHITECTURE_AUDIT.md` — source-to-mathematics map.
- `CCDR_SM_SIX_PATH_STATUS.md` — six-path evidence.
- `CCDR_SM_BLOCKER_RESOLUTION_STATUS.json` — machine-readable status.
