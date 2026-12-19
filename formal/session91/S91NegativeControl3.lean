/-! Negative control (T6568, T6687): FALSE statement, must fail to check. Without DIRAC_COMPATIBLE the finite lemma fails: U = constant atom at 0 is additive over atoms but is not F_# . -/
def push (f : Nat → Nat) (l : List (Nat × Nat)) : List (Nat × Nat) := l.map (fun p => (p.1, f p.2))
def Uconst (l : List (Nat × Nat)) : List (Nat × Nat) := l.map (fun p => (p.1, 0))
theorem nondirac_wrong : Uconst [(1, 5)] = push id [(1, 5)] := by decide
