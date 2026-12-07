"""Independent conditional trace/RG arithmetic; no measured inputs or Java calls."""
import importlib.util
from pathlib import Path
from fractions import Fraction as F
import json
r=Path(__file__).resolve().parents[4]
spec=importlib.util.spec_from_file_location('oracle078',r/'tools/test_task078_independent.py');mod=importlib.util.module_from_spec(spec);spec.loader.exec_module(mod)
checked,accepted=mod.candidate_search();n=[3,2,1,1];pairs=list(mod.combinations(range(4),2));out=[]
for dimension,k,c in accepted:
    charges=[];trace=F(0)
    for (i,j),m in zip(pairs,k):
        if not m:continue
        a,b=(i,j) if m>0 else (j,i);q=c[a]-c[b]
        # Merely a period/comparison convention: coloured weak charge = 1/6.
        y=q/(c[0]-c[1])/6
        charges.append({'from':a,'to':b,'multiplicity':abs(m),'dimension':n[a]*n[b]*abs(m),'Y':str(y)})
        trace+=n[a]*n[b]*abs(m)*y*y
    assert trace==F(10,3)
    a,b,cc,d,e,f=k;pf=a*f-b*e+cc*d;assert pf==0
    out.append({'dimension':dimension,'signed_edges':k,'potential':[str(x) for x in c],'edge_charges_in_comparison_convention':charges,'Tr_Y_squared':str(trace),'Tr_SU2_generator_squared':'2','Tr_SU3_generator_squared':'2','intersection_pfaffian':pf})
rows=[]
for N,h in [(1,0),(3,1),(3,2)]:
    b=[F(20*N,9)+F(h,6),-F(22,3)+F(4*N,3)+F(h,6),-11+F(4*N,3)]
    rows.append({'supplied_generations':N,'supplied_complex_doublets':h,'b_Y_SU2_SU3':[str(x) for x in b]})
Path(__file__).with_name('conditional-quiver-trace-rg.json').write_text(json.dumps({'scope':'Conditional supplied complex A4, not CCDR selection or measured running','linear_candidate_controls_checked':checked,'nontrivially_charged_minimal_graphs':out,'one_loop_4D_convention':'beta=b*g^3/(16*pi^2); matter/scalar/gauge field content supplied as indicated','conditional_coefficients':rows},indent=2)+'\n')
real=[]
for dim,k,c in accepted:
    edges=[(i,j,m) for (i,j),m in zip(pairs,k)]
    # For each labelled graph solve its weak mixed coefficient in (a,b).
    def mixed(a,b):
        c=[F(a),F(0),F(b),F(-b)]
        return sum(n[j if i==1 else i]*m*(c[i]-c[j]) for i,j,m in edges if 1 in (i,j))
    A=mixed(1,0);B=mixed(0,1)
    assert A==3 and B in (-1,1)
    b_over_a=-A/B
    c=[F(1),F(0),b_over_a,-b_over_a]
    assert mod.direct(n,edges,c,1)==mod.direct(n,edges,c,3)==0
    # Full J-double left determinant sums both endpoints without orientation sign.
    def left(a,b):
        c=[F(a),F(0),F(b),F(-b)]
        return sum(n[i]*n[j]*abs(m)*(c[i]+c[j]) for i,j,m in edges)
    L=left(1,0);M=left(0,1);res=left(1,b_over_a)
    assert L==12 and M in (-2,2) and res in (6,18)
    real.append({'edges':k,'weak_mixed_linear':[str(A),str(B)],'full_left_determinant_linear':[str(L),str(M)],'anomaly_selected_b_over_a':str(b_over_a),'left_determinant_residual_on_anomaly_line_at_a1':str(res),'continuous_simultaneous_kernel_dimension':0})
Path(__file__).with_name('real-restriction-unimodularity.json').write_text(json.dumps({'scope':'Supplied proper real star subalgebra M3(C)+H+C of complex A4; not native selection or a global antilinear real form','four_minimal_controls':real},indent=2)+'\n')
print('PASS: four minimal graphs, exact traces/RG, and failed real-restriction full-left-unimodularity repair')
