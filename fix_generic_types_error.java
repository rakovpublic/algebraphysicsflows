import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

public class fix_generic_types_error {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        System.out.println("=== Starting generic type error scanner ===\n");
        
        // Walk all Java files in the project
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    checkAndFix(content, p.getFileName().toString());
                } catch (Exception e) {
                    System.err.println("Error reading " + p + ": " + e.getMessage());
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
    
    private static void checkAndFix(String content, String fileName) throws Exception {
        // Look for the problematic pattern: <identifier> used with concrete type algebra.imp.Algebra
        // This happens when angle brackets are removed but angle-bracket syntax remains
        
        // Pattern: standalone "<identifier>" that's not a valid Java generic (e.g., <T>, <E>)
        Pattern standaloneBracket = Pattern.compile("<([A-Z][a-zA-Z0-9]*)>\\b");
        Matcher m = standaloneBracket.matcher(content);
        
        while (m.find()) {
            String match = m.group(1);
            int pos = m.start();
            
            // Get context before the angle bracket
            int start = content.lastIndexOf('\n', pos) + 1;
            int end = content.indexOf('\n', pos + 20);
            if (end == -1) end = content.length();
            
            String line = content.substring(start, end).trim();
            
            // Check if this is actually a problematic pattern in algebra context
            if (line.contains("algebra.imp.Algebra") || 
                line.contains("Algebra>")) {
                
                System.out.println("\n=== FOUND in: " + fileName);
                System.out.println("Context at ~line " + countLines(content, pos));
                System.out.println(line);
                
                // Check if it's a known problematic pattern (List<X>, Map<K,V>, etc.)
                if (line.contains("<") && !line.startsWith(">")) {
                    System.out.println("^ Potentially problematic generic usage");
                }
            }
        }
    }
    
    private static int countLines(String text, int pos) {
        return Math.max(1, (int)Math.ceil((pos + 1) / 50.0));
    }
}
