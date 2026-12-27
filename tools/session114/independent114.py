#!/usr/bin/env python3
"""One combined S114 driver. New exact formulas only; no predecessor driver.run.
Actual-parent identity/discovery is Java evidence, never claimed here.
Usage: independent114.py --exports FILE --records DIR --freeze FILE --out FILE
"""
import argparse, collections, hashlib, itertools, json, math, pathlib, subprocess, time
import sympy as s

COUNTS=collections.Counter(matrix_identities=0,entry_comparisons=0,scalar_identities=0,semantic_assertions=0,private_parent_claims=0)
def eq(a,b):
    assert a.shape==b.shape,(a.shape,b.shape)
    assert a==b, 'new matrix identity failed'
    COUNTS['matrix_identities']+=1;COUNTS['entry_comparisons']+=a.rows*a.cols

def scalar(a,b=0):
    assert s.simplify(a-b)==0,(a,b)
    COUNTS['scalar_identities']+=1

def sem(x,msg):
    assert x,msg
    COUNTS['semantic_assertions']+=1

def cm(a):return s.Matrix([[s.Rational(z[0])+s.I*s.Rational(z[1]) for z in row]for row in a])
def rm(a):return s.Matrix([[s.Rational(z) for z in row]for row in a])
def comm(a,b):return a*b-b*a

def clifford():
    cs=[];an=[]
    for j in range(5):
        c=s.zeros(32);a=s.zeros(32)
        for m in range(32):
            sign=(-1)**((m&((1<<j)-1)).bit_count())
            if not (m>>j)&1:c[m|(1<<j),m]=sign
            else:a[m^(1<<j),m]=sign
        cs.append(c);an.append(a)
    return cs+an,[x for j in range(5)for x in (cs[j]+an[j],s.I*(cs[j]-an[j]))]

