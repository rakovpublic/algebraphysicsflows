package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Exact first and second simultaneous weight/operator derivatives of the finite n=1 action.
 * x_i(t)=x_i+t*v_i, w_i(t)=w_i+t*dw_i; the two-argument constructor fixes weights.
 * Restricted to strictly indefinite operators and nonzero spectral discriminants
 * on every positive-weight pair. Zero weights must have zero weight tangent.
 * The explicit rightHanded factory instead certifies one-sided affine germs at
 * zero weights and spectral/rank boundaries. Existing constructors are unchanged.
 * These are local jets, not a vacuum or full minimizing-measure EL solver.
 */
public final class CFSCausalActionVariation implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteCausalFermionSystem system;
    private final List<RationalMatrix> directions;
    private final List<Rational> weightDirections;
    private final boolean rightHanded;
    public CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions) {
        this(system,directions,Collections.nCopies(system.size(),Rational.ZERO));
    }
    /** Simultaneous straight-line weight and symmetric-operator variation. */
    public CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions,
            List<Rational> weightDirections) {
        this(system,directions,weightDirections,false);
    }
    private CFSCausalActionVariation(FiniteCausalFermionSystem system,List<RationalMatrix> directions,
            List<Rational> weightDirections,boolean rightHanded) {
        this.system=Objects.requireNonNull(system);
        this.rightHanded=rightHanded;
        if(weightDirections.size()!=system.size()) throw MathFailure.invalid("One weight direction per atom required");
        List<Rational> dw=new ArrayList<>();
        for(int i=0;i<system.size();i++) {
            Rational value=Objects.requireNonNull(weightDirections.get(i));
            if(!rightHanded && system.weight(i).signum()==0 && value.signum()!=0)
                throw MathFailure.undefined("Two-sided weight variation at a zero atom is not certified");
            dw.add(value);
        }
        this.weightDirections=Collections.unmodifiableList(dw);
        if(directions.size()!=system.size()) throw MathFailure.invalid("One tangent per support operator required");
        List<RationalMatrix> copy=new ArrayList<>();
        for(int i=0;i<system.size();i++) {
            RationalMatrix v=Objects.requireNonNull(directions.get(i));
            if(v.rows()!=2 || v.columns()!=2 || !v.equals(v.transpose()))
                throw MathFailure.invalid("Tangents must be symmetric 2 by 2 matrices");
            if(!rightHanded && system.operator(i).determinant().signum()>=0)
                throw MathFailure.undefined("Strictly indefinite support required for an open admissible neighborhood");
            copy.add(v);
        }
        this.directions=Collections.unmodifiableList(copy);
        if(rightHanded) validateRightDomain();
    }
    /** Coefficients of det(x+t*v), in ascending order. */
    private static Rational[] determinantJet(RationalMatrix x,RationalMatrix v) {
        return new Rational[]{x.determinant(),
                x.get(0,0).multiply(v.get(1,1)).add(v.get(0,0).multiply(x.get(1,1)))
                .subtract(x.get(0,1).multiply(v.get(1,0))).subtract(v.get(0,1).multiply(x.get(1,0))),
                v.determinant()};
    }
    /** Coefficients through t^2 of either S(t) or the corrected B(t). */
    private Rational[] jet(boolean boundedness) {
        if(rightHanded) {
            RationalMatrix p=rightFunctionalPolynomials(); int row=boundedness?1:0;
            return new Rational[]{p.get(row,0),p.get(row,1),p.get(row,2)};
        }
        Rational[] result={Rational.ZERO,Rational.ZERO,Rational.ZERO};
        for(int i=0;i<system.size();i++) for(int j=0;j<system.size();j++) {
            Rational w=system.weight(i).multiply(system.weight(j));
            if(w.signum()==0) continue;
            RationalMatrix x=system.operator(i),y=system.operator(j),u=directions.get(i),v=directions.get(j);
            Rational t0=x.multiply(y).trace(),t1=u.multiply(y).add(x.multiply(v)).trace(),t2=u.multiply(v).trace();
            Rational[] dx=determinantJet(x,u),dy=determinantJet(y,v);
            Rational d0=dx[0].multiply(dy[0]);
            Rational d1=dx[0].multiply(dy[1]).add(dx[1].multiply(dy[0]));
            Rational d2=dx[0].multiply(dy[2]).add(dx[1].multiply(dy[1])).add(dx[2].multiply(dy[0]));
            Rational delta0=t0.pow(2).subtract(d0.multiply(Rational.of(4)));
            if(delta0.signum()==0) throw MathFailure.undefined("Spectral branch boundary: no smooth-branch derivative certificate");
            Rational[] f=new Rational[3];
            Rational[] ts={t0.pow(2),t0.multiply(t1).multiply(Rational.of(2)),
                    t1.pow(2).add(t0.multiply(t2).multiply(Rational.of(2)))};
            Rational[] ds={d0,d1,d2};
            for(int k=0;k<3;k++) {
                if(boundedness) f[k]=delta0.signum()<0?ds[k].multiply(Rational.of(4)):ts[k];
                else f[k]=delta0.signum()<0?Rational.ZERO:
                        ts[k].subtract(ds[k].multiply(Rational.of(4))).divide(Rational.of(2));
            }
            Rational w1=weightDirections.get(i).multiply(system.weight(j))
                    .add(system.weight(i).multiply(weightDirections.get(j)));
            Rational w2=weightDirections.get(i).multiply(weightDirections.get(j));
            result[0]=result[0].add(w.multiply(f[0]));
            result[1]=result[1].add(w.multiply(f[1])).add(w1.multiply(f[0]));
            result[2]=result[2].add(w.multiply(f[2])).add(w1.multiply(f[1])).add(w2.multiply(f[0]));
        }
        Rational expected=boundedness?system.boundednessFunctional():system.action();
        if(!result[0].equals(expected)) throw new IllegalStateException("Spectral jet disagrees with native functional");
        return result;
    }
    /** Explicit right affine germ; existing constructors retain their two-sided domain. */
    public static CFSCausalActionVariation rightHanded(FiniteCausalFermionSystem system,
            List<RationalMatrix> directions,List<Rational> weightDirections) {
        return new CFSCausalActionVariation(system,directions,weightDirections,true);
    }
    private void requireRightHanded() {
        if(!rightHanded) throw MathFailure.undefined("This query requires the explicit right-handed constructor");
    }
    private static mathematics.calculus.Polynomial determinantPolynomial(RationalMatrix x,RationalMatrix u) {
        return new mathematics.calculus.Polynomial(determinantJet(x,u));
    }
    /** Sign on a punctured right neighborhood, including the identically zero case. */
    private static int rightSign(mathematics.calculus.Polynomial p) {
        for(int k=0;k<=p.degree();k++) if(p.coefficient(k).signum()!=0) return p.coefficient(k).signum();
        return 0;
    }
    private void validateRightDomain() {
        for(int i=0;i<system.size();i++) {
            if(rightSign(new mathematics.calculus.Polynomial(system.weight(i),weightDirections.get(i)))<0)
                throw MathFailure.undefined("Weight becomes negative to the right of zero");
            if(rightSign(determinantPolynomial(system.operator(i),directions.get(i)))>0)
                throw MathFailure.undefined("Affine operator germ violates spin dimension to the right");
        }
    }
    private mathematics.calculus.Polynomial discriminant(int i,int j) {
        RationalMatrix x=system.operator(i),y=system.operator(j),u=directions.get(i),v=directions.get(j);
        mathematics.calculus.Polynomial trace=new mathematics.calculus.Polynomial(
                x.multiply(y).trace(),u.multiply(y).add(x.multiply(v)).trace(),u.multiply(v).trace());
        return trace.multiply(trace).subtract(determinantPolynomial(x,u).multiply(determinantPolynomial(y,v)).scale(Rational.of(4)));
    }
    /** Rows S,B,V,Trace, coefficients t^0 through t^6. A local RIGHT germ only. */
    public RationalMatrix rightFunctionalPolynomials() {
        requireRightHanded();
        mathematics.calculus.Polynomial s=mathematics.calculus.Polynomial.ZERO,b=s,volume=s,trace=s;
        for(int i=0;i<system.size();i++) {
            mathematics.calculus.Polynomial wi=new mathematics.calculus.Polynomial(system.weight(i),weightDirections.get(i));
            volume=volume.add(wi);
            trace=trace.add(wi.multiply(new mathematics.calculus.Polynomial(system.operator(i).trace(),directions.get(i).trace())));
            for(int j=0;j<system.size();j++) {
                mathematics.calculus.Polynomial delta=discriminant(i,j);
                mathematics.calculus.Polynomial fourDet=determinantPolynomial(system.operator(i),directions.get(i))
                        .multiply(determinantPolynomial(system.operator(j),directions.get(j))).scale(Rational.of(4));
                mathematics.calculus.Polynomial weight=wi.multiply(new mathematics.calculus.Polynomial(system.weight(j),weightDirections.get(j)));
                boolean positive=rightSign(delta)>0;
                if(positive) s=s.add(weight.multiply(delta).scale(Rational.of(1,2)));
                b=b.add(weight.multiply(positive?fourDet.add(delta):fourDet));
            }
        }
        if(!s.coefficient(0).equals(system.action()) || !b.coefficient(0).equals(system.boundednessFunctional()))
            throw new IllegalStateException("Right germ disagrees with native functionals at zero");
        mathematics.calculus.Polynomial[] ps={s,b,volume,trace}; Rational[][] rows=new Rational[4][7];
        for(int i=0;i<4;i++) for(int k=0;k<7;k++) rows[i][k]=ps[i].coefficient(k);
        return new RationalMatrix(rows);
    }
    private static Rational signRadius(mathematics.calculus.Polynomial p) {
        int k=0; while(k<=p.degree() && p.coefficient(k).signum()==0) k++;
        if(k>p.degree()) return Rational.ONE;
        Rational tail=Rational.ZERO;
        for(int j=k+1;j<=p.degree();j++) tail=tail.add(p.coefficient(j).signum()<0?p.coefficient(j).negate():p.coefficient(j));
        if(tail.signum()==0) return Rational.ONE;
        Rational lead=p.coefficient(k).signum()<0?p.coefficient(k).negate():p.coefficient(k);
        Rational radius=lead.divide(tail.multiply(Rational.of(2)));
        return radius.compareTo(Rational.ONE)<0?radius:Rational.ONE;
    }
    /** Conservative rational radius for spin, weights and spectral branches,
     * INCLUDING the endpoint; not for volume/trace/boundedness feasibility. */
    public Rational rightAdmissibleRadius() {
        requireRightHanded(); Rational radius=Rational.ONE;
        for(int i=0;i<system.size();i++) {
            List<mathematics.calculus.Polynomial> ps=new ArrayList<>();
            ps.add(new mathematics.calculus.Polynomial(system.weight(i),weightDirections.get(i)));
            ps.add(determinantPolynomial(system.operator(i),directions.get(i)));
            for(int j=0;j<system.size();j++) ps.add(discriminant(i,j));
            for(mathematics.calculus.Polynomial p:ps) {
                Rational r=signRadius(p); if(r.compareTo(radius)<0) radius=r;
            }
        }
        return radius;
    }
    /** Exact local feasibility of THIS affine germ, not all curved feasible paths.
     * All coefficients are checked; first-order tangent conditions are insufficient. */
    public boolean rightConstraintFeasible(Rational upperBound) {
        requireRightHanded(); Objects.requireNonNull(upperBound);
        RationalMatrix rows=rightFunctionalPolynomials();
        if(upperBound.compareTo(rows.get(1,0))<0) return false;
        for(int k=1;k<7;k++) if(rows.get(2,k).signum()!=0 || rows.get(3,k).signum()!=0) return false;
        Rational[] b=new Rational[7]; for(int k=0;k<7;k++) b[k]=rows.get(1,k);
        b[0]=b[0].subtract(upperBound);
        return rightSign(new mathematics.calculus.Polynomial(b))<=0;
    }
    public Rational firstDerivative() { return jet(false)[1]; }
    public Rational secondDerivative() { return jet(false)[2].multiply(Rational.of(2)); }
    public Rational boundednessFirstDerivative() { return jet(true)[1]; }
    public Rational boundednessSecondDerivative() { return jet(true)[2].multiply(Rational.of(2)); }
    public Rational volumeFirstDerivative() {
        Rational result=Rational.ZERO; for(Rational value:weightDirections) result=result.add(value); return result;
    }
    public Rational traceFirstDerivative() {
        Rational result=Rational.ZERO;
        for(int i=0;i<system.size();i++) result=result.add(weightDirections.get(i).multiply(system.operator(i).trace()))
                .add(system.weight(i).multiply(directions.get(i).trace()));
        return result;
    }
    public Rational traceSecondDerivative() {
        Rational result=Rational.ZERO;
        for(int i=0;i<system.size();i++) result=result.add(weightDirections.get(i).multiply(directions.get(i).trace()));
        return result.multiply(Rational.of(2));
    }
}
