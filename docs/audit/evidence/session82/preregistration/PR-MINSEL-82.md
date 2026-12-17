# PR-MINSEL-82 — frozen finite selector grammar G_min(3,1,3,2,12)

Operations: `CCDRFinitePath.selector-grammar-82`, `CCDRFinitePath.curie-selector-82`. Tasks T5061–T5085.



Frozen signature, universe and comparator: `PR-MINSEL-82.json` (canonical-JSON sha256 recorded there and in the ledger). Enumeration: prenex sentences with ≤ 3 edge variables, ≤ 2 alternations, quantifier-free matrices built from the atoms with AND/OR/NOT/IMPLIES; total ≤ 12 logical nodes. Matrices are deduplicated by their exact truth table on the universe (observational equivalence); sentence-level Boolean closure up to the node budget. The comparator (A3) is evaluated only after the census is frozen; the atom list contains no comparator label (executable firewall). Implication, independence and irreducibility are semantic on the declared universe (prompt §3.4); claims about the infinite class of A1 stars require a symbolic proof.
Curie principle (T5066): "the selected sub-object is the one fixed by the full stabiliser" — group Spin(10)_C, subgroups Stab([x]) and the joint stabiliser of the star; tested for uniqueness on every model.
