"""Session24 independent exact control (Fractions/sympy, no Java code shared). See docs/audit/TASK733_PLUS_MATHEMATICAL_RESULTS.md."""
"""Independent control for the Session24 Two-Tier non-derivation module result on (C x H x O) x| Z2.
Own Cayley-Dickson construction; realified 128-dimensional coordinates; exact Fractions."""
import sys, json
sys.path.insert(0,__import__('os').path.dirname(__import__('os').path.abspath(__file__)))
from session24_core import *
from sympy.polys.matrices import DomainMatrix
from sympy.polys.domains import QQ

H=[unit(4,k) for k in range(4)]; O=[unit(8,k) for k in range(8)]
def alpha_o(x): return [x[k] if k<4 else -x[k] for k in range(8)]
# coordinate index: block*64 + part*32 + q*8 + o   (part 0 = real, 1 = imaginary of Q(i))
def idx(block,part,q,o): return block*64+part*32+q*8+o
def coeff_product(a,b):
    """a,b: dict (q,o)->complex(re,im) ; product in C x H x O"""
    out={}
    for (qa,oa),(ar,ai) in a.items():
        for (qb,ob),(br,bi) in b.items():
            qp=cd_mult(H[qa],H[qb]); op=cd_mult(O[oa],O[ob])
            qi=next(i for i,x in enumerate(qp) if x!=0); oi=next(i for i,x in enumerate(op) if x!=0)
            s=qp[qi]*op[oi]; re=ar*br-ai*bi; im=ar*bi+ai*br
            r0,i0=out.get((qi,oi),(F(0),F(0))); out[(qi,oi)]=(r0+s*re,i0+s*im)
    return out
def alpha(a): return {(q,o):((v[0],v[1]) if o<4 else (-v[0],-v[1])) for (q,o),v in a.items()}
def split(vec):
    blocks=[{},{}]
    for b in range(2):
        for q in range(4):
            for o in range(8):
                re=vec[idx(b,0,q,o)]; im=vec[idx(b,1,q,o)]
                if re!=0 or im!=0: blocks[b][(q,o)]=(re,im)
    return blocks
def join(blocks):
    v=[F(0)]*128
    for b in range(2):
        for (q,o),(re,im) in blocks[b].items(): v[idx(b,0,q,o)]+=re; v[idx(b,1,q,o)]+=im
    return v
def dixon_mult(x,y):
    a,b=split(x); c,d=split(y)
    def addd(p,q):
        r=dict(p)
        for k,(re,im) in q.items():
            r0,i0=r.get(k,(F(0),F(0))); r[k]=(r0+re,i0+im)
        return r
    ev=addd(coeff_product(a,c),coeff_product(b,alpha(d)))
    od=addd(coeff_product(a,d),coeff_product(b,alpha(c)))
    return join([ev,od])
def basis_vec(i): v=[F(0)]*128; v[i]=F(1); return v
def Lop(x): return T([dixon_mult(x,basis_vec(j)) for j in range(128)])
def Rop(x): return T([dixon_mult(basis_vec(j),x) for j in range(128)])
def elem(block,q,o,re=1,im=0):
    v=[F(0)]*128; v[idx(block,0,q,o)]=F(re); v[idx(block,1,q,o)]=F(im); return v
J0=Lop(elem(0,0,0,0,1))                 # multiplication by i in Q(i)
KAPPA=[[F(0)]*128 for _ in range(128)]
for i in range(128):
    blk,part=i//64,(i%64)//32
    KAPPA[i][i]=F(1) if part==0 else F(-1)
U=elem(1,0,0)
RU=Rop(U); LU=Lop(U)
u=7
Ru=Rop(elem(0,0,u))
def colour_gens():
    der=derivations_O()
    rows=[[D[k][u] for D in der] for k in range(8)]
    ns=nullspace(rows,len(der))
    out=[]
    for c in ns:
        D=mat(8)
        for a,ca in enumerate(c):
            if ca!=0: D=add(D,scal(der[a],ca))
        out.append(D)
    return out
def coefwise(D):
    M=mat(128)
    for b in range(2):
        for p in range(2):
            for q in range(4):
                for o in range(8):
                    for o2 in range(8):
                        if D[o2][o]!=0: M[idx(b,p,q,o2)][idx(b,p,q,o)]=D[o2][o]
    return M
def dm(A): return DomainMatrix([[QQ(x.numerator,x.denominator) for x in r] for r in A],(len(A),len(A[0])),QQ)
def tr(A): return sum(A[i][i] for i in range(len(A)))

