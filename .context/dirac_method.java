        return new RationalMatrix(d);
    }
    /** T925.D. Supplied unordered double of the regular bimodule of one matrix factor, NOT a native carrier.
     * Input [n], n=1 or 2. Grading is the copy swap. J is the Session 38 real structure.
     * Solutions are complex-linear, self-adjoint, swap-odd and J-even, in the blockwise L_A+R_B normal form.
     * Row 0: [n, realDim, parameterCount, solutionDim, J squared to -1, J anticommutes with the swap, nonzero witness, witness obeys every matrix-unit first-order equation].
     * Row 1: up to eight coordinates of one kernel vector. Nonzero solutions are an alternative under the supplied double. */
    public static RationalMatrix unorderedDoubleSwapDirac(RationalVector in) {
        if(in.dimension()!=1||!in.get(0).denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Supply [n]");
        int n=in.get(0).numerator().intValue();
        if(n<1||n>2) throw mathematics.core.MathFailure.invalid("n must be 1 or 2");
        int q=n*n,N=4*q;
        RationalMatrix swap=swapGrading(n),real=session38RealStructure(n);
        boolean jSquare=real.multiply(real).equals(RationalMatrix.identity(N).scale(Rational.of(-1)));
        boolean anti=real.multiply(swap).equals(swap.multiply(real).scale(Rational.of(-1)));
        List<RationalMatrix> ops=regularBlockBasis(n);
        List<Rational[]> rows=new ArrayList<Rational[]>();
        RationalMatrix[] skew=new RationalMatrix[ops.size()],odd=new RationalMatrix[ops.size()],reality=new RationalMatrix[ops.size()];
        for(int k=0;k<ops.size();k++) {
            RationalMatrix op=ops.get(k);
            skew[k]=op.subtract(op.transpose());
            odd[k]=op.multiply(swap).add(swap.multiply(op));
            reality[k]=real.multiply(op).subtract(op.multiply(real));
        }
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) {
            rows.add(entryRow(skew,i,j)); rows.add(entryRow(odd,i,j)); rows.add(entryRow(reality,i,j));
        }
        List<RationalVector> kernel=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        RationalVector witness=null;
        for(RationalVector v:kernel) if(!vectorZero(v)) { witness=v; break; }
        if(witness==null) { Rational[] z=new Rational[Math.max(ops.size(),1)]; Arrays.fill(z,Rational.ZERO); witness=new RationalVector(z); }
        boolean equations=vectorZero(witness);
        if(!equations) {
            Rational[][] zeroRows=new Rational[N][N]; for(Rational[] row:zeroRows) Arrays.fill(row,Rational.ZERO);
            RationalMatrix D=new RationalMatrix(zeroRows);
            for(int k=0;k<ops.size();k++) if(witness.get(k).signum()!=0) D=D.add(ops.get(k).scale(witness.get(k)));
            equations=D.equals(D.transpose()) && swap.multiply(D).equals(D.multiply(swap).scale(Rational.of(-1)))
                    && real.multiply(D).equals(D.multiply(real)) && firstOrderOnMatrixUnits(n,D,real);
        }
        Rational[] coords=new Rational[8]; Arrays.fill(coords,Rational.ZERO);
        for(int k=0;k<coords.length&&k<witness.dimension();k++) coords[k]=witness.get(k);
        return new RationalMatrix(new Rational[][]{
                {Rational.of(n),Rational.of(N),Rational.of(ops.size()),Rational.of(kernel.size()),flag(jSquare),flag(anti),flag(!vectorZero(witness)),flag(equations)},
                coords});
    }
    private static Rational flag(boolean b){return b?Rational.ONE:Rational.ZERO;}
    private static boolean vectorZero(RationalVector v){for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) return false; return true;}
    private static Rational[] entryRow(RationalMatrix[] ops,int i,int j){
        Rational[] row=new Rational[ops.length];
        for(int k=0;k<ops.length;k++) row[k]=ops[k].get(i,j);
        return row;
    }
    static RationalMatrix swapGrading(int n){
        int q=n*n,N=4*q; Rational[][] g=new Rational[N][N];
        for(Rational[] row:g) Arrays.fill(row,Rational.ZERO);
        for(int part=0;part<2;part++) for(int b=0;b<2;b++) for(int k=0;k<q;k++) g[part*2*q+b*q+k][part*2*q+(1-b)*q+k]=Rational.ONE;
        return new RationalMatrix(g);
    }
    static RationalMatrix session38RealStructure(int n){
        int q=n*n,h=2*q,N=2*h; Rational[][] j=new Rational[N][N];
        for(Rational[] row:j) Arrays.fill(row,Rational.ZERO);
        for(int part=0;part<2;part++) for(int b=0;b<2;b++) for(int a=0;a<n;a++) for(int c=0;c<n;c++){
            int row=part*h+b*q+a*n+c,col=part*h+(1-b)*q+c*n+a;
            j[row][col]=Rational.of((b==0?-1:1)*(part==0?1:-1));
        }
        return new RationalMatrix(j);
    }
    private static List<RationalMatrix> regularBlockBasis(int n){
        List<RationalMatrix> ops=new ArrayList<RationalMatrix>();
        for(int src=0;src<2;src++) for(int dst=0;dst<2;dst++){
            for(int p=0;p<n;p++) for(int qq=0;qq<n;qq++) if(p!=qq) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,p,qq,im==1,false,false));
            for(int k=1;k<n;k++) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,k,k,im==1,false,true));
            for(int p=0;p<n;p++) for(int qq=0;qq<n;qq++) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,p,qq,im==1,true,false));
        }
        return ops;
    }
    private static RationalMatrix leftOrRight(int n,int src,int dst,int p,int qq,boolean imag,boolean right,boolean traceFix){
        int q=n*n; Rational[][] re=new Rational[q][q],im=new Rational[q][q];
        for(int i=0;i<q;i++){Arrays.fill(re[i],Rational.ZERO);Arrays.fill(im[i],Rational.ZERO);}
        stamp(re,n,p,qq,right,Rational.ONE);
        if(traceFix) stamp(re,n,0,0,false,Rational.of(-1));
        return imag?embedBlock(n,src,dst,im,re):embedBlock(n,src,dst,re,im);
    }
    private static void stamp(Rational[][] m,int n,int p,int qq,boolean right,Rational value){
        if(!right){for(int b=0;b<n;b++) m[p*n+b][qq*n+b]=m[p*n+b][qq*n+b].add(value);}
        else for(int a=0;a<n;a++) m[a*n+qq][a*n+p]=m[a*n+qq][a*n+p].add(value);
    }
    private static RationalMatrix embedBlock(int n,int src,int dst,Rational[][] re,Rational[][] im){
        int q=n*n,N=4*q; Rational[][] d=new Rational[N][N];
        for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<q;i++) for(int j=0;j<q;j++){
            Rational rv=re[i][j],iv=im[i][j]; if(rv.signum()==0&&iv.signum()==0) continue;
            int rd=dst*q,cd=src*q,ri=2*q+dst*q,ci=2*q+src*q;
            d[rd+i][cd+j]=rv; d[rd+i][ci+j]=iv.negate(); d[ri+i][cd+j]=iv; d[ri+i][ci+j]=rv;
        }
        return new RationalMatrix(d);
    }
    private static boolean firstOrderOnMatrixUnits(int n,RationalMatrix dirac,RationalMatrix real){
        int q=n*n,h=2*q,N=2*h; RationalMatrix inverseJ=real.scale(Rational.of(-1));
        List<RationalMatrix> left=new ArrayList<RationalMatrix>();
        for(int im=0;im<2;im++) for(int a=0;a<n;a++) for(int b=0;b<n;b++){
            Rational[][] la=new Rational[N][N]; for(Rational[] row:la) Arrays.fill(row,Rational.ZERO);
            for(int copy=0;copy<2;copy++) for(int j=0;j<n;j++){
                int r=copy*q+a*n+j,c=copy*q+b*n+j;
                if(im==0){la[r][c]=Rational.ONE;la[h+r][h+c]=Rational.ONE;}
                else {la[r][h+c]=Rational.of(-1);la[h+r][c]=Rational.ONE;}
            }
            left.add(new RationalMatrix(la));
        }
        for(RationalMatrix a:left) for(RationalMatrix b:left){
            RationalMatrix right=real.multiply(b).multiply(inverseJ);
            RationalMatrix once=dirac.multiply(a).subtract(a.multiply(dirac));
            if(!once.multiply(right).subtract(right.multiply(once)).isZero()) return false;
        }
        return true;
    }
    public static FiniteDiracSpectralAction model(){return MODEL;}
