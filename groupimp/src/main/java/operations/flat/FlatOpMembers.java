package operations.flat;

public class FlatOpMembers {
    protected String identifier;
    protected Object algebraRef;
    
    public FlatOpMembers() {}
    
    public FlatOpMembers(String identifier) {
        this.identifier = identifier;
    }
    
    public void setIdentifier(String id) {
        this.identifier = id;
    }
    
    public String getIdentifier() {
        return identifier;
    }
    
    public void setAlgebra(Object algebra) {
        this.algebraRef = algebra;
    }
    
    public Object getAlgebra() {
        return algebraRef;
    }
}
