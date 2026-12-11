import java.nio.file.*;

public class read_files {
    public static void main(String[] args) throws Exception {
        String[] files = {
            "groupimp/src/main/java/algebraflow/AlgebraFlow.java",
            "groupimp/src/main/java/algebraflow/IAlgebraFlow.java",
            "groupimp/src/main/java/algebraflow/IPhysicsFlow.java"
        };
        
        for (String file : files) {
            Path p = Paths.get(file);
            if (Files.exists(p)) {
                String content = new String(Files.readAllBytes(p));
                System.out.println("=== " + file + " ===");
                
                // Check each line for problematic patterns
                int pos = 0;
                while ((pos = content.indexOf("algebra.imp.Algebra", pos)) != -1) {
                    int lineStart = content.lastIndexOf('\n', pos);
                    int lineEnd = content.indexOf('\n', pos);
                    if (lineEnd == -1) lineEnd = content.length();
                    
                    String line = content.substring(lineStart + 1, lineEnd);
                    System.out.println("Line: " + line.trim());
                    
                    // Check for angle brackets around the type
                    if (line.contains("<algebra.imp.Algebra>") || 
                        line.contains("<algebra.imp.Algebra,")) {
                        System.out.println("^^^^ ERROR: Generic type found!");
                    }
                    
                    pos = lineEnd;
                }
            }
        }
    }
}
