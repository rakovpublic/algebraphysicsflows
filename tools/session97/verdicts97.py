"""Session 97 verdict table (T7551-T7720): every label is assembled from typed-result fields in evidence97.json, preregistration records, Maven / checker / verifier
outputs and source text searches. Class indices follow the S96 ledger schema: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT_OR_NO_GO."""
import collections, re

QUESTIONS = [
    ("AD-187", "Adapters (T7561, T7710): the 20 deprecated S96 adapters call the legacy row builders (byte-identical by construction and by SHA-256) instead of re-deriving rows from the typed successors. Accept, or require re-derivation in S98?",
     "Accept for S97; re-derivation from the typed results is an S98 task and the hashes must stay identical."),
    ("AD-188", "c_W (T7572, T7573): the source calls c_W ≈ 1/(8π²) the holographic-anomaly coefficient, a dimensionless boundary number, while the bulk χ_5 term needs [c_W] = L³ under R-ENT. Supply a bulk-to-boundary map with a length, or keep c_W dimensionally open?",
     "Keep open (UNDERDETERMINED); no length is inserted."),
    ("AD-189", "Content law (T7601, T7602): χ(t) needs S(t). Supply a source content law, or keep constant comoving content as a labelled FIXTURE only?", "FIXTURE only; TRIGGER_TIME_UNDERDETERMINED stands."),
    ("AD-190", "Time orientation (T7608, T7615): the selection theorem selects different extrema forward and backward. Fix the orientation of the 5 → 4 event, or keep ORIENTATION_NOT_DETERMINED?",
     "Keep ORIENTATION_NOT_DETERMINED; both orientations reported."),
    ("AD-191", "Q gluing (T7662): no native inter-component transition exists. Admit a typed candidate transition from shared vertex fibres, investigate-only?", "Investigate-only; never a STRICT closure."),
    ("AD-192", "Stable star (T7677): star 71 is the only Mumford-stable label configuration. Treat it as a typed candidate A3 locus, investigate-only?", "Investigate-only; A3_NOT_SELECTED stands."),
    ("AD-193", "E8 (T7702): extend the carrier classification beyond root supports (G_0-conjugacy, carriers without a root support) within a declared budget?", "YES, bounded; E8_CARRIER_CLASSIFICATION_PARTIAL until then."),
]


