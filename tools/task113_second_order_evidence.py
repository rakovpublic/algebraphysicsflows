"""Task113 / Task108 supplementary NUMERICAL evidence (float64), never an exact certificate.
At the retained nine-frame moment M0=P_V/9: second-order (Shapiro sigma-term) form on the
critical cone, its kernel, the first-order spin-frame deformation space, the isometric
derivation algebra of the self-adjoint anticommutator structure and its orbit tangent,
and Levenberg-Marquardt integration of every kernel direction to genuine Q=4/9 frames.
Run: OPENBLAS_NUM_THREADS=4 python3 tools/task113_second_order_evidence.py --output out.json
"""
import argparse, json, time
from pathlib import Path
import numpy as np
from scipy.optimize import least_squares
from test_task108_independent import T, NINE

def main():
    ap=argparse.ArgumentParser(); ap.add_argument('--output',required=True); args=ap.parse_args(); t0=time.monotonic()
    theta=T[0]; idx=list(np.flatnonzero(np.diag(theta)==1)); d=len(idx)
    C=(T+T.transpose(0,2,1))[idx][:,idx][:,:,idx].astype(float)
    pos=[idx.index(i) for i in NINE]; perp=[i for i in range(d) if i not in pos]
    M0=np.zeros((d,d)); M0[pos,pos]=1/9
    q0=sum(np.trace(C[k]@M0@C[k]@M0) for k in range(d))
    G=2*sum(C[k]@M0@C[k] for k in range(d)); Z=G-2*q0*np.eye(d)
    pairs=[(pos[a],pos[b]) for a in range(9) for b in range(a,9)]+[(pos[a],c) for a in range(9) for c in perp]
    n=len(pairs); Bs=np.zeros((n,d*d))
    for r,(i,j) in enumerate(pairs): Bs[r,i*d+j]=1; Bs[r,j*d+i]=1
    K=np.einsum('kjl,kmi->ijlm',C,C).reshape(d*d,d*d); H=Bs@K@Bs.T
    Mp=np.zeros((d,d)); Mp[pos,pos]=9; Es=Bs.reshape(n,d,d)
    S=2*Bs@np.array([(Mp@E@Z).T.ravel() for E in Es]).T
    tr=np.array([np.trace(E) for E in Es]); N=np.linalg.svd(tr[None,:])[2][1:].T
    wq=np.linalg.eigvalsh(N.T@H@N); ws=np.linalg.eigvalsh(N.T@(H+S/2)@N)
    anti=lambda x,y: np.einsum('kij,i,j->k',C,x,y)
    E=np.eye(d); a=[E[p] for p in pos]; b=[E[c] for c in perp]; nA=9*len(perp); rows=[]
    for i in range(9):
        for j in range(i,9):
            Rm=np.zeros((d-1,nA))
            for c in range(len(perp)):
                Rm[:,j*len(perp)+c]+=anti(a[i],b[c])[1:]; Rm[:,i*len(perp)+c]+=anti(b[c],a[j])[1:]
            rows.append(Rm)
    R=np.vstack(rows); _,s,vt=np.linalg.svd(R); null=vt[len(s[s>1e-9*s[0]]):]
    iu=np.triu_indices(d,1); m=len(iu[0]); P=np.zeros((d*d,m))
    for c,(i,j) in enumerate(zip(*iu)): P[i*d+j,c]=1; P[j*d+i,c]=-1
    rng=np.random.default_rng(5); blocks=[]
    for _ in range(60):
        x=rng.normal(size=d); y=rng.normal(size=d)
        cxy=anti(x,y); Cy=np.einsum('kij,j->ki',C,y); Cx=np.einsum('kij,i->kj',C,x)
        blocks.append((np.kron(np.eye(d),cxy[None,:])-np.kron(Cy,x[None,:])-np.kron(Cx,y[None,:]))@P)
    A=np.vstack(blocks); _,sd,vd=np.linalg.svd(A,full_matrices=False); der=vd[sd<1e-9*sd[0]]
    orbit=np.array([((P@v).reshape(d,d)@M0-M0@(P@v).reshape(d,d)).ravel() for v in der])
    IU=np.triu_indices(9); TG=np.zeros((9,9,d)); TG[range(9),range(9),0]=2
    def res(Y): Y=Y.reshape(9,d); return (np.einsum('kab,ia,jb->ijk',C,Y,Y)-TG)[IU].ravel()
    def jac(Y):
        Y=Y.reshape(9,d); G1=np.einsum('kab,jb->jka',C,Y); G2=np.einsum('kab,ia->ikb',C,Y); J=np.zeros((len(IU[0]),d,9,d))
        for t,(i,j) in enumerate(zip(*IU)): J[t,:,i,:]+=G1[j]; J[t,:,j,:]+=G2[i]
        return J.reshape(len(IU[0])*d,9*d)
    integ=[]
    for k,dirn in enumerate(null):
        for eps in [1e-1,1e-2]:
            Y0=np.array(a); Y0[:,perp]+=eps*dirn.reshape(9,len(perp))
            sol=least_squares(res,Y0.ravel(),jac=jac,method='lm',xtol=1e-15,ftol=1e-15,gtol=1e-15)
            Y=sol.x.reshape(9,d); M=Y.T@Y; M/=np.trace(M)
            integ.append({'direction':k,'eps':eps,'residual':float(np.linalg.norm(res(sol.x))),'Q':float(sum(np.trace(C[q]@M@C[q]@M) for q in range(d))),'projected_displacement_over_eps':float(Y[:,perp].ravel()@dirn/eps)})
    out={'epistemic_status':'NUMERICAL float64 EVIDENCE; exact parts are in Java/Python exact tests',
         'Q_M0':q0,'Z_eigenvalues':sorted(set(np.round(np.linalg.eigvalsh(Z),9).tolist())),
         'critical_cone_dimension':int(N.shape[1]),'hessian_without_sigma_min':float(wq.min()),
         'hessian_with_sigma_min':float(ws.min()),'hessian_with_sigma_kernel_1e-8':int(np.sum(abs(ws)<1e-8)),
         'hessian_with_sigma_smallest_positive':float(np.min(ws[ws>1e-8])),
         'first_order_spin_frame_deformations':int(len(null)),'isometric_derivation_dimension':int(len(der)),
         'derivation_orbit_tangent_rank':int(np.linalg.matrix_rank(orbit,1e-9)),
         'integration':integ,'max_integration_residual':max(x['residual'] for x in integ),
         'max_abs_Q_minus_4_9':max(abs(x['Q']-4/9) for x in integ),'wall_seconds':time.monotonic()-t0}
    Path(args.output).write_text(json.dumps(out,indent=2)+'\n'); print(json.dumps({k:v for k,v in out.items() if k!='integration'},indent=1))
if __name__=='__main__': main()
