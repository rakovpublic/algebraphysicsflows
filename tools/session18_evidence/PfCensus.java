import java.util.*; import java.util.concurrent.*; import java.util.concurrent.atomic.*;
/** Task214: exact census of Pf(C - C^T) over all N! permutations (2D orders, positions fixed, values permuted).
 *  Pf is computed modulo the prime p=2147483629 by skew Schur elimination and lifted to (-p/2,p/2).
 *  Exactness: |Pf|^2=|det| <= prod ||row_i|| <= (N-1)^{N/2} (Hadamard), so |Pf| <= (N-1)^{N/4} < p/2 for N <= 40. */
public class PfCensus {
  static final long P=2147483629L;
  static long inv(long a){ long r=1,b=((a%P)+P)%P,e=P-2; while(e>0){ if((e&1)==1) r=r*b%P; b=b*b%P; e>>=1;} return r; }
  static long pf(long[][] A,int n){
    long pf=1;
    for(int k=0;k<n;k+=2){
      int j=-1; for(int c=k+1;c<n;c++) if(A[k][c]!=0){ j=c; break; }
      if(j<0) return 0;
      if(j!=k+1){ long[] t=A[j]; A[j]=A[k+1]; A[k+1]=t; for(int r=0;r<n;r++){ long x=A[r][j]; A[r][j]=A[r][k+1]; A[r][k+1]=x; } pf=(P-pf)%P; }
      long a=A[k][k+1]; pf=pf*a%P; long ai=inv(a);
      for(int i=k+2;i<n;i++){ long x1=A[k+1][i], x0=A[k][i]; if(x1==0 && x0==0) continue;
        for(int jj=k+2;jj<n;jj++){ long v=(x1*A[k][jj]-x0*A[k+1][jj])%P; if(v!=0){ v=v*ai%P; A[i][jj]=((A[i][jj]+v)%P+P)%P; } } }
    }
    return pf;
  }
  public static void main(String[] args) throws Exception {
    final int N=Integer.parseInt(args[0]);
    ExecutorService ex=Executors.newFixedThreadPool(Integer.parseInt(args.length>1?args[1]:"8"));
    List<Future<Map<Long,Long>>> fs=new ArrayList<>();
    for(int first=0;first<N;first++){ final int f0=first;
      for(int second=0;second<N;second++){ if(second==first) continue; final int s0=second;
      fs.add(ex.submit(() -> { Map<Long,Long> cnt=new HashMap<>();
        int[] rest=new int[N-2]; int q=0; for(int v=0;v<N;v++) if(v!=f0 && v!=s0) rest[q++]=v;
        int[] p=new int[N]; long[][] A=new long[N][N];
        do { p[0]=f0; p[1]=s0; System.arraycopy(rest,0,p,2,N-2);
          for(int i=0;i<N;i++){ A[i][i]=0; for(int j=i+1;j<N;j++){ long c=p[i]<p[j]?1:0; A[i][j]=c; A[j][i]=c==0?0:P-1; } }
          long v=pf(A,N); long lift=v>P/2?v-P:v; cnt.merge(lift,1L,Long::sum);
        } while(nextPerm(rest));
        return cnt; })); } }
    Map<Long,Long> tot=new TreeMap<>(); for(Future<Map<Long,Long>> f:fs) for(Map.Entry<Long,Long> e:f.get().entrySet()) tot.merge(e.getKey(),e.getValue(),Long::sum);
    ex.shutdown(); long all=0,nz=0; for(Map.Entry<Long,Long> e:tot.entrySet()){ all+=e.getValue(); if(e.getKey()!=0) nz+=e.getValue(); }
    System.out.println("N="+N+" Pf value counts "+tot+" total="+all+" invertible="+nz);
  }
  static boolean nextPerm(int[] a){ int i=a.length-2; while(i>=0 && a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--){ t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
}
