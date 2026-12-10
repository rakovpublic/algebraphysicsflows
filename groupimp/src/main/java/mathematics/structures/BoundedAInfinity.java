package mathematics.structures;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Uncurved A-infinity algebra in suspended convention: each b_k:W^k->W has degree +1; k<=3, dim W<=4. */
public final class BoundedAInfinity implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[] degrees;
    private final List<RationalTensor> operations;
    public BoundedAInfinity(int[] degrees,List<RationalTensor> operations) {
        if(degrees.length<1||degrees.length>4||operations.isEmpty()||operations.size()>3)
            throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"A-infinity supports 1..4 basis vectors, arity 1..3");
        this.degrees=degrees.clone(); List<RationalTensor> copy=new ArrayList<>();
        for(int d:degrees) if(d<-16||d>16) throw MathFailure.invalid("Suspended basis degrees must be -16..16");
        for(int k=1;k<=operations.size();k++) {
            RationalTensor t=Objects.requireNonNull(operations.get(k-1));
            if(t.order()!=k+1) throw MathFailure.invalid("b_k tensor shape is [output,input1,...,inputk]");
            for(int size:t.shape()) if(size!=degrees.length) throw MathFailure.invalid("Higher operation shape mismatch");
            for(int input=0;input<power(degrees.length,k);input++) {
                int[] tuple=decode(input,k,degrees.length); int total=1; for(int v:tuple) total+=degrees[v];
                for(int out=0;out<degrees.length;out++) if(entry(t,out,tuple).signum()!=0&&degrees[out]!=total)
                    throw MathFailure.invalid("b_k is not of suspended degree +1");
            }
            copy.add(t);
        }
        this.operations=Collections.unmodifiableList(copy);
    }
    public int dimension() { return degrees.length; }
    public int[] degrees() { return degrees.clone(); }
    public int maximumArity() { return operations.size(); }
    public List<RationalTensor> operations() { return operations; }
    private static int power(int d,int k) { int n=1; for(int j=0;j<k;j++) n*=d; return n; }
    private static int[] decode(int index,int n,int d) { int[] tuple=new int[n]; for(int j=n-1;j>=0;j--) { tuple[j]=index%d; index/=d; } return tuple; }
    private static Rational entry(RationalTensor t,int out,int[] input) { int[] indices=new int[input.length+1]; indices[0]=out; System.arraycopy(input,0,indices,1,input.length); return t.get(indices); }
    private Rational entry(int arity,int out,int[] input) { return arity<1||arity>maximumArity()?Rational.ZERO:entry(operations.get(arity-1),out,input); }
    /** Full b^2=0 check for all possible nonzero compositions, n<=2K-1. Missing higher operations are zero, not unknown. */
    public boolean verify() {
        int d=dimension(),K=maximumArity();
        for(int n=1;n<=2*K-1;n++) for(int index=0;index<power(d,n);index++) {
            int[] inputs=decode(index,n,d);
            for(int out=0;out<d;out++) {
                Rational sum=Rational.ZERO;
                for(int inner=1;inner<=K;inner++) {
                    int outer=n-inner+1; if(outer<1||outer>K) continue;
                    int prefix=0;
                    for(int start=0;start+inner<=n;start++) {
                        int[] in=Arrays.copyOfRange(inputs,start,start+inner);
                        for(int middle=0;middle<d;middle++) {
                            int[] args=new int[outer]; System.arraycopy(inputs,0,args,0,start); args[start]=middle;
                            System.arraycopy(inputs,start+inner,args,start+1,n-start-inner);
                            sum=sum.add(entry(inner,middle,in).multiply(entry(outer,out,args)).multiply(Rational.of((prefix&1)==0?1:-1)));
                        }
                        prefix+=degrees[inputs[start]];
                    }
                }
                if(sum.signum()!=0) return false;
            }
        }
        return true;
    }
    public RationalVector maurerCartanResidual(RationalVector w) {
        if(w.dimension()!=dimension()) throw MathFailure.undefined("Maurer-Cartan vector dimension mismatch");
        for(int i=0;i<dimension();i++) if(w.get(i).signum()!=0&&degrees[i]!=0) throw MathFailure.undefined("Suspended Maurer-Cartan element must have degree zero");
        Rational[] out=new Rational[dimension()]; Arrays.fill(out,Rational.ZERO);
        for(int k=1;k<=maximumArity();k++) for(int index=0;index<power(dimension(),k);index++) {
            int[] inputs=decode(index,k,dimension()); Rational c=Rational.ONE; for(int i:inputs) c=c.multiply(w.get(i));
            for(int i=0;i<dimension();i++) out[i]=out[i].add(c.multiply(entry(k,i,inputs)));
        }
        return new RationalVector(out);
    }
    /** Supplied strict morphism F of degree zero: F b_k = b'_k F^tensor k. */
    public boolean strictEndomorphism(RationalMatrix f) {
        if(!verify()) return false;
        int d=dimension(); if(f.rows()!=d||f.columns()!=d) throw MathFailure.undefined("Strict endomorphism shape mismatch");
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(f.get(i,j).signum()!=0&&degrees[i]!=degrees[j]) return false;
        for(int k=1;k<=maximumArity();k++) for(int index=0;index<power(d,k);index++) {
            int[] inputs=decode(index,k,d);
            for(int out=0;out<d;out++) {
                Rational left=Rational.ZERO,right=Rational.ZERO;
                for(int j=0;j<d;j++) left=left.add(f.get(out,j).multiply(entry(k,j,inputs)));
                for(int index2=0;index2<power(d,k);index2++) {
                    int[] tuple=decode(index2,k,d); Rational c=entry(k,out,tuple);
                    for(int j=0;j<k;j++) c=c.multiply(f.get(tuple[j],inputs[j])); right=right.add(c);
                }
                if(!left.equals(right)) return false;
            }
        }
        return true;
    }
    public RationalVector evaluate(int k,List<RationalVector> arguments) {
        if(k<1||k>maximumArity()||arguments.size()!=k) throw MathFailure.undefined("A-infinity operation arity mismatch");
        for(RationalVector v:arguments) if(v.dimension()!=dimension()) throw MathFailure.undefined("A-infinity argument dimension mismatch");
        Rational[] out=new Rational[dimension()]; Arrays.fill(out,Rational.ZERO);
        for(int index=0;index<power(dimension(),k);index++) { int[] in=decode(index,k,dimension()); Rational c=Rational.ONE; for(int j=0;j<k;j++) c=c.multiply(arguments.get(j).get(in[j])); for(int o=0;o<dimension();o++) out[o]=out[o].add(c.multiply(entry(k,o,in))); }
        return new RationalVector(out);
    }
    /** Insert a suspended degree-zero MC element in all gaps; higher operations remain explicitly zero. */
    public BoundedAInfinity twist(RationalVector w) {
        RationalVector residual=maurerCartanResidual(w); if(!verify()||!residual.equals(new RationalVector(FiniteAssociativeElement.zeros(dimension())))) throw MathFailure.undefined("A-infinity twisting requires valid identities and MC residual zero");
        int d=dimension(); List<RationalTensor> maps=new ArrayList<>();
        for(int n=1;n<=maximumArity();n++) { int[] shape=new int[n+1]; Arrays.fill(shape,d); Rational[] data=FiniteAssociativeElement.zeros(power(d,n+1));
            for(int index=0;index<power(d,n);index++) { int[] tuple=decode(index,n,d); RationalVector value=new RationalVector(FiniteAssociativeElement.zeros(d));
                for(int k=n;k<=maximumArity();k++) for(int mask=0;mask<(1<<k);mask++) if(Integer.bitCount(mask)==n) { List<RationalVector> args=new ArrayList<>(); int next=0;
                    for(int j=0;j<k;j++) if((mask&(1<<j))==0) args.add(w); else { Rational[] e=FiniteAssociativeElement.zeros(d); e[tuple[next++]]=Rational.ONE; args.add(new RationalVector(e)); }
                    value=value.add(evaluate(k,args));
                } for(int o=0;o<d;o++) data[o*power(d,n)+index]=value.get(o);
            } maps.add(new RationalTensor(shape,data));
        } BoundedAInfinity result=new BoundedAInfinity(degrees,maps); if(!result.verify()) throw new IllegalStateException("MC twisting failed bounded Stasheff identities"); return result;
    }
    @Override public String toString() { return "BoundedAInfinity(suspendedDegrees="+Arrays.toString(degrees)+",b="+operations+")"; }
}
