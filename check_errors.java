import java.nio.file.*;
import java.io.*;
import java.util.stream.*;

public class check_errors {
    public static void main(String[] args) throws Exception {
        String dir = "groupimp/src/main/java";
        
        // Find all Java files in the directory tree
        List<Path> files = Files.walk(Paths.get(dir))
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .collect(Collectors.toList());
        
        System.out.println("Found " + files.size() + " Java files\n");
        
        for (Path f : files) {
            String content = new String(Files.readAllBytes(f));
            
            // Check for the problematic pattern: List<algebra.imp.Algebra> or similar
            if (hasGenericError(content)) {
                System.out.println("=== ERROR in: " + f.getFileName() + " ===");
                printErrors(content, f.getFileName().toString());
            }
        }
        
        System.out.println("\n=== Check complete ===");
    }
    
    private static boolean hasGenericError(String content) {
        // Look for List<algebra.imp.Algebra> or similar patterns
        return content.contains("List<algebra") || 
               content.contains("<algebra.imp.Algebra");
    }
    
    private static void printErrors(String content, String fileName) {
        int idx = 0;
        while ((idx = content.indexOf("List<", idx)) != -1) {
            if (idx < content.length() && content.substring(idx).length() < 100 && 
                content.substring(idx).contains("algebra")) {
                System.out.println("Found List< at position " + idx);
                // Show the line context
                int nlIdx = content.lastIndexOf('\n', idx);
                if (nlIdx == -1) nlIdx = 0;
                else nlIdx++;
                String line = content.substring(nlIdx, Math.min(content.length(), idx + 150));
                System.out.println(line.replace("\n", "\\n"));
            }
            idx += 10;
        }
        
        // Also check for Map<algebra.imp.Algebra
        idx = 0;
        while ((idx = content.indexOf("Map<algebra.imp.Algebra", idx)) != -1) {
            System.out.println("Found Map<algebra.imp.Algebra at position " + idx);
            break;
        }
    }
}
