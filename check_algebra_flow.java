import java.nio.file.*;
import java.util.*;

public class check_algebra_flow {
    public static void main(String[] args) throws Exception {
        // Directly check the algebraflow files
        String[] targets = {
            "algebraflow/AlgebraFlow.java",
            "algebraflow/IAlgebraFlow.java", 
            "algebraflow/IPhysicsFlow.java"
        };
        
        for (String target : targets) {
            Path p = Paths.get("groupimp/src/main/java/" + target);
            if (!Files.exists(p)) continue;
            
            String content = new String(Files.readAllBytes(p));
            System.out.println("=== " + target + " ===");
            
            // Look for the problematic pattern - algebra.imp.Algebra used with angle brackets
            int idx = 0;
            while ((idx = content.indexOf("List<algebra.imp.Algebra", idx)) != -1) {
                System.out.println("ERROR: List<algebra.imp.Algebra> found!");
                System.out.println("Context:" + extractSnippet(content, idx));
                idx += 50;
            }
            
            // Also check for other problematic patterns
            if (content.contains("<algebra.imp.Algebra>")) {
                System.out.println("ERROR: Standalone <algebra.imp.Algebra> found!");
                System.out.println("Context:" + extractSnippet(content, content.indexOf("<algebra.imp.Algebra>")));
            }
        }
    }
    
    private static String extractSnippet(String content, int idx) {
        int start = Math.max(0, idx - 100);
        int end = Math.min(content.length(), idx + 150);
        return content.substring(start, end).replace('\n', '\u200B');
    }
}
