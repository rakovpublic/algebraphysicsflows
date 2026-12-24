# Architecture inventory S97 (T7560)

Registrar: `CCDRFinitePathAlgebra (registrar, not the domain Algebra; Rule 157)`; registrars called: CCDRFinitePathSession51Operations, CCDRFinitePathSession52Operations, CCDRFinitePathSession53Operations, CCDRFinitePathSession54Operations, CCDRFinitePathSession55Operations, CCDRFinitePathSession56Operations, CCDRFinitePathSession57Operations, CCDRFinitePathSession58Operations, CCDRFinitePathSession59Operations, CCDRFinitePathSession60Operations, CCDRFinitePathSession61Operations, CCDRFinitePathSession62Operations, CCDRFinitePathSession63Operations, CCDRFinitePathSession64Operations, CCDRFinitePathSession65Operations, CCDRFinitePathSession66Operations, CCDRFinitePathSession67Operations, CCDRFinitePathSession68Operations, CCDRFinitePathSession69Operations, CCDRFinitePathSession70Operations, CCDRFinitePathSession71Operations, CCDRFinitePathSession72Operations, CCDRFinitePathSession73Operations, CCDRFinitePathSession74Operations, CCDRFinitePathSession75Operations, CCDRFinitePathSession76Operations, CCDRFinitePathSession77Operations, CCDRFinitePathSession78Operations, CCDRFinitePathSession79Operations, CCDRFinitePathSession80Operations, CCDRFinitePathSession81Operations, CCDRFinitePathSession82Operations, CCDRFinitePathSession83Operations, CCDRFinitePathSession84Operations, CCDRFinitePathSession85Operations, CCDRFinitePathSession86Operations, CCDRFinitePathSession88Operations, CCDRFinitePathSession89Operations, CCDRFinitePathSession90Operations, CCDRFinitePathSession91Operations, CCDRFinitePathSession92Operations, CCDRFinitePathSession93Operations, CCDRFinitePathSession94Operations, CCDRFinitePathSession95Operations, CCDRFinitePathSession96Operations, CCDRFinitePathSession97Operations.

| Component | Role |
|---|---|
| F |  |
| o |  |
| l |  |
| d |  |
| T |  |
| r |  |
| a |  |
| n |  |
| s |  |
| p |  |
| o |  |
| r |  |
| t |  |
| D |  |
| y |  |
| n |  |
| a |  |
| m |  |
| i |  |
| c |  |
| s |  |
|   |  |
| a |  |
| n |  |
| d |  |
|   |  |
| C |  |
| C |  |
| D |  |
| R |  |
| B |  |
| o |  |
| x |  |
| F |  |
| o |  |
| l |  |
| d |  |
| G |  |
| e |  |
| o |  |
| m |  |
| e |  |
| t |  |
| r |  |
| y |  |
|   |  |
| a |  |
| r |  |
| e |  |
|   |  |
| i |  |
| m |  |
| p |  |
| l |  |
| e |  |
| m |  |
| e |  |
| n |  |
| t |  |
| a |  |
| t |  |
| i |  |
| o |  |
| n |  |
|   |  |
| c |  |
| o |  |
| m |  |
| p |  |
| o |  |
| n |  |
| e |  |
| n |  |
| t |  |
| s |  |
| / |  |
| b |  |
| u |  |
| i |  |
| l |  |
| d |  |
| e |  |
| r |  |
| s |  |
| , |  |
|   |  |
| n |  |
| o |  |
| t |  |
|   |  |
| d |  |
| o |  |
| m |  |
| a |  |
| i |  |
| n |  |
|   |  |
| A |  |
| l |  |
| g |  |
| e |  |
| b |  |
| r |  |
| a |  |
|   |  |
| o |  |
| b |  |
| j |  |
| e |  |
| c |  |
| t |  |
| s |  |
|   |  |
| ( |  |
| C |  |
| 1 |  |
| 2 |  |
| ) |  |

S96 row ops (20): fold-occupancy-96, fold-projection-96, fold-rayleigh-96, fold-stability-96, fold-cascade-96, fold-transition-96, q-generator-96, q-gluing-96, a3-kempf-96, comparator-cc08-96, comparator-ccm07-96, comparator-native-96, fold-chirality-96, e8-support-enumerate, e8-support-independent, e8-vinberg-carrier, provenance-96, gate-96, diagram-96, export-session96

x -> true predicates in the S96 registrar before S97: 0 (after S97: 0, verifier scan).

## Typed graph (S97)

| Node | Kind | Provenance | Prerequisites |
|---|---|---|---|
| fold-chi-dimension | OP |  |  |
| fold-occupancy-branch | OP |  | fold-chi-dimension |
| fold-weyl-eb-split | OP |  |  |
| fold-kasner-classify | OP |  |  |
| fold-tidal-operator | OP |  | fold-kasner-classify |
| fold-bianchi1-flow | OP |  | fold-kasner-classify |
| fold-instability-eigenspace | OP |  | fold-bianchi1-flow |
| fold-dynamics-theorem | OP |  | fold-instability-eigenspace,fold-tidal-operator |
| fold-sign-reconcile | OP |  |  |
| fold-trigger-predicate | OP |  | fold-kasner-classify |
| fold-quotient-rank-q | OP |  |  |
| fold-polytope-quotient | OP |  | fold-quotient-rank-q |
| fold-ellipsoid-projection-q | OP |  | fold-quotient-rank-q |
| fold-event-rank | OP |  | fold-bianchi1-flow |
| fold-direct-vs-sequential | OP |  | fold-quotient-rank-q |
| fold-avalanche | OP |  | fold-quotient-rank-q |
| q-kato-transport | OP |  |  |
| q-descent-object | OP |  | q-kato-transport |
| q-transport-census | OP |  | q-kato-transport |
| q-intercomponent-probe | OP |  | q-descent-object |
| a3-mumford-certificate | OP |  |  |
| a3-hn-filtration | OP |  | a3-mumford-certificate |
| a3-selection-audit | OP |  | a3-hn-filtration |
| e8-carrier-closure | OP |  |  |
| sst97-arrow-certificate | OP |  | fold-occupancy-branch,fold-dynamics-theorem,fold-event-rank,q-intercomponent-probe,a3-selection-audit,e8-carrier-closure |
| sst97-gate | OP |  | sst97-arrow-certificate |
| C-OCCUPANCY-TYPED | CONSUMER |  | fold-occupancy-branch |
| C-DYNAMICS | CONSUMER |  | fold-dynamics-theorem |
| C-UPDATE-LAW | CONSUMER |  | fold-bianchi1-flow |
| C-EVENT | CONSUMER |  | fold-event-rank |
| C-SEQUENTIAL-EQUIVALENCE | CONSUMER |  | fold-direct-vs-sequential |
| C-GLOBAL-Q | CONSUMER |  | q-intercomponent-probe |
| C-KEMPF-HN | CONSUMER |  | a3-hn-filtration |
| C-E8-CARRIER | CONSUMER |  | e8-carrier-closure |
