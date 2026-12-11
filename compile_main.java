import java.nio.file.*;
import java.util.*;

public class compile_main {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        // Find all .java files
        List<Path> javaFiles = new ArrayList<>();
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(javaFiles::add);
            
        System.out.println("Scanning " + javaFiles.size() + " Java files for algebra errors...");
        
        // Look for List<algebra.imp.Algebra> pattern (generic type error)
        int count = 0;
        for (Path p : javaFiles) {
            String content = new String(Files.readAllBytes(p));
            
            // Check for patterns that indicate compilation errors:
            // 1. List<algebra.imp.Algebra> - generic on concrete type (WRONG)
            
            if (content.contains("List<algebra.imp.Algebra>") || 
                content.contains("Map<algebra.imp.Algebra,")) {
                
                System.out.println("\n=== ERROR in: " + p.getFileName() + " ===");
                
                // Find all occurrences and print context
                int idx = 0;
                while ((idx = content.indexOf("List<algebra.imp.Algebra", idx)) != -1) {
                    System.out.println("Found at position " + idx);
                    System.out.println("---" + extractLine(content, idx) + "---");
                    idx += 30;
                }
                count++;
                
                if (content.contains("Map<algebra.imp.Algebra,")) {
                    idx = 0;
                    while ((idx = content.indexOf("Map<algebra.imp.Algebra,", idx)) != -1) {
                        System.out.println("Found Map at position " + idx);
                        System.out.println("---" + extractLine(content, idx) + "---");
                        idx += 30;
                    }
                }
            }
        }
        
        System.out.println("\n=== Scan complete. Found " + count + " error(s). ===");
    }
    
    private static String extractLine(String content, int startPos) {
        int nlIdx = content.indexOf('\n', startPos);
        if (nlIdx == -1) return content.substring(startPos);
        return content.substring(Math.max(0, startPos), nlIdx).trim();
    }
}
