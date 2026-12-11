import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.stream.*;

public class src_inspect {
    public static void main(String[] args) throws Exception {
        // Find all Algebra implementations
        String root = "groupimp/src/main/java/mathematics/numbers";
        
        Path path = Paths.get(root);
        if (Files.exists(path)) {
            Files.walk(path)
                .filter(Files::isRegularFile)
                .map(p -> p.toString().replace("\\\\", "/"))
                .filter(n -> n.endsWith("Algebra.java"))
                .forEach(System.out::println);
        }
        
        // Read AbstractAlgebra interface
        System.out.println("\n=== AbstractAlgebra Interface ===");
        String absPath = "groupimp/src/main/java/mathematics/core/AbstractAlgebra.java";
        if (Files.exists(Paths.get(absPath))) {
            System.out.println("Content of " + absPath);
            System.out.println(new String(Files.readAllBytes(Paths.get(absPath))));
        }
        
        // Read MathTool
        System.out.println("\n=== MathTool Class ===");
        String toolPath = "groupimp/src/main/java/mathematics/core/MathTool.java";
        if (Files.exists(Paths.get(toolPath))) {
            System.out.println("Content of " + toolPath);
            System.out.println(new String(Files.readAllBytes(Paths.get(toolPath))));
        }
    }
}
