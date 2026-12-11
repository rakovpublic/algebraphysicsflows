import java.nio.file.*;

public class read_and_check {
    public static void main(String[] args) throws Exception {
        // Read AlgebraFlow.java directly from the file system using Java NIO
        Path path = Paths.get("groupimp/src/main/java/algebraflow/AlgebraFlow.java");
        
        System.out.println("Reading: " + path.toAbsolutePath());
        
        if (!Files.exists(path)) {
            System.out.println("File not found! Trying alternatives...");
            // List files in the directory
            Path parent = path.getParent();
            Files.list(parent).forEach(System.out::println);
            return;
        }
        
        String content = new String(Files.readAllBytes(path));
        System.out.println("Read " + content.length() + " characters\n");
        
        // Now search for the problematic pattern
        int idx = 0;
        while ((idx = content.indexOf("List<algebra.imp.Algebra", idx)) != -1) {
            System.out.println("\n=== FOUND ERROR ===");
            System.out.println("At position " + idx);
            
            // Show context around the error
            int lineStart = content.lastIndexOf('\n', idx);
            if (lineStart == -1) lineStart = 0;
            else lineStart++;
            
            int lineEnd = content.indexOf('\n', idx);
            if (lineEnd == -1) lineEnd = content.length();
            
            String line = content.substring(lineStart, lineEnd).trim();
            System.out.println("Line: " + line);
            
            // Check the exact pattern
            if (line.contains("<algebra.imp.Algebra>")) {
                System.out.println("^ ERROR: This has angle brackets - needs fix!");
            }
            
            idx += 10;
        }
        
        // Also check for other patterns
        System.out.println("\n=== Checking for other patterns ===");
        
        if (content.contains("Map<algebra.imp.Algebra")) {
            System.out.println("FOUND ERROR: Map<algebra.imp.Algebra pattern!");
        }
        
        if (content.contains("<algebra.imp.Algebra>")) {
            System.out.println("FOUND ERROR: Standalone <algebra.imp.Algebra> pattern!");
        }
        
        // Count total algebra references to understand context
        int algCount = content.split("Algebra").length - 1;
        System.out.println("\nTotal 'Algebra' occurrences: " + algCount);
    }
}
