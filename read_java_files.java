import java.io.*;
import java.nio.file.*;

public class read_java_files {
    public static void main(String[] args) throws Exception {
        // Directly read the algebraflow files
        String[] targets = {
            "groupimp/src/main/java/algebraflow/AlgebraFlow.java",
            "groupimp/src/main/java/algebraflow/IAlgebraFlow.java", 
            "groupimp/src/main/java/algebraflow/IPhysicsFlow.java"
        };
        
        for (String target : targets) {
            Path p = Paths.get("groupimp/src/main/java/" + target);
            if (Files.exists(p)) {
                String content = new String(Files.readAllBytes(p));
                
                // Look for the problematic pattern
                System.out.println("=== " + target + " ===");
                
                // Count occurrences of algebra patterns
                int count = content.split("\\balgebra\\b").length - 1;
                System.out.println("Total 'algebra' references: " + count);
                
                // Check for List<algebra.imp.Algebra> pattern specifically
                if (content.contains("List<algebra")) {
                    System.out.println("Found List<algebra reference");
                    
                    // Find exact matches
                    int idx = 0;
                    while ((idx = content.indexOf("List<", idx)) != -1) {
                        String snippet = extractSnippet(content, idx);
                        if (snippet.contains("<algebra")) {
                            System.out.println(snippet.replace("\n", "\\n"));
                            System.out.println("^-- This pattern needs inspection");
                        }
                        idx++;
                    }
                }
                
                System.out.println("---");
            } else {
                System.out.println("File not found: " + target);
            }
        }
    }
    
    private static String extractSnippet(String content, int pos) {
        int start = Math.max(0, pos - 50);
        int end = Math.min(content.length(), pos + 150);
        return content.substring(start, end).replace("\n", "\\n");
    }
}
