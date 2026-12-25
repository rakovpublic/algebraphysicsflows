#!/usr/bin/env python3
"""One fresh consolidated continuation gate; reuse old independent mathematics,
then independently check NEW raw matrices and serialized source/model contracts.
No Java verdicts, target spectrum or invented physical input are answers here.
"""
import argparse, copy, hashlib, itertools as it, json, time, traceback
from pathlib import Path
import sympy as s
import independent104 as old

ck=old.ck

def zero(a):
    for x in a:
        y=s.expand(x)
        if y!=0 and s.simplify(y)!=0:return False
    return True

def same(a,b):return a.shape==b.shape and zero(a-b)
def comm(a,b):return a*b-b*a

def exterior_lie(x,sets):
    n=x.rows;out=s.zeros(len(sets));index={a:i for i,a in enumerate(sets)}
    for j,a in enumerate(sets):
        for p,v in enumerate(a):
            for u in range(n):
                if x[u,v]==0:continue
                b=list(a);b[p]=u
                if len(set(b))!=len(b):continue
                sign=(-1)**sum(b[i]>b[k] for i in range(len(b)) for k in range(i+1,len(b)))
                out[index[tuple(sorted(b))],j]+=sign*x[u,v]
    return out

def exterior_group(g,sets):
    u=s.zeros(len(sets))
    for i,a in enumerate(sets):
        for j,b in enumerate(sets):
            if len(a)==len(b):u[i,j]=g.extract(a,b).det() if a else 1
    return u

def a1_comparison(base,d):
    t=d['comparison_T'];co=d['comparison_coeff'];n=co.rows;ng=co.cols
    ck(t.rows==t.cols and t.det()!=0,'actual native Fock comparison is invertible')
    basis=[d['native_basis_'+str(i)] for i in range(n)]
    B=s.Matrix.hstack(*(s.Matrix(list(x)) for x in basis))
    ck(B.rank()==n,'native basis is actually independent')
    native=[d[k] for k in d if k.startswith('native_cut_')]
    ck(s.Matrix.hstack(B,*(s.Matrix(list(x)) for x in native)).rank()==n,'comparison basis spans actual native action, not a replacement algebra')
    images=[]
    for i in range(ng):
        x=d['comparison_source_'+str(i)];y=d['comparison_target_'+str(i)];images.append(s.Matrix(list(y)))
        ck(same(x,base['even_'+str(i)]),'comparison source is the actual produced exterior action')
        ck(same(t*x,y*t),'explicit A1/division intertwiner for every actual generator')
        ck(same(B*co[:,i],s.Matrix(list(y))),'computed Lie identification uses actual native generators')
        ck(zero(co[:,i]-s.conjugate(co[:,i])),'compact Lie coordinates are real, not merely a complex span')
    ck(s.Matrix.hstack(*images).rank()==n,'same whole native Lie algebra, not only containment')
    y=d['comparison_target_'+str(ng-1)];charge=s.I*base['a1_Y']
    ck(same(y,charge) or same(y,-charge),'same primitive native central character up to global sign')
    ck(same(t[:,0],base['a1_source']),'native pure-spinor line is the actual Fock unit vacuum')
    ck(d['comparison_frame'].det()!=0 and d['comparison_fock'].det()!=0,'both constituent comparison maps are nondegenerate')
    old.proofs.append('New explicit A1/division Fock intertwiner and real native Lie-basis isomorphism, with whole-image and primitive-character comparison; no physical P7 functor')

def branching(base,d):
    es=[];i=0
    while 'branch_embedding_'+str(i) in d:
        e=d['branch_embedding_'+str(i)];es.append(e);n=e.cols
        gens=[d['branch_simple_'+str(i)+'_'+str(g)] for g in range(12)]
        for g,x in enumerate(gens):ck(same(base['even_'+str(g)]*e,e*x),'actual branching embedding equations')
        # Ordinary associative envelope, NO adjoint closure or desired labels.
        bs=[s.eye(n)];span=s.Matrix.hstack(s.Matrix(list(bs[0])))
        frontier=list(bs)
        while frontier and len(bs)<n*n:
            fresh=[]
            for a in frontier:
                for x in gens:
                    y=a*x;v=s.Matrix(list(y));new=span.row_join(v)
                    if new.rank()>len(bs):bs.append(y);fresh.append(y);span=new
                    if len(bs)==n*n:break
                if len(bs)==n*n:break
            frontier=fresh
        ck(len(bs)==n*n,'ordinary Burnside envelope of each actual simple, not a star-algebra shortcut')
        i+=1
    evaluation=s.Matrix.hstack(*es)
    ck(evaluation.rows==evaluation.cols and evaluation.det()!=0,'all actual simple embeddings exhaust the entire module')
    old.proofs.append('Independent ordinary Burnside closure and full-rank evaluation of the actual branching embeddings')

