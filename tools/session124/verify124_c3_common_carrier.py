#!/usr/bin/env python3
"""Exact least common carrier and compatible positive pairing on two actual residual objects."""
import argparse,hashlib,json,itertools
from fractions import Fraction as F
from pathlib import Path
from independent124_c3 import ROOT,M,Z,mm,eye,n,check,COUNTS,rank,ker,stack,obj,build,blocks,step,same
from independent124_c1 import image
from verify124_c2_unitaries import power


def subspace(gens,d):
    v=M(d,0)
    for g in gens:v=n.cat(v,g)
    return image(v)


def carrier(pairs,d):
    U=M(d,0);trace=[0]
    while True:
        # Compute partners via an annihilator, independently of Java's [A|-U] solve.
        P=ker(U.T()).T();out=[U]
        for a,b in pairs:
            out.extend([mm(b,ker(mm(P,a))),mm(a,ker(mm(P,b)))])
        V=subspace(out,d)
        if V.c==U.c:break
        U=V;trace.append(U.c)
    P=ker(U.T()).T(); G=[]
    for a,b in pairs:
        a,b=mm(P,a),mm(P,b)
        check(rank(a)==rank(b)==rank(stack([a,b],a.c)),'quotient relation has neither kernel nor indeterminacy')
        G.append((a,b))
    return U,P,trace,G


def graph_pair(pair):
    a,b=pair;G=image(stack([a,b],a.c));return G.sub(0,a.r,0,G.c),G.sub(a.r,b.r,0,G.c)


def form_dim(pairs,d):
    monomials=list(itertools.combinations_with_replacement(range(d),2)); equations=[]
    for a,b in pairs:
        G=image(stack([a,b],a.c)); vectors=[[G.d[i][j] for i in range(2*d)] for j in range(G.c)]
        for i,v in enumerate(vectors):
            for j in range(i,len(vectors)):
                w=v if i==j else [x+y for x,y in zip(v,vectors[j])]
                equations.append([w[x]*w[y]-w[d+x]*w[d+y] for x,y in monomials])
    return len(monomials)-rank(M(len(equations),len(monomials),equations))


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args()
    raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json'; cir=ROOT/'docs/audit/session124/continuation1/evidence/SPIN_CIRCLES.json'
    source={r['source']['complex']:r['source'] for r in json.loads(raw.read_bytes())['configurations']}; cc=json.loads(cir.read_bytes())['circles']; out={}
    for i,k in [(4,9),(10,2)]:
        g=obj(source[i]); b=build(g); d=2*b[3];q=g['points'][0].r;fs=blocks(g,k)
        X=M(q,q)
        for a,c,r in cc[str(i)]['ambient_coefficients']:X=X+n.SP[n.PAIRS.index((a,c))].scale(Z(F(r)))
        weights=[int(X.d[j][j].i) for j in range(q)]; occupied={weights[j] for v in g['points'] for j in range(q) if v.d[j][0]};lam,=occupied
        D=M(q,q);u=Z(F(3,5),F(4,5));
        for j,w in enumerate(weights):D.d[j][j]=power(u,w-lam)
        check(mm(D.H(),D)==eye(q),'native circle comparator is norm-preserving in the spinor basis')
        fs['unitary']=[lambda x:mm(D,x)]*len(g['points']);pairs={k:graph_pair(step(g,b,v)[3:5]) for k,v in fs.items()};rows={}
        for j in range(1,len(pairs)+1):
            for keys in itertools.combinations(pairs,j):
                ps=[pairs[k] for k in keys];U,P,tr,gs=carrier(ps,d)
                check(same(U,carrier(list(reversed(ps)),d)[0]),'least common quotient independent of listing order')
                check(all(rank(a)==P.r for a,_ in gs),'bounded source controls descend to total bijections on their common quotient')
                original=form_dim(ps,d);descended=form_dim(gs,P.r)
                check(original>=descended,'quotient compatible forms inject into raw compatible forms')
                rows['+'.join(keys)]={'trace':tr,'remaining':P.r,'original_symmetric_forms':original,'descended_symmetric_forms':descended};
        U,P,tr,gs=carrier(list(pairs.values()),d)
        check(all(a==b for a,b in gs),'on the full tested family every descended map is the identity')
        check(P.r==(0 if i==4 else 1),'actual full family leaves zero at source4 and one real neutral direction at source10')
        aunit,bunit=pairs['unitary']; areal,breal=pairs['real']; ad,bd=pairs['double'];
        predicted=subspace([bunit-aunit,mm(areal,ker(breal)),mm(bd,ker(ad))],d)
        check(same(U,predicted),'full forced zero equals charged planes plus projection kernel plus the bounded scaling ambiguity')
        neutral=rows['real+unitary']['remaining'];check(neutral==(0 if i==4 else 2),'without the scaler the source10 neutral real carrier has dimension two')
        check(weights[k]-lam==(-4 if i==4 else 0),'scaling ambiguity lies in the charged sector at source4 but the neutral sector at source10')
        f=form_dim(list(pairs.values()),d);h=form_dim(gs,P.r)
        check(f==h==P.r*(P.r+1)//2,'full-family compatible forms all factor through the carrier and are arbitrary there')
        out[str(i)]={'families':rows,'full_trace':tr,'remaining_dimension':P.r,'projection_and_unitary_remaining':neutral,'scaled_coordinate_weight':weights[k]-lam,'all_descended_identity':True,'positive_form_exists_on_remaining_space':True,'original_symmetric_forms':f,'descended_symmetric_forms':h}
    Path(args.receipt).write_text(json.dumps({'status':'PASS','sources':out,'declared_families':sum(len(v['families']) for v in out.values()),'counts':dict(COUNTS),'raw_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'circle_sha256':hashlib.sha256(cir.read_bytes()).hexdigest(),'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
