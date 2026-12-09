import sympy as sp
Q,a,b=sp.symbols('Q a b',real=True)
# sector: (colour mult, weak mult, 6Y)
S=[(6,1,Q),(3,1,Q+a),(3,1,Q-a),(1,2,-3*Q),(1,1,-3*Q+b),(1,1,-3*Q-b)]
lin=sum(m*n*y for (m,n,y) in S)
cub=sum(m*n*y**3 for (m,n,y) in S)
print("linear =",sp.factor(sp.expand(lin)))
print("cubic  =",sp.factor(sp.expand(cub)))
# solve
print("solve cub=0 with lin=0:",sp.solve([lin,cub],[Q],dict=True))
# factor cubic on the linear-anomaly-free locus: already lin=0 identically
print("cubic expanded:",sp.expand(cub))
# planes: Q=0 ; b=a ; b=-a
for name,sub in [("Q=0",{Q:0}),("b=a",{b:a}),("b=-a",{b:-a})]:
    print(name,"cubic:",sp.factor(cub.subs(sub)))
# Y_SM point
pt={Q:sp.Rational(1,6),a:sp.Rational(1,2),b:sp.Rational(1,2)}
print("lin at SM",sp.simplify(lin.subs(pt)),"cub at SM",sp.simplify(cub.subs(pt)))
print("neutral singlet (nu) charge on SM:",sp.simplify((-3*Q+b).subs(pt)))
# on each plane, the two singlets' charges
for name,sub in [("Pi_SM(b=-a)",{b:-a}),("Pi'(b=a)",{b:a}),("Pi0(Q=0)",{Q:0})]:
    print(name,"nu:",sp.factor((-3*Q+b).subs(sub)),"e:",sp.factor((-3*Q-b).subs(sub)))
