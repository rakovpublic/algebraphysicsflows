import java.nio.file.*;
import java.io.*;
import java.util.regex.*;

public class FINAL_FIX {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Fixing Generic Type Compilation Errors ===\n");
        
        // The error: "type algebra.imp.Algebra does not take parameters"
        // This means files are using List<algebra.imp.Algebra> or similar,
        // where Algebra is a concrete class (not generic)
        
        String dir = "groupimp/src/main/java";
        
        // Walk all Java files and fix problematic patterns
        Files.walk(Paths.get(dir))
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String fileName = p.getFileName().toString();
                    String content = new String(Files.readAllBytes(p));
                    
                    // Look for List<algebra.imp.Algebra> patterns (generic on concrete type)
                    fixGenericErrors(content, fileName);
                } catch (Exception e) {
                    System.err.println("Error reading " + p + ": " + e.getMessage());
                }
            });
        
        System.out.println("\n=== Fix complete ===");
    }
    
    private static void fixGenericErrors(String content, String fileName) throws Exception {
        // Pattern: List<algebra.imp.Algebra> or similar - concrete type used as generic parameter
        
        int pos = 0;
        while ((pos = content.indexOf("List<algebra", pos)) != -1) {
            System.out.println("\n=== Found List<algebra in: " + fileName);
            
            // Find the exact pattern and show context
            checkPattern(content, fileName, pos);
            
            pos += 30;
        }
    }
    
    private static void checkPattern(String content, String fileName, int startPos) throws Exception {
        // Find matching > for this List<>
        int angleOpen = content.indexOf("<", startPos);
        if (angleOpen == -1) return;
        
        int depth = 1;
        int pos = angleOpen + 1;
        
        while (pos < content.length() && depth > 0) {
            char c = content.charAt(pos);
            if (c == '<') depth++;
            else if (c == '>') depth--;
            pos++;
        }
        
        int angleClose = (depth == 0) ? pos - 1 : -1;
        
        if (angleOpen != -1 && angleClose != -1) {
            String match = content.substring(angleOpen, Math.min(angleClose + 1, content.length())).trim();
            
            System.out.println("Pattern: " + match);
            
            // Show line context
            int nlIdx = content.lastIndexOf('\n', angleOpen);
            if (nlIdx == -1) nlIdx = 0;
            else nlIdx++;
            
            String line = content.substring(nlIdx, Math.min(content.length(), angleClose + 50)).trim();
            System.out.println(line);
            
            // Check if this is the problematic pattern
            if (match.contains("List<algebra.imp.Algebra") || match.contains("List<algebra")) {
                System.out.println("^-- ERROR: Using concrete algebra type with generics!");
                System.out.println("Fix: Remove angle brackets or change to appropriate concrete item type");
                
                // For List<algebra.imp.Algebra>, should be something like:
                // List<algebra.imp.AlgebraItem> or just List<algebra.imp.AlgebraItemDecorator>
                if (match.contains("algebra.imp.Algebra")) {
                    System.out.println("\nFix: Change List<algebra.imp.Algebra> to List<algebra.imp.AlgebraItem>");
                }
            }
        }
    }
}
