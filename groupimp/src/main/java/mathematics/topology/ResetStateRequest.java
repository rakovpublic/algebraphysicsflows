package mathematics.topology;

import java.io.Serializable;
import mathematics.linear.*;
import java.util.*;

/** Pointwise reset with optional exact affine constraint-module transport data. */
public final class ResetStateRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class ConstraintModule implements Serializable {
        private static final long serialVersionUID=1L;
        public final RationalMatrix preGenerators,postGenerators,coefficients;
        public final RationalVector preConstants,postConstants;
        private final List<List<ResetMapDefinition.Polynomial>> polynomialCoefficients;
        public ConstraintModule(RationalMatrix a,RationalVector b,RationalMatrix c,RationalVector d,RationalMatrix t){
            if(a==null||b==null||c==null||d==null||t==null||a.rows()!=b.dimension()||c.rows()!=d.dimension()||t.rows()!=c.rows()||t.columns()!=a.rows())throw new IllegalArgumentException("matching affine module generators and coefficients required");
            preGenerators=a;preConstants=b;postGenerators=c;postConstants=d;coefficients=t;polynomialCoefficients=null;
        }
        private ConstraintModule(RationalMatrix a,RationalVector b,RationalMatrix c,RationalVector d,List<List<ResetMapDefinition.Polynomial>> t,boolean polynomialWitness){
            if(a==null||b==null||c==null||d==null||t==null||a.rows()!=b.dimension()||c.rows()!=d.dimension()||t.size()!=c.rows()||a.columns()>12||a.rows()>12||c.rows()>12)throw new IllegalArgumentException("bounded affine generators and supplied polynomial multiplier matrix required");int terms=0;List<List<ResetMapDefinition.Polynomial>> rows=new ArrayList<>();for(List<ResetMapDefinition.Polynomial> row:t){if(row==null||row.size()!=a.rows())throw new IllegalArgumentException("multiplier dimensions");List<ResetMapDefinition.Polynomial> values=new ArrayList<>();for(ResetMapDefinition.Polynomial p:row){if(p==null||p.variables!=a.columns()||p.degree()>7)throw new IllegalArgumentException("multiplier variable domain and degree cap7");terms+=p.terms().size();values.add(p);}rows.add(Collections.unmodifiableList(values));}if(terms>256)throw new IllegalArgumentException("total supplied multiplier term cap256");preGenerators=a;preConstants=b;postGenerators=c;postConstants=d;coefficients=null;polynomialCoefficients=Collections.unmodifiableList(rows);
        }
        public static ConstraintModule polynomial(RationalMatrix a,RationalVector b,RationalMatrix c,RationalVector d,List<List<ResetMapDefinition.Polynomial>> multipliers){return new ConstraintModule(a,b,c,d,multipliers,true);}
        public List<List<ResetMapDefinition.Polynomial>> polynomialCoefficients(){return polynomialCoefficients;}
        public boolean isValid(){try{if((coefficients==null)==(polynomialCoefficients==null))return false;return canonical().equals((polynomialCoefficients==null?new ConstraintModule(preGenerators,preConstants,postGenerators,postConstants,coefficients):polynomial(preGenerators,preConstants,postGenerators,postConstants,polynomialCoefficients)).canonical());}catch(RuntimeException e){return false;}}
        public String canonical(){String t=String.valueOf(coefficients);if(polynomialCoefficients!=null){StringBuilder s=new StringBuilder("POLYNOMIAL_MULTIPLIERS[");for(List<ResetMapDefinition.Polynomial> row:polynomialCoefficients){s.append('[');for(ResetMapDefinition.Polynomial p:row)s.append(ResetMapDefinition.text(p.canonical()));s.append(']');}t=s.append(']').toString();}return preGenerators+"="+preConstants+";post="+postGenerators+"="+postConstants+";T="+t;}
    }
    public final ResetDifferentialCertificate reset;
    public final RationalVector preState;
    public final ConstraintModule constraints;
    public ResetStateRequest(ResetDifferentialCertificate reset,RationalVector preState,ConstraintModule constraints){
        if(reset==null||!reset.hasRegisteredProducer())throw new IllegalArgumentException("actual registered reset differential producer required");
        if(constraints!=null&&!constraints.isValid())throw new IllegalArgumentException("valid exact constraint generators and coefficient witness required");
        if(reset.input.kind!=ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT){
            boolean linear=reset.input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP;
            boolean polynomial=reset.input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP;
            if(constraints!=null&&constraints.polynomialCoefficients()!=null&&!polynomial)throw new IllegalArgumentException("polynomial multiplier transport requires an addressed polynomial reset map");
            int n=linear||polynomial?reset.input.jacobian()[0].length:1,m=linear||polynomial?reset.input.jacobian().length:1;
            if(preState!=null&&preState.dimension()!=n||constraints!=null&&(constraints.preGenerators.columns()!=n||constraints.postGenerators.columns()!=m))throw new IllegalArgumentException("state/reset/constraint dimensions disagree");
            if(!linear&&!polynomial&&preState!=null&&!preState.get(0).equals(reset.input.point))throw new IllegalArgumentException("scalar state must match the actual differential certificate point");
            if(polynomial&&preState!=null){mathematics.numbers.Rational[] p=reset.input.spatialLeaf.point();for(int k=0;k<p.length;k++)if(!p[k].equals(preState.get(k)))throw new IllegalArgumentException("post-state computation must use the actual differential point");}
            if(polynomial&&constraints!=null&&(constraints.preGenerators.rows()>12||constraints.postGenerators.rows()>12))throw new IllegalArgumentException("polynomial constraint row cap12");
        }
        this.reset=reset;this.preState=preState;this.constraints=constraints;
    }
    public boolean isValid(){try{new ResetStateRequest(reset,preState,constraints);return true;}catch(RuntimeException e){return false;}}
    public String canonical(){return reset.identity.runId+";operation="+reset.identity.operationId+";hash="+reset.identity.outputHash+";pre="+preState+";constraints="+(constraints==null?"ABSENT":constraints.canonical());}
}
