import java.nio.file.*;
import java.io.*;

public class direct_check {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Direct File Check ===\n");
        
        // The user said the error is: "type algebra.imp.Algebra does not take parameters"
        // This means files are trying to use: List<algebra.imp.Algebra>
        // But algebra.imp.Algebra is a concrete class, not a generic type
        
        String file = "groupimp/src/main/java/algebra/imp/Algebra.java";
        System.out.println("Reading: " + file);
        
        Path p = Paths.get(file);
        if (Files.exists(p)) {
            String content = new String(Files.readAllBytes(p));
            
            // Check the class definition
            int algIdx = content.indexOf("class Algebra");
            if (algIdx != -1) {
                System.out.println("\n=== Algebra.java structure ===");
                
                // Find where the class starts and ends
                int classStart = content.indexOf("class", algIdx);
                int braceStart = content.indexOf("{", classStart);
                
                // Count braces to find class end
                int depth = 1;
                int pos = braceStart + 1;
                while (pos < content.length() && depth > 0) {
                    char c = content.charAt(pos);
                    if (c == '{') depth++;
                    else if (c == '}') depth--;
                    pos++;
                }
                
                int classEnd = pos;
                String className = extractName(content, algIdx);
                System.out.println("Class: " + className);
                System.out.println("Start: " + classStart);
                System.out.println("End: " + classEnd);
                
                // Check if this class has generics in the definition
                int beforeBrace = content.indexOf("{", algIdx);
                String decl = content.substring(algIdx, beforeBrace).trim();
                System.out.println("Declaration: " + decl);
            }
        } else {
            System.out.println("File not found");
        }
        
        // Now check IPhysicsFlow.java as the user mentioned it has errors
        System.out.println("\n=== Checking IPhysicsFlow.java ===");
        file = "groupimp/src/main/java/algebraflow/IPhysicsFlow.java";
        p = Paths.get(file);
        
        if (Files.exists(p)) {
            String content = new String(Files.readAllBytes(p));
            
            // Look for any List<X> patterns where X uses algebra
            System.out.println("\n=== Searching for problematic List<> patterns ===");
            
            int pos = 0;
            while ((pos = content.indexOf("List<", pos)) != -1) {
                // Get what's inside the angle brackets
                int closePos = findClose(content, pos);
                
                if (closePos != -1) {
                    String inside = content.substring(pos + 4, closePos).trim();
                    
                    System.out.println("\nList<> found at position " + pos);
                    System.out.println("Inside brackets: '" + inside + "'");
                    
                    // Check if this is problematic (algebra in generics)
                    if (inside.toLowerCase().contains("algebra")) {
                        System.out.println("^-- Check this pattern - algebra type in generic?");
                        
                        // Show line context
                        int nlIdx = content.lastIndexOf('\n', pos);
                        if (nlIdx == -1) nlIdx = 0;
                        else nlIdx++;
                        
                        String line = content.substring(nlIdx, Math.min(content.length(), closePos + 30));
                        System.out.println(line.trim());
                    }
                }
                
                pos += 5;
            }
        } else {
            System.out.println("File not found: " + file);
        }
        
        // Also check AlgebraFlow.java in imp subdirectory
        System.out.println("\n=== Checking algebraflow/imp ===");
        Path impDir = Paths.get("groupimp/src/main/java/algebraflow/imp");
        if (Files.exists(impDir)) {
            Files.list(impDir).forEach(file -> {
                System.out.println("Found: " + file.getFileName());
                checkFile(file);
            });
        } else {
            System.out.println("Directory not found");
        }
    }
    
    private static String extractName(String text, int start) throws Exception {
        // Extract class/interface name after 'class' or 'interface' keyword
        int declStart = text.indexOf('>', start);
        if (declStart == -1) declStart = text.length();
        
        return text.substring(start, declStart).trim();
    }
    
    private static int findClose(String text, int pos) throws Exception {
        // Find the matching > for a generic type
        int depth = 1;
        int i = pos + 5;
        
        while (i < text.length() && depth > 0) {
            char c = text.charAt(i);
            if (c == '<') depth++;
            else if (c == '>') depth--;
            i++;
        }
        
        return (depth == 0) ? i - 1 : -1;
    }
    
    private static void checkFile(Path p) throws Exception {
        String content = new String(Files.readAllBytes(p));
        
        if (content.contains("List<algebra") || 
            content.contains("<algebra.imp.Algebra")) {
            System.out.println("\n!!! ERROR in: " + p.getFileName());
            
            // Find all problematic patterns
            int idx = 0;
            while ((idx = content.indexOf("List<", idx)) != -1) {
                if (content.substring(idx).length() < 60 && 
                    content.substring(idx).contains("<")) {
                    System.out.println("Found List<> at position " + idx);
                    
                    int closeIdx = findClose(content, idx);
                    if (closeIdx != -1) {
                        String match = content.substring(idx, Math.min(closeIdx + 1, content.length()));
                        
                        if (match.contains("<")) {
                            // Show line context
                            int nlIdx = content.lastIndexOf('\n', idx);
                            if (nlIdx == -1) nlIdx = 0;
                            else nlIdx++;
                            
                            String line = content.substring(nlIdx, Math.min(content.length(), closeIdx + 30));
                            System.out.println(line.trim());
                        }
                    }
                }
                idx += 5;
            }
        }
    }
}
