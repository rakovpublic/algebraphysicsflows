# B4 third functional pass — exact surviving output/boundary controls

The second actual255-site pass at `7f5f193a` still has253 KILLED /2 SURVIVED. Forward transversality and split-zero controls passed but did not discriminate these mutants; no success is inferred from those fixture refinements.

Existing source and compiled-instruction inspection identifies the remaining contract observations to test, before changing tests:

1. `OccupancySelectionTheory.firstHit`, source line259, has separate conditionals for the **first_hit value** and the **direction label**. Tests checked the label and transversality but not that `first_hit` equals the selected `forward_tau` or `backward_tau`. Add both exact output-field equalities to the existing declared comparator controls.
2. `productStep`, source line197, includes **fibre2.signum() <=0** as well as axis bounds. Add explicit zero and negative fibre-length rejection, retaining valid positive cases. A changed positivity boundary is not tested by changing an index.

No production source or mathematical algorithm changes. The class remains12 methods; the actual270-method focused suite and bounded production-mutation acceptance must be rerun before sealing. The existing source-absence/native-physics restrictions and all unfinished original task criteria remain unchanged.
