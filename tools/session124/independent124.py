#!/usr/bin/env python3
"""Exact chart/Clifford verifier. No Java ray bases, kernel dimensions or flags are inputs."""
import argparse
from collections import Counter
import hashlib
import itertools
import json
from pathlib import Path
import sys

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / 'tools/session123'))
import independent123_c2 as arithmetic

n = arithmetic.n
M, Z, mm, eye, dec, rank, kernel = (arithmetic.M, arithmetic.Z, arithmetic.mm,
    arithmetic.eye, arithmetic.dec, arithmetic.rank, arithmetic.kernel)
col, image, inv = n.column, n.image, arithmetic.inv
COUNTS = Counter()


def check(ok, label):
    COUNTS[label] += 1
    if not ok:
        raise AssertionError(label)


def cols(vs, r):
    return M(r, len(vs), [[v.d[i][0] for v in vs] for i in range(r)])


def rows(vs, c):
    return M(len(vs), c, vs)


def echelon(a):
    pivots={}
    for dense in a.d:
        row={i:z for i,z in enumerate(dense) if z}
        while row:
            i=min(row);z=row[i]
            if i not in pivots:
                pivots[i]={j:(Z(1) if j==i else w/z) for j,w in row.items()};break
            for j,v in pivots[i].items():
                w=row.get(j,Z())-z*v
                if w:row[j]=w
                else:row.pop(j,None)
    return pivots


def sparse_rank(a):return len(echelon(a))


def sparse_kernel(a):
    piv=echelon(a);free=[j for j in range(a.c) if j not in piv];out=M(a.c,len(free))
    for k,j in enumerate(free):out.d[j][k]=Z(1)
    for i in sorted(piv,reverse=True):
        for j,z in piv[i].items():
            if j!=i:
                for k,b in enumerate(out.d[j]):
                    if b:out.d[i][k]=out.d[i][k]-z*b
    return out


def same(a, b):
    return (a.r == b.r and a.c == b.c and rank(a)==a.c and rank(b)==b.c
            and rank(n.cat(a,b))==a.c)


def norm(p):
    return mm(p.H(), p).d[0][0]


def proj(p):
    return mm(p, p.H()).scale(Z(1) / norm(p))


def horizontal(p):
    return eye(p.r) - proj(p)


def differential(p, u, metric=None):
    g = eye(p.r) if metric is None else metric
    right = mm(p.H(), g)
    d = mm(right, p).d[0][0]
    h = mm(eye(p.r) - mm(p, right).scale(Z(1)/d), u)
    return (mm(h, right) + mm(p, mm(h.H(), g))).scale(Z(1)/d)


def chart_tangent(v, full, p):
    # exp(omega + t*E) differentiates to E wedge exp(omega); undo chart before taking derivative.
    pre = mm(n.GA[1], mm(n.GA[0], full)) if v['chart'] else full
    vectors = []
    for a, b in itertools.combinations(range(len(n.W)), 2):
        y = mm(n.W[a], mm(n.W[b], pre))
        if v['chart']:
            y = mm(n.GA[0], mm(n.GA[1], y))
        vectors.append(mm(horizontal(p), M(p.r, 1, [[y.d[k][0]] for k in n.EVEN])))
    return image(cols(vectors, p.r))


def tensor_rows(left, right):
    return [[x*y for x in row for y in covector] for row in left.d for covector in right.d]


def unflat(v, q, r):
    return M(q, r, [[v.d[i*r+j][0] for j in range(r)] for i in range(q)])


def flatten(a):
    return M(a.r*a.c, 1, [[z] for row in a.d for z in row])