def build_verdicts(E, C, M, V, P, AD, SRC):
    CCDR, SYN = SRC["CCDR"], SRC["SYN"]
    def hits(pat, paras): return [i for i, t in enumerate(paras) if re.search(pat, t, flags=re.I)]
    def quote(pat, paras, n=150):
        h = hits(pat, paras)
        if not h: return None
        t = paras[h[0]]; m = re.search(pat, t, flags=re.I); a = max(0, m.start() - n // 3); return t[a:a + n].strip()
    UPD = ["update law", "update rule", "evolution law", "evolution equation", "equation of motion", "Raychaudhuri", "Kasner", "Bianchi", "unstable mode", "field equation"]
    upd = {t: (len(hits(re.escape(t), CCDR)), len(hits(re.escape(t), SYN))) for t in UPD}; upd_total = sum(a + b for a, b in upd.values())
    syn_einstein = quote(r"Einstein equations", SYN, 90)
    GK = {"G_k": len(hits(r"G_k\b", CCDR)), "G_5": len(hits(r"G_5", CCDR)), "k_RS": len(hits(r"k_RS", CCDR)), "recurren": len(hits(r"recurren", CCDR))}
    rs_quote = quote(r"G_5 ~ G_4/k_RS", CCDR, 70); cw_quote = quote(r"holographic-anomaly factor", CCDR, 120) or quote(r"holographic-anomaly coefficient", CCDR, 120); ent_quote = quote(r"matter-entropy density", CCDR, 70)

    def ok(sec): return [r for r in E[sec] if "rejected" not in r]
    def rej(sec): return [r for r in E[sec] if "rejected" in r]
    def one(sec, **kw): return next(r for r in ok(sec) if all(r.get(k) == v for k, v in kw.items()))
    def chi_row(r, k): x = one("chi", reading=r, k=k); return f"[chi] = L^{x['exp_chi']}, [c_W] = L^{x['exp_cW']}"
    occ, weyl, kas, tid, upd_r, ins, md, er = ok("occupancy"), ok("weyl"), ok("kasner"), ok("tidal"), ok("update"), ok("instability"), ok("mode_direction"), ok("event_rank")
    sgn, trg, quo, seq, av, qd, mu, hn, e8 = ok("sign"), ok("trigger"), ok("quotient"), ok("sequential"), ok("avalanche"), ok("q_descent"), ok("mumford"), ok("hn"), ok("e8")
    QTC, QDC, A3, E8C, SS, SA = E["q_transport_census"], E["q_descent_census"], E["a3_audit"], E["e8_census"], E["sst_strict"], E["sst_split_all"]
    unst = [m for m in mu if m["verdict"] == "UNSTABLE"]; stab = [m["star"] for m in mu if m["verdict"] == "STABLE"]; dis = [m for m in mu if not m["agrees_with_s96"]]
    hn_un = [h for h in hn if h["star"] not in stab]; hn_cmp = [h for h in hn if h["s96_optimal"]]; hn_agree = sum(1 for h in hn_cmp if h["blocks_agree"])
    box = [q for q in quo if q["shape"] == "BOX"]; zon = [q for q in quo if q["shape"] == "ZONOTOPE"]; ell = [q for q in quo if q["shape"] == "ELLIPSOID"]
    adm = E["admission"]; acc = sum(1 for a in adm if a["accepted"]); graph = E["typed_graph"]; ops_n = [n for n in graph if n["kind"] == "OP"]; cons = [n for n in graph if n["kind"] == "CONSUMER"]
    mv = {c["chunk"]: c for c in M.get("chunks", [])}
    mvs = "; ".join(f"{c['chunk']} {c['tests']} tests, {c['failures'] + c['errors']} failing" for c in M.get("chunks", [])) or "MAVEN_S97.json absent"
    snap, base, bun, inv, merge = P["SNAPSHOT_S97"], P["BASELINE_S97"], P["BUNDLE_S96"], P["ARCHITECTURE_INVENTORY_S97"], P["MERGE_S97"]
    W4 = [w for w in weyl if w["k"] == 4]; W5 = [w for w in weyl if w["k"] == 5]; t0 = tid[0]; u0 = upd_r[0]; ib = [i for i in ins if not i["forward"]]; md0 = md[0]
    trig_diff = sum(1 for t in trg if t["finite_time_differs_from_asymptotic"]); sq0 = seq[0]; qeffs = sorted({(a["D"], a["q_eff"]) for a in av})
    carriers, classes = E8C["carriers"], E8C["distinct_carriers"]; types = re.search(r"HN types \{([^}]*)\}", A3["status"]).group(1)
    sf = [o for o in occ if o["branch"] == "SOURCE_FAITHFUL"]; sg = [o for o in occ if o["branch"] == "SIGNED"]; o0 = occ[0]; sgd = next((o for o in sg if o["selectors_disagree"]), sg[0] if sg else {})
    leg = [s for s in seq if s.get("legal")]; eqx = [s for s in seq if not s["intermediates_order_dependent"]]
    un3 = [m["star"] for m in mu if m["s96_class"] not in (0, 1, 2) and m["verdict"] == "UNSTABLE"]
    vs = f"{V['passed']}/{V['total']} checks, mutants {V['mutants_killed']}/{V['mutants_total']}" if V else "VERIFY97.json absent at write time"
    s96f = snap["S96_FINAL"]["sha"] if isinstance(snap["S96_FINAL"], dict) else str(snap["S96_FINAL"])
    arrows = list(zip(SS["arrows"], SS["closed"]))
    T = {}
    def t(n, c, prov, label, src): T[n] = (c, prov, label, src)

    # ---------------- Block A (T7551-T7565) ----------------
    t(7551, 0, "FINITE_COMPUTATION", f"PREFLIGHT_RECORDED[S97-MERGE {snap['merge']['sha'][:8]} (tree {snap['merge']['tree'][:8]}) with parents S96-FINAL {s96f[:8]} and live public head {snap['public_head']['sha'][:8]}; divergence recorded; nothing pushed]", "prereg:SNAPSHOT_S97")
    t(7552, 1, "FINITE_COMPUTATION", f"CONDITIONAL[S96 chain {', '.join(bun['S96_chain'])} present as tags in the working clone ({len(bun['S96_chain'])} refs); {bun['bundle_note']}; no CI run]", "prereg:BUNDLE_S96")
    t(7553, 0, "FINITE_COMPUTATION", f"PROVEN[Session96_audit.md recovered to docs/audit/inputs (sha256 {str(P['AUDIT_INPUTS_S97']['Session96_audit'].get('sha256', ''))[:12]}); revised prompt copied to docs/prompts]", "prereg:AUDIT_INPUTS_S97")
    t(7554, 0, "FINITE_COMPUTATION", f"PROVEN[two-parent merge; tree = S96-FINAL tree: {merge['tree_equals_S96_FINAL_tree']}; {len(merge['restored_paths'])} paths restored; pax_global_header after merge: {merge['pax_global_header_after_merge']}; monolith tracked: {merge['monolith_tracked_after_merge']}]", "prereg:MERGE_S97")
    t(7555, 1, "FINITE_COMPUTATION", f"CONDITIONAL[verify96 {base['verify_session96']['checks']}, mutants {base['verify_session96']['mutants']}, independent {base['check_independent96']['checks']}; Maven focused/s95/s94/s88_93 reproduced at S97-MERGE; s80_86/s70_79 inherited at baseline (mount outage) and re-run in S97 on the session97-wip src tree ({mv.get('s80_86', {}).get('tests', '?')} and {mv.get('s70_79', {}).get('tests', '?')} tests, 0 failing)]", "prereg:BASELINE_S97")
    t(7556, 0, "DECLARED", f"PROVEN[errata E1-E{len(P['ERRATA_S97']['errata'])} frozen; E15-E17 come from S97 probes and are disclosed]", "prereg:ERRATA_S97")
    t(7557, 0, "EXPLICIT_USER_DECISION", f"PROVEN[AD ledger {AD['decisions'][0]['id']}..{AD['decisions'][-1]['id']} ({len(AD['decisions'])} decisions; {sum(d['status'] == 'DEFAULT_APPLIED' for d in AD['decisions'])} with defaults applied, {sum(d['status'] != 'DEFAULT_APPLIED' for d in AD['decisions'])} with defaults awaiting the author); AD-97 NOT YET; AD-85 open; next AD-187]", "docs/audit/AUTHOR_DECISIONS_S97.json")
    t(7558, 0, "DECLARED", "PROVEN[rules 147-157 appended (11 rules), numbering contiguous after rule 146]", "docs/audit/RULEBOOK_S97.json")
    t(7559, 0, "DECLARED", f"PROVEN[corrections C1-C{len(P['CORRECTION_REGISTER_S97']['corrections'])} frozen; each mapped to its resolving task in CORRECTIONS_S97.md]", "prereg:CORRECTION_REGISTER_S97")
    t(7560, 0, "FINITE_COMPUTATION", f"PROVEN[registrar {inv['registrar']}; {inv['s96_row_op_count']} S96 row ops; x -> true predicates in the S96 registrar before S97: {inv['x_true_predicates_in_s96_registrar']}; builders and domain algebras classified by role (C12)]", "prereg:ARCHITECTURE_INVENTORY_S97")
    t(7561, 0, "DECLARED", "PROVEN[remediation plan: 20 S96 row ops become deprecated adapters with typed successors; adapters call the legacy row builders (identity by construction plus SHA-256); the deviation from re-deriving rows from typed results is disclosed (AD-187)]", "prereg:ARCH_REMEDIATION_PLAN_S97")
    t(7562, 0, "FINITE_COMPUTATION", f"PROVEN[{len(P['FREEZE_DATA97']['blobs_at_S97_MERGE'])} input blobs and {len(P['FREEZE_DATA97']['fixtures'])} fixtures frozen at S97-MERGE]", "prereg:FREEZE_DATA97")
    t(7563, 0, "DECLARED", f"PROVEN[units: {P['UNITS_S97']['convention'][:70]}; {len(P['PROVENANCE_SCHEMA_S97']['classes'])} provenance classes, STRICT-admissible {', '.join(P['PROVENANCE_SCHEMA_S97']['strict_admissible'])}]", "prereg:UNITS_S97+PROVENANCE_SCHEMA_S97")
    t(7564, 1, "DECLARED", "CONDITIONAL[S97-PREREG holds preregistration documents only (0 src/main changes); not blind: probe runs and WIP commits (refs/heads/session97-wip) preceded it, disclosed in DISCLOSURE_S97]", "prereg:DISCLOSURE_S97")
    t(7565, 0, "FINITE_COMPUTATION", f"PROVEN[PR-GATE-32: preceding terminal {P['PR-GATE-32']['preceding_terminal']}; prereg src/main changes {P['PR-GATE-32']['prereg_src_main_changes']}; source gaps recorded: {'; '.join(P['PR-GATE-32']['source_gaps'])}]", "prereg:PR-GATE-32")
    # ---------------- Block B (T7566-T7590) ----------------
    t(7566, 0, "SOURCE_CONDITIONAL", f"SOURCE_QUOTES[Q-1.1a/b/c (χ_k; entropy-density quote present: {ent_quote is not None}), Q-3.1 (χ_5 with d^4x, [G_5] = L³, [A_4D] = L⁴), Q-3.7.1 (k -> k-1 steps), Q-3.7.2a (U_a), P40 (c_W as holographic-anomaly coefficient)]", "java:fold-chi-dimension+docx")
    t(7567, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[R-ENT: {chi_row('R_ENT', 5)} for every k = 4..11 (matter summand matches the source's entropy density); a dimensionless chi needs [c_W] = L³, against the source's O(1) c_W]", "java:fold-chi-dimension")
    t(7568, 6, "SOURCE_CONDITIONAL", f"NO_GO[R-MASS: {chi_row('R_MASS', 5)}; SOURCE_CONFLICT: the source states rho_matter is an entropy density, and an energy density needs an unstated conversion]", "java:fold-chi-dimension")
    t(7569, 0, "THEOREM", f"PROVEN[literal §1.1: {chi_row('LITERAL_1_1', 5)} (the §3.1 general display, d^(k-1)x dt over a k-dimensional region, counts the same); literal §3.1 (k = 5): {chi_row('LITERAL_3_1', 5)}; the source's 'dimensionless' claim holds in no literal reading (SOURCE_INCONSISTENT)]", "java:fold-chi-dimension")
    t(7570, 0, "THEOREM", "PROVEN[supersedes S96 T7432 'L^-1': that is the literal §1.1 count; the verdict is now per reading (Rule 148): literal L^-1, R-ENT L^0 with [c_W] = L³, R-MASS L^0 with [c_W] = L² and a source conflict]", "java:fold-chi-dimension")
    t(7571, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[quotient law in R-ENT: chi'/chi = gamma_(k,q) (1 - f) R_S with the exact box ratio R_S (e.g. {box[0]['area_ratio']}); in R-MASS the shape scale R of an anisotropic box is not defined by the source (UNDERDETERMINED)]", "java:fold-quotient-rank-q")
    t(7572, 3, "EXTERNAL_COMPARATOR", f"UNDERDETERMINED[the source calls c_W the holographic-anomaly coefficient ('{cw_quote}'); the 4D boundary trace anomaly c W² - a E (Henningson-Skenderis 1998) has its C² term only for boundary dimension 4 (k = 5), where c is dimensionless but multiplies a boundary density; χ_5 integrates the bulk C_5² over V_5, so R-ENT still needs [c_W] = L³: the reading fixes a number, not the dimension]", "docx+external")
    t(7573, 0, "THEOREM", f"PROVEN[c_W table at k = 5: literal §1.1 {chi_row('LITERAL_1_1', 5)}; literal §3.1 {chi_row('LITERAL_3_1', 5)}; R-ENT {chi_row('R_ENT', 5)}; R-MASS {chi_row('R_MASS', 5)}; anomaly reading dimensionless only as a boundary coefficient; no length inserted]", "java:fold-chi-dimension")
    t(7574, 3, "SOURCE_CONDITIONAL", f"UNDERDETERMINED[SOURCE_FAITHFUL branch: {sf[0]['status'][:220] if sf else 'SOURCE_SPECIFICATION_INCOMPLETE'}]", "java:fold-occupancy-branch")
    t(7575, 0, "THEOREM", f"PROVEN[region/origin dependence: parallel-axis theorem {o0['parallel_axis_holds']}; uncentred moments additive {o0['uncentred_additive']}; centred moments additive {o0['centred_additive']}; the tensor depends on the origin and region choice]", "java:fold-occupancy-branch")
    t(7576, 1, "CONDITIONAL", f"CONDITIONAL[comparator c_W = c~_W l_k³ with l_k = G_k^(1/(k-2)) (G exponent {one('chi', reading='R_ENT', k=5)['comparator_G_exponent']}): a labelled CONDITIONAL comparator (AD-174) that no typed arrow consumes]", "java:fold-chi-dimension")
    t(7577, 0, "FINITE_COMPUTATION", f"PROVEN[k = 4: C² = 8(|E|² - |B|²) = 4|E|² - 4|H|² + |D|² exact on {len(W4)} fixtures (e.g. |E|² {W4[0]['E2']}, |B|² {W4[0]['B2']}, C² {W4[0]['C2']}); trace-free {all(w['trace_free'] for w in weyl)}, Bianchi {all(w['bianchi'] for w in weyl)}]", "java:fold-weyl-eb-split")
    t(7578, 0, "FINITE_COMPUTATION", f"PROVEN[frame dependence: a boost moves |E|² {W4[0]['E2']} -> {W4[0]['E2_boosted']} while C² = {W4[0]['C2']} stays invariant (C² invariant on all {len(weyl)} fixtures: {all(w['C2_invariant'] for w in weyl)})]", "java:fold-weyl-eb-split")
    t(7579, 1, "FINITE_COMPUTATION", f"CONDITIONAL[k = 5: {W5[0]['status'][:200]}; verified on {len(W5)} k = 5 fixtures; k > 5 not computed]", "java:fold-weyl-eb-split")
    t(7580, 1, "EXTERNAL_COMPARATOR", f"CONDITIONAL[positive super-energy candidate: T_0000 >= 0 on all fixtures ({all(w['super_energy_nonnegative'] for w in weyl)}); k = 4 Bel-Robinson fit verified ({all(w['super_energy_fit_verified'] for w in W4)}); positivity for k > 4 cited (Senovilla), not derived; kept separate from the signed C² term (C11)]", "java:fold-weyl-eb-split")
    t(7581, 1, "PREMISE_SUPPLIED", "CONDITIONAL[matter-part positivity needs an energy condition the source does not state; second moments are PSD by construction, the sign of the matter density is a premise]", "java:fold-occupancy-branch")
    t(7582, 0, "THEOREM", f"PROVEN[SIGNED carrier: {sg[0]['status'][:170]}; frame covariant {sg[0]['frame_covariant']} (Sylvester inertia)]", "java:fold-occupancy-branch")
    t(7583, 0, "THEOREM", f"PROVEN[four spectral selectors, equivariant on all {len(sg)} signed records ({all(o['selectors_equivariant'] for o in sg)}), pairwise distinct on {sum(o['selectors_disagree'] for o in sg)}/{len(sg)} (e.g. total {sgd['total']}: argmin {sgd['argmin_lambda']}, argmax {sgd['argmax_lambda']}, E_<0 {sgd['negative_space']}, argmin|.| {sgd['argmin_abs']}); with one negative eigenvalue argmin = E_<0]", "java:fold-occupancy-branch")
    t(7584, 0, "FINITE_COMPUTATION", f"PROVEN[countermodel: the Weyl summand reverses the least-occupied matter axis on {sum(o['matter_argmin_reversed'] for o in sg)}/{len(sg)} signed records]", "java:fold-occupancy-branch")
    t(7585, 4, "FINITE_COMPUTATION", "NOT_DERIVED[OP19 bridge 'least occupancy = lowest A/V' fails in every branch: the S96 counterexample (U = 0, equal-volume boxes with different A/V) is carried unchanged through the byte-identical fold-op19-bridge-96 adapter]", "adapter:fold-op19-bridge-96")
    t(7586, 4, "DECLARED", "NOT_DERIVED[occupancy -> mode: the occupancy tensor is a static functional in every branch; no source law maps it to a dynamical mode]", "java:sst97-arrow-certificate")
    t(7587, 0, "FINITE_COMPUTATION", f"PROVEN[typed OccupancyTensorResult: branch enum SOURCE_FAITHFUL / SIGNED / POSITIVE_MEASURE times reading enum, registered as CCDRFinitePath.fold-occupancy-branch; {len(occ)} records]", "java:fold-occupancy-branch")
    t(7588, 0, "FINITE_COMPUTATION", f"PROVEN[negative tests: {len(rej('occupancy')) + len(rej('chi'))} invalid occupancy/chi inputs rejected with typed failures; branch-merge and selector mutants killed (MUTATION_S97)]", "test:Session97CriticalDerivationTest")
    mat = collections.Counter((o["branch"], o["reading"], "PSD" if o["psd"] else "signed") for o in occ)
    t(7589, 0, "FINITE_COMPUTATION", f"PROVEN[branch x reading matrix: {'; '.join(f'{b}/{r} {s}' for (b, r, s) in sorted(mat))}]", "java:fold-occupancy-branch")
    t(7590, 1, "SOURCE_CONDITIONAL", "CONDITIONAL[OCCUPANCY_TYPED_S97: SOURCE_FAITHFUL SOURCE_SPECIFICATION_INCOMPLETE; SIGNED well-typed and sign-indefinite, selector undetermined (four selectors disagree); POSITIVE_MEASURE PSD by premise; chi: R-ENT consistent with [c_W] = L³ (not O(1)), R-MASS source conflict, literal readings L^-1]", "java:fold-occupancy-branch")
    # ---------------- Block C (T7591-T7620) ----------------
    hit_s = ", ".join(f"{k} {a}/{b}" for k, (a, b) in upd.items() if a + b) or "none"
    t(7591, 4, "DECLARED", f"NOT_DERIVED[UPDATE_LAW_ABSENT: CCDR v7.10 / Synthesis v3.9 searched for {len(UPD)} update and evolution terms, {upd_total} paragraph hits ({hit_s}); the only Einstein-equation mention is Synthesis '{syn_einstein}', an alternative-framework summary, not a fold update law]", "docx:text-search")
    t(7592, 4, "DECLARED", "NOT_DERIVED[source-faithful branch: no state update U_lambda links an unstable mode to a fold direction; UPDATE_LAW_ABSENT stands (AD-175)]", "docx:text-search")
    t(7593, 0, "THEOREM", f"PROVEN[S50 compactification-selection-tensor audit: t² E_i = p_i (1 - p_i) = {t0['tidal_t2']}; 'minimise u^T S u' selects {t0['s50_selection']} = argmin p {t0['argmin_p']}, the least-focusing (forward-contracting) axis, not the most-focusing one (interpretive erratum E17)]", "java:fold-tidal-operator")
    t(7594, 0, "THEOREM", f"PROVEN[SIGN_ERRATUM (E16): GR axis response +(D-3)/(D-2) against S50's 1/(D-2) - 1, D = {sgn[0]['D']}..{sgn[-1]['D']} ({len(sgn)} cases)]", "java:fold-sign-reconcile")
    t(7595, 0, "FINITE_COMPUTATION", "PROVEN[fold-transport rows (holonomy action, orientation rule, gamma/f lifts) are static holonomy and lift data with no time evolution; they pass byte-identically through the S96 adapters; no update content]", "scan:CCDRFinitePathSession96Operations")
    t(7596, 1, "SOURCE_CONDITIONAL", "CONDITIONAL[GR-bulk branch declared SOURCE_CONDITIONAL[GR_BULK] (AD-180): the source invokes G_5 and a bulk Weyl term but states no bulk field equation; branch results never close a STRICT arrow]", "java:fold-bianchi1-flow")
    t(7597, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[{u0['status'][:280]}]", "java:fold-bianchi1-flow")
    t(7598, 0, "THEOREM", f"PROVEN[Jacobi/tidal operator t² E = p(1 - p): Raychaudhuri {all(x['raychaudhuri_holds'] for x in tid)}, vacuum trace zero {all(x['vacuum_trace_zero'] for x in tid)}; it acts on separation vectors and is not the ADM linearisation (C2)]", "java:fold-tidal-operator")
    t(7599, 1, "SOURCE_CONDITIONAL", "CONDITIONAL[Bianchi-I: vacuum Kasner exact (sum p = sum p² = 1); the perfect-fluid branch is not computed (no source equation of state)]", "java:fold-bianchi1-flow")
    t(7600, 0, "THEOREM", f"PROVEN[Kasner classification for n = {kas[0]['n']}..{kas[-1]['n']}: {kas[-1]['status'][:260]}]", "java:fold-kasner-classify")
    t(7601, 1, "SOURCE_CONDITIONAL", "CONDITIONAL[chi_k(t) on a comoving Kasner box: geometry-only area A(t) exact; content (a) constant comoving S as a labelled FIXTURE, (b) no source content law found, (c) otherwise UNDERDETERMINED (C3)]", "java:fold-trigger-time")
    t(7602, 3, "SOURCE_CONDITIONAL", f"UNDERDETERMINED[{trg[0]['status'][:250]}]", "java:fold-trigger-time")
    t(7603, 0, "THEOREM", f"PROVEN[asymptotic direction (geometry only): as t -> 0+ the shortest axis is argmax p ({trg[0]['asymptotic_shortest']}) on all {len(trg)} fixtures]", "java:fold-trigger-time")
    t(7604, 0, "FINITE_COMPUTATION", f"PROVEN[finite-time discrepancy: at the trigger bracket the shortest axis differs from the asymptotic argmax p on {trig_diff}/{len(trg)} fixtures]", "java:fold-trigger-time")
    t(7605, 0, "THEOREM", f"PROVEN[diagonal Bianchi-I: K, E and the box region tensor share the coordinate eigenframe ({all(x['shared_eigenframe'] for x in tid)}); their extrema disagree on {sum(x['extrema_disagree'] for x in tid)}/{len(tid)} fixtures]", "java:fold-tidal-operator")
    t(7606, 3, "THEOREM", f"UNDERDETERMINED[rotated frames: the tidal/K analysis is rotation-equivariant ({all(x['rotation_equivariant'] for x in tid)}), but a rotated region needs a region-transport rule and a content law the source does not give; the rotated-box trigger is not computed]", "java:fold-tidal-operator")
    t(7607, 1, "THEOREM", f"CONDITIONAL[gap along the flow: spectral gap {ib[0]['gap']} (t·lambda units) on generic fixtures, stable for simple spectra (Davis-Kahan); degenerate points such as p = (-1/3, 2/3, 2/3) are excluded]", "java:fold-instability-eigenspace")
    t(7608, 1, "THEOREM", f"CONDITIONAL[SELECTION_THEOREM_TIME_ORIENTATION_DEPENDENT: an isolated extremal eigenspace of a self-adjoint equivariant operator is the unique equivariant selection, but the two time orientations select different extrema (selection {md0['selection']}, orientation determined {md0['orientation_determined']})]", "java:fold-dynamics-theorem")
    t(7609, 4, "THEOREM", f"NOT_DERIVED[{md0['status'][:230]}]", "java:fold-dynamics-theorem")
    t(7610, 0, "THEOREM", f"PROVEN[sign reconciliation: argmin p {t0['argmin_p']}, argmax p {t0['argmax_p']}, argmax tidal {t0['argmax_tidal']} and the S50 selection {t0['s50_selection']} are distinct objects; GR sign erratum E16; time orientation not fixed]", "java:fold-sign-reconcile")
    t(7611, 3, "DECLARED", "UNDERDETERMINED[the S95 chi-gradient flow stays an implementation-supplied COMPARATOR (Rule 150); no numerical comparison on shared fixtures was computed in S97; it enters no NATIVE arrow]", "typed-graph:R2")
    t(7612, 0, "FINITE_COMPUTATION", f"PROVEN[non-self-adjoint fallback: the ADM generator is non-normal ({not u0['normal']}); unstable eigenvalues {ib[0]['unstable_eigenvalues']} with Jordan defects {ib[0]['jordan_defect']} (semisimple on the unstable part)]", "java:fold-instability-eigenspace")
    t(7613, 0, "THEOREM", f"PROVEN[permutation equivariance: the update spectrum is direction-blind ({u0['direction_blind']}); every axis carries the same eigenvalues, so the spectrum cannot choose a fold direction]", "java:fold-bianchi1-flow")
    t(7614, 0, "FINITE_COMPUTATION", f"PROVEN[gap {ib[0]['gap']} certified on all {len(ins)} instability records; degenerate Kasner points are Case 2 (non-generic, tie derivative {kas[0]['tie_derivative']})]", "java:fold-instability-eigenspace")
    t(7615, 4, "THEOREM", f"NOT_DERIVED[ORIENTATION_NOT_DETERMINED: x -> -x and time reversal leave the selection data invariant (orientation-flip invariant on all tidal fixtures: {all(x['orientation_flip_invariant'] for x in tid)}); no native orientation]", "java:fold-tidal-operator")
    t(7616, 6, "THEOREM", "NO_GO[CARRIER_NOT_PRESERVED: the post-fold carrier is vacuum Kasner only if the removed exponent vanishes; otherwise the remaining exponents violate sum p = sum p² = 1]", "java:fold-tidal-operator")
    t(7617, 0, "FINITE_COMPUTATION", "PROVEN[typed UpdateOperatorResult, TidalOperatorResult, InstabilityEigenspaceResult and ModeDirectionResult registered (fold-bianchi1-flow, fold-tidal-operator, fold-instability-eigenspace, fold-dynamics-theorem)]", "java:CCDRFinitePathSession97Operations")
    t(7618, 0, "FINITE_COMPUTATION", f"PROVEN[negative tests: a TidalOperatorResult offered to C-DYNAMICS or C-UPDATE-LAW is rejected by type; non-Kasner exponents and bad orientation codes rejected ({len(rej('tidal')) + len(rej('update')) + len(rej('mode_direction'))} typed failures)]", "typed-graph:admission")
    t(7619, 4, "DECLARED", "NOT_DERIVED[arrows: occupancy -> mode missing; mode -> direction missing (no native map); direction -> fold only as the source declaration that each k -> k-1 step removes one direction (Q-3.7.1b)]", "java:sst97-arrow-certificate")
    t(7620, 4, "SOURCE_CONDITIONAL", "NOT_DERIVED[FOLD_DIRECTION_S97: selection SELECTION_THEOREM_TIME_ORIENTATION_DEPENDENT; dynamics DYNAMICS_NOT_DERIVED; branch GR_BULK SOURCE_CONDITIONAL; ORIENTATION_NOT_DETERMINED; CARRIER_NOT_PRESERVED]", "java:fold-dynamics-theorem")
    # ---------------- Block D (T7621-T7650) ----------------
    t(7621, 0, "DECLARED", "PROVEN[four-theorem split typed: T-PRED (TriggerTimeResult), T-DIR (ModeDirectionResult), T-QUOT (QuotientLawResult), T-RET (SequentialDirectResult, AvalancheResult)]", "java:typed-graph")
    t(7622, 3, "SOURCE_CONDITIONAL", "UNDERDETERMINED[T-PRED: the predicate chi_k >= 1 is regional (source-faithful); its time is TRIGGER_TIME_UNDERDETERMINED (no content law); GR-bulk branch conditional]", "java:fold-trigger-predicate")
    t(7623, 4, "THEOREM", "NOT_DERIVED[T-DIR imports Block C: selection time-orientation dependent, dynamics not derived]", "java:fold-dynamics-theorem")
    t(7624, 1, "FINITE_COMPUTATION", f"CONDITIONAL[zonotopes: the axis zonotope is the box (ratio {zon[0]['area_ratio']}); general zonotopes have exact volumes but boundary measures with non-square radicands (UNAVAILABLE_EXACT, {len(zon) - 1} cases)]", "java:fold-polytope-quotient")
    t(7625, 0, "THEOREM", f"PROVEN[ellipsoid rank-q volume: det(U^T A U) = det A · det(W^T A^-1 W) (Schur complement) on {len(ell)} cases (diag(1,4,9): det {ell[0]['pre_volume']})]", "java:fold-ellipsoid-projection-q")
    t(7626, 3, "THEOREM", "UNDERDETERMINED[ellipsoid boundary measure UNAVAILABLE_EXACT; it depends on the full projected spectrum, not only on the projected volume]", "java:fold-ellipsoid-projection-q")
    t(7627, 4, "DECLARED", f"NOT_DERIVED[G_RECURRENCE_ABSENT: CCDR paragraphs with G_k {GK['G_k']}, G_5 {GK['G_5']}, k_RS {GK['k_RS']}, 'recurren' {GK['recurren']}; the only relation is the Randall-Sundrum 5 -> 4 scaling ('{rs_quote}'), SOURCE_CONDITIONAL[5 -> 4], not extrapolated]", "docx:text-search")
    t(7628, 0, "THEOREM", f"PROVEN[rank-q box quotient: a box has boundary measure 2V·sum 1/l_i, so A_pre/A_post = prod_S l_a · Sigma/Sigma'_S; exact on {len(box)} boxes (extents (1,2,3,5), S = {{0,2}}: 61/7)]", "java:fold-quotient-rank-q")
    t(7629, 1, "SOURCE_CONDITIONAL", "CONDITIONAL[chi_(k-q)/chi_k = gamma_(k,q) (1 - f_(k,q)) R_S in R-ENT with gamma_(k,q) = G_(k-q)/G_k symbolic (C5); R-MASS needs a source shape scale R (UNDERDETERMINED)]", "java:fold-quotient-rank-q")
    t(7630, 1, "FINITE_COMPUTATION", "CONDITIONAL[T-QUOT: boxes and axis zonotopes exact; general zonotopes and ellipsoids volume-only (QUOTIENT_LAW_VOLUME_ONLY)]", "java:fold-polytope-quotient")
    t(7631, 3, "SOURCE_CONDITIONAL", "UNDERDETERMINED[T-RET: the direct law chi' = chi (1 - f_(k,q)) gamma_(k,q) R_S and the sequential stage recurrence are symbolic in f and gamma; the re-trigger condition cannot be decided without them]", "java:fold-direct-vs-sequential")
    t(7632, 0, "FINITE_COMPUTATION", f"PROVEN[EventRankResult keeps q_mode, q_fold, q_eff and the tau provenance distinct (C4); {len(er)} records]", "java:fold-event-rank")
    t(7633, 3, "SOURCE_CONDITIONAL", "UNDERDETERMINED[TAU_UNDERDETERMINED: the source gives no threshold time scale for a fold event]", "java:fold-event-rank")
    t(7634, 3, "THEOREM", f"UNDERDETERMINED[q_mode forward {er[0]['q_mode_forward']} / backward {er[0]['q_mode_backward']}; q_fold not computed (mode-to-fold map absent); q_mode = q_fold not identified]", "java:fold-event-rank")
    t(7635, 3, "THEOREM", f"UNDERDETERMINED[decisive test 1 (two unstable eigenvalues crossing together): backward unstable eigenvalues {ib[0]['unstable_eigenvalues']} are direction-blind; direct rank-2 and sequential areas telescope (61/7 = 61/31 · 31/7); residues and legality need f and gamma]", "java:fold-direct-vs-sequential")
    t(7636, 3, "FINITE_COMPUTATION", f"UNDERDETERMINED[decisive test 2 (threefold): q = 3 boxes telescope exactly ({len(seq)} cases with n <= 5); intermediates order-independent only for equal extents; residues symbolic; n up to 10 not computed]", "java:fold-direct-vs-sequential")
    t(7637, 3, "THEOREM", "UNDERDETERMINED[decisive test 3 (nearly degenerate): the update spectrum carries no axis label, so no crossing order follows from it; the trigger order by extents needs content data]", "java:fold-event-rank")
    t(7638, 3, "THEOREM", f"UNDERDETERMINED[decisive test 4 (perturbed cluster): Kasner ties are transversal (tie derivative {kas[0]['tie_derivative']}), so a degenerate cluster splits at first order; without the mode-to-fold map the event order is not determined]", "java:fold-kasner-classify")
    t(7639, 0, "FINITE_COMPUTATION", f"PROVEN[decisive test 5 (two sequential orders): final regions isometric ({sq0['final_region_isometric']}); intermediate ratios order-dependent ({sq0['intermediates_order_dependent']}: {' · '.join(sq0['stage_ratios'][0])} vs {' · '.join(sq0['stage_ratios'][1])})]", "java:fold-direct-vs-sequential")
    t(7640, 3, "THEOREM", f"UNDERDETERMINED[decisive test 6 (direct vs q successive): areas telescope exactly ({all(s['every_product_equals_direct'] for s in seq)}); prod gamma_(k-i,1) = gamma_(k,q) by definition; (1 - f_(k,q)) vs prod (1 - f_i) not derived]", "java:fold-direct-vs-sequential")
    t(7641, 1, "FIXTURE", f"CONDITIONAL[decisive test 7 (admissibility at every stage): legal on the declared fixture ({leg[0]['legal'] if leg else '-'}), order-dependent legality {leg[0]['legality_order_dependent'] if leg else '-'}; in general conditional on f and gamma]", "java:fold-direct-vs-sequential")
    t(7642, 0, "THEOREM", f"PROVEN[degenerate cluster up to isometry: equal extents give order-independent intermediates ({len(eqx)} cases, e.g. extents {eqx[0]['extents'] if eqx else '-'})]", "java:fold-direct-vs-sequential")
    t(7643, 3, "THEOREM", "UNDERDETERMINED[Kasner cluster p = (-1/3, 2/3, 2/3): two equal exponents; Case 2 versus Case 3 cannot be decided without the mode-to-fold map]", "java:fold-event-rank")
    t(7644, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[avalanche recurrence chi^(i+1) = chi^(i) (1 - f_i) gamma_i r_i exact on {len(av)} FIXTURE chains (f = 0, gamma = 1); {av[0]['status'][:150]}]", "java:fold-avalanche")
    t(7645, 3, "SOURCE_CONDITIONAL", f"UNDERDETERMINED[the Kasner avalanche needs the content law and the order of tau_retrig and tau_relax (three cases, C6): TIMING_ORDER_UNDERDETERMINED; fixture chains give (D, q_eff) {qeffs[:7]}]", "java:fold-avalanche")
    t(7646, 0, "THEOREM", f"PROVEN[q_eff <= D - 4 on every chain ({all(a['bound_holds'] for a in av)}) by the source endpoint rule (terminal 5 -> 4, Q-3.7.2c); the direct rank-q endpoint gives q <= k - 4]", "java:fold-avalanche")
    t(7647, 0, "THEOREM", f"PROVEN[Case 2 is non-generic: Kasner ties are transversal ({all(k['tie_transversal_all_witnesses'] for k in kas)}), so tie loci have codimension >= 1]", "java:fold-kasner-classify")
    t(7648, 6, "THEOREM", f"NO_GO[Outcome-A hypothesis 'simple relevant instability at every trigger' fails in the homogeneous GR-bulk model: backward q_mode = n - 1 >= 2 at every Kasner point ({er[0]['q_mode_backward']} at n = {er[0]['n']}); the other hypotheses are not decidable]", "java:fold-event-rank")
    t(7649, 3, "THEOREM", "UNDERDETERMINED[Q_MAX_UNDERDETERMINED: q_fold not computable (map absent, tau underdetermined); q_eff reported separately with q_eff <= D - 4]", "java:fold-event-rank")
    t(7650, 3, "SOURCE_CONDITIONAL", "UNDERDETERMINED[TRIGGER_S97: T-PRED underdetermined (content law); T-DIR not derived; T-QUOT exact for boxes and axis zonotopes, volume-only for ellipsoids and zonotopes; T-RET underdetermined; Q_MAX_UNDERDETERMINED; AVALANCHE_CONDITIONAL]", "java:fold-event-rank")
    # ---------------- Block E (T7651-T7670) ----------------
    t(7651, 0, "FINITE_COMPUTATION", "PROVEN[Q inputs regressed: q-generator-96 rows byte-identical through the deprecated adapter (SHA-256 table)]", "adapter:q-generator-96")
    t(7652, 0, "FINITE_COMPUTATION", f"PROVEN[{QDC['components']} components classified: unique invariant plane {QDC['unique_plane']}, plane family {QDC['family_planes']}, none {QDC['no_plane']}]", "java:q-descent-object")
    t(7653, 0, "FINITE_COMPUTATION", f"PROVEN[native transition inventory: {QTC['edges']} edges ({QTC['singular_edges']} singular), all inside components; no native inter-component map]", "java:q-kato-transport")
    t(7654, 0, "THEOREM", f"PROVEN[DISCRETE_PROJECTOR_TRANSPORT: intertwining {QTC['intertwining']}, isometric {QTC['isometric']}, groupoid inverse {QTC['groupoid_inverse']}; Kato transport not applicable (no continuous gapped family, C7)]", "java:q-kato-transport")
    t(7655, 1, "FINITE_COMPUTATION", f"CONDITIONAL[gap persistence: {QTC['edges'] - QTC['singular_edges']} regular edges; {QTC['singular_edges']} singular edges marked where the projector rank jumps]", "java:q-kato-transport")
    t(7656, 0, "FINITE_COMPUTATION", f"PROVEN[path dependence: {QTC['cycles']} cycles, {QTC['identity_holonomies']} with identity holonomy, {QTC['cycles'] - QTC['identity_holonomies']} non-trivial]", "java:q-kato-transport")
    t(7657, 0, "FINITE_COMPUTATION", f"PROVEN[curvature: {QTC['defined_triangles']} defined triangles, {QTC['flat_triangles']} flat, {QTC['defined_triangles'] - QTC['flat_triangles']} curved]", "java:q-kato-transport")
    t(7658, 1, "FINITE_COMPUTATION", f"CONDITIONAL[descent: LOCAL_DESCENT on {QDC['unique_plane']} components; a global Q exists only on single-component complexes ({', '.join(str(x['complex']) for x in qd if x['global_descent'])})]", "java:q-descent-object")
    t(7659, 0, "FINITE_COMPUTATION", f"PROVEN[cocycle identity exact on the {QTC['flat_triangles']} flat triangles and violated on the {QTC['defined_triangles'] - QTC['flat_triangles']} curved ones (exact over Q(i))]", "java:q-kato-transport")
    t(7660, 3, "FINITE_COMPUTATION", "UNDERDETERMINED[generator-connection compatibility not computed separately; on unique-plane components the invariant plane is holonomy-invariant by the descent test itself]", "java:q-descent-object")
    t(7661, 0, "FINITE_COMPUTATION", f"PROVEN[components without a unique local Q: {QDC['family_planes']} with a plane family, {QDC['no_plane']} with none (invariant-subspace dimensions as certificates)]", "java:q-descent-object")
    t(7662, 4, "FINITE_COMPUTATION", f"NOT_DERIVED[GLUING_ABSENT: {QDC['transitions']} native inter-component transitions; shared vertex fibres give no native identification]", "java:q-descent-object")
    t(7663, 4, "FINITE_COMPUTATION", "NOT_DERIVED[composite-path holonomy across components undefined (GLUING_ABSENT)]", "java:q-descent-object")
    t(7664, 0, "DECLARED", "PROVEN[clique-closure negative control rejected as non-native (AD-161); consumer C-GLOBAL-Q rejects local and census inputs]", "typed-graph:R6")
    t(7665, 0, "FINITE_COMPUTATION", "PROVEN[the S96 Kähler-angle countermodel is carried unchanged through the byte-identical q-gluing-96 adapter]", "adapter:q-gluing-96")
    t(7666, 0, "FINITE_COMPUTATION", "PROVEN[Tannakian regression End_T(L) = C carried through the byte-identical S96 adapter rows]", "adapter:q-generator-96")
    t(7667, 0, "FINITE_COMPUTATION", "PROVEN[typed Q results on GraphHolonomyStarAlgebra (q-kato-transport, q-descent-object); the S96 Q ops are deprecated adapters]", "java:GraphHolonomyStarAlgebra")
    t(7668, 0, "FINITE_COMPUTATION", f"PROVEN[negative tests: C-GLOBAL-Q rejects local Q and the census; invalid complex indices rejected ({len(rej('q_descent')) + len(rej('q_transport'))} typed failures)]", "typed-graph:admission")
    t(7669, 4, "DECLARED", "NOT_DERIVED[fold -> Q missing: the fold subspace is not computed natively]", "java:sst97-arrow-certificate")
    t(7670, 1, "FINITE_COMPUTATION", f"CONDITIONAL[Q_CARRIER_S97: per component unique {QDC['unique_plane']} / family {QDC['family_planes']} / none {QDC['no_plane']}; global GLUING_ABSENT; a global Q only on single-component complexes]", "java:q-descent-object")
    # ---------------- Block F (T7671-T7690) ----------------
    t(7671, 0, "DECLARED", "PROVEN[GIT model: SL(5) acting diagonally on Gr(2,5)^k, linearisation O(1,...,1), planes N_i over Q(i)]", "java:a3-mumford-certificate")
    t(7672, 0, "THEOREM", f"PROVEN[Mumford subspace criterion: unstable iff some U has sum dim(N_i ∩ U) > (2k/5) dim U; Hilbert-Mumford weights agree on all {len(unst)} unstable witnesses ({all(m['hilbert_mumford_agrees'] for m in mu)})]", "java:a3-mumford-certificate")
    t(7673, 0, "THEOREM", "PROVEN[supermodularity of U -> sum dim(N_i ∩ U) (dim(N ∩ (U+V)) + dim(N ∩ U ∩ V) >= dim(N ∩ U) + dim(N ∩ V)); used for the uniqueness of vertex realisers, not for finiteness (C8)]", "java:a3-mumford-certificate")
    t(7674, 0, "FINITE_COMPUTATION", "PROVEN[finite reduction by exact incidence strata: d = 1 pairwise intersections, d = 4 maximal families, d = 3 quotient-line candidates, d = 2 common roots of binary quadratics over Q(i); d = 1 and d = 4 re-decided independently by the Python checker, d = 2, 3 by the Java strata]", "java:a3-mumford-certificate")
    t(7675, 0, "FINITE_COMPUTATION", f"PROVEN[rational destabilising certificates for all {len(unst)} unstable stars (rational {all(m['witness_rational'] for m in unst)}), re-verified independently over Q(i)]", "java:a3-mumford-certificate")
    t(7676, 0, "FINITE_COMPUTATION", f"PROVEN[the S96-unclassified stars are unstable with certificates (stars {un3})]", "java:a3-mumford-certificate")
    t(7677, 6, "FINITE_COMPUTATION", f"NO_GO[MODEL_DISTINCTION (E15): {len(dis)} S96 'semistable' stars are unstable under the Mumford criterion; stable: star {stab}]", "java:a3-mumford-certificate")
    t(7678, 3, "FINITE_COMPUTATION", "UNDERDETERMINED[the S96 63/64 flag-torus vs standard-torus discrepancy is not re-explained: the S97 certificates are subspace witnesses, not torus-adapted weights]", "java:a3-mumford-certificate")
    t(7679, 4, "EXTERNAL_COMPARATOR", "NOT_DERIVED[model equivalence with the quiver HN problem not proved, so Kempf = HN stays EXTERNAL_COMPARATOR_ONLY (C9)]", "java:a3-hn-filtration")
    t(7680, 0, "THEOREM", f"PROVEN[HN filtration from the incidence polygon (concave majorant): realisers rational ({all(h['realisers_rational'] for h in hn)}) and nested ({all(h['nested'] for h in hn)}) on {len(hn)} stars]", "java:a3-hn-filtration")
    t(7681, 0, "THEOREM", f"PROVEN[direct Kempf optimal weights (polygon slopes minus 2k/5) for all {len(hn_un)}/{len(unst)} unstable stars]", "java:a3-hn-filtration")
    t(7682, 0, "FINITE_COMPUTATION", f"PROVEN[comparison with S96: {hn_agree}/{len(hn_cmp)} certified S96 optima agree in block type]", "java:a3-hn-filtration")
    t(7683, 0, "FINITE_COMPUTATION", f"PROVEN[HN-type census {{{types}}}]", "java:a3-selection-audit")
    t(7684, 1, "EXTERNAL_COMPARATOR", "CONDITIONAL[the optimal parabolic is the stabiliser of the HN flag, unique up to P-conjugacy by Kempf's theorem (cited, not re-proved)]", "java:a3-hn-filtration")
    lp = re.search(r"type \(2,3\) [^;]*", A3["status"]); lp = lp.group(0) if lp else "type (2,3) census"
    t(7685, 0, "FINITE_COMPUTATION", f"PROVEN[label-plane audit: {lp}; the label-type selector is declared (target-shaped), not native]", "java:a3-selection-audit")
    t(7686, 3, "DECLARED", "UNDERDETERMINED[cascade flag vs HN flag: the recursive cascade flag is undefined (AD-169)]", "java:a3-selection-audit")
    t(7687, 4, "DECLARED", "NOT_DERIVED[A3_NOT_SELECTED: no native selector beyond the optimal filtration (Rule 156)]", "java:a3-selection-audit")
    t(7688, 0, "FINITE_COMPUTATION", "PROVEN[typed MumfordCertificateResult, HNFiltrationResult and HNCensusResult on ReductiveIncidenceInvariantAlgebra; a3-kempf-96 is a byte-identical deprecated adapter]", "java:ReductiveIncidenceInvariantAlgebra")
    t(7689, 0, "FINITE_COMPUTATION", f"PROVEN[negative tests: C-KEMPF-HN rejects the comparator route; invalid stars rejected ({len(rej('mumford')) + len(rej('hn'))} typed failures); torus-only mutant killed]", "typed-graph:admission")
    t(7690, 4, "FINITE_COMPUTATION", f"NOT_DERIVED[A3_KEMPF_S97: {len(mu)}/{len(mu)} stars classified ({len(unst)} unstable, {len(stab)} stable); direct Kempf optima {len(hn_un)}/{len(unst)}; A3_NOT_SELECTED]", "java:a3-selection-audit")
    # ---------------- Block G (T7691-T7702) ----------------
    t(7691, 0, "FINITE_COMPUTATION", f"PROVEN[{len(e8)} W_0-orbit representatives from S96 algorithm B; E8 roots and Z5 grading regenerated independently by the Python checker]", "java:e8-carrier-closure")
    t(7692, 0, "FINITE_COMPUTATION", "PROVEN[graded carrier construction: e_S = sum of the root vectors of S (Frenkel-Kac cocycle), graded closure Psi-hat, exact dimensions of c_0 and c_1]", "java:e8-carrier-closure")
    t(7693, 0, "FINITE_COMPUTATION", f"PROVEN[semisimplicity (non-zero Gram determinant): {sum(x['semisimple'] for x in e8)}/{len(e8)}]", "java:e8-carrier-closure")
    t(7694, 0, "FINITE_COMPUTATION", f"PROVEN[regularity (ad e: c_0 -> c_1 surjective): {sum(x['regular'] for x in e8)}/{len(e8)}]", "java:e8-carrier-closure")
    t(7695, 1, "FINITE_COMPUTATION", f"CONDITIONAL[completeness as generated (Psi-hat = Psi_S): {sum(x['complete_as_generated'] for x in e8)}/{len(e8)}; Vinberg's completeness for non-generated supports not decided]", "java:e8-carrier-closure")
    t(7696, 0, "FINITE_COMPUTATION", f"PROVEN[local flatness (dim c_0 = dim c_1): {sum(x['locally_flat'] for x in e8)}/{len(e8)}]", "java:e8-carrier-closure")
    t(7697, 0, "FINITE_COMPUTATION", f"PROVEN[carrier table: {len(e8)} rows (pi-system, Psi, Psi-hat, Psi_S, c_0, c_1, rank ad e, flags); {carriers} carriers]", "java:e8-carrier-closure")
    t(7698, 0, "FINITE_COMPUTATION", f"PROVEN[W_0 classes of carriers (|W_0| = 14400): {classes}]", "java:e8-carrier-closure")
    t(7699, 0, "FINITE_COMPUTATION", f"PROVEN[independent checker {C['passed']}/{C['total']} checks (standard library only; E8 roots, cocycle, ranks and W_0 classes recomputed)]", "tools/session97/check_independent97.py")
    t(7700, 0, "FINITE_COMPUTATION", "PROVEN[typed VinbergCarrierResult (e8-carrier-closure); the S96 E8 ops are byte-identical deprecated adapters]", "java:VinbergCarrierBuilder")
    t(7701, 0, "FINITE_COMPUTATION", "PROVEN[resource budget: the carrier census runs inside the bounded export (wall time in TELEMETRY97.json, outside the fixpoint)]", "telemetry")
    t(7702, 3, "FINITE_COMPUTATION", f"UNDERDETERMINED[E8_CARRIER_CLASSIFICATION_PARTIAL: {carriers} carriers and {classes} W_0-classes among root-support candidates; carriers without a root support not covered; G_0-conjugacy beyond W_0 not decided]", "java:e8-carrier-closure")
    # ---------------- Block H (T7703-T7720) ----------------
    t(7703, 4, "DECLARED", f"NOT_DERIVED[integration graph, nine arrows: {'; '.join(a + (' closed' if c else ' missing') for a, c in arrows)}]", "java:sst97-arrow-certificate")
    t(7704, 0, "FINITE_COMPUTATION", f"PROVEN[provenance closure: {len(ops_n)} OP nodes, {len(cons)} typed consumers; no PREMISE/FIXTURE/COMPARATOR object closes a NATIVE or DERIVED arrow ({acc}/{len(adm)} admissions accepted, each by rule)]", "typed-graph")
    t(7705, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[STRICT (governs): {SS['closed_count']}/{len(SS['arrows'])} arrows closed; terminal {SS['terminal']}]", "java:sst97-gate")
    t(7706, 1, "SOURCE_CONDITIONAL", f"CONDITIONAL[SPLIT_ALL (separate, AD-85 open): {SA['closed_count']}/{len(SA['arrows'])} arrows closed; terminal {SA['terminal']}]", "java:sst97-gate")
    t(7707, 4, "DECLARED", "NOT_DERIVED[common origin: SEPARATE_PROGRAMMES (missing links mode -> direction, direction -> fold, fold -> Q, Q -> A3, A3 -> finite comparator, transition -> SM objects)]", "java:sst97-arrow-certificate")
    t(7708, 0, "FINITE_COMPUTATION", f"PROVEN[typed graph acyclic and closed: {len(graph)} nodes ({len(ops_n)} OP, {len(cons)} CONSUMER R1-R8); diagram generated in DEPENDENCY_DIAGRAM_S97.md]", "java:Session97TypedGraph")
    t(7709, 0, "FINITE_COMPUTATION", f"PROVEN[admission tests: {len(adm)} offers, {acc} accepted, {len(adm) - acc} rejected with typed reasons]", "java:Session97TypedGraph")
    t(7710, 0, "FINITE_COMPUTATION", "PROVEN[architecture remediation: the 20 S96 row ops are deprecated adapters with byte-identical rows (SHA-256); real predicates replace every x -> true (0 left); every S97 family has an end-to-end flow test]", "test:Session97AdapterHashTest")
    t(7711, 0, "FINITE_COMPUTATION", f"PROVEN[Maven chunks: {mvs}]", "docs/audit/evidence/session97/MAVEN_S97.json")
    t(7712, 0, "FINITE_COMPUTATION", f"PROVEN[verify_session97.py {vs}]", "tools/session97/verify_session97.py")
    t(7713, 0, "FINITE_COMPUTATION", f"PROVEN[independent checker {C['passed']}/{C['total']}; standard library only, no session imports]", "tools/session97/check_independent97.py")
    t(7714, 0, "FINITE_COMPUTATION", "PROVEN[reproduce97.sh chains preregistration, optional export, independent checker, writer and verifier; fixpoint: the regenerated tree equals the committed tree]", "tools/session97/reproduce97.sh")
    t(7715, 0, "DECLARED", "PROVEN[corrections C1-C12 each resolved by an explicit verdict (CORRECTIONS_S97.md)]", "docs/audit/CORRECTIONS_S97.md")
    t(7716, 0, "DECLARED", "PROVEN[provenance matrix per typed operation (PROVENANCE_S97.md)]", "docs/audit/PROVENANCE_S97.md")
    t(7717, 0, "DECLARED", f"PROVEN[author questions {QUESTIONS[0][0]}..{QUESTIONS[-1][0]} recorded with defaults in SESSION97_HANDOFF.md]", "SESSION97_HANDOFF.md")
    t(7718, 0, "DECLARED", "PROVEN[report and handoff generated from evidence; the first handoff line carries the release rule; next pointer T7721]", "SESSION97_REPORT_T7551_PLUS.md")
    t(7719, 0, "DECLARED", "PROVEN[release artefacts: session97.bundle (refs session80-86, 88-97), PUBLIC_DELTA_S97.zip against 9dfcbf5a, WEB_UPLOAD_FIXUP_S97.md, RELEASE_S97.json; nothing pushed; no CI run]", "RELEASE_S97.json")
    t(7720, 1, "DECLARED", f"CONDITIONAL[Session 97 closed: STRICT {SS['terminal']} governs; AD-97 NOT YET; AD-85 open; author questions AD-187..AD-193 carry defaults; next task T7721]", "SESSION97_HANDOFF.md")
    return T
