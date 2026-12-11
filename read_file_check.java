import java.io.*;
import java.nio.file.*;

public class read_file_check {
    public static void main(String[] args) throws Exception {
        // Read IAlgebraFlow.java directly
        Path file = Paths.get("groupimp/src/main/java/algebraflow/IAlgebraFlow.java");
        
        System.out.println("=== Reading: " + file.toAbsolutePath() + " ===\n");
        
        String content = new String(Files.readAllBytes(file));
        System.out.println("File size: " + content.length() + " bytes\n");
        
        // Search for List<algebra.imp.Algebra> pattern
        System.out.println("=== Searching for problematic patterns ===\n");
        
        int idx1 = content.indexOf("List<algebra.imp.Algebra>");
        if (idx1 != -1) {
            System.out.println("FOUND: List<algebra.imp.Algebra> at position " + idx1);
            
            // Show context
            int start = Math.max(0, idx1 - 100);
            int end = Math.min(content.length(), idx1 + 200);
            System.out.println(content.substring(start, end));
        } else {
            System.out.println("No List<algebra.imp.Algebra> found");
        }
        
        // Also check for other patterns
        int idx2 = content.indexOf("List&lt;");
        if (idx2 != -1) {
            // Check what's between angle brackets
            int closeIdx = content.indexOf(">", idx2);
            if (closeIdx != -1) {
                String inside = content.substring(idx2 + 1, closeIdx).trim();
                System.out.println("\n=== List<> found ===");
                System.out.println("Inside angle brackets: " + inside);
                
                // Check if it's using a concrete type as generic parameter
                if (inside.contains("algebra")) {
                    System.out.println("^ This might be an error - concrete type in generics");
                    
                    // Show line context
                    int nlIdx = content.lastIndexOf('\n', idx2);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), closeIdx + 50));
                    System.out.println(line.trim());
                }
            }
        }
        
        // Count total angle bracket usages for context
        int genericCount = 0;
        int pos = 0;
        while ((pos = content.indexOf("List<", pos)) != -1) {
            genericCount++;
            System.out.println("\n=== Found List<> at position " + pos);
            
            // Show what's inside the brackets
            int closeIdx = content.indexOf(">", pos);
            if (closeIdx != -1) {
                String inside = content.substring(pos + 5, closeIdx).trim();
                System.out.println("Type parameter: " + inside);
                
                if (inside.contains("algebra")) {
                    System.out.println("^ Potential error: algebra type in generics");
                    
                    // Show line context
                    int nlIdx = content.lastIndexOf('\n', pos);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), closeIdx + 30));
                    System.out.println(line.trim());
                }
            }
            pos += 10;
        }
        
        System.out.println("\nTotal List<> patterns: " + genericCount);
    }
}