def obj(src):
    charts = src['vertices']; raw = [n.nativepoint(v) for v in charts]
    points = [p for _, p in raw]; q = points[0].r
    labels = cols(points, q)
    check(labels == dec(src['labels']), 'source chart reconstruction')
    er = n.equations(points); lie = kernel(er); xs = [n.lin(n.SP, col(lie,j)) for j in range(lie.c)]
    check(all(x.H() + x == M(q,q) for x in xs), 'compact native action')
    # Derive the actual S118 row profile and pivot seed without any export of them.
    rr, piv = n.rref(labels); r = len(piv)
    w = cols([points[j] for j in piv], q); wr = mm(inv(mm(w.H(),w)),w.H())
    A = mm(wr,labels); check(A == rr.sub(0,r,0,labels.c), 'actual S118 coefficient split')
    check(mm(w,A) == labels, 'label factorization')
    ps = [proj(p) for p in points]; hs = [eye(q)-p for p in ps]
    pure = [chart_tangent(v, full, p) for v,(full,p) in zip(charts,raw)]
    for p,H,B,P in zip(points,hs,pure,ps):
        orbit = image(cols([mm(H,mm(x,p)) for x in n.SP],q))
        check(same(B,orbit), 'pure chart/Spin orbit exact equality')
        u=col(B,0); dP=differential(p,u)
        check(dP.H()==dP and mm(P,dP)+mm(dP,P)==dP and mm(dP,p)==u, 'projector Peirce tangent and inverse')
        check(differential(p,u+p.scale(Z(2,3)))==dP, 'radial quotient')
        check(differential(p.scale(Z(2,3)),u.scale(Z(2,3)))==dP, 'complex label rebase')
        f=eye(q);f.d[0][1]=Z(2,3);fi=inv(f);g=mm(fi.H(),fi)
        check(differential(mm(f,p),mm(f,u),g)==mm(f,mm(dP,fi)), 'nonunitary transported metric')
    eig = [[mm(p.H(),mm(x,p)).d[0][0]/norm(p) for p in points] for x in xs]
    check(all(all(e==es[0] for e in es) for es in eig), 'common phase on actual catalogue')
    ys = [x-eye(q).scale(es[0]) for x,es in zip(xs,eig)]
    check(all(mm(y,w).iszero() for y in ys), 'actual Hom twist kills source span')
    fixed = kernel(rows([row for y in ys for row in y.d],q))
    # Record full and profile action, including fixed dimensions and nontrivial moving parts.
    fibres={'PROJECTIVE':[image(H) for H in hs], 'PURE_SPINOR':pure}
    data={}; spec={}; moving=0
    for kind,bs in fibres.items():
        normal=[kernel(B.T()).T() for B in bs]
        equations=rows([row for v,N in enumerate(normal) for row in tensor_rows(N,A.T().sub(v,1,0,r))],q*r)
        K=kernel(equations); bfix=kernel(rows([row for y in ys for row in tensor_rows(y,eye(r))]+equations.d,q*r))
        # Check whole module invariance via the smaller site equations. This also checks the exact profile via evaluation.
        for B,N in zip(bs,normal):
            for y in ys:
                check(mm(N,mm(y,B)).iszero(), 'full fibre intertwiner/no leakage')
        if xs:
            p=points[0];u=col(bs[0],0);y=ys[0];x=xs[0];d=differential(p,u)
            check(differential(p,mm(y,u))==mm(x,d)-mm(d,x), 'projector action intertwiner')
        # Actual Lie bracket for the phase-twisted representation on V; it then restricts to every checked fibre/profile.
        profile_fixed=bfix.c
        full_fixed=sum(B.c-rank(rows([row for y in ys for row in mm(y,B).d],B.c)) for B in bs)
        QW=eye(q)-mm(w,wr)
        span_dims=[B.c-rank(mm(QW,B)) for B in bs]
        span_eq=rows(equations.d+tensor_rows(QW,eye(r)),q*r)
        span_profile=q*r-rank(span_eq)
        check(all(mm(y,w).iszero() for y in ys), 'internal tangent directions are neutral')
        chosen=next((unflat(col(K,k),q,r) for k in range(K.c) if any(not mm(y,unflat(col(K,k),q,r)).iszero() for y in ys)),None)
        check((chosen is not None)==(profile_fixed<K.c), 'genuinely nontrivial profile action witness')
        if chosen is not None:moving+=1
        data[kind]=(bs,equations,K)
        spec[kind]={'full_dim':sum(B.c for B in bs),'full_fixed':full_fixed,'profile_dim':K.c,'profile_fixed':profile_fixed,
                    'source_span_dim':sum(span_dims),'source_span_profile_dim':span_profile}
    for i,j in itertools.combinations(range(lie.c),2):
        v=n.bracket(col(lie,i),col(lie,j)); check(mm(er,v).iszero(), 'actual native bracket closure')
        check(mm(ys[i],ys[j])-mm(ys[j],ys[i])==n.lin(n.SP,v), 'actual tangent bracket and zero bracket phase')
    # Exact complex traces on both full tangent modules, calculated in the actual fibre bases.
    for kind,(bs,_,_) in data.items():
        traces=[]
        projectors=[mm(B,mm(inv(mm(B.H(),B)),B.H())) for B in bs]
        for y,es in zip(ys,eig):
            val=sum((n.b.tr(mm(y,P)) for P in projectors),Z())
            expected=-Z(len(points)*(q if kind=='PROJECTIVE' else 2*(len(n.W)-1)))*es[0]
            check(val==expected,'actual complex trace equals moving-frame character theorem')
            traces.append(str(val.i))
        spec[kind]['imaginary_trace_on_reconstructed_lie_basis']=traces
    return dict(src=src,points=points,labels=labels,lie=lie,xs=xs,ys=ys,ps=ps,w=w,wr=wr,A=A,data=data,spec=spec,moving=moving)


