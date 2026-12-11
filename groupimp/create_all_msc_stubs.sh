#!/bin/bash

# List of all MSC numbers (without the 0/1 prefix)
MSC_NUMBERS=(
    13 21 23 24 25 27 29 30 31 32 33 36 37 38 39 40 
    42 43 44 45 48 50 52 56 59 61 63 64 65 66 67 68 69 
    71 72 73 74 75 76 77 78 79 80
)

BASE_PATH="D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete"

for num in "${MSC_NUMBERS[@]}"; do
    class_name="MSC${num}Algebra"
    file_path="${BASE_PATH}/${class_name}.java"
    
    cat > "$file_path" << EOF
package algebra.concrete;
import java.io.Serializable;

public class ${class_name} implements algebra.Algebra, Serializable {
    private static final long serialVersionUID = 1L;
    private String name = "MSC${num}";
    private int characteristic = 0;
    private Object zero = new Zero();
    private Object one = new One();

    public ${class_name}() {}

    @Override
    public String getName() { return name; }

    public void setCharacteristic(int c) { characteristic = c; }

    @Override
    public Object zero() {
        if (zero == null) zero = new Zero();
        return zero;
    }

    @Override
    public Object one() {
        if (one == null) one = new One();
        return one;
    }

    private static class Zero implements Serializable {}
    private static class One implements Serializable {}
}
EOF
    
    echo "Created: $file_path"
done

echo "All MSC stub files created successfully!"
