import java.nio.file.*;
import java.util.*;

public class find_errors {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        // Find all .java files and scan for problematic patterns
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    String fileName = p.getFileName().toString();
                    
                    // Pattern 1: List<algebra.imp.Algebra> with angle brackets (WRONG - concrete class used as generic)
                    if (content.contains("List<algebra.imp.Algebra>") || content.contains("Map<algebra.imp.Algebra")) {
                        System.out.println("\n=== ERROR in: " + fileName + " ===");
                        int idx = 0;
                        while ((idx = content.indexOf("<", idx)) != -1) {
                            if (content.substring(idx).startsWith("<algebra.imp.Algebra")) {
                                System.out.println("Line ~" + countLines(content, idx) + ": <algebra.imp.Algebra> found!");
                                System.out.println("---" + extractSnippet(content, idx) + "---");
                                break; // Just report one occurrence per file
                            }
                            idx++;
                        }
                    }
                } catch (Exception e) {
                    // Ignore errors
                }
            });
    }
    
    private static int countLines(String text, int pos) {
        return Math.max(1, (int)Math.ceil((pos + 1) / 48.0));
    }
    
    private static String extractSnippet(String content, int idx) {
        int start = Math.max(0, idx - 100);
        int end = Math.min(content.length(), idx + 200);
        return content.substring(start, end).replace('\n', '\u200B');
    }
}
