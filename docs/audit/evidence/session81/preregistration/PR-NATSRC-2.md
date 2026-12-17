# PR-NATSRC-2 — native source inventory for maps into Clifford / annihilator / fold data

Operation: `CCDRFinitePath.native-map-81`; tasks: T4854, T4858, T4953, T4957.

Session 81 pre-registration (disclosure as in PR-CA-1). Extends `docs/audit/PR-NATSRC-1.md` (blob recorded in the ledger).

Inventory (exhausted mechanically, boundaries disclosed): every operation registered in `groupimp/src/main/resources/**/concrete-catalog.tsv` and every `CCDRFinitePath*Operations` registration whose name or implementing method matches one of the native source families
`fold`, `chi` / `threshold`, `whitney`, `refine` / `barycentric` / `stellar` / `x23`, `address`, `incidence` / `link` / `star`, `reduction` / `collapse` / `event`, `transport`, plus the Clifford-side objects (Clifford action, annihilator, isotropic Grassmannians) added in Session 81.
For each source: declared input/output type, and whether any output is an element of A₀ (dimension-10 vector over Q(i)), a subspace of A₀, or a 3-plane `N_vu`. Classification: NATIVE_MAP (registered operation, output in A₀ / L_x / N_vu, no identification assumed) / CORRESPONDENCE / NO_MAP_IN_DECLARED_INVENTORY / IDENTIFICATION_BY_FIAT.
Scope statement: exhaustion is relative to this inventory (registered operations and repository sources), never “all possible CCDR mechanisms”.
