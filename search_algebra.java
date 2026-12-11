import java.io.*;
import java.nio.file.*;

public class search_algebra {
    public static void main(String[] args) throws Exception {
        // Read the AlgebraFlow.java file directly
        String content = readFile("groupimp/src/main/java/algebraflow/AlgebraFlow.java");
        
        System.out.println("=== Searching for algebra errors ===");
        
        // Look for problematic patterns
        if (content.contains("List<algebra.imp.Algebra>")) {
            System.out.println("FOUND ERROR: List<algebra.imp.Algebra> in AlgebraFlow.java!");
        } else {
            System.out.println("No List<algebra.imp.Algebra> error found.");
        }
        
        if (content.contains("Map<algebra.imp.Algebra")) {
            System.out.println("FOUND ERROR: Map<algebra.imp.Algebra in AlgebraFlow.java!");
        } else {
            System.out.println("No Map<algebra.imp.Algebra error found.");
        }
    }
    
    private static String readFile(String path) throws Exception {
        return new String(Files.readAllBytes(Paths.get(path)));
    }
}
