# NU_BRIDGE_S98 — NuTriggerBridgeResult (T7788–T7795)

`fold-nu-bridge` (SOURCE_CONDITIONAL): `NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent][exchange identity true, Raychaudhuri identity true; source relation omits 3 H rho_m; nu_eff != nu in general]`

| field | value |
|---|---|
| k | 4 |
| source_relation | d rho_vac/dt = - d rho_m/dt (Q98-519): INCOMPLETE as dust continuity (omits 3 H rho_m); densities vs comoving contents not stated |
| continuity_law | d rho_m/dt + 3 H rho_m = - d rho_vac/dt (covariant, pressureless) |
| exchange_identity_exact | True |
| raychaudhuri_identity_exact | True |
| nu_eff | (8 pi G/3)(c + 2 alpha H^2/H_I^2): constant only for alpha = 0 or H << H_I |
| content_law | rho_m ~ a^{-3(1 - nu_eff)}, M_com ~ a^{3 nu_eff} (constant nu_eff, comoving volume ~ a^3) |
| regional_measure | R-MASS: chi ~ G_4 M/R, hoop radius R ~ a; R-ENT: separate dimensional issue (AD-188), not substituted |
| chi_exponent | 3 nu_eff - 1 |
| homogeneous_no_go | NO_GO[homogeneous expanding region, nu_eff < 1/3]: chi(a) = chi(a0)(a/a0)^{3 nu_eff - 1} < 1 for a > a0 when chi(a0) < 1 |
| local_collapse | MISSING: local density/content/volume/radius law of a collapsing region (homogeneous scaling not transferred) |
| bulk | k = 4 -> 3: 4D nu admissible symbolically |
| numeric_nu_in_trigger | False |
| nu_equals_nu_bulk | False |
| verdict | NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent] |

## Definitions

- **nu**: coefficient in rho_vac(H) = C0(t) + nu m^2 H^2/M_pl^2 + alpha H^4/H_I^2 (Q98-1.3b); 4D slice only
- **nu_bulk**: bulk RVM coefficient on a slower clock (Q98-1.3c), free parameter (Q98-2.5)
- **numeric_nu**: nu = 5.08e-3 +- 1.2e-3 (Q98-OP11): PROVENANCE_ONLY
- **units**: nu m^2/M_pl^2 multiplies H^2: nu_eff = 8 pi G c/3 with c = nu m^2/M_pl^2, so nu_eff = nu only under the normalisation 8 pi G m^2 = 3 M_pl^2; nu_eff != nu in general

No numeric ν enters any trigger (Rule 162; `NUMERIC_NU_FORBIDDEN` rejection tested).
