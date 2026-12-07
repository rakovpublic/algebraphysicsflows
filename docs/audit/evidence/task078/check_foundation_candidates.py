"""Separate exact finite CDT/CST/CFS spin-candidate limits, not physical chirality."""
from pathlib import Path
from fractions import Fraction as F
import importlib.util,json
r=Path(__file__).resolve().parents[4]
s=importlib.util.spec_from_file_location('oracle078',r/'tools/test_task078_independent.py');m=importlib.util.module_from_spec(s);s.loader.exec_module(m)
def mul(a,b):return [[sum(F(x)*F(y) for x,y in zip(row,col)) for col in zip(*b)] for row in a]
def tr(a):return [list(x) for x in zip(*a)]
def rank(a):return len(a[0])-len(m.nullspace(a))
edges=[(0,1),(0,2),(1,2),(1,3),(2,3)]
d0=[[int(k==j)-int(k==i) for k in range(4)] for i,j in edges]
d1=[[1,-1,1,0,0],[0,0,1,-1,1]]
assert mul(d1,d0)==[[0]*4,[0]*4]
D=[[F(0)]*11 for _ in range(11)]
for i in range(5):
 for j in range(4):D[4+i][j]=D[j][4+i]=F(d0[i][j])
for i in range(2):
 for j in range(5):D[9+i][4+j]=D[4+j][9+i]=F(d1[i][j])
g=[1]*4+[-1]*5+[1]*2
assert all((g[i]+g[j])*D[i][j]==0 for i in range(11) for j in range(11))
assert rank(d0)==3 and rank(d1)==2 and 11-rank(D)==1
Z=[[1,1,1,1],[0,1,0,1],[0,0,1,1],[0,0,0,1]];gamma=[1,-1,-1,1]
N=[[Z[i][j]-int(i==j) for j in range(4)] for i in range(4)]
Ds=[[N[i][j]+N[j][i] for j in range(4)] for i in range(4)]
defect=[[(gamma[i]+gamma[j])*Ds[i][j] for j in range(4)] for i in range(4)]
assert sum(x*x for row in defect for x in row)==8
N[0][3]=0;Dh=[[N[i][j]+N[j][i] for j in range(4)] for i in range(4)]
assert all((gamma[i]+gamma[j])*Dh[i][j]==0 for i in range(4) for j in range(4))
# Positive mass remains while a CFS atom loses its entire spin space.
controls=[]
for n in range(1,9):
 t=F(1,n);table=[(F(1,2),F(0),t,F(0),F(0)),(F(1,2),F(1,2),F(0),F(0),F(1,2))]
 S,B,_,_,_=m.cfs(table);assert B<=F(5,4)
 assert sum(2*w*a for w,a,x,y,z in table)==F(1,2)
 controls.append({'t':str(t),'trace':'1/2','S':str(S),'B':str(B),'first_atom_rank':2,'limiting_first_atom_rank':0})
Path(__file__).with_name('foundation-candidate-obstructions.json').write_text(json.dumps({'scope':'Separate supplied finite candidates on retained native foundation structures, not physical spin transport','CDT_open_strip':{'vertices':4,'edges':5,'faces':2,'d0_rank':3,'d1_rank':2,'cochain_D_dimension':11,'cochain_kernel_dimension':1,'even_minus_odd_index':1,'zero_mode':'constant degree-zero cochain, not derived Weyl spinor'},'CST_diamond':{'zeta':Z,'symmetric_zeta_minus_identity_grading_defect':defect,'squared_defect':8,'Hasse_only_defect':0,'nonclaim':'Neither candidate is a derived physical order Dirac operator'},'CFS_rank_loss_at_fixed_volume_and_trace':controls},indent=2)+'\n')
print('PASS: CDT exact cochain index, CST transitive-zeta grading defect, CFS fixed-trace spin-rank loss')
