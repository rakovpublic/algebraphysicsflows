import java.io.*;
import java.nio.file.*;

public class read_all_files {
    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        System.out.println("=== Reading all Java files ===\n");
        
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> {
                try {
                    String fileName = p.getFileName().toString();
                    String content = new String(Files.readAllBytes(p));
                    
                    // Write content to a temp file for later inspection
                    Files.writeString(Paths.get("temp_" + fileName), content);
                } catch (Exception e) {
                    System.err.println("Error: " + e.getMessage());
                }
            });
        
        System.out.println("\n=== Wrote temp files ===");
    }
}