def fock(base,d):
    sets=[a for k in range(6) for a in it.combinations(range(5),k)]
    cs=[];ann=[];index={a:i for i,a in enumerate(sets)}
    for j in range(5):
        c=s.zeros(32);a=s.zeros(32)
        for col,b in enumerate(sets):
            if j not in b:c[index[tuple(sorted((j,)+b))],col]=(-1)**sum(v<j for v in b)
            else:a[index[tuple(v for v in b if v!=j)],col]=(-1)**sum(v<j for v in b)
        cs.append(c);ann.append(a)
    for i in range(5):
        for j in range(5):
            ck(same(ann[i]*cs[j]+cs[j]*ann[i],s.eye(32) if i==j else s.zeros(32)),'independent CAR evaluation pairing')
            ck(zero(cs[i]*cs[j]+cs[j]*cs[i]),'independent creation anticommutation')
            ck(zero(ann[i]*ann[j]+ann[j]*ann[i]),'independent contraction anticommutation')
    for g in range(12):
        x=base['fundamental_'+str(g)];f=d['fock_lie_'+str(g)]
        ck(same(f,exterior_lie(x,sets)),'every actual full-Fock generator, including odd grades')
        for j in range(5):
            ck(same(comm(f,cs[j]),sum((x[i,j]*cs[i] for i in range(5)),s.zeros(32))),'actual full-Fock Lie creation covariance')
            ck(same(comm(f,ann[j]),-sum((x[j,i]*ann[i] for i in range(5)),s.zeros(32))),'actual full-Fock Lie dual variance')
    for prefix in ['fock','spin']:
        u=d[prefix+'_group'];g=d[prefix+'_fundamental'];phase=u[0,0]
        ck(same(u,phase*exterior_group(g,sets)),'actual group implementer on every Fock state')
        ck(s.simplify(phase*s.conjugate(phase))==1,'unit norm vacuum phase')
        if prefix=='fock':ck(phase==1,'ordinary unit vacuum phase, not an inferred charged ray')
        else:ck(s.simplify(phase**(-2)-g.det())==0,'actual Spin lambda determinant pullback cover')
        ui=u.inv();gi=g.inv()
        for j in range(5):
            ck(same(u*cs[j]*ui,sum((g[i,j]*cs[i] for i in range(5)),s.zeros(32))),'actual full-Fock group creation covariance')
            ck(same(u*ann[j]*ui,sum((gi[j,i]*ann[i] for i in range(5)),s.zeros(32))),'actual group contraction dual variance')
    ev=[i for i,a in enumerate(sets) if len(a)%2==0]
    ck(same(d['fock_group'].extract(ev,ev),d['fock_even_group']),'even group action is an actual full-Fock restriction')
    old.proofs.append('Full32 Fock Lie and group implementers, CAR, all creation/contraction squares, actual ordinary/Spin vacuum phase and determinant cover')

