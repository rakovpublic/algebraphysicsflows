#!/usr/bin/env python3
"""Session 95 administrative helper: (re)generate the Session 95 registration file, typed flows in DAOModuleFlow and catalogue rows
from tools/session95/ops95.tsv (op name, fully-qualified static method, flow method). Administrative only; no algebra here."""
import re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
ops = [l.split("\t") for l in (ROOT / "tools/session95/ops95.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
reg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession95Operations.java"
lines = ["package algebra.concrete;", "", "/**",
 " * Session 95 (T7211-T7380) registrations on the existing CCDRFinitePath algebra (same instance, same \"CCDRFinitePath.\" prefix).",
 " * B: path groupoid, certified Wedderburn, H-HOL-D, gluing, Kato Dirichlet energy. C: Pluecker / incidence ideals, characters and SL5 invariants, nullcone / Hesselink, U5 traces, Peirce, closures and descent.",
 " * D: Tannakian reconstruction and H-ISO. E: fluctuation module (CC sanity) and joint constraint census. F: orientation, internal Dirac operator, star quiver. G: homogeneity, modes, post-event map,",
 " * finite-cutoff transfer, quotient chain. H: E8 Vinberg supports, provenance, gate v30, diagram, export.",
 " * Rows begin with the certified task number.", " */",
 "final class CCDRFinitePathSession95Operations {", "    private CCDRFinitePathSession95Operations() {}",
 "    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {"]
for name, meth, flow in ops:
    if "|" in meth:  # Rational[] signature: method|arity|message
        m, ar, msg = meth.split("|")
        lines.append(f'        a.unary("{name}",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{m}(CCDRFinitePathAlgebra.s45Array(v,{ar},"{msg}")));')
    else:
        lines.append(f'        a.unary("{name}",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{meth}(v));')
lines += ["        mathematics.jordan.Session95Terminal.bind((name,v)->table(math,name,v));", "    }",
 "    /** A registered CCDRFinitePath operation executed through the MathTool flow (same path as the DAOModuleFlow typed entry points). */",
 "    static mathematics.linear.RationalMatrix table(ConcreteMathematics math,String name,mathematics.linear.RationalVector v) {",
 "        algebraflow.IAlgebraFlow<mathematics.linear.RationalMatrix> f=math.flow(math.finiteVectors,java.util.Collections.singletonList(v)).performAlgebraTransfer(\"CCDRFinitePath.\"+name);", "        return f.<mathematics.linear.RationalMatrix>collectAlgebraItems().get(0).getResult();",
 "    }", "}", ""]
reg.write_text("\n".join(lines))
alg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java"
t = alg.read_text()
if "CCDRFinitePathSession95Operations.register" not in t:
    t = t.replace("        CCDRFinitePathSession94Operations.register(this,math);\n", "        CCDRFinitePathSession94Operations.register(this,math);\n        CCDRFinitePathSession95Operations.register(this,math);\n")
    assert "CCDRFinitePathSession95Operations.register" in t
    alg.write_text(t)
flowf = ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"
t = flowf.read_text()
t = re.sub(r"\n    // Session 95 typed flows BEGIN.*?// Session 95 typed flows END\n", "\n", t, flags=re.S)
block = ["    // Session 95 typed flows BEGIN"]
for name, meth, flow in ops:
    block.append(f"    public static IAlgebraFlow<RationalMatrix> {flow}(ConcreteMathematics m,RationalVector v) {{")
    block.append(f'        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.{name}");')
    block.append("    }")
block.append("    // Session 95 typed flows END")
idx = t.rstrip().rfind("}")
t = t[:idx].rstrip("\n") + "\n" + "\n".join(block) + "\n}\n"
flowf.write_text(t)
tsv = ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"
NAMES = {n for n, _, _ in ops}
rows = [r for r in tsv.read_text().splitlines() if not (r.split("\t")[0].replace("CCDRFinitePath.", "") in NAMES)]
anchor = next(i for i, r in enumerate(rows) if r.startswith("CCDRFinitePath.export-session94\t"))
new = [f"CCDRFinitePath.{n}\tCCDRFinitePathAlgebra\tCCDRFinitePath.{n}\tVec(Q)\t-\tMat(Q)\tSCALAR\tPARTIAL\tITransferOperation" for n, _, _ in ops]
rows = rows[:anchor + 1] + new + rows[anchor + 1:]
tsv.write_text("\n".join(rows) + "\n")
print(f"registered {len(ops)} Session 95 operations")
# coverage manifest records (copied from the struct-gate-79 record; only ids / names / scope suffix change)
import json, copy
sys.path.insert(0, str(ROOT / "tools")); import coverage_store
cov = coverage_store.load()
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.struct-gate-79")
cov["concepts"] = [r for r in cov["concepts"] if not (r["id"].replace("concrete-operation.CCDRFinitePath.", "") in NAMES)]
pos = next(i for i, r in enumerate(cov["concepts"]) if r["id"] == "concrete-operation.CCDRFinitePath.export-session94")
recs = []
for n, meth, _ in ops:
    r = copy.deepcopy(tmpl); full = "CCDRFinitePath." + n
    r["id"] = "concrete-operation." + full; r["concept"] = full; r["runtime_operation_id"] = full; r["legacy_operation_name"] = full
    r["representation_scope"] = tmpl["representation_scope"].replace("CCDRFinitePath.struct-gate-79", full)
    src = "groupimp/src/main/java/" + meth.split("|")[0].rsplit(".", 1)[0].replace(".", "/") + ".java"
    if src not in r["implementation_paths"]: r["implementation_paths"] = r["implementation_paths"] + [src]
    t77 = "groupimp/src/test/java/mathematics/jordan/Session95CriticalDerivationTest.java"
    if t77 not in r["tests"]: r["tests"] = r["tests"] + [t77]
    recs.append(r)
cov["concepts"] = cov["concepts"][:pos + 1] + recs + cov["concepts"][pos + 1:]
coverage_store.save(cov)
print(f"coverage records: {len(recs)} added, total {len(cov['concepts'])}")
# domain participation (Vec(Q) -> Mat(Q))
cov = coverage_store.load()
for d in cov["domains"]:
    if d["id"] in ("Vec(Q)", "Mat(Q)"):
        s = set(d.get("supported_operations", [])) | {"CCDRFinitePath." + n for n, _, _ in ops}
        d["supported_operations"] = sorted(s)
coverage_store.save(cov)
