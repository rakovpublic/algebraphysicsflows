/-! Negative control (T6722, Rule 82): FALSE statement, must fail to check. A direct rank-2 record (N_events = 1) and a two-stage sequential history (N_events = 2)
  are never history-equivalent; an event-count difference is not itself a physical irreducibility witness. -/
def nEventsDirect : Nat := 1
def nEventsSequential : Nat := 2
theorem history_equivalent_wrong : nEventsDirect = nEventsSequential := by decide