def enumerate_arrows(objects):
    result={}
    for i,f in objects.items():
        for j,t in objects.items():
            target_edges={frozenset(e) for e in t['src']['edges']}
            options=[[k for k,p in enumerate(t['points']) if p==v] for v in f['points']]
            maps=[m for m in itertools.product(*options) if all(m[a]==m[b] or frozenset((m[a],m[b])) in target_edges for a,b in f['src']['edges'])]
            if maps:result[i,j]=maps
    return result


def arrow(f,t,index):
    q=f['w'].r;s=f['w'].c;r=t['w'].c
    check([t['points'][i] for i in index]==f['points'], 'arrow actual exact label ancestry')
    seed=mm(t['wr'],f['w']);At=cols([col(t['A'],i) for i in index],r)
    check(mm(t['w'],seed)==f['w'] and At==mm(seed,f['A']), 'arrow profile and actual seed square')
    check(rank(n.cat(f['lie'],t['lie']))==f['lie'].c, 'arrow stabilizer inclusion')
    counts=Counter(index); defect=M(q,q)
    for j,P in enumerate(t['ps']):defect=defect+P.scale(Z(counts[j]-1))
    # PSD support obstruction: with every target weight positive, the target moment has larger support.
    W=mm(f['w'],f['wr']);support=(eye(q)-W)
    witness=next((mm(support,p) for p in t['points'] if not mm(support,p).iszero()),None)
    check((witness is not None)==(s<r), 'strictly positive fixed-base moment support criterion')
    if witness is not None:
        check(all(mm(witness.H(),p).iszero() for p in f['points']) and any(not mm(witness.H(),p).iszero() for p in t['points']), 'positive moment obstruction witness')
    out={}
    for kind,(bs,E_f,B_f) in f['data'].items():
        bt,E_t,B_t=t['data'][kind];T=rows(tensor_rows(eye(q),seed.T()),q*r)
        # T row ordering (spin-major) is also the source split coordinate ordering.
        check((T.r,T.c)==(q*s,q*r), 'full split arrow shape')
        pull=mm(T,B_t);check(mm(E_f,pull).iszero(), 'entire restricted tangent pullback, no projection')
        rr=rank(pull); rf=sum(bt[j].c for j in counts)
        for v,k in enumerate(index):check(same(bs[v],bt[k]), 'actual full fibre pullback')
        out[kind]={'full_rank':rf,'full_kernel':sum(B.c for B in bt)-rf,'full_cokernel':sum(B.c for B in bs)-rf,
                   'profile_rank':rr,'profile_kernel':B_t.c-rr,'profile_cokernel':B_f.c-rr}
    return {'counts':[counts[j] for j in range(len(t['points']))],'moment_defect_rank':rank(defect),
            'strict_positive_moment_support_obstructed':witness is not None,'modules':out}


