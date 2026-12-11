import java.io.*;
import java.nio.file.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class scan_all_files {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        System.out.println("=== Generic Type Error Scanner ===\n");
        
        // Pattern to find List<X> where X is a concrete type (algebra.imp.Algebra)
        // This detects: List<algebra.imp.Algebra>, Map<algebra.imp.Algebra, ?>, etc.
        String searchPattern = "<(?!java\\.util\\.).*?Algebra";
        
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    String fileName = p.getFileName().toString();
                    
                    // Find all occurrences of angle brackets with non-java.util types
                    Pattern p = Pattern.compile("(?!\\s*[<])[A-Za-z_].*?<[^>]*Algebra[^>]*>[^>]", Pattern.CASE_INSENSITIVE);
                    Matcher m = p.matcher(content);
                    
                    while (m.find()) {
                        System.out.println("\n=== POTENTIAL ERROR in: " + fileName + " ===");
                        int start = content.lastIndexOf('\n', m.start());
                        if (start == -1) start = 0;
                        else start++;
                        
                        int end = content.indexOf('\n', m.end());
                        if (end == -1) end = content.length();
                        
                        String line = content.substring(start, end).trim();
                        System.out.println(line);
                    }
                } catch (Exception e) {
                    System.err.println("Error reading " + p + ": " + e.getMessage());
                }
            });
        
        System.out.println("\n=== Scan complete ===");
    }
}
