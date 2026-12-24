#!/usr/bin/env python3
"""Independent raw-frame polar maps, captured forest words and projective-plane action verification."""
import argparse,hashlib,itertools,json,math,time
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field,Span,flat,dumps,digest

PRODUCERS=('LocalCarrierAtlas.p7-path-presentation','LocalCarrierAtlas.p7-glued-path-presentation','LocalCarrierAtlas.p7-shared-path-presentation')

def verify(path,matrix_path,expected_operation=PRODUCERS[0]):
    start=time.monotonic(); raw=Path(path).read_text();doc=json.loads(raw);mat=json.loads(Path(matrix_path).read_text());checks=0
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    payload=json.loads(raw);ex=payload['certificate'].pop('execution');text=dumps(payload)
    check(expected_operation in PRODUCERS and ex['operation_id']==doc['operation']==expected_operation,'actual registered path producer')
    check(mat['operation']==expected_operation.replace('-path-presentation','-matrix-presentation'),'matching registered matrix presentation')
    check(doc['certificate'].get('query')==mat['certificate'].get('query'),'same exact joint query')
    if expected_operation!=PRODUCERS[0]:
        query=doc['certificate']['query'];check(ex['input_canonical'].endswith('\nquery='+str(len(query))+':'+query),'path query bound into typed input')
    check(digest(text)==ex['payload_sha256'] and digest(ex['input_canonical'])==ex['input_hash'],'path execution canonical bindings')
    check(digest('\n'.join(str(ex[x]) for x in ['operation_id','input_hash','region','provenance'])+'\n'+text)==ex['output_hash'],'path output identity')
    bycomp={c['component']:c for c in mat['certificate']['components']};frames={};fields={};summaries=[];totaledges=totalcycles=moved=0
    def transpose(a):return [list(x) for x in zip(*a)]
    def kernel(F,a,n):
        rr,piv=F.rref(a,n);out=[]
        for free in range(n):
            if free in piv:continue
            v=[F.z]*n;v[free]=F.o
            for i,p in enumerate(piv):v[p]=F.neg(rr[i][free])
            out.append(v)
        return out
    for c in doc['certificate']['components']:
        ci=int(c['component'].split(':')[0]);F=fields.setdefault(ci,Field(c['field_generators_squared']))
        for v in c['vertex_frames']:
            B=[]
            for row in v['rref_basis_gaussian_pairs']:
                rr=[]
                for a,b in row:
                    x=[Q(0)]*F.N;x[0]=Q(a);x[F.n]=Q(b);rr.append(tuple(x))
                B.append(rr)
            check(len(B)==5 and all(len(row)==10 for row in B) and F.rank(B)==5,'actual full vertex frame')
            cols=transpose(B);G=F.mm(F.adj(cols),cols)
            check(G==F.mat(v['gram']),'vertex Hermitian Gram')
            frames[(ci,v['vertex'])]={'B':B,'cols':cols,'G':G,'P':F.mm(cols,F.mm(F.mi(G),F.adj(cols))),'parent':v['parent'],'from_root':F.mat(v['from_root'])}
    def expected_polar(ci,x,y,expected_lambda):
        F=fields[ci];X=frames[(ci,x)];Y=frames[(ci,y)]
        equations=[u+[F.neg(z) for z in v] for u,v in zip(X['cols'],Y['cols'])]
        ker=kernel(F,equations,10);N=[[F.sum(F.mul(k[j],X['B'][j][i]) for j in range(5)) for i in range(10)] for k in ker]
        check(len(N)==3 and F.rank(N)==3,'raw native intersection has exact rank3')
        NC=transpose(N);PN=F.mm(NC,F.mm(F.mi(F.mm(F.adj(NC),NC)),F.adj(NC)))
        Qx=F.ms(X['P'],PN);T=F.mm(Y['P'],Qx);TT=F.mm(F.adj(T),T);lam=F.scale(F.sum(TT[i][i] for i in range(10)),Q(1,2))
        check(all(z==0 for z in lam[1:]) and lam[0]>=0,'native lambda rational nonnegative')
        check(lam[0]==Q(expected_lambda),'lambda from actual raw endpoint projectors, not old orthogonal representative')
        check(TT==[[F.mul(lam,z) for z in row] for row in Qx],'exact constant principal-angle identity')
        if not lam[0]:
            check(all(z==F.z for row in T for z in row),'singular polar component has no full-rank extension')
            return None
        rad=1/lam[0];roots=[]
        for mask in range(F.n):
            a=rad/F.factors[mask];n=math.isqrt(a.numerator);d=math.isqrt(a.denominator)
            if n*n==a.numerator and d*d==a.denominator:
                root=[Q(0)]*F.N;root[mask]=Q(n,d);roots.append(tuple(root))
        check(len(roots)==1,'unique positive mask monomial normalization from field square classes')
        normal=roots[0];check(F.mul(normal,normal)==F.scale(F.o,rad),'exact polar square root, no floating choice')
        U=F.ma(PN,[[F.mul(normal,z) for z in row] for row in T]);piv=[next(i for i,x in enumerate(b) if x!=F.z) for b in Y['B']]
        image=F.mm(U,X['cols']);M=[[image[p][j] for j in range(5)] for p in piv]
        check(F.mm(Y['cols'],M)==image,'ambient image reconstructs in the stated raw target frame')
        return M
    for c in doc['certificate']['components']:
        before=checks;ci=int(c['component'].split(':')[0]);F=fields[ci];I=F.eye(5);root=c['root'];verts=c['vertex_frames'];ids={v['vertex'] for v in verts};parent={v['vertex']:v['parent'] for v in verts};edges={};undirected=set()
        check(len(ids)==len(verts)==c['vertices'] and parent[root]==-1,'original captured forest vertices/root')
        for row in c['oriented_edge_pairs']:
            x,y=row['edge'];A=F.mat(row['forward']);B=F.mat(row['reverse']);check(x in ids and y in ids and x<y,'native oriented edge convention')
            check((x,y) not in undirected,'no duplicate presented edge');undirected.add((x,y));edges[(x,y)]=A;edges[(y,x)]=B
            check(F.mm(B,A)==I and F.mm(A,B)==I,'oriented edge inverse relations')
            check(F.mm(F.adj(A),F.mm(frames[(ci,y)]['G'],A))==frames[(ci,x)]['G'],'raw coordinate h-isometry')
            check(A==expected_polar(ci,x,y,row['lambda']),'actual forward map equals independently reconstructed positive polar component')
        def root_path(v):
            out=[];seen=set()
            while v!=-1:
                check(v in ids and v not in seen,'captured forest acyclic in component');seen.add(v);out.append(v);v=parent[v]
            out.reverse();check(out[0]==root,'captured parent tree connected to actual root');return out
        tree=set()
        for v in ids:
            pathv=root_path(v);P=I
            for a,b in zip(pathv,pathv[1:]):
                check((a,b) in edges,'original forest edge actually admitted');tree.add(tuple(sorted((a,b))));P=F.mm(edges[(a,b)],P)
            check(P==frames[(ci,v)]['from_root'],'captured original root transport equals actual edge word')
        check(len(tree)==len(ids)-1,'spanning tree edge count')
        non_tree=undirected-tree;loops=c['fundamental_cycle_generators'];check(len(loops)==len(non_tree)==len(undirected)-len(ids)+1,'all independent fundamental generators')
        vector_independent=allplanes_independent=True;seen=set();base=bycomp[c['component']];check(len(base['cycle_holonomies'])==len(loops),'component matrix export and path export agree in scope')
        for g in loops:
            x,y=g['non_tree_edge'];check((x,y) in non_tree and (x,y) not in seen,'each nontree generator exactly once');seen.add((x,y))
            expected=root_path(x)+[y]+list(reversed(root_path(y)[:-1]));word=g['word_vertices'];check(word==expected and word[0]==word[-1]==root,'actual fundamental cycle word, not a sampled walk')
            H=I
            for a,b in zip(word,word[1:]):check((a,b) in edges,'word has no missing/singular step');H=F.mm(edges[(a,b)],H)
            check(H==F.mat(g['holonomy'])==F.mat(base['cycle_holonomies'][g['generator_index']]),'independent full word matches actual Kato generator and matrix export')
            scalar=all(H[i][j]==(H[0][0] if i==j else F.z) for i in range(5) for j in range(5));identity=H==I
            check(scalar==g['scalar_on_root_fibre'] and identity==g['identity_on_vectors'],'scalar/projective and vector-identity notions separate');vector_independent &=identity;allplanes_independent &=scalar
            if not scalar:
                w=g['ambient_Gr2_moved_witness'];check(w is not None and 'plane_basis_vectors' in w,'actual ambient moved-plane witness')
                B=[[F.read(x) for x in v] for v in w['plane_basis_vectors']];check(len(B)==2 and F.rank(B)==2,'witness is an actual plane')
                pairs=list(itertools.combinations(range(5),2));p=[F.sub(F.mul(B[0][i],B[1][j]),F.mul(B[0][j],B[1][i])) for i,j in pairs]
                W=[[F.sub(F.mul(H[i][a],H[j][b]),F.mul(H[i][b],H[j][a])) for a,b in pairs] for i,j in pairs];image=F.mv(W,p)
                check(p==[F.read(x) for x in w['plucker']] and image==[F.read(x) for x in w['image_plucker']],'exact moved-plane action')
                check(any(F.mul(image[i],p[j])!=F.mul(image[j],p[i]) for i,j in itertools.combinations(range(10),2)),'witness actually moves projectively');moved+=1
            else:check(g['ambient_Gr2_moved_witness'] is None,'no fabricated moved plane for scalar action')
        check(seen==non_tree,'complete generator set')
        check(c['cycle_basis_complete'] and c['captured_original_BFS'],'native forest/cycle completeness')
        check(vector_independent==c['vector_transport_path_independent'] and allplanes_independent==c['every_two_plane_path_independent'],'correct independent path-independence classification')
        check(c['native_Inv2_pointwise_fixed'] is True,'Inv2 is fixed-plane locus, not necessarily empty')
        totaledges+=len(undirected);totalcycles+=len(loops);summaries.append({'component':c['component'],'vertices':len(ids),'edges':len(undirected),'independent_cycles':len(loops),'vector_path_independent':vector_independent,'every_two_plane_independent':allplanes_independent,'checks':checks-before});print(c['component'],checks-before,'path/polar checks',flush=True)
    for s in doc['certificate']['singular_edges']:
        ci=s['complex'];x,y=s['edge'];check(expected_polar(ci,x,y,s['lambda']) is None,'actual raw singular edge independently verified')
        check(s['status']=='POLAR_UNDEFINED_SINGULAR_NO_FALLBACK','singular candidate not regularized/substituted')
    check(doc['certificate']['cycle_basis_complete'] and not doc['certificate']['sampled_walks'],'full finite presented graph scope')
    return {'profile':'INDEPENDENT_EXACT_NATIVE_P7_POLAR_AND_COMPLETE_PATH_GROUPOID','input_sha256':digest(raw),'matrix_observations_sha256':hashlib.sha256(Path(matrix_path).read_bytes()).hexdigest(),'checks':checks,'failures':0,'producer':ex,'components':summaries,'nonsingular_edges':totaledges,'singular_edges':len(doc['certificate']['singular_edges']),'fundamental_cycles':totalcycles,'actual_ambient_moved_plane_witnesses':moved,'elapsed_seconds':round(time.monotonic()-start,3),'scope':'native finite polar transport and original captured forest only; no comparison-map winner or physical/A3 bridge','uses_Java_expected_values':False,'full_170_acceptance':False}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('input');p.add_argument('--matrix-observations',required=True);p.add_argument('--output',required=True);p.add_argument('--producer',choices=PRODUCERS,default=PRODUCERS[0]);a=p.parse_args();out=verify(a.input,a.matrix_observations,a.producer);Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print('PASS',out['checks'],'path/polar checks',out['nonsingular_edges'],'nonsingular',out['singular_edges'],'singular',out['fundamental_cycles'],'cycles',flush=True)
