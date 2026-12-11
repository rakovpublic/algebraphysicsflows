import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

public class check_imp_algebra_flow {
    public static void main(String[] args) throws Exception {
        String path = "groupimp/src/main/java/algebraflow/imp/AlgebraFlow.java";
        
        System.out.println("=== Checking " + path + " ===\n");
        
        String content = readFile(path);
        
        // Look for problematic patterns
        checkPattern(content, "List<algebra.imp.Algebra>");
        checkPattern(content, "Map<algebra.imp.Algebra");
        checkPattern(content, "ArrayList<algebra.imp.Algebra>");
        
        // Also look for angle bracket usage with algebra types in general
        System.out.println("\n=== Checking all List<...Algebra> patterns ===");
        int pos = 0;
        while ((pos = content.indexOf("<", pos)) != -1) {
            if (content.substring(pos).length() < 50) break; // stop at end
            
            String before = extractBefore(content, pos);
            if (before.contains("List<") && !before.contains("java.util.List<")) {
                System.out.println("Line ~" + countLines(content, pos));
                System.out.println(before.replace('\n', ' ') + "...");
                
                // Check if this is a problematic pattern
                if (before.contains("Algebra") && before.contains("<")) {
                    String snippet = extractSnippet(content, pos);
                    System.out.println("SNIPPET: " + snippet.replace("\n", "\\n"));
                    
                    if (snippet.contains("<algebra.imp.Algebra>")) {
                        System.out.println("^^^^ ERROR: Concrete type used with generics!");
                    } else if (snippet.contains("> Algebra") && !snippet.startsWith(">")) {
                        // Check for malformed generic ending
                        int angleOpen = content.indexOf("<", pos);
                        int angleClose = findMatchingAngleBrace(content, angleOpen + 1);
                        if (angleClose != -1) {
                            System.out.println("Well-formed generic found at line " + countLines(content, angleOpen));
                            System.out.println("---");
                            pos = angleClose + 1;
                        }
                    }
                }
                
                // Move past this occurrence
                int nextPos = content.indexOf("<", pos);
                if (nextPos == -1) break;
                pos = Math.max(pos + 50, nextPos);
            } else {
                pos++;
            }
        }
        
        System.out.println("\n=== Check complete ===");
    }
    
    private static String readFile(String path) throws Exception {
        Path p = Paths.get(path);
        if (!Files.exists(p)) {
            // Try alternative path
            path = path.replace("/imp/", "/imp/"); 
            return new String(Files.readAllBytes(Paths.get("groupimp/src/main/java/" + path)));
        }
        return new String(Files.readAllBytes(Paths.get(path)));
    }
    
    private static int findMatchingAngleBrace(String text, int start) {
        int depth = 1;
        for (int i = start; i < text.length() && depth > 0; i++) {
            if (text.charAt(i) == '<') depth++;
            else if (text.charAt(i) == '>') depth--;
        }
        return depth == 0 ? -1 : -1; // Simplified
    }
    
    private static String extractBefore(String text, int pos) {
        int nlIdx = text.lastIndexOf('\n', pos);
        return text.substring(nlIdx + 1, pos).trim();
    }
    
    private static String extractSnippet(String text, int pos) {
        int start = Math.max(0, pos - 100);
        int end = Math.min(text.length(), pos + 200);
        return text.substring(start, end);
    }
    
    private static int countLines(String text, int pos) {
        return Math.max(1, (int)Math.ceil((pos + 1) / 48.0));
    }
    
    private static void checkPattern(String content, String pattern) {
        if (content.contains(pattern)) {
            System.out.println("FOUND: " + pattern);
        }
    }
}
