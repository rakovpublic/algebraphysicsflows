package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Does the perturbative fermion trace test distinguish the actual endpoint phase cuts? */
public final class Session131A1PhaseTraceAudit {
    private Session131A1PhaseTraceAudit() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1EndpointPhases.Result parent;
        public final int linearChecks,cubicChecks;
        public final RationalComplex scalarLinearControl,scalarCubicControl;
        public final String scope="ACTUAL_S89_COMPLEX_FERMION_TRACE_POLYNOMIAL_ONLY; not quotient torsion, global anomaly, or physical phase selection";
        private Result(Session131A1EndpointPhases.Result p){
            parent=p;
            var rs=p.rays();
            int n=rs.size(),ct=0;
            var anti=new RationalComplex[n][n][][];
            for(int j=0;j<n;j++)for(int k=j;k<n;k++)
                anti[j][k]=Qi.add(Qi.mul(rs.get(j),rs.get(k)),Qi.mul(rs.get(k),rs.get(j)));
            for(int i=0;i<n;i++){
                need(Qi.isZero(Qi.trace(rs.get(i))),"linear mixed-gravitational trace on actual ray algebra");
                for(int j=i;j<n;j++)for(int k=j;k<n;k++){
                    need(Qi.isZero(traceProduct(rs.get(i),anti[j][k])),"cubic polarized trace on actual ray algebra, including all mixed phases");
                    ct++;
                }
            }
            linearChecks=n;cubicChecks=ct;
            var extra=Qi.scale(Qi.identity(rs.get(0).length),Qi.I);
            scalarLinearControl=Qi.trace(extra);
            scalarCubicControl=traceProduct(extra,Qi.mul(extra,extra));
            need(!Qi.isZero(scalarLinearControl)&&!Qi.isZero(scalarCubicControl),"external scalar-generator negative control");
        }
        public boolean valid(){return parent.valid();}
    }
    private static RationalComplex traceProduct(RationalComplex[][] a,RationalComplex[][] b){
        var z=Qi.ZERO;
        for(int i=0;i<a.length;i++)for(int j=0;j<a.length;j++)
            if(!Qi.isZero(a[i][j])&&!Qi.isZero(b[j][i]))z=z.add(a[i][j].multiply(b[j][i]));
        return z;
    }
    public static Result construct(Session131A1EndpointPhases.Result p){
        need(p!=null&&p.valid(),"actual A1 ray stabilizer and endpoint phase parent");
        return new Result(p);
    }
}
