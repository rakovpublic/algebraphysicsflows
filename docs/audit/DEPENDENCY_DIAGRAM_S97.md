# Dependency diagram S97 (T7708)

Generated from the typed graph in evidence97.json.

```mermaid
flowchart LR
  fold_chi_dimension["fold-chi-dimension"]
  fold_occupancy_branch["fold-occupancy-branch"]
  fold_weyl_eb_split["fold-weyl-eb-split"]
  fold_kasner_classify["fold-kasner-classify"]
  fold_tidal_operator["fold-tidal-operator"]
  fold_bianchi1_flow["fold-bianchi1-flow"]
  fold_instability_eigenspace["fold-instability-eigenspace"]
  fold_dynamics_theorem["fold-dynamics-theorem"]
  fold_sign_reconcile["fold-sign-reconcile"]
  fold_trigger_predicate["fold-trigger-predicate"]
  fold_quotient_rank_q["fold-quotient-rank-q"]
  fold_polytope_quotient["fold-polytope-quotient"]
  fold_ellipsoid_projection_q["fold-ellipsoid-projection-q"]
  fold_event_rank["fold-event-rank"]
  fold_direct_vs_sequential["fold-direct-vs-sequential"]
  fold_avalanche["fold-avalanche"]
  q_kato_transport["q-kato-transport"]
  q_descent_object["q-descent-object"]
  q_transport_census["q-transport-census"]
  q_intercomponent_probe["q-intercomponent-probe"]
  a3_mumford_certificate["a3-mumford-certificate"]
  a3_hn_filtration["a3-hn-filtration"]
  a3_selection_audit["a3-selection-audit"]
  e8_carrier_closure["e8-carrier-closure"]
  sst97_arrow_certificate["sst97-arrow-certificate"]
  sst97_gate["sst97-gate"]
  C_OCCUPANCY_TYPED["C-OCCUPANCY-TYPED"]
  C_DYNAMICS["C-DYNAMICS"]
  C_UPDATE_LAW["C-UPDATE-LAW"]
  C_EVENT["C-EVENT"]
  C_SEQUENTIAL_EQUIVALENCE["C-SEQUENTIAL-EQUIVALENCE"]
  C_GLOBAL_Q["C-GLOBAL-Q"]
  C_KEMPF_HN["C-KEMPF-HN"]
  C_E8_CARRIER["C-E8-CARRIER"]
  fold_chi_dimension --> fold_occupancy_branch
  fold_kasner_classify --> fold_tidal_operator
  fold_kasner_classify --> fold_bianchi1_flow
  fold_bianchi1_flow --> fold_instability_eigenspace
  fold_instability_eigenspace --> fold_dynamics_theorem
  fold_tidal_operator --> fold_dynamics_theorem
  fold_kasner_classify --> fold_trigger_predicate
  fold_quotient_rank_q --> fold_polytope_quotient
  fold_quotient_rank_q --> fold_ellipsoid_projection_q
  fold_bianchi1_flow --> fold_event_rank
  fold_quotient_rank_q --> fold_direct_vs_sequential
  fold_quotient_rank_q --> fold_avalanche
  q_kato_transport --> q_descent_object
  q_kato_transport --> q_transport_census
  q_descent_object --> q_intercomponent_probe
  a3_mumford_certificate --> a3_hn_filtration
  a3_hn_filtration --> a3_selection_audit
  fold_occupancy_branch --> sst97_arrow_certificate
  fold_dynamics_theorem --> sst97_arrow_certificate
  fold_event_rank --> sst97_arrow_certificate
  q_intercomponent_probe --> sst97_arrow_certificate
  a3_selection_audit --> sst97_arrow_certificate
  e8_carrier_closure --> sst97_arrow_certificate
  sst97_arrow_certificate --> sst97_gate
  fold_occupancy_branch --> C_OCCUPANCY_TYPED
  fold_dynamics_theorem --> C_DYNAMICS
  fold_bianchi1_flow --> C_UPDATE_LAW
  fold_event_rank --> C_EVENT
  fold_direct_vs_sequential --> C_SEQUENTIAL_EQUIVALENCE
  q_intercomponent_probe --> C_GLOBAL_Q
  a3_hn_filtration --> C_KEMPF_HN
  e8_carrier_closure --> C_E8_CARRIER
```

## SST-97 arrows (STRICT)

occupancy->mode [missing] → mode->direction [missing] → direction->fold [missing] → fold->Q [missing] → Q->A3 [missing] → A3->finite comparator [missing] → finite comparator->spectral [missing] → ->orientation/chirality [missing] → transition->SM objects [missing]
