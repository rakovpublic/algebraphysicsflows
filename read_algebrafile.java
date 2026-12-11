// Read IAlgebraFlow.java to inspect for generic errors
import java.nio.file.*;
import java.util.*;

public class read_algebrafile {
    public static void main(String[] args) throws Exception {
        Path p = Paths.get("groupimp/src/main/java/algebraflow/IAlgebraFlow.java");
        String content = new String(Files.readAllBytes(p));
        // Look for any generic errors or algebra.imp patterns
        System.out.println("=== IAlgebraFlow.java ===");
        
        // Check if there are any <algebra.imp.Algebra> references
        int idx = 0;
        while ((idx = content.indexOf("<algebra.imp.Algebra>", idx)) != -1) {
            System.out.println("Line " + countLines(content, 0, idx) + ": Found pattern at position " + idx);
            // Print surrounding context
            int start = Math.max(0, idx - 100);
            int end = Math.min(content.length(), idx + 150);
            String snippet = content.substring(start, end);
            System.out.println(snippet);
            idx += 20;
        }
        
        // Also check for other algebra.imp patterns
        idx = 0;
        while ((idx = content.indexOf("algebra.imp.Algebra", idx)) != -1) {
            int lineNum = countLines(content, 0, idx);
            System.out.println("Line " + lineNum + ": Reference at position " + idx);
            // Show context
            int start = Math.max(0, idx - 40);
            int end = Math.min(content.length(), idx + 60);
            String snippet = content.substring(start, end).replace('\n', ' ');
            System.out.println(snippet);
            idx += 20;
        }
    }
    
    private static int countLines(String text, int startPos, int pos) {
        return (int)Math.ceil(pos / 46.0); // Rough estimate of line number
    }
}
