"""Session 77 (T4151-T4320, structural mode AD-13) task records. Exactly one record per task; titles are NOT stored here: they are extracted verbatim
(the bold lead of each task, star removed) from the committed prompt docs/prompts/SESSION77_PROMPT_T4151-T4320.md by title(). Closed verdict enum,
NO_GO sub-labels, CONDITIONAL_ON[...] dependencies, one primary path tag (P1, P7, P8, P9 or CROSS_PATH), STRUCT components, statistics tag, AD branch,
prereg reference, evidence and next dependency. Row ids ("row 4166") are certificate rows of the registered *-77 operations (DAOModuleFlow typed flows,
Session77CriticalDerivationTest). NATIVE with derivation_mode=COMPOSITE is never used because no composite construction met every AD-8 / X25 item."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PROMPT = ROOT / "docs/prompts/SESSION77_PROMPT_T4151-T4320.md"
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
        "BLOCKED_WITH_EXACT_REASON", "OPEN"]
SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["P1", "P7", "P8", "P9", "CROSS_PATH"]
STATS = ["FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"]
PREREG = "58f39808"
PI, PC, PP, CO, NU, FA, NG, BL, OP = ENUM
NS, UD = "NO_GO_SCOPED", "UNDERDETERMINED"
F, A0, SEL, GEO, NA = STATS
X = "CROSS_PATH"
def op(name, rows=""): return "op CCDRFinitePath.%s-77%s; typed flow DAOModuleFlow; Session77CriticalDerivationTest" % (name, (" rows " + rows) if rows else "")
TG = "docs/audit/TASK4151_PLUS_TYPED_GRAPH.json (Session77TypedGraph v12)"
IND = "tools/session77/check_independent77.py"
SP = "docs/audit/TASK4151_PLUS_SELECTION_SPINE.md"
REP = "SESSION77_REPORT_T4151_PLUS.md"
FAL = "TASK4151_PLUS_FALSIFICATIONS.json"
TIM = "docs/audit/TASK4151_PLUS_EVIDENCE_BUNDLE.json (timing)"
CMP = "verify_session77 comparator check"
PKT = "docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET.md"
PR = {k: "%s @ %s" % (k, PREREG) for k in ("PR-AX-1", "PR-SEL-ALG", "PR-LINE-1", "PR-CONN-1", "PR-HC-1", "PR-FAM-77")}
SPINE_PREM = ["A1 or (X22, X23b)", "X23a (AUTHOR_DEFINITION)", "A3", "X10"]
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
def sg(): return op("struct-gate") + "; " + TG
