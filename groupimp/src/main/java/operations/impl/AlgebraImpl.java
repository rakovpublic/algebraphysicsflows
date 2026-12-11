package operations.impl;

import operations.Algebra;

public class AlgebraImpl extends Algebra {
    public AlgebraImpl() {
        super();
    }
    
    public void addElement(Object element) {}
    public boolean hasElement(Object element) { return false; }
    public Algebra clone() { return new AlgebraImpl(); }
}
