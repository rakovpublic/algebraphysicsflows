# Cubic-only phase criterion: executable compactness control

This is a proof corollary of the production `HomTraces` formula, not a new
production engine. For connected Gram graph, compact native action A and common
ray phase lambda, the exact diagonal is

`d(X,X,X)=2 r i lambda [3 ||A||_HS^2 +16 lambda^2]`.

Consequently the cubic tensor alone has the same greatest vanishing subalgebra
as the point stabilizer. This does not require interpreting the linear tensor as
a physical gravitational anomaly. It remains conditional to interpret either
functional as an anomaly of actual physical Weyl fields.

The universal proof is in DERIVATION.md. The following versioned recipe checks
the positive factor and equality against the actual Java cubic export on every
native stabilizer basis vector and deterministic two-generator combinations.
It rebuilds the matrices from the existing independent BIT Clifford action and
original source charts; it does not use a supplied charge or success flag.
Run from the repository root after the mathematical export has been generated.

```python
import pathlib,sys,json,hashlib,itertools
sys.path[:0]=['tools/session123','tools/session122','tools/session120']
import independent123 as v
n=v.n
M,Z,mm=n.M,n.Z,n.mm
path=pathlib.Path('docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json')
data=json.loads(path.read_text());results=[];basis_checks=mixed_checks=0
for item in data['configurations']:
    src=item['source'];g=n.dec(src['ray']);d=g.c;r=src['seed_rank']
    point=n.nativepoint(src['vertices'][0])[1]
    xs=[n.lin(n.SP,n.column(g,a)) for a in range(d)]
    cub=[n.dec(x) for x in item['traces']['cubic']]
    lambdas=[]
    for x in xs:
        z=n.b.tr(mm(point.H(),mm(x,point)))/n.b.tr(mm(point.H(),point))
        assert not z.r
        lambdas.append(z.i)
    assert any(lambdas)
    directions=[]
    for a in range(d):
        c=[0]*d;c[a]=1;directions.append((c,False))
    if d>1:
        a=next(i for i,z in enumerate(lambdas) if z)
        c=[0]*d;c[a]=1;c[(a+1)%d]+=2;directions.append((c,True))
    for c,mixed in directions:
        x=M(16,16)
        for a,k in enumerate(c):
            if k:x=x+xs[a].scale(Z(k))
        norm=n.b.tr(mm(x.H(),x))
        assert not norm.i and norm.r>=0
        n.eq(x.H(),x.scale(Z(-1)),'native compact generator')
        assert norm==-n.b.tr(mm(x,x))
        assert not n.b.tr(mm(x,mm(x,x)))
        lam=sum(k*l for k,l in zip(c,lambdas))
        expected=Z(0,2*r*lam)*(Z(3)*norm+Z(16*lam*lam))
        actual=Z()
        for a,b,t in itertools.product(range(d),repeat=3):
            if c[a] and c[b] and c[t]:
                actual=actual+cub[a].d[b][t]*Z(c[a]*c[b]*c[t])
        assert actual==expected
        assert bool(actual)==bool(lam)
        if mixed:mixed_checks+=1
        else:basis_checks+=1
    results.append({'configuration':src['complex'],'ray_dimension':d,
                    'nonzero_phase_basis_directions':sum(bool(z) for z in lambdas),
                    'full_ray_cubic_tensor_nonzero':True})
out={'status':'PASS','provenance':'DERIVED_COROLLARY_OF_IMPLEMENTED_TRACE_FORMULA',
     'scope':'Universal proof plus exact finite compactness controls; no physical chirality/gauging adoption.',
     'export_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),
     'basis_checks':basis_checks,'mixed_direction_checks':mixed_checks,
     'configurations':results}
p=pathlib.Path('docs/audit/session123/evidence/CUBIC_PHASE_POSITIVITY.json')
p.write_text(json.dumps(out,indent=2)+'\n')
print(json.dumps(out,indent=2))
```
