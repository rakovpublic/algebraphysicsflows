# Session123 source recovery and reuse decisions

## Live initialization

The actual fetched `ccdr-derivation-audit` head was
`b5a6450dc4cd123c876fe92e3cc0b2163e0c4711`, parent
`d1dd91b36927ae159f0ba1cca4fdd12b22aef04c`, tree
`aee3aa8b77c2cbf9224b9aea8a140cc2ffa67e5b`. All **13** supplied Git blob
anchors match exactly, including the old operation-owner file BEFORE S123 edits.
The eight continuation derivation/ledger/verification/source-binding blobs were
also recovered. All **six** authority-file SHA256 pins were rechecked and match.
`SOURCE_RECOVERY.json` contains their exact hashes and search records.

The retained local S122 commit `f13739430c8d4ba7173381c907984210a9da750a`
has the same tree but different ancestry. It was not mislabeled as the public
commit. An owned, locked sparse worktree and local `session123-sol61` branch were
created from the fetched public head in the SAME original code project. Other
worktrees and their locks were preserved. One empty lock belonging to S123's
interrupted checkout was removed only after confirming the checkout had stopped;
the owned checkout then completed successfully. No user's source folder was
removed or archived. No push is performed.

The latest **continuation2** ledger supplies T15648, whereas the earlier core
handoff has an older pointer. The original S120 ledger was parsed: 4,096 initial
obligations and 2,207 inherited reference/obligation records. Its status histogram
is 192 `PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION`, 3
`SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED`, and 3,901
`NOT_EXECUTED_NO_COMPLETION_CLAIM`. S123 does not rewrite those rows or references.

## What was actually searched/read

- The complete committed tree was enumerated (19,750 entries).
- S122 core/continuation derivations, handoff, reproduction instructions, ledgers,
  source provenance and verification/source-binding records were inspected, with
  selected rather than every line of large bulk JSON evidence read.
- Actual S122 production, test, runner and independent-verifier implementations
  were inspected, together with S109/S118/S121 parents, Qi arithmetic, operation
  ownership, typed-flow inventory, global/module and lattice infrastructure.
- Five committed production/audit-tree searches returned respectively 233 native
  object paths, 745 global/arithmetic paths, 415 inherited-obstruction paths,
  316 nine-path paths and 315 extension-governance paths. A hit is a discovery
  pointer, NOT a claim its whole content was read.
- A supplementary search scanned **all tracked nonbinary files**, including root
  documents and tests, for the central native/update/AD150/AD229/extension objects;
  it returned 968 paths. See `SOURCE_RECOVERY_SUPPLEMENT.json` for its exact query,
  exit code, results and selected-record blob identities.
- Selected path histories were inspected for native isotropy, source reduction,
  exact lattice, update-law and central-support implementations. In particular,
  the actual S111 source-reduction diff from `5998dfad...` to `8d36d174...` was
  retrieved and read. It preserves the canonical Clifford32 rotor separately
  from the equipped32 action and corrects realification. S123 does not identify
  these actions by dimension or reuse the wrong representation.
- Historical six-path matrices (including T161+ and T826+), the S79 extension and
  scenario register, S86 closure summary, S90 update/frame-free-selection/errata,
  and relevant S96 decisions were recovered and inspected. These records are
  historical scope evidence, NOT fresh S123 reruns or overrides of S103/S120.

This is a complete-tree search plus targeted proof/source/history recovery, not
an assertion that every historical blob, issue or workflow was exhaustively read.
Branch protection, signatures and remote workflow metadata were not newly
re-audited; no current CI/security-policy claim is inferred from the Git tree.

## Recovered results that change the strategy

### Actual action before desired gauge-table search

The S122 continuation already distinguishes original raw rays, orthogonalized
rays and the marked `(p,span{p,q})` object, including unequal central normalized
moments. Consequently an old marked global lattice or gauge decomposition cannot
be copied into the raw labelled-ray action. S123 computes its full Hom traces
and effective global kernel instead of selecting a familiar basis or charge
array. `Session111SourceReduction`, `ExteriorModuleFamily`, `Session79Lattice`
and the native Clifford/Spinor/Qi operations are reused or retained within their
scopes; no second Lie, lattice, arithmetic or spectral engine is introduced.

