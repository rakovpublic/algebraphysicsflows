import java.nio.file.*;
import java.io.*;

public class search_generics {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Generic Error Scanner ===\n");
        
        // Walk through groupimp/src/main/java directory
        Path root = Paths.get("groupimp/src/main/java");
        
        // Find all Java files
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String fileName = p.getFileName().toString();
                    String content = new String(Files.readAllBytes(p));
                    
                    // Look for the pattern: standalone <identifier> that's not a valid Java generic
                    // Specifically looking for patterns like List<AlgebraType> where AlgebraType is concrete
                    
                    int idx = findGenericError(content, fileName);
                    if (idx != -1) {
                        System.out.println("\n=== ERROR in: " + fileName + " ===");
                        
                        // Show the problematic line and fix suggestion
                        printFix(content, fileName, idx);
                    }
                } catch (Exception e) {
                    // Skip unreadable files
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
    
    private static int findGenericError(String content, String fileName) throws Exception {
        // Look for List<algebra.imp.Algebra> or Map<algebra.imp.Algebra
        int idx1 = content.indexOf("List<algebra.imp.Algebra", 0);
        if (idx1 != -1) return idx1;
        
        idx1 = content.indexOf("<algebra.imp.Algebra>", 0);
        if (idx1 != -1) return idx1;
        
        // Also check for standalone angle brackets with concrete types
        int pos = 0;
        while ((pos = content.indexOf("List<", pos)) != -1) {
            if (pos + 5 < content.length() && !content.substring(pos).startsWith("java.util.List<")) {
                String afterList = content.substring(pos + 7, Math.min(content.length(), pos + 40));
                
                // If this List<> contains "algebra" without java.util, it might be an error
                if (afterList.toLowerCase().contains("algebra")) {
                    return pos;
                }
            }
            pos += 15;
        }
        
        return -1;
    }
    
    private static void printFix(String content, String fileName, int idx) throws Exception {
        // Find the exact pattern and line
        int angleOpen = content.indexOf("<", idx);
        int angleClose = findMatchingBracket(content, angleOpen + 1);
        
        if (angleOpen != -1 && angleClose != -1) {
            String match = content.substring(angleOpen, angleClose + 1);
            
            System.out.println("Pattern: " + match.trim());
            
            // Check line number
            int nlIdx = content.lastIndexOf('\n', idx);
            if (nlIdx == -1) nlIdx = 0;
            else nlIdx++;
            
            String lineNum = countLines(content, nlIdx);
            
            System.out.println("Line ~" + lineNum + ": " + extractSnippet(content, idx));
            System.out.println("^-- ERROR: Using concrete algebra type with angle brackets!");
            
            // Check what the correct fix should be
            if (match.contains("List<")) {
                String inside = match.substring(4, match.length() - 1).trim();
                
                if (inside.contains("algebra.imp.Algebra>")) {
                    System.out.println("\nFix: Remove angle brackets -> List<algebra.imp.AlgebraItem>");
                    System.out.println("    Or if the item type is different: List<SomeConcreteItemType>");
                } else if (inside.startsWith("<") && inside.endsWith(">")) {
                    // Malformed generic - need to inspect closer
                    System.out.println("\nFix: Check the type parameter - remove or fix angle brackets");
                }
            }
        }
    }
    
    private static int findMatchingBracket(String text, int startPos) throws Exception {
        int depth = 1;
        int i = startPos;
        
        while (i < text.length() && depth > 0) {
            char c = text.charAt(i);
            if (c == '<') depth++;
            else if (c == '>') depth--;
            i++;
        }
        
        return (depth == 0) ? i - 1 : -1;
    }
    
    private static int countLines(String text, int pos) {
        return Math.max(1, (int)Math.ceil((pos + 1) / 52.0));
    }
    
    private static String extractSnippet(String content, int idx) throws Exception {
        int nlIdx = content.lastIndexOf('\n', idx);
        if (nlIdx == -1) return content.substring(0, Math.min(content.length(), idx + 80));
        
        int lineEnd = content.indexOf('\n', idx);
        if (lineEnd == -1) lineEnd = content.length();
        
        return content.substring(nlIdx + 1, lineEnd).trim();
    }
}
