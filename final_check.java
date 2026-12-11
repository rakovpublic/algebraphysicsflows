import java.io.*;
import java.nio.file.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class final_check {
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
        // Look for List<algebra.imp.Algebra> - generic on concrete type
        Pattern p1 = Pattern.compile("List&lt;(?!java\\.util\\.).*?Algebra\\s*>");
        Matcher m1 = p1.matcher(content);
        
        while (m1.find()) {
            System.out.println("\n=== ERROR in: " + fileName + " ===");
            int start = content.lastIndexOf('\n', m1.start());
            int end = content.indexOf('\n', m1.end());
            if (end == -1) end = content.length();
            
            String line = content.substring(start, end).trim();
            System.out.println(line);
        }
    }
}
