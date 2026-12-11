import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class scanner {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        System.out.println("=== Scanning for generic type errors ===\n");
        
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .parallel()
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    String fileName = p.getFileName().toString();
                    
                    // Check for various problematic patterns with algebra.imp.Algebra
                    if (hasError(content, fileName)) {
                        System.out.println("\n========================================");
                        System.out.println("ERROR IN FILE: " + fileName);
                        System.out.println("========================================");
                        printErrors(content, fileName);
                    }
                } catch (Exception e) {
                    // Ignore read errors
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
    
    private static boolean hasError(String content, String fileName) {
        return content.contains("<algebra.imp.Algebra>") || 
               content.contains("List<algebra.imp.Algebra>") ||
               content.contains("Map<algebra.imp.Algebra") ||
               content.contains("ArrayList<algebra.imp.Algebra>");
    }
    
    private static void printErrors(String content, String fileName) {
        // Find and print all error occurrences
        int pos = 0;
        while ((pos = content.indexOf("<algebra.imp", pos)) != -1) {
            int lineStart = content.lastIndexOf('\n', pos);
            if (lineStart == -1) lineStart = 0;
            else lineStart++; // after newline
            
            int lineEnd = content.indexOf('\n', pos);
            if (lineEnd == -1) lineEnd = content.length();
            
            String line = content.substring(lineStart, lineEnd).trim();
            System.out.println("Line ~" + countLines(content, pos));
            System.out.println(line);
            System.out.println("^-- Error pattern found!");
            
            if (content.contains("<algebra.imp.Algebra>")) {
                System.out.println("Note: This has angle brackets - needs fix!");
            }
            
            pos = lineEnd;
        }
    }
    
    private static int countLines(String text, int pos) {
        return Math.max(1, (int)Math.ceil((pos + 1) / 48.0));
    }
}