def marked(o):
    a,b=o['src']['edges'][0];p,q=o['points'][a],o['points'][b];ort=mm(horizontal(p),q)
    fixed=n.equations([p],point=True);ray=n.equations([ort]);mark=kernel(rows(fixed.d+ray.d,len(n.SP)))
    raw=kernel(n.equations([p,q]));vel=[]
    for j in range(mark.c):
        x=n.lin(n.SP,col(mark,j));vel.append(flatten(cols([mm(horizontal(v),mm(x,v)) for v in o['points']],p.r)))
    V=cols(vel,p.r*len(o['points']))
    check(rank(V)==rank(mm(n.equations(o['points']),mark)), 'marked orbit velocity exact full-source defect')
    return {'edge':[a,b],'marked_dim':mark.c,'raw_dim':raw.c,'marked_orbit_rank':rank(V),
            'raw_central_moment_ratio':n.centralratio(raw),'marked_central_moment_ratio':n.centralratio(mark)}


def weight_cone(objects,catalogue):
    keys=[(i,v) for i,g in objects.items() for v in range(len(g['points']))]
    parent={k:k for k in keys};zero=set()
    def root(k):
        while parent[k]!=k:k=parent[k]
        return k
    for (i,j),maps in catalogue.items():
        for m in maps:
            check(len(set(m))==len(m),'all actual catalogue label maps injective')
            for v,w in enumerate(m):parent[root((i,v))]=root((j,w))
            zero.update((j,w) for w in range(len(objects[j]['points'])) if w not in m)
    killed={root(k) for k in zero}; groups={}
    for k in keys:groups.setdefault(root(k),[]).append(k)
    live=[g for k,g in groups.items() if k not in killed]
    for g in live:
        label=g[0]; choices=set(g)
        for (i,j),maps in catalogue.items():
            for m in maps:
                check({m[v] for v in range(len(m)) if (i,v) in choices}=={w for k,w in g if k==j}, 'exact coordinate ray of coherent weight cone')
    check(bool(live),'nonzero coherent object-level weight assignments exist')
    return {'free_nonnegative_parameters':len(live),'always_zero_coordinates':[k for k in keys if root(k) in killed],
            'ray_supports':live,'scope':'label push equality; not classification of all moment-only assignments'}