def weak_loops(base,d):
    qes=[s.eye(4)[:,j] for j in range(4)]
    ls=[s.Matrix.hstack(*(old.qmul(qes[i],v) for v in qes)) for i in range(1,4)]
    ri=s.Matrix.hstack(*(old.qmul(v,qes[1]) for v in qes))
    a=s.Matrix([[0,1],[1,0]]);b=s.Matrix([[0,-s.I],[s.I,0]]);c=s.diag(1,-1)
    gamma=[s.kronecker_product(a,s.eye(2)),s.kronecker_product(b,s.eye(2)),s.kronecker_product(c,a),s.kronecker_product(c,b)]
    def lift(x):return sum((x[i,j]*gamma[i]*gamma[j]/2 for i in range(4) for j in range(i+1,4)),s.zeros(4))
    ch=s.eye(4)
    for g in gamma:ch=ch*g
    halves=[]
    for sign in [1,-1]:
        hb=s.Matrix.hstack(*(ch-sign*s.eye(4)).nullspace());hl=(hb.conjugate().T*hb).inv()*hb.conjugate().T
        dims=[]
        eq=[]
        for x,w in zip(ls,[base['weak_'+str(i)] for i in range(3)]):
            z=hl*lift(x)*hb
            for i in range(2):
                for j in range(2):
                    row=[0]*4
                    for k in range(2):row[k*2+j]+=z[i,k];row[i*2+k]-=w[k,j]
                    eq.append(row)
        if s.Matrix(eq).nullspace():halves.append((hb,hl))
    ck(len(halves)==1,'the actual quaternion module selects exactly one internal half-spin equivalence class')
    hb,hl=halves[0];i=0;nonfixed=0;sourceT=None
    while 'loop'+str(i)+'_H' in d:
        p='loop'+str(i);h=d[p+'_H'];u=d[p+'_U'];r=d[p+'_rev'];norm=d[p+'_norm'][0,0];rot=d[p+'_rotation'];wb=d[p+'_weak_embedding'];t=d[p+'_half_T']
        ck(same(h.T*h,s.eye(4)) and s.simplify(h.det()-1)==0,'actual oriented orthogonal native loop')
        ck(same(u*r,norm*s.eye(4)) and norm!=0,'actual unnormalized Spin reversion norm, no numerical root assumption')
        ck(zero(comm(u,ch)),'old even lift preserves both actual half-spin subspaces')
        ck(same(wb,h*base['weak_embedding']),'actual transported quaternion complex eigenspace parent')
        ck(same(h*ri*h.T*wb,s.I*wb),'moving right-complex structure square')
        if not zero(comm(h,ri)):nonfixed+=1
        for j,x in enumerate(ls):
            moved=h*x*h.T
            ck(same(moved,sum((rot[k,j]*ls[k] for k in range(3)),s.zeros(4))),'computed SO3 action on actual left quaternion factor')
            ck(same(moved*wb,wb*base['weak_'+str(j)]),'actual moving weak module square')
            ck(same(u*lift(x)*r,norm*lift(moved)),'new Spin/quaternion loop covariance square')
            ck(same(t*base['weak_'+str(j)],hl*lift(moved)*hb*t),'new actual half-spin intertwiner square')
        ck(same(rot.T*rot,s.eye(3)) and s.simplify(rot.det()-1)==0,'actual compact quaternion factor rotation')
        ck(t.det()!=0,'transported half-spin Hom is an isomorphism')
        pullback=(hl*u*hb).inv()*t
        if sourceT is None:sourceT=pullback
        ck(same(pullback,sourceT),'all39 squares consume the SAME actual initial half-spin intertwiner')
        i+=1
    ck(i==39,'all39 supplied old loops, no cherry-picked cohort')
    ck(nonfixed>0,'transported-axis result must not be falsely labelled a fixed parallel weak axis')
    old.proofs.append('All39 actual S103 lift matrices: new quaternion/moving-axis/half-spin squares; actual nonfixed axes and unchanged sign/norm-root scope')

def orbit(d):
    g=d['orbit_G'];t=d['orbit_T'];a=d['orbit_source_embedding'];b=d['orbit_target_embedding'];e=[s.eye(8)[:,i] for i in range(8)]
    for x in e:
        for y in e:ck(same(g*old.omul(x,y),old.omul(g*x,g*y)),'new public overlap preserves actual octonion product')
    ck(same(g*e[1],e[2]),'actual overlap consumes distinct source/target axes')
    ck(same(g*a,b*t),'actual public overlap complex-module square')
    ck(same(t.conjugate().T*(b.conjugate().T*b)*t,a.conjugate().T*a),'actual overlap metric variance')
    # New antilinear and complex/graded law variance, composition and inverse.
    gs=s.diag(s.I,1);J=s.Matrix([[0,1],[-1,0]]);C=s.eye(2);grading=s.diag(1,-1);h=s.diag(2,3)
    jp=gs*J*gs.inv();cp=gs*C*s.conjugate(gs.inv());gp=gs*grading*gs.inv();hp=gs.inv().conjugate().T*h*gs.inv()
    ck(same(jp*jp,-s.eye(2)) and same(cp*s.conjugate(cp),s.eye(2)) and same(gp*gp,s.eye(2)),'complex/antilinear/grading square laws')
    ck(not same(cp,gs*C*gs.inv()),'real structure requires antilinear variance, not an ordinary conjugation')
    ck(same(gs.conjugate().T*hp*gs,h),'actual nonstandard positive Hermitian metric variance')
    old.proofs.append('Public product-preserving orbit overlap and new complex/antilinear/grading/metric law variance')

