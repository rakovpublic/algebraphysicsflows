import java.nio.file.*;
import java.io.*;

public class search_generic_errors {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Searching for generic compilation errors ===\n");
        
        String dir = "groupimp/src/main/java";
        
        // Find all Java files and scan them
        Path root = Paths.get(dir);
        
        // We'll walk the directory tree and find all .java files
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String fileName = p.getFileName().toString();
                    String content = new String(Files.readAllBytes(p));
                    
                    // Look for problematic patterns
                    if (hasGenericError(content, fileName)) {
                        System.out.println("\n=== ERROR in: " + fileName);
                        printErrors(content, fileName);
                    }
                } catch (Exception e) {
                    // Skip unreadable files
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
    
    private static boolean hasGenericError(String content, String fileName) {
        // Pattern: List<algebra.imp.Algebra> or similar - concrete type with generics
        return content.contains("List<algebra.imp.Algebra>") || 
               content.contains("Map<algebra.imp.Algebra") ||
               content.indexOf("List<", 0) >= 0;
    }
    
    private static void printErrors(String content, String fileName) {
        int pos = 0;
        while ((pos = content.indexOf("List<", pos)) != -1) {
            if (pos < content.length() && content.substring(pos).length() > 10) {
                // Check if this List<> contains an algebra type
                if (content.substring(pos, Math.min(content.length(), pos + 60)).contains("algebra")) {
                    System.out.println("Found List< pattern at position " + pos);
                    
                    // Show the line context
                    int nlIdx = content.lastIndexOf('\n', pos);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), pos + 80));
                    System.out.println(line.trim());
                }
            }
            pos += 10;
        }
    }
}