def main():
    global kernel,rank
    ap=argparse.ArgumentParser();ap.add_argument('--receipt',required=True);ap.add_argument('--java-export');args=ap.parse_args()
    arithmetic.enable_exact_zero_reuse()
    import random
    rng=random.Random(124)
    for r,c in [(0,5),(5,0),(3,7),(8,4),(8,8),(10,12)]*3:
        a=M(r,c,[[Z(rng.randrange(-2,3),rng.randrange(-2,3)) if rng.randrange(3) else Z() for _ in range(c)] for _ in range(r)])
        check(rank(a)==sparse_rank(a) and same(kernel(a),sparse_kernel(a)), 'sparse Gaussian elimination crosscheck')
    kernel,rank=sparse_kernel,sparse_rank
    path=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'; c3=ROOT/'docs/audit/session123/continuation3/evidence/S123_SOURCE_PROJECTOR_OPERATORS.json'
    objects={}
    for entry in json.loads(path.read_text())['configurations']:
        src=entry['source'];i=src['complex']; print('source',i,flush=True);objects[i]=obj(src)
    record={str(i):g['spec'] for i,g in objects.items()}; catalogue=enumerate_arrows(objects); catalog=[]
    for (i,j),maps in catalogue.items():
        for m in maps:catalog.append({'from':i,'to':j,'vertices':list(m),**arrow(objects[i],objects[j],m)})
    for (i,j),maps in catalogue.items():
        for (jj,k),nexts in catalogue.items():
            if j!=jj:continue
            for f,g in itertools.product(maps,nexts):
                h=tuple(g[v] for v in f);check(h in catalogue[i,k], 'whole catalogue composition')
                p=Counter(h);push=Counter()
                for v,count in Counter(f).items():push[g[v]]+=count
                check(push==p, 'weighted label push composition')
                a,b,c=(objects[x] for x in (i,j,k))
                check(mm(c['wr'],a['w'])==mm(mm(c['wr'],b['w']),mm(b['wr'],a['w'])), 'tangent profile composition')
    for example in json.loads(c3.read_text())['arrows']:
        check(tuple(example['vertices']) in catalogue[example['from'],example['to']], 'known S123 arrow reconstructed')
    weights=weight_cone(objects,catalogue)
    comparison=marked(objects[0]); check(comparison['marked_orbit_rank']>0,'actual raw basepoint moved by marked chain')
    controls=[]
    def reject(label,fn):
        try:fn()
        except AssertionError:controls.append(label);return
        raise AssertionError('corruption accepted '+label)
    o=objects[0];p=o['points'][0];u=col(o['data']['PURE_SPINOR'][0][0],0);d=differential(p,u);P=proj(p)
    reject('corrupted Hermitian projector derivative',lambda:check(mm(d+P,p)==u,'projector inverse control'))
    bad=list(o['src']['vertices']);bad[0]=bad[1]
    reject('corrupted chart ancestry',lambda:check(cols([n.nativepoint(v)[1] for v in bad],p.r)==o['labels'],'chart ancestry control'))
    example=next(a for a in catalog if a['from']==0 and a['to']==6); badmap=list(example['vertices']);badmap[0]=badmap[1]
    reject('corrupted arrow map',lambda:arrow(o,objects[6],badmap))
    B,E,K=o['data']['PURE_SPINOR']; i=next(i for i,row in enumerate(E.d[0]) if row); unit=eye(E.c)
    reject('profile coordinates outside pure tangent',lambda:check(mm(E,col(unit,i)).iszero(),'pure tangent profile control'))
    g=objects[6]; relations=kernel(g['labels']); q=g['w'].r
    witness=next((cols([col(B,0) if j==v else M(q,1) for j in range(len(g['points']))],q)
                  for v,B in enumerate(g['data']['PURE_SPINOR'][0]) if any(relations.d[v])),None)
    check(witness is not None,'actual pure tangent outside generated profile exists')
    reject('pure tangent with profile leakage',lambda:check(mm(witness,relations).iszero(),'off profile leakage control'))
    f=eye(p.r);f.d[0][1]=Z(2,3)
    # Find an actual chart tangent on which resetting the metric changes the answer.
    mismatch=False
    for g in objects.values():
        for v,bs in zip(g['points'],g['data']['PURE_SPINOR'][0]):
            variation=col(bs,0);mismatch=differential(mm(f,v),mm(f,variation))!=mm(f,mm(differential(v,variation),inv(f)))
            if mismatch:break
        if mismatch:break
    reject('nonunitary frame with metric reset',lambda:check(not mismatch,'metric reset control'))
    java=None
    if args.java_export:
        jp=Path(args.java_export);d=json.loads(jp.read_text());seen=set()
        for z in d['objects']:
            i=z['complex'];check(i not in seen,'unique Java source export');seen.add(i);g=objects[i]
            check(dec(z['labels'])==g['labels'],'Java actual label ancestry')
            for kind,(bs,E,K) in g['data'].items():
                bs_java=z[kind]['fibres'];check(len(bs_java)==len(bs),'Java all fibres')
                for b,j in zip(bs,bs_java):check(same(b,dec(j)),'Java independent fibre comparison')
                check(same(K,dec(z[kind]['profile'])),'Java independent profile basis comparison')
        check(seen==set(objects),'Java full catalog');java=hashlib.sha256(jp.read_bytes()).hexdigest()
    receipt={'status':'PASS','java_export_compared_sha256':java,'scope':'finite native tangent geometry, not physical admission',
             'inputs':{str(p.relative_to(ROOT)):hashlib.sha256(p.read_bytes()).hexdigest() for p in (path,c3,Path(__file__).resolve())},
             'sources':record,'arrows':catalog,'marked_example':comparison,'label_push_weight_cone':weights,'assertions':dict(COUNTS),'corruptions_rejected':controls}
    Path(args.receipt).write_text(json.dumps(receipt,indent=2,sort_keys=True)+'\n')


if __name__=='__main__':main()
