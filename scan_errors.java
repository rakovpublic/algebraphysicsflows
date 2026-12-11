import java.nio.file.*;
import java.util.*;

public class scan_errors {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java/algebraflow");
        
        // Walk through all Java files in algebraflow
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    
                    // Look for List<algebra.imp.Algebra> patterns
                    int idx1 = content.indexOf("List<algebra.imp.Algebra");
                    int idx2 = content.indexOf("List&lt;algebra.imp.Algebra");
                    
                    if (idx1 != -1 || idx2 != -1) {
                        System.out.println("=== Found in: " + p.getFileName() + " ===");
                        // Print context around the match
                        int start = Math.max(0, idx1);
                        int end = Math.min(content.length(), idx1 + 100);
                        System.out.println(content.substring(start, end));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
    }
}