def certificate():
    res={}
    I128=eye(128)
    res['Ru_sq_minus1']=eq(mul(Ru,Ru),scal(I128,-1))
    res['Ru_commutes_J0']=is_zero(comm(Ru,J0))
    Pp=scal(add(I128,mul(J0,Ru),-1),F(1,2))   # projector onto {Ru x = i x}
    res['eigenspace_complex_dim']=dm(Pp).rank()//2
    Pe=[[F(1) if (i==j and i<64) else F(0) for j in range(128)] for i in range(128)]
    Po=add(I128,Pe,-1)
    res['even_block_complex_dim']=dm(mul(Pp,Pe)).rank()//2
    res['odd_block_complex_dim']=dm(mul(Pp,Po)).rank()//2
    res['Pp_commutes_block_projection']=is_zero(comm(Pp,Pe))
    cg=colour_gens(); res['colour_dim']=len(cg)
    CG=[coefwise(D) for D in cg]
    res['colour_commutes_Ru_J0_RU_kappa']=all(is_zero(comm(C,X)) for C in CG for X in (Ru,J0,RU,KAPPA))
    # cubic trace comparison: tr_C(D^3) on even and odd parts of the eigenspace
    Dg=add(CG[0],scal(CG[1],F(2))) if len(CG)>1 else CG[0]
    # use a Cartan-like generic element: sum with distinct weights over all generators
    Dg=mat(128)
    for k,C in enumerate(CG): Dg=add(Dg,scal(C,F(k+1)))
    D3=mul(mul(Dg,Dg),Dg)
    def trC(A,P):
        AP=mul(A,P); return (tr(AP)/2, -tr(mul(J0,AP))/2)
    res['trC_D3_even']=[str(x) for x in trC(D3,mul(Pp,Pe))]
    res['trC_D3_odd']=[str(x) for x in trC(D3,mul(Pp,Po))]
    J=mul(KAPPA,RU)
    res['J_sq_identity']=eq(mul(J,J),I128)
    res['J_anticommutes_J0']=eq(mul(J,J0),scal(mul(J0,J),-1))
    res['J_preserves_eigenspace']=eq(mul(J,Pp),mul(Pp,J))
    res['J_swaps_blocks']=eq(mul(J,Pe),mul(Po,J))
    LH=[Lop(elem(0,q,0)) for q in range(1,4)]; RH=[Rop(elem(0,q,0)) for q in range(1,4)]
    res['J_commutes_LH_RH_colour']=all(is_zero(comm(J,X)) for X in LH+RH+CG)
    res['LH_RH_commute_Ru']=all(is_zero(comm(X,Ru)) for X in LH+RH)
    # L_U (left multiplication by group element) is the alpha-twisted swap, distinct from R_U
    res['RU_is_plain_swap']=all(RU[(i+64)%128][i]==1 for i in range(128))
    # derivation test of coefficientwise colour action on the twisted product
    import random
    random.seed(24)
    def is_derivation(M,trials=60):
        for _ in range(trials):
            x=basis_vec(random.randrange(128)); y=basis_vec(random.randrange(128))
            lhs=[sum(M[i][k]*v for k,v in enumerate(dixon_mult(x,y)) if v!=0) for i in range(128)]
            Mx=[sum(M[i][k]*x[k] for k in range(128) if x[k]!=0) for i in range(128)]
            My=[sum(M[i][k]*y[k] for k in range(128) if y[k]!=0) for i in range(128)]
            rhs=[a+b for a,b in zip(dixon_mult(Mx,y),dixon_mult(x,My))]
            if lhs!=rhs: return False
        return True
    def exhaustive_derivation(M):
        for i in range(128):
            if i%32>=8 and False: pass
        return None
    der_flags=[is_derivation(C) for C in CG]
    res['coefwise_colour_derivation_flags']=der_flags
    # which colour derivations commute with alpha (on O)
    A8=[[F(1) if (i==j and i<4) else (F(-1) if i==j else F(0)) for j in range(8)] for i in range(8)]
    res['colour_commuting_with_alpha_dim']=8-rank([flat(comm(D,A8)) for D in cg]) if cg else 0
    # chirality via right quaternion unit k: Gamma=J0 R_k commutes with L_H -> L_H acts on both eigenspaces
    Rk=Rop(elem(0,3,0)); G=mul(J0,Rk)
    res['Gamma_sq_identity']=eq(mul(G,G),I128)
    res['LH_commutes_Gamma']=all(is_zero(comm(X,G)) for X in LH)
    Gp=scal(add(I128,G),F(1,2)); Gm=scal(add(I128,G,-1),F(1,2))
    E=mul(Pp,Pe)
    res['LH_nonzero_on_both_gradings']=[any(not is_zero(mul(mul(X,Gp),E)) for X in LH), any(not is_zero(mul(mul(X,Gm),E)) for X in LH)]
    res['grading_dims_even_eigenspace']=[dm(mul(Gp,E)).rank()//2, dm(mul(Gm,E)).rank()//2]
    return res
