package mathematics.core;

import java.io.Serializable;
import java.util.List;

public class Matrix implements Serializable {
    private static final long serialVersionUID = 1L;
    protected int rows;
    protected int cols;
    protected List<?> data;
    
    public Matrix() {
        this.rows = 0;
        this.cols = 0;
        this.data = null;
    }
    
    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = null;
    }
    
    public Matrix(List<?> data) {
        this.data = data;
        this.rows = data == null ? 0 : 1;
        this.cols = 0;
    }
    
    public int getRows() {
        return rows;
    }
    
    public int getCols() {
        return cols;
    }
    
    @Deprecated
    @Override
    public String toString() {
        return "Matrix{rows=" + rows + ", cols=" + cols + "}";
    }
}
