-- Session 88 frozen Horn kernel (admissible rules only) and the L2 antichain; closure checked by `decide`.
inductive Sym | A1 | CLIFFOLD | D_FOLD | EXT_SEDS3 | H_UNIQUE | INT_FLUX_SELECT | INT_T2FLUX | ISO_CARRIER | N_DIST | SCALAR_U1_FLUX | SEL_B | X23a | X_GAUGE | X_TENSOR | X_TENSOR_SECT | NPU | FSB | MULT_F_3 | P_KN_DEG | MAX_INSTABILITY | S1 | S2 | S3 | S4 | S5 | S6_count | S6_completeW | S6_align | S7 | S8 | S9 | S10 | S11
  deriving DecidableEq, Repr

open Sym

def rules : List (List Sym × Sym) := [
  ([X23a, NPU], S1),
  ([X23a, MAX_INSTABILITY], S1),
  ([S1, X23a], S2),
  ([X_TENSOR], S3),
  ([S2], S4),
  ([S4, S3], S5),
  ([EXT_SEDS3], S6_count),
  ([X_TENSOR_SECT, MULT_F_3], S6_count),
  ([S6_count, S3], S6_completeW),
  ([S6_count, S5], S6_align),
  ([S4], S7),
  ([S5], S8),
  ([S4], S9),
  ([X_GAUGE, S4], S10),
  ([S4, X23a, SEL_B], S11)
]

def step (s : List Sym) : List Sym := rules.foldl (fun acc r => if r.1.all (fun p => acc.contains p) && !acc.contains r.2 then r.2 :: acc else acc) s
def close (s : List Sym) : List Sym := (List.range 14).foldl (fun acc _ => step acc) s
def steps : List Sym := [S1, S2, S3, S4, S5, S6_count, S6_completeW, S6_align, S7, S8, S9, S10, S11]
theorem pstar_0 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X_GAUGE, X_TENSOR, MAX_INSTABILITY, X23a]).contains x) = true := by decide
theorem pstar_1 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X_GAUGE, X_TENSOR, NPU, X23a]).contains x) = true := by decide
theorem pstar_2 : steps.all (fun x => (close [SEL_B, X_GAUGE, X_TENSOR, X_TENSOR_SECT, MULT_F_3, MAX_INSTABILITY, X23a]).contains x) = true := by decide
theorem pstar_3 : steps.all (fun x => (close [SEL_B, X_GAUGE, X_TENSOR, X_TENSOR_SECT, NPU, MULT_F_3, X23a]).contains x) = true := by decide
theorem pstar_4 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X23a, X_GAUGE, X_TENSOR, MAX_INSTABILITY]).contains x) = true := by decide
theorem pstar_5 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X23a, X_GAUGE, X_TENSOR, NPU]).contains x) = true := by decide
theorem pstar_6 : steps.all (fun x => (close [SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, MULT_F_3, MAX_INSTABILITY]).contains x) = true := by decide
theorem pstar_7 : steps.all (fun x => (close [SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT, NPU, MULT_F_3]).contains x) = true := by decide