### Native update is not solved by an already supplied comparator

S90's exact scoped terminal remains useful:
`UPDATE_UNDERDETERMINED[{U0,U1}; A_src=BASE+COMM]`.
U0 is measure pushforward, U1 shadow-uniform recomputation. In that comparison,
AFF selects U0 while BODY selects U1; their incompatibility is not a new
permission to adopt either one. Spectral-flag results are conditional on U0 and
the stated simple-eigenvalue/eigenvector conditions; tie eigenspaces have
canonical projectors but not canonical lines. Later native-occupancy corrections
must not be replaced by the older invalid supplied-pattern test.

The current `UpdateLaw`, `TransitionState` and `CascadeState` explicitly retain
comparator-only/native-input-missing states. S123 does not promote them to native
CCDR dynamics. Local asynchronous one-dimension reduction and saturation remain
the authorized invariant; no physical rate or queue/time identification is
invented.

### Do not retry the old transport/selection failures

S90 recovers polar transport zero on native edges, a U(1) intertwiner torsor,
orientation reversal and the missing invariant real-structure/plane selector
from a lone U(5)-stabilized source. These are scoped results; a pairwise map is
not a connection, and transport of all equipment is not its elimination.
The current source-character theorem is a different representation comparison,
not a renamed polar/fold transporter or a solution of H_UNIQUE.

### Nine-path scope is real, not a label change

`CCDRFinitePath` supplies six typed combinations with explicitly independent
geometry and internal parents. The old matrices already contain P1 conditional
colour/weak/anomaly results, CST link-valence/native-fibre obstructions, CFS
spin-space/multiplicity limits, and Two-Tier ordinary-derivation versus
associator/module distinctions. In particular a coefficientwise colour module
action need not be a derivation of the twisted product. Those restrictions are
not erased by a new finite Spin action. P7/P8/P9 use genuinely different
Jordan/geometric constructions. See `PATH_COMPARISON.md`; P6 is not reopened.

### Extension and author governance

The recovered register explicitly retains:

- X1a and X3: `PROVISIONAL`; the recorded X3 domain is not broadened.
- X4: `ADOPTED` convention.
- X11: `NATIVE_RESOLUTION` for its specified charge-lattice construction, adoption
  `NONE`; it is not a universal physical lattice theorem.
- X15: native Peirce-0 real-structure resolution up to its stated phase orbit,
  adoption `NONE`; it does not select the physical S122/S123 field real structure.
- X19: native spin-lift resolution on the specified P1 slab, adoption `NONE`;
  not a new universal lifting or physical-group selection theorem.
- X23a.P7: `AUTHOR_DEFINITION` (affine Whitney label interpolation); other
  interpolation prescriptions remain different principles.
- D_FOLD, H_UNIQUE, P_K_DEG, ISO_CARRIER and AD-97 are not silently adopted.

STRICT/AD-94 governs; SPLIT_ALL/AD-85 remains separate. Explicit orientation,
direct-sum/family restrictions and frame-free-history requirements remain.
AD150's original fixed-(A,J) bound, native AD229 and completed-S-only equipment
elimination are not repaired by changing a source-character action. AD224–237
retain their effective S103/S120 scopes; AD238 remains unused. No historical
pending/default record is substituted for a later authoritative answer.

## New result scope and next reuse

The character and global kernel are DERIVED from the native mathematical
source. The common character is already global on the native Spin-level labelled
stabilizer. It fails to descend through the effective conjugation quotient;
this is **representation non-descent**, not a theorem that a given bundle fails
to lift or that already-supplied Spin arrows have no lift. Physical source/action
selection remains the shared unresolved question. The new group character `chi`
is unrelated to the CCDR saturation functional `chi_D^sat`.

No numerical SM prediction, physical family count or source-selected scalar,
Yukawa, neutrino, continuum or dark-matter conclusion is inferred. These are the
boundaries that the next task must respect, not an excuse to downgrade the new
exact structural theorems to a mere roadmap.
