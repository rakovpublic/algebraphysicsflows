"""Load the raw native generator dump (definitions only) into exact Fraction matrices."""
import json
from fractions import Fraction as Fr
from exactlin import mat

def load(path):
    d = json.load(open(path)); n = d["n"]
    def m(s): return mat([(i, j, Fr(v)) for i, j, v in s], n)
    c = {"n": n, "face": d["face"], "alpha": Fr(d["alpha"]), "gamma_s": Fr(d["gamma_s"]), "gamma_t": Fr(d["gamma_t"]), "label": d["label"]}
    c["col"] = [m(x) for x in d["col"]]; c["weak"] = [m(x) for x in d["weak"]]; c["fb"] = [m(x) for x in d["fb"]]
    for k in ["J", "Gamma", "D0", "Ps", "Pt", "piPlus", "pi3", "pi4", "h", "S", "T3R"]: c[k] = m(d[k])
    return c
