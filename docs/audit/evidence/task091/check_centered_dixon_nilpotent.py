"""Post-freeze analytic Task099 certificate, not an extra Java/JUnit claim.
Uses the retained independent full twisted native basis-product oracle, not a
matrix surrogate. Produces JSON on stdout and does not mutate source/evidence.
"""
from pathlib import Path
from fractions import Fraction as F
import sys,json
sys.path.insert(0,str(Path(__file__).resolve().parents[4]/'tools'))
from test_task057_independent import basis_product

def product(x,y):
    out={}
    for i,a in x.items():
        for j,b in y.items():
            k,s=basis_product(i,j,True);out[k]=out.get(k,F(0))+a*b*s
    return {k:v for k,v in out.items() if v}
def add(x,y):
    z=x.copy()
    for k,v in y.items():z[k]=z.get(k,F(0))+v
    return {k:v for k,v in z.items() if v}
def scale(x,s):return {k:v*s for k,v in x.items() if v*s}
def norm(x):return sum(v*v for v in x.values())
# ((1+i_C)i_H+(1-i_C)j_H)/2, native flattened128-coordinate layout.
a={16:F(1,2),17:F(1,2),32:F(1,2),33:F(-1,2)}
ia=product({1:F(1)},a)
assert norm(a)==norm(ia)==1
assert not product(a,a) and not product(a,ia) and not product(ia,ia)
points=[a,scale(a,-1),ia,scale(ia,-1)]
assert not add(add(points[0],points[1]),add(points[2],points[3]))
assert all(norm(x)==1 for x in points)
assert all(not add(product(x,y),product(y,x)) for x in points for y in points)
u=add(scale(a,F(3,5)),scale(ia,F(4,5)))
assert norm(u)==1 and not product(u,u)
# Exact division-O mixed commutator/anticommutator energy controls.
def fibre_energy(points,weights,cm,ap):
    return sum(w*v*(cm*norm(add(product(x,y),scale(product(y,x),-1)))+ap*norm(add(product(x,y),product(y,x)))) for x,w in zip(points,weights) for y,v in zip(points,weights))
O=[{2*i:F(s)} for i in range(1,8) for s in (1,-1)]
antipodal=O[:2]
for cm,ap in [(F(1),F(2)),(F(2),F(1)),(F(1),F(1)),(F(0),F(1))]:
    eo=fibre_energy(O,[F(1,14)]*14,cm,ap)
    er=fibre_energy(antipodal,[F(1,2)]*2,cm,ap)
    assert eo==4*(ap+6*cm)/7 and er==4*ap
    assert fibre_energy(points,[F(1,4)]*4,cm,ap)==0
print(json.dumps({'task':99,'grade':'P4 restricted analytic theorem / P2 independent native structure constants; no new JUnit claim','coordinates':{str(k):str(v) for k,v in a.items()},'norm_squared':str(norm(a)),'square':product(a,a),'centered_two_and_four_point_minimum':'0','full_128_unit_fibre_CFS_minimum':'base CFS minimum','O_imaginary_unit_fibre_minimum':'base CFS minimum + 4 eta V^2/7','distinct_fibre_measures':True,'mixed_O_energy_minimum':'4*(eta_plus+6*eta_minus)/7 if eta_plus>=eta_minus;4*eta_plus otherwise','mixed_Dixon_energy_minimum':'0 for every nonnegative coefficient pair','native_SM_selector':False},indent=2))