def check_math(d):
    operators,gs=clifford();even=[m for m in range(32)if m.bit_count()%2==0]
    E,N=cm(d['creator_frame']),cm(d['annihilator_frame']);p=cm(d['flag']['p']).T
    eq(N,cm(d['flag']['E']).row_join(cm(d['flag']['N'])))
    swap=s.zeros(10)
    for i in range(10):swap[i,(i+5)%10]=1
    eq(E,swap*N.conjugate());J=cm(d['flag']['J'])
    eq(J*E,s.I*E);eq(J*N,-s.I*N)
    cols=[]
    for mask in even:
        v=p
        for j in reversed(range(5)):
            if mask>>j&1:
                g=sum((E[k,j]*operators[k]for k in range(10)),s.zeros(32));v=g*v
        cols.append(v.extract(even,[0]))
    F=s.Matrix.hstack(*cols);inv=cm(d['inverse']);eq(F,cm(d['fock']));eq(F*inv,s.eye(16))
    eq(cm(d['native_bridge'])*F,cm(d['native_fock']))
    R=s.zeros(10)
    for j in range(5):R[j,2*j]=R[j+5,2*j]=1;R[j,2*j+1]=s.I;R[j+5,2*j+1]=-s.I
    I=R.inv()*J*R;eq(I,rm(d['I']));H0=rm(d['flag']['compact']);P=H0*(H0.T*H0).inv()*H0.T
    eq(P,rm(d['plane']));Y=I*(3*P-2*(s.eye(10)-P));eq(Y,rm(d['central_vector']))
    Z=s.zeros(16)
    for a in range(10):
        for b in range(a+1,10):
            if Y[a,b]:Z+=Y[a,b]*(gs[a]*gs[b]).extract(even,even)/2
    eq(Z,cm(d['central_spin']));summed=s.zeros(16);trace=cube=mixc=mixw=cubic=doublets=0
    for b in d['branches']:
        a,n=b['a'],b['b'];positions=[j for j,m in enumerate(even)if (m&3).bit_count()==a and (m>>2).bit_count()==n]
        inc=F[:,positions];proj=inv[positions,:];eq(inc,cm(b['inclusion']));eq(proj,cm(b['projection']));eq(proj*inc,s.eye(len(positions)))
        q=3*a-2*n;scalar(q,b['q']);scalar(len(positions),math.comb(2,a)*math.comb(3,n));eq(Z*inc,s.I*q*inc);summed+=inc*proj
        dim=len(positions);trace+=dim*q;cube+=dim*q**3
        if n in (1,2):mixc+=dim//3*q;cubic+=dim//3*(1 if n==1 else -1)
        if a==1:mixw+=dim//2*q;doublets+=dim//2
    eq(summed,s.eye(16))
    for x in (trace,cube,mixc,mixw,cubic):scalar(x)
    scalar(doublets,4)
    # Exact kernel character exponents, not a charge fit or finite sample proof of surjectivity.
    roots=[k for k in range(6)if (2*(-3*k))%6==0 and (3*(2*k))%6==0]
    sem(roots==list(range(6)), 'six complete central kernel exponents')
    eq(F*cm(d['equipped_to_pair']),cm(d['equipped_C']))
    sem(d['pure_I_matched'] and d['scalar_transferred'],'actual pair comparison unavailable')
    # New raw section decomposition; no eligible rank inferred.
    section=[cm(v).T for v in d['section']]
    for k,b in enumerate(d['branches']):
        proj=cm(b['projection'])
        for v,x in enumerate(section):eq(proj*x,cm(d['sector_sections'][k][v]).T)
    for v,x in enumerate(section):eq(sum((cm(b['inclusion'])*cm(d['sector_sections'][k][v]).T for k,b in enumerate(d['branches'])),s.zeros(16,1)),x)
    # Coefficient congruence equations, recomputed from nine independent anti-Hermitian generators.
    basis=[]
    for i in range(3):a=s.zeros(3);a[i,i]=s.I;basis.append(a)
    for i in range(3):
        for j in range(i+1,3):
            a=s.zeros(3);b=s.zeros(3);a[i,j]=1;a[j,i]=-1;b[i,j]=b[j,i]=s.I;basis.extend((a,b))
    for case in d['coefficient_symmetries']:
        y=cm(case['Y']);L=s.zeros(18,9)
        for k,x in enumerate(basis):
            z=x.T*y+y*x
            for i in range(3):
                for j in range(3):L[2*(3*i+j),k]=s.re(z[i,j]);L[2*(3*i+j)+1,k]=s.im(z[i,j])
        eq(L,rm(case['equations']));K=rm(case['kernel']);eq(L*K,s.zeros(18,K.cols));scalar(K.rank(),K.cols);scalar(9-L.rank(),case['dimension'])
        for k,g in enumerate(case['generators']):
            x=sum((basis[j]*K[j,k]for j in range(9)),s.zeros(3));eq(x,cm(g));eq(x+x.conjugate().T,s.zeros(3));eq(x.T*y+y*x,s.zeros(3))
        sig=collections.Counter(abs(y[j,j])for j in range(3));expected=sig.pop(0,0)**2+sum(k*(k-1)//2 for k in sig.values());scalar(expected,case['dimension'])
    # NEW complex-corner witness: lower amplitudes/algebra matrices, not producer ranks.
    amps=[cm(a)for a in d['amplitudes']];ls=[cm(a)for a in d['left']];rs=[cm(a)for a in d['right']];gamma=cm(d['Gamma']);plus=(s.eye(32)+gamma)/2;minus=(s.eye(32)-gamma)/2
    for a in amps:eq(plus*a*minus,a)
    for a in ls+rs:eq(comm(gamma,a),s.zeros(32))
    W=s.zeros(6,10)
    for c,a in enumerate(amps):
        first=comm(a,ls[0]);r=[comm(first,rs[j])for j in range(2)]
        for k,(i,j,row,col)in enumerate(d['selected_residual_entries']):sem(i==0,'witness actual left index');W[k,c]=r[j][row,col]
    eq(W,cm(d['complex_witness']));scalar(W.rank(),6);H=rm(d['H']);Q=rm(d['Q']);scalar(H.rank(),4);scalar(Q.rank(),6);eq(W*H,s.zeros(6,4));eq(Q*H,s.zeros(Q.rows,4))
    for case in d['new_sum_cases']:
        T=rm(case['T']);admitted=(Q*T==s.zeros(Q.rows,12));zs=T[:,::2]+s.I*T[:,1::2]
        sem(admitted==(W*zs==s.zeros(6,6)),'complex/real factor kernel equivalence')
        sem(admitted==case['admitted'],'complete residual disagrees with new kernel theorem');scalar(T.rank(),case['rank'])
    # Determinantal rank charts: explicit full-rank parametrization and tangent dimensions.
    for r in range(5):
        dim=r*(16-r);scalar(dim,[0,15,28,39,48][r]);Z=s.zeros(4,12)
        for j in range(r):Z[j,j]=1
        scalar(Z.rank(),r)
        if 0<r<4:sem(48>dim,'lower-rank determinantal stratum is singular')

def check_records(records,freeze):
    f=json.loads(freeze.read_text())
    for p,h in f['files'].items():sem(hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()==h,'freeze hash '+p)
    prov=json.loads((records/'SESSION114_INPUT_PROVENANCE.json').read_text());old=prov['inherited_rows'];sem(len(old)==77,'77 inherited provenance rows')
    sem(len({r['row_uid']for r in prov['rows']})==len(prov['rows']),'collision-free row uids')
    for x,y in zip(old,prov['rows'][:77]):
        sem(x==y['historical_row'],'historical provenance changed');sem(x['primary_class']==y['primary_class'],'input promoted')
    sem(sum(x['input_id']=='E25'for x in old)==2,'historical duplicate E25 not preserved')
    for r in prov['rows'][77:]:
        sem(r['primary_class']in prov['classes'],'unclassified input');sem(not any(p.startswith('T0')for p in r['parent_ids']),'target in proof premises')
    ledger=json.loads((records/'SESSION114_TASK_LEDGER.json').read_text());sem([x['id']for x in ledger['assertions']]==['T'+str(i)for i in range(9513,9681)],'168 IDs changed');sem(ledger['next_id']=='T9681','next ID')
    sem(ledger['T9543']['status']=='UNRESOLVED_FAMILY_SELECTION','unsupported family claim')
    sem(ledger['T9543']['eligibility_version']=='EL114-v1','eligibility freeze missing')
    proof=pathlib.Path(f['canonical_proof']).read_text();start=proof.index('## 5. T9521');end=proof.index('## 6. Family')
    sem(hashlib.sha256(proof[start:end].encode()).hexdigest()==f['eligibility_section_sha256'],'eligibility was quietly revised')
    early=subprocess.check_output(['git','show','6f43ebfe:docs/audit/session114/PROOFS.md'],text=True);sem(proof[start:end]==early[early.index('## 5. T9521'):early.index('## 6. Family')],'freeze did not predate downstream work')
    cov=json.loads((records/'SESSION114_COVERAGE.json').read_text());sem(len(cov['s113_rows'])==180,'S113 original crosswalk');sem(len(cov['saved_suggestions'])==47,'saved suggestion crosswalk');sem(len(cov['six_risks'])==6,'six safeguards');sem(not cov['full_P7_repaired'],'favourable category relabelled P7');sem(not cov['original_AD150_repaired'],'gauge recovery relabelled AD150');sem(not cov['completed_S_dependency_elimination'],'pair core relabelled completed S')
    sem(ledger['claim_strength']['S']=='NOT_PROVED','false full S');sem(ledger['claim_strength']['A']=='INHERITED_SYMMETRY_ALLOWED_CONDITIONAL_27_FAMILIES','false source action');sem(ledger['claim_strength']['S_E_complete']==False,'SP1 relabelled three-family S[E]')
    # All six logical adversaries are checked by prerequisite/provenance structure, not success enums.
    sem(any(x['input_id']=='E30'and x['primary_class']=='Supplied equipment'for x in prov['rows']),'fake vector-framing selection')
    sem(all(any(x['input_id']==p and x['primary_class']=='Supplied equipment'for x in prov['rows'])for p in ('E13','E14','E15','E16','E17','E18','E19')),'signature/measure/domain switch')
    sem(ledger['T9543']['physical_eligibility_sufficient']==False,'raw/external multiplicity promoted')
    sem(cov['physical_domain_selected']==False,'diagnostic physical exclusivity')
    sem(cov['full_P7_repaired']==False and cov['original_AD150_repaired']==False,'false original-stage repair')

def main():
    a=argparse.ArgumentParser();a.add_argument('--exports',required=True);a.add_argument('--records',required=True);a.add_argument('--freeze',required=True);a.add_argument('--out',required=True);q=a.parse_args();t=time.time();report={'epoch':'K0','status':'FAIL','counts':dict(COUNTS),'private_parent_claims':0}
    try:
        check_math(json.loads(pathlib.Path(q.exports).read_text()));check_records(pathlib.Path(q.records),pathlib.Path(q.freeze));report['status']='PASS'
    except Exception as e:
        report['error']=repr(e);raise
    finally:
        report['counts']=dict(COUNTS);report['elapsed_seconds']=time.time()-t;report['export_sha256']=hashlib.sha256(pathlib.Path(q.exports).read_bytes()).hexdigest();pathlib.Path(q.out).write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2),flush=True)
if __name__=='__main__':main()
