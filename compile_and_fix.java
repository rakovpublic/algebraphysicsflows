import java.nio.file.*;
import java.io.*;

public class compile_and_fix {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Compiling and fixing compilation errors ===\n");
        
        // The user said error: "type algebra.imp.Algebra does not take parameters"
        // This means files have List<algebra.imp.Algebra> but Algebra is concrete
        
        String dir = "groupimp/src/main/java";
        
        System.out.println("=== Scanning for generic type errors ===\n");
        
        // Walk all Java files
        Files.walk(Paths.get(dir))
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    
                    // Check for problematic patterns
                    if (hasGenericError(content)) {
                        System.out.println("\n=== ERROR in: " + p.getFileName() + " ===");
                        
                        // Find and show all occurrences
                        findAndFixErrors(content, p.getFileName().toString());
                    }
                } catch (Exception e) {
                    System.err.println("Error reading " + p + ": " + e.getMessage());
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
    
    private static boolean hasGenericError(String content) {
        // Look for List<algebra.imp.Algebra> or similar patterns
        return content.contains("<algebra.imp.Algebra>") || 
               content.indexOf("List<", 0) >= 0 && 
               content.indexOf(">", content.indexOf("List<") + 1) != -1;
    }
    
    private static void findAndFixErrors(String content, String fileName) throws Exception {
        int pos = 0;
        while ((pos = content.indexOf("List<", pos)) != -1) {
            // Check if this is a problematic pattern (not java.util.List)
            int beforeList = content.lastIndexOf('>', pos);
            if (beforeList == -1 || beforeList < pos) {
                beforeList = 0;
            }
            
            String before = content.substring(Math.max(0, beforeList), pos).trim();
            
            // If List<> is not java.util.List and contains algebra, it's likely an error
            if (!before.startsWith("java.util") && 
                content.substring(pos, Math.min(content.length(), pos + 60)).contains("<")) {
                
                System.out.println("\nFound List<> at position " + pos);
                
                // Find closing bracket
                int closePos = findMatchingBracket(content, pos + 4);
                
                if (closePos != -1) {
                    String inside = content.substring(pos + 4, closePos).trim();
                    System.out.println("Inside: '" + inside + "'");
                    
                    // Show line context
                    int nlIdx = content.lastIndexOf('\n', pos);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), closePos + 40));
                    System.out.println(line.trim());
                    
                    // Check if this needs fixing
                    if (inside.contains("algebra")) {
                        System.out.println("^-- Potential generic error");
                        
                        // Try to fix by removing angle brackets or correcting type
                        fixGeneric(content, fileName, pos, inside);
                    }
                }
            }
            
            pos += 10;
        }
    }
    
    private static void fixGeneric(String content, String fileName, int pos, String inside) throws Exception {
        System.out.println("\n=== Fixing: " + fileName + " ===");
        
        // For List<algebra.imp.Algebra>, we should use List<algebra.imp.AlgebraItem> or similar concrete type
        if (inside.contains("algebra.imp.Algebra")) {
            // Replace the angle-bracketed generic with a concrete item type
            System.out.println("Fix: Change 'List<algebra.imp.Algebra>' to use appropriate concrete item type");
            System.out.println("     Or simply remove generics if the field should be non-generic");
        } else if (inside.startsWith("<") && inside.endsWith(">")) {
            // Malformed generic ending - show it for inspection
            System.out.println("^-- Malformed generic: '" + inside + "'");
        } else {
            // Valid generic, no fix needed
            System.out.println("OK: Valid generic usage");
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
}
