"""Session 79 (T4491-T4660, decisive structural mode AD-13 + AD-18..AD-22) task records. Exactly one record per task; titles are NOT stored here: they
are extracted verbatim (the bold lead of each task, star marker removed) from the committed prompt docs/prompts/SESSION79_PROMPT_T4491-T4660.md by title().
Closed verdict enum, NO_GO sub-labels, CONDITIONAL_ON[...] dependencies, one primary path tag (P1, P7, P8, P9 or CROSS_PATH), STRUCT components,
statistics and Lorentz tags, AD branch, prereg reference (Commit 1 = S79-PREREG 83fc4a0b), result, evidence and terminal dependency. Row ids ("row 4507")
are certificate rows of the registered *-79 operations (DAOModuleFlow typed flows, Session79CriticalDerivationTest)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PROMPT = ROOT / "docs/prompts/SESSION79_PROMPT_T4491-T4660.md"
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
        "BLOCKED_WITH_EXACT_REASON", "OPEN"]
SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["P1", "P7", "P8", "P9", "CROSS_PATH"]
STATS = ["FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"]
LORENTZ = ["SPINOR_(1/2,0)", "SCALAR_(0,0)", "LINK_GROUP_VALUED", "NONE"]
PREREG = "83fc4a0b"
PI, PC, PP, CO, NU, FA, NG, BL, OP = ENUM
NS, UD = "NO_GO_SCOPED", "UNDERDETERMINED"
F, A0, SEL, GEO, NA = STATS
X = "CROSS_PATH"
OPS = {"pure": "pure-subspaces", "ndist": "ndist-test", "group": "global-group", "ind": "premise-independence", "gauge": "gauge-structure", "s10c": "s10-comp",
       "selb": "selb-normal", "yuk": "yukawa-space", "xt": "xtensor-chirality", "fam": "family-index", "tg": "typed-graph", "sg": "struct-gate", "ac": "gate-antichain",
       "pc": "premise-classes"}
def op(name, rows=""): return "op CCDRFinitePath.%s-79%s; typed flow DAOModuleFlow; Session79CriticalDerivationTest.java" % (OPS[name], (" rows " + rows) if rows else "")
TG = "docs/audit/TASK4491_PLUS_TYPED_GRAPH.json (Session79TypedGraph v14)"
IND = "tools/session79/check_independent79.py"
SELC = "docs/audit/TASK4491_PLUS_SELECTION_CLOSURE.md"
REP = "SESSION79_REPORT_T4491_PLUS.md"
MAIN = "docs/audit/TASK4491_PLUS_STRUCTURAL_SM_REPORT.md"
MR = "docs/audit/TASK4491_PLUS_MATHEMATICAL_RESULTS.md"
FAL = "TASK4491_PLUS_FALSIFICATIONS.json"
TIM = "docs/audit/TASK4491_PLUS_EVIDENCE_BUNDLE.json (timing)"
CMP = "verify_session79 check 7 (comparator isolation + mutation)"
PKT = "docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET.md"
CONS = "docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md"
PCL = "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json"
IMX = "docs/audit/TASK4491_PLUS_INDEPENDENCE_MATRIX.json"
DEC = "docs/audit/STRUCTURAL_SM_DECISIVE_S79.md"
CST = "docs/audit/TASK4491_PLUS_CORRECTED_STRUCT_TABLE.md"
STA = "docs/audit/TASK4491_PLUS_STATISTICS_AUDIT.md"
LIT = "docs/audit/TASK4491_PLUS_MATHEMATICAL_RESULTS.md (literature labels, not proof inputs)"
PR = {k: "%s @ %s" % (k, PREREG) for k in ("PR-TS-1", "PR-GATE-14", "PR-NDIST-1", "PR-IND-1", "PR-SELB-1", "PR-S9A-1", "PR-S10A-1", "PR-YUK-1", "PR-XT-1", "PR-FAM-79")}
SEL_PREM = ["A1 (GENERIC, provisional)", "A3 (TARGET_SHAPED)", "X23a (AUTHOR_DEFINITION)", "X10 (CONVENTION)"]
CARR = ["SEL-B (GENERIC schema + instantiation)", "X-GAUGE (GENERIC)", "X-TENSOR (GENERIC, provisional)"]
_tasks = None
def tasks():
    global _tasks
    if _tasks is None:
        t = PROMPT.read_text(encoding="utf-8"); _tasks = {}
        for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M):
            g = m.group(2).strip(); _tasks[int(m.group(1))] = (re.sub(r"★\s*", "", g).strip(), g.startswith("★"))
    return _tasks
def title(n): return tasks()[n][0]
def star(n): return tasks()[n][1]
def sg(): return op("sg") + "; " + op("tg") + "; " + TG