def semantics(context,admission):
    def validate(c,a):
        p=a['certificate'];trigger=json.loads(p['trigger_parent_payload']);reset=json.loads(p['reset_cut_parent_payload']);tp=trigger['certificate'];rp=reset['certificate']
        assert a['operation']=='CascadeHistory.source-event-admission'
        assert p['state_sha256']==c['source_state_sha256']==tp['state_sha256']==rp['state_sha256']
        assert trigger['operation']=='NativeLocalDynamics.source-trigger-selection-audit'
        assert reset['operation']=='NativeResetDifferential.source-reset-h1-audit'
        assert p['step_canonical'] is None and p['native_physical_admission'] is False and p['native_event'] is False
        assert len(p['source_blockers'])>0 and p['historical_native_arrow_denominator']==10
        assert c['core']=={'q_source':1,'operational_sequential':True,'local_saturation':True}
        assert c['physical_identification']=='NOT_IDENTIFIED' and c['native_physical_arrows_new']==0 and c['historical_denominator']==10
        assert c['candidate_adopted'] is False
        dims=c['indexing'];assert dims['spacetime']==dims['spatial']+1 and dims['boundary']==dims['spatial']-1
        assert dims['spatial']==len(p['extents'])
        assert ':orientation:'+str(c['a1_orientation'])+':' in c['a1_input_identity']
        assert c['comparison_source_parent']==c['ordinary_parent_identity']
        assert c['loop_count']==39 and len(c['branching_multiplicities'])==6
    validate(context,admission);ck(True,'actual serialized source/core/model contract independently consistent')
    bad=[]
    for field,value in [('physical_identification','NATIVE_SOURCE_PHYSICAL'),('native_physical_arrows_new',10),('historical_denominator',9),('candidate_adopted',True),('a1_orientation',1-context['a1_orientation']),('comparison_source_parent','rehashed-unrelated-parent'),('loop_count',38),('source_state_sha256','wrong-state')]:
        c=copy.deepcopy(context);c[field]=value;bad.append((c,copy.deepcopy(admission)))
    c=copy.deepcopy(context);c['core']['q_source']=0;bad.append((c,copy.deepcopy(admission)))
    c=copy.deepcopy(context);c['indexing']['spacetime']+=1;bad.append((c,copy.deepcopy(admission)))
    for key,value in [('native_physical_admission',True),('native_event',True),('historical_native_arrow_denominator',9),('step_canonical','identity-filled-event')]:
        a=copy.deepcopy(admission);a['certificate'][key]=value;bad.append((copy.deepcopy(context),a))
    a=copy.deepcopy(admission);a['certificate']['reset_cut_parent_payload']=a['certificate']['trigger_parent_payload'];bad.append((copy.deepcopy(context),a))
    for c,a in bad:
        # Updating transport checksums is deliberately irrelevant to semantic acceptance.
        a['certificate']['execution']['payload_sha256']=hashlib.sha256(json.dumps(a,sort_keys=True).encode()).hexdigest()
        try:validate(c,a)
        except (AssertionError,KeyError,ValueError,TypeError):ck(True,'independent semantic rejection despite rehashed payload')
        else:ck(False,'invalid parent/core/native semantics accepted')
    old.proofs.append('Independent source/core/parent serialized-contract checks and15 adversarial semantic cases; Java separately enforces private actual-object ownership')

def main():
    ap=argparse.ArgumentParser();ap.add_argument('--input-dir',type=Path,required=True);ap.add_argument('--receipt',type=Path,required=True);q=ap.parse_args();start=time.time();status='PASS';failure=None;files={}
    try:
        base=old.read_data(q.input_dir/'PRODUCER_MATRICES.tsv');old.division_gate(base);old.exterior_gate(base);old.a1_gate(base);old.covariance_gate()
        d=old.read_data(q.input_dir/'CONTINUATION_MATRICES.tsv');a1_comparison(base,d);branching(base,d);fock(base,d);weak_loops(base,d);orbit(d)
        semantics(json.loads((q.input_dir/'CONTINUATION_CONTEXT.json').read_text()),json.loads((q.input_dir/'SOURCE_ADMISSION.json').read_text()))
    except Exception:status='FAILED';failure=traceback.format_exc()
    for name in ['PRODUCER_MATRICES.tsv','CONTINUATION_MATRICES.tsv','CONTINUATION_CONTEXT.json','SOURCE_ADMISSION.json']:
        p=q.input_dir/name
        if p.exists():files[name]=hashlib.sha256(p.read_bytes()).hexdigest()
    report={'session':104,'epoch':'continuation','status':status,'check_attempts':old.N,'seconds':time.time()-start,'input_sha256':files,'independently_checked_scope':old.proofs,'failure':failure,'not_claimed':['physical post-fold-to-P7 or order-parameter functor','physical Lorentz/Dirac/domain/index/family theorem','source adoption of indexing, weak axis or vacuum choice','all258 native-edge replay','full suite or CI'],'native_physical_arrows_new':0,'historical_denominator':10}
    q.receipt.parent.mkdir(parents=True,exist_ok=True);q.receipt.write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2));return 0 if status=='PASS' else 1
if __name__=='__main__':raise SystemExit(main())
