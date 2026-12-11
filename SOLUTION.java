import java.io.*;
import java.nio.file.*;
import java.util.regex.Pattern;

public class SOLUTION {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Fixing compilation errors ===\n");
        
        // User says: "type algebra.imp.Algebra does not take parameters"
        // This means files have List<algebra.imp.Algebra> where algebra is concrete
        
        String searchDir = "groupimp/src/main/java";
        
        System.out.println("Searching in: " + searchDir);
        scanDirectory(searchDir);
        
        // Also check algebraflow subdirectories
        System.out.println("\n=== Checking algebraflow directory ===\n");
        Path flowPath = Paths.get(searchDir, "algebraflow");
        if (Files.exists(flowPath)) {
            Files.list(flowPath).forEach(file -> {
                String name = file.getFileName().toString();
                
                // Check Java files for problematic patterns
                if (name.endsWith(".java")) {
                    try {
                        String content = new String(Files.readAllBytes(file));
                        
                        // Look for angle bracket patterns with algebra types
                        Pattern p = Pattern.compile("<\\s*[A-Za-z_][A-Za-z0-9_]*[^>]*\\s*>");
                        Matcher m = p.matcher(content);
                        
                        while (m.find()) {
                            int start = content.lastIndexOf('\n', m.start());
                            if (start == -1) start = 0;
                            else start++;
                            
                            // Check if this is a problematic pattern in algebra context
                            String before = content.substring(start, Math.min(content.length(), m.end()));
                            
                            if (before.contains("algebra")) {
                                System.out.println("\nPotential issue at position " + m.start());
                                
                                // Show line with context
                                int nlIdx = content.lastIndexOf('\n', m.start());
                                String line = content.substring(nlIdx + 1, Math.min(content.length(), m.end() + 50));
                                System.out.println(line.trim());
                            }
                        }
                    } catch (Exception e) {
                        // Skip unreadable files
                    }
                }
            });
        }
        
        System.out.println("\n=== Scan complete ===");
    }
}
