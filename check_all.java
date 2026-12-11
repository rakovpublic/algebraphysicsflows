import java.io.*;
import java.nio.file.*;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class check_all {
    public static void main(String[] args) throws Exception {
        String dir = "groupimp/src/main/java";
        
        System.out.println("=== Checking for compilation errors ===\n");
        
        // Walk all Java files
        try (Stream<Path> paths = Files.walk(Paths.get(dir))) {
            paths.filter(p -> p.toString().endsWith(".java"))
                  .forEach(p -> checkFile(p));
        } catch (Exception e) {
            System.err.println("Error: " + e);
        }
        
        System.out.println("\n=== Check complete ===");
    }
    
    private static void checkFile(Path file) throws Exception {
        String content = new String(Files.readAllBytes(file));
        String fileName = file.getFileName().toString();
        
        // Pattern 1: List<T> where T is algebra.imp.Algebra (concrete type used as generic - WRONG)
        if (hasError(content, "List<algebra")) {
            System.out.println("\n=== ERROR in: " + fileName);
            printAllErrors(content, fileName, "<algebra");
        }
    }
    
    private static boolean hasError(String content, String pattern) {
        return content.contains(pattern);
    }
    
    private static void printAllErrors(String content, String fileName, String searchPattern) {
        int idx = 0;
        while ((idx = content.indexOf(searchPattern, idx)) != -1) {
            // Find the angle bracket start
            int angleIdx = content.indexOf("<", idx);
            
            if (angleIdx == -1) { break; }
            
            // Check for matching closing bracket
            int depth = 1;
            int pos = angleIdx + 1;
            while (pos < content.length() && depth > 0) {
                char c = content.charAt(pos);
                if (c == '<') depth++;
                else if (c == '>') depth--;
                pos++;
            }
            
            int end = (depth == 0) ? pos - 1 : content.indexOf(">", idx);
            if (end == -1) end = content.length();
            
            String match = content.substring(angleIdx, Math.min(end + 1, content.length()));
            System.out.println("Pattern found: " + match);
            
            // Show line context
            int nlIdx = content.lastIndexOf('\n', angleIdx);
            if (nlIdx == -1) nlIdx = 0;
            else nlIdx++;
            
            String line = content.substring(nlIdx, Math.min(content.length(), end + 50));
            System.out.println(line.trim());
            
            idx += 20;
        }
    }
}
