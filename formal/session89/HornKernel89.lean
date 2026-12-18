-- Session 89 Horn kernel over U_PM89 (admissible rules) and every L2-minimal P* (Variants A, B); closure checked by `decide`.
set_option maxRecDepth 100000
inductive Sym | A1 | CLIFFOLD | D_FOLD | EXT_SEDS3 | H_UNIQUE | INT_FLUX_SELECT | INT_T2FLUX | ISO_CARRIER | N_DIST | SCALAR_U1_FLUX | SEL_B | X23a | X_GAUGE | X_TENSOR_SECT | NPU | FSB | MULT_F_3 | P_KN_DEG | MAX_INSTABILITY | X_TENSOR_LORENTZ | F_UPDATE | ORIENT | S1 | S2 | S2_orient | S3 | S4 | S5 | S6_count | S6_completeW | S6_align | S7 | S8 | S9 | S10 | S11
  deriving DecidableEq, Repr

open Sym

def rules : List (List Sym × Sym) := [
  ([X23a, NPU], S1),
  ([X23a, MAX_INSTABILITY], S1),
  ([X23a, CLIFFOLD, D_FOLD, H_UNIQUE, F_UPDATE], S1),
  ([S1, X23a], S2),
  ([S2, ORIENT], S2_orient),
  ([S2, D_FOLD, F_UPDATE, H_UNIQUE, CLIFFOLD], S2_orient),
  ([], S3),
  ([S2], S4),
  ([S4, S3], S5),
  ([EXT_SEDS3], S6_count),
  ([X_TENSOR_SECT, MULT_F_3], S6_count),
  ([S6_count, S3], S6_completeW),
  ([S6_count, S5], S6_align),
  ([S4, S2_orient], S7),
  ([S5], S8),
  ([S4], S9),
  ([X_GAUGE, S4], S10),
  ([S4, X23a, SEL_B], S11)
]

def step (s : List Sym) : List Sym := rules.foldl (fun acc r => if r.1.all (fun p => acc.contains p) && !acc.contains r.2 then r.2 :: acc else acc) s
def close (s : List Sym) : List Sym := (List.range 16).foldl (fun acc _ => step acc) s
def steps : List Sym := [S1, S2, S2_orient, S3, S4, S5, S6_count, S6_completeW, S6_align, S7, S8, S9, S10, S11]
theorem pstar_0 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X_GAUGE, MAX_INSTABILITY, ORIENT, X23a]).contains x) = true := by decide
theorem pstar_1 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X_GAUGE, NPU, ORIENT, X23a]).contains x) = true := by decide
theorem pstar_2 : steps.all (fun x => (close [SEL_B, X_GAUGE, X_TENSOR_SECT, MULT_F_3, MAX_INSTABILITY, ORIENT, X23a]).contains x) = true := by decide
theorem pstar_3 : steps.all (fun x => (close [SEL_B, X_GAUGE, X_TENSOR_SECT, NPU, MULT_F_3, ORIENT, X23a]).contains x) = true := by decide
theorem pstar_4 : steps.all (fun x => (close [CLIFFOLD, D_FOLD, EXT_SEDS3, H_UNIQUE, SEL_B, X_GAUGE, F_UPDATE, X23a]).contains x) = true := by decide
theorem pstar_5 : steps.all (fun x => (close [CLIFFOLD, D_FOLD, H_UNIQUE, SEL_B, X_GAUGE, X_TENSOR_SECT, MULT_F_3, F_UPDATE, X23a]).contains x) = true := by decide
theorem pstar_6 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X23a, X_GAUGE, MAX_INSTABILITY, ORIENT]).contains x) = true := by decide
theorem pstar_7 : steps.all (fun x => (close [EXT_SEDS3, SEL_B, X23a, X_GAUGE, NPU, ORIENT]).contains x) = true := by decide
theorem pstar_8 : steps.all (fun x => (close [SEL_B, X23a, X_GAUGE, X_TENSOR_SECT, MULT_F_3, MAX_INSTABILITY, ORIENT]).contains x) = true := by decide
theorem pstar_9 : steps.all (fun x => (close [SEL_B, X23a, X_GAUGE, X_TENSOR_SECT, NPU, MULT_F_3, ORIENT]).contains x) = true := by decide
theorem pstar_10 : steps.all (fun x => (close [CLIFFOLD, D_FOLD, EXT_SEDS3, H_UNIQUE, SEL_B, X23a, X_GAUGE, F_UPDATE]).contains x) = true := by decide
theorem pstar_11 : steps.all (fun x => (close [CLIFFOLD, D_FOLD, H_UNIQUE, SEL_B, X23a, X_GAUGE, X_TENSOR_SECT, MULT_F_3, F_UPDATE]).contains x) = true := by decide
