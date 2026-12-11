package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Symmetric suspended L-infinity presentation: degree-one l_k on S^k(W), k<=3, dim W<=4. */
public final class BoundedLInfinity implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[] degrees;
    private final List<RationalTensor> operations;
    public BoundedLInfinity(int[] degrees,List<RationalTensor> operations) {
        BoundedAInfinity shape=new BoundedAInfinity(degrees,operations); this.degrees=degrees.clone();this.operations=shape.operations();
        int d=dimension();
        for(int k=2;k<=maximumArity();k++)for(int index=0;index<power(d,k);index++) {int[] tuple=decode(index,k,d);for(int j=0;j+1<k;j++) {int[] swapped=tuple.clone();swapped[j]=tuple[j+1];swapped[j+1]=tuple[j];int sign=((degrees[tuple[j]]*degrees[tuple[j+1]])&1)==0?1:-1;for(int out=0;out<d;out++)if(!entry(k,out,tuple).equals(entry(k,out,swapped).multiply(Rational.of(sign))))throw MathFailure.invalid("Suspended L-infinity maps must be graded symmetric");}}
    }
    public int dimension(){return degrees.length;}
    public int maximumArity(){return operations.size();}
    public int[] degrees(){return degrees.clone();}
    public List<RationalTensor> operations(){return operations;}
    private static int power(int d,int n){int p=1;for(int i=0;i<n;i++)p*=d;return p;}
    private static int[] decode(int index,int n,int d){int[] v=new int[n];for(int i=n-1;i>=0;i--){v[i]=index%d;index/=d;}return v;}
    private Rational entry(int k,int out,int[] in){int[] v=new int[k+1];v[0]=out;System.arraycopy(in,0,v,1,k);return operations.get(k-1).get(v);}
    /** Every unshuffle composition through arity 2K-1; all higher l_k are explicitly zero. */
    public boolean verify(){
        int d=dimension(),K=maximumArity();
        for(int n=1;n<=2*K-1;n++)for(int index=0;index<power(d,n);index++) {
            int[] tuple=decode(index,n,d);
            for(int out=0;out<d;out++) {Rational sum=Rational.ZERO;
                for(int k=1;k<=K;k++){int outer=n-k+1;if(outer<1||outer>K)continue;
                    for(int mask=0;mask<(1<<n);mask++)if(Integer.bitCount(mask)==k){int[] selected=new int[k],rest=new int[n-k];int a=0,b=0,parity=0;
                        for(int i=0;i<n;i++)if((mask&(1<<i))!=0){selected[a++]=tuple[i];for(int j=0;j<i;j++)if((mask&(1<<j))==0)parity+=degrees[tuple[i]]*degrees[tuple[j]];}else rest[b++]=tuple[i];
                        for(int middle=0;middle<d;middle++){int[] args=new int[outer];args[0]=middle;System.arraycopy(rest,0,args,1,rest.length);sum=sum.add(entry(k,middle,selected).multiply(entry(outer,out,args)).multiply(Rational.of((parity&1)==0?1:-1)));}
                    }
                }if(sum.signum()!=0)return false;
            }
        }return true;
    }
    public RationalVector evaluate(int k,List<RationalVector> arguments){
        if(k<1||k>maximumArity()||arguments.size()!=k)throw MathFailure.undefined("Higher-map arity mismatch");for(RationalVector v:arguments)if(v.dimension()!=dimension())throw MathFailure.undefined("Higher-map vector dimension mismatch");
        Rational[] out=FiniteAssociativeElement.zeros(dimension());for(int index=0;index<power(dimension(),k);index++){int[] tuple=decode(index,k,dimension());Rational c=Rational.ONE;for(int i=0;i<k;i++)c=c.multiply(arguments.get(i).get(tuple[i]));for(int o=0;o<dimension();o++)out[o]=out[o].add(c.multiply(entry(k,o,tuple)));}return new RationalVector(out);
    }
    private void degreeZero(RationalVector w){if(w.dimension()!=dimension())throw MathFailure.undefined("MC vector dimension mismatch");for(int i=0;i<dimension();i++)if(w.get(i).signum()!=0&&degrees[i]!=0)throw MathFailure.undefined("Suspended MC elements have degree zero");}
    private static Rational factorial(int n){Rational p=Rational.ONE;for(int i=2;i<=n;i++)p=p.multiply(Rational.of(i));return p;}
    public RationalVector maurerCartanResidual(RationalVector w){degreeZero(w);RationalVector out=new RationalVector(FiniteAssociativeElement.zeros(dimension()));for(int k=1;k<=maximumArity();k++)out=out.add(evaluate(k,Collections.nCopies(k,w)).scale(Rational.ONE.divide(factorial(k))));return out;}
    public BoundedLInfinity twist(RationalVector w){
        degreeZero(w);if(!verify()||!maurerCartanResidual(w).equals(new RationalVector(FiniteAssociativeElement.zeros(dimension()))))throw MathFailure.undefined("Uncurved twisting requires valid identities and a Maurer-Cartan element");
        int d=dimension();List<RationalTensor> maps=new ArrayList<>();
        for(int n=1;n<=maximumArity();n++){int[] shape=new int[n+1];Arrays.fill(shape,d);Rational[] data=FiniteAssociativeElement.zeros(power(d,n+1));
            for(int index=0;index<power(d,n);index++){int[] tuple=decode(index,n,d);RationalVector value=new RationalVector(FiniteAssociativeElement.zeros(d));
                for(int r=0;n+r<=maximumArity();r++){List<RationalVector> args=new ArrayList<>(Collections.nCopies(r,w));for(int a:tuple){Rational[] e=FiniteAssociativeElement.zeros(d);e[a]=Rational.ONE;args.add(new RationalVector(e));}value=value.add(evaluate(n+r,args).scale(Rational.ONE.divide(factorial(r))));}
                for(int o=0;o<d;o++)data[o*power(d,n)+index]=value.get(o);
            }maps.add(new RationalTensor(shape,data));
        }BoundedLInfinity result=new BoundedLInfinity(degrees,maps);if(!result.verify())throw new IllegalStateException("MC twisting failed a complete bounded L-infinity identity");return result;
    }
    public static BoundedLInfinity fromAInfinity(BoundedAInfinity a){
        if(!a.verify())throw MathFailure.undefined("Symmetrization requires a validated A-infinity algebra");int d=a.dimension();List<RationalTensor> maps=new ArrayList<>();int[] degrees=a.degrees();
        for(int k=1;k<=a.maximumArity();k++){int[] shape=new int[k+1];Arrays.fill(shape,d);Rational[] data=FiniteAssociativeElement.zeros(power(d,k+1));
            for(int index=0;index<power(d,k);index++){int[] in=decode(index,k,d);List<int[]> perms=new ArrayList<>();permutations(new int[k],new boolean[k],0,perms);
                for(int[] p:perms){int parity=0;for(int i=0;i<k;i++)for(int j=i+1;j<k;j++)if(p[i]>p[j])parity+=degrees[in[p[i]]]*degrees[in[p[j]]];int[] args=new int[k+1];for(int i=0;i<k;i++)args[i+1]=in[p[i]];
                    for(int out=0;out<d;out++){args[0]=out;data[out*power(d,k)+index]=data[out*power(d,k)+index].add(a.operations().get(k-1).get(args).multiply(Rational.of((parity&1)==0?1:-1)));}
                }
            }maps.add(new RationalTensor(shape,data));
        }BoundedLInfinity result=new BoundedLInfinity(degrees,maps);if(!result.verify())throw new IllegalStateException("A-infinity symmetrization identity failed");return result;
    }
    private static void permutations(int[] p,boolean[] used,int at,List<int[]> out){if(at==p.length){out.add(p.clone());return;}for(int i=0;i<p.length;i++)if(!used[i]){used[i]=true;p[at]=i;permutations(p,used,at+1,out);used[i]=false;}}
    public boolean strictEndomorphism(RationalMatrix f){
        if(f.rows()!=dimension()||f.columns()!=dimension())throw MathFailure.undefined("Strict L-infinity map dimension mismatch");if(!verify())return false;
        int d=dimension();for(int i=0;i<d;i++)for(int j=0;j<d;j++)if(f.get(i,j).signum()!=0&&degrees[i]!=degrees[j])return false;
        for(int k=1;k<=maximumArity();k++)for(int index=0;index<power(d,k);index++){int[] tuple=decode(index,k,d);List<RationalVector> basis=new ArrayList<>(),images=new ArrayList<>();for(int a:tuple){Rational[] e=FiniteAssociativeElement.zeros(d);e[a]=Rational.ONE;RationalVector v=new RationalVector(e);basis.add(v);images.add(f.multiply(v));}if(!f.multiply(evaluate(k,basis)).equals(evaluate(k,images)))return false;}return true;
    }
    @Override public String toString(){return "BoundedLInfinity(degrees="+Arrays.toString(degrees)+",maps="+operations+")";}
}
