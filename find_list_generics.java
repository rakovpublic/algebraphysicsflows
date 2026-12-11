import java.nio.file.*;
import java.io.*;

public class find_list_generics {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Finding List<> with algebra types ===\n");
        
        String[] files = {
            "groupimp/src/main/java/algebraflow/IAlgebraFlow.java",
            "groupimp/src/main/java/algebraflow/IPhysicsFlow.java",
            "groupimp/src/main/java/algebraflow/AlgebraFlow.java"
        };
        
        for (String file : files) {
            Path p = Paths.get(file);
            
            if (!Files.exists(p)) {
                System.out.println("File not found: " + file);
                continue;
            }
            
            String content = new String(Files.readAllBytes(p));
            checkFile(content, file);
        }
    }
    
    private static void checkFile(String content, String fileName) throws Exception {
        System.out.println("\n=== " + fileName + " ===");
        
        // Find List<> patterns that might have algebra types inside
        int pos = 0;
        while ((pos = content.indexOf("List<", pos)) != -1) {
            // Find the closing > for this generic
            int closePos = findClosingBracket(content, pos);
            
            if (closePos != -1) {
                String inside = content.substring(pos + 4, closePos).trim();
                
                System.out.println("List< ... > at position " + pos);
                
                // Check if it's a problematic pattern (algebra in generic)
                if (inside.toLowerCase().contains("algebra")) {
                    System.out.println("^^^^ Inside: '" + inside + "'");
                    
                    // Show the line containing this pattern
                    int nlIdx = content.lastIndexOf('\n', pos);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), closePos + 50));
                    System.out.println(line.trim());
                    
                    // Check for specific problematic patterns
                    if (inside.contains("algebra.imp.Algebra")) {
                        System.out.println("^ ERROR: List<algebra.imp.Algebra> - concrete type used as generic!");
                        System.out.println("Fix: Remove angle brackets -> List<algebra.imp.AlgebraItem> or similar");
                    } else if (inside.startsWith("<") && inside.endsWith(">")) {
                        System.out.println("^ Check: <...> pattern");
                    }
                }
            }
            
            pos += 10;
        }
        
        // Also check Map<> patterns
        pos = 0;
        while ((pos = content.indexOf("Map<", pos)) != -1) {
            int closePos = findClosingBracket(content, pos);
            
            if (closePos != -1) {
                String inside = content.substring(pos + 4, closePos).trim();
                
                System.out.println("Map< ... > at position " + pos);
                
                if (inside.toLowerCase().contains("algebra")) {
                    System.out.println("^^^^ Inside: '" + inside + "'");
                    
                    int nlIdx = content.lastIndexOf('\n', pos);
                    if (nlIdx == -1) nlIdx = 0;
                    else nlIdx++;
                    
                    String line = content.substring(nlIdx, Math.min(content.length(), closePos + 50));
                    System.out.println(line.trim());
                    
                    if (inside.contains("algebra.imp.Algebra")) {
                        System.out.println("^ ERROR: Map<algebra.imp.Algebra, ?> - concrete type used as generic!");
                    }
                }
            }
            
            pos += 10;
        }
    }
    
    private static int findClosingBracket(String text, int startPos) {
        // Simple parser to handle nested generics like List<SomeType> or Map<K,V>
        int depth = 1;
        int i = startPos + text.indexOf('<', startPos);
        
        while (i < text.length() && depth > 0) {
            char c = text.charAt(i);
            if (c == '<') depth++;
            else if (c == '>') depth--;
            i++;
        }
        
        return (depth == 0) ? i : -1;
    }
}
