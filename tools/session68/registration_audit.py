"""Session 68 registration audit (T2737, T2786): every *-68 operation registered, flowed, catalogued and exercised by the targeted test."""
import json, os, re
R = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
rd = lambda p: open(os.path.join(R, p)).read()
reg = rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession68Operations.java"); flow = rd("groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java")
cat = rd("groupimp/src/test/resources/mathematics/concrete-catalog.tsv"); test = rd("groupimp/src/test/java/mathematics/topology/Session68CriticalDerivationTest.java")
alg = rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java")
ops = re.findall(r'a\.unary\("([a-z0-9-]+-68)"', reg); rows = []
for o in ops:
    m = re.search(r'public static IAlgebraFlow<RationalMatrix> (\w+)\(ConcreteMathematics m,RationalVector v\) \{\s*return [^;]*"CCDRFinitePath\.%s"' % re.escape(o), flow)
    rows.append({"op": "CCDRFinitePath." + o, "registered": True, "flow": m.group(1) if m else None, "catalogued": ("CCDRFinitePath." + o + "\t") in cat,
                 "tested_via_flow": bool(m) and ("DAOModuleFlow." + m.group(1) + "(") in test})
ok = "CCDRFinitePathSession68Operations.register(this,math);" in alg and len(rows) == 11 and all(r["flow"] and r["catalogued"] and r["tested_via_flow"] for r in rows)
out = {"constructor_registration": "CCDRFinitePathSession68Operations.register(this,math);" in alg, "operations": rows, "pass": ok, "count": "%d/%d" % (sum(1 for r in rows if r["flow"] and r["catalogued"] and r["tested_via_flow"]), len(rows))}
p = os.path.join(R, "docs/audit/evidence/session68/registration_audit.json"); json.dump(out, open(p, "w"), indent=1); open(p, "a").write("\n")
print(out["count"], "pass" if ok else "FAIL")
