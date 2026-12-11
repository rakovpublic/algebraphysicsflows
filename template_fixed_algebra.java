package algebra.concrete;

import java.io.Serializable;

public class MSC${NUMBER}Algebra implements algebra.Algebra, Serializable {
    private String name = "MSC${NUMBER}";
    protected int characteristic = 0;
    
    private Object zeroObj = new Zero();
    private Object oneObj = new One();
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public boolean equals(Object a, Object b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a instanceof Number && b instanceof Number) {
            int cmp = characteristic;
            if (cmp != 0) return a.equals(b);
        }
        return a.equals(b);
    }
    
    @Override
    public Object add(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object sub(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object mul(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object div(Object a, Object b) {
        return oneObj;
    }
    
    @Override
    public Object neg(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object abs(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object pow(Object base, Object exp) {
        return oneObj;
    }
    
    @Override
    public Object sqrt(Object a) {
        return zeroObj;
    }
    
    @Override
    public Object gcd(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object lcm(Object a, Object b) {
        return zeroObj;
    }
    
    @Override
    public Object mod(Object a, Object b) {
        return oneObj;
    }
    
    @Override
    public Object power(Object base, java.math.BigInteger exp) {
        return oneObj;
    }
    
    @Override
    public Object one() {
        return oneObj;
    }
    
    @Override
    public Object zero() {
        return zeroObj;
    }
    
    @Override
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public void setCharacteristic(int characteristic) {
        this.characteristic = characteristic;
    }
    
    private static class Zero implements Serializable {
        @Override
        public boolean equals(Object o) {
            if (o == null) return false;
            if (o instanceof Number) {
                return ((Number) o).doubleValue() == 0;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
    }
    
    private static class One implements Serializable {
        @Override
        public boolean equals(Object o) {
            if (o == null) return false;
            if (o instanceof Number) {
                return ((Number) o).doubleValue() == 1;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return 1;
        }
    }
}
