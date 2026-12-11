import java.nio.file.*;
import java.io.*;

public class find_errors_simple {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Generic Type Error Scanner ===\n");
        
        // Check the algebra/imp directory
        checkAlgebraImp();
        
        // Check algebraflow files
        checkAlgebraFlow();
        
        // Check groupimp/src/main/java/algebraflow directory
        checkAlgebraFlowDir();
    }
    
    private static void checkAlgebraImp() throws Exception {
        System.out.println("--- Checking algebra/imp/ directory ---");
        
        Path impDir = Paths.get("groupimp/src/main/java/algebra/imp");
        Files.list(impDir).forEach(p -> {
            String name = p.getFileName().toString();
            if (name.equals("Algebra.java")) {
                checkFile(p);
            }
        });
    }
    
    private static void checkAlgebraFlow() throws Exception {
        System.out.println("\n--- Checking algebraflow files ---");
        
        // List contents of the algebraflow directory
        Path flowDir = Paths.get("groupimp/src/main/java/algebraflow");
        Files.list(flowDir).forEach(p -> {
            String name = p.getFileName().toString();
            if (name.equals("AlgebraFlow.java") || 
                name.equals("IAlgebraFlow.java") ||
                name.equals("IPhysicsFlow.java")) {
                checkFile(p);
            }
        });
    }
    
    private static void checkAlgebraFlowDir() throws Exception {
        System.out.println("\n--- Checking groupimp/src/main/java/algebraflow/imp ---");
        
        Path impSubdir = Paths.get("groupimp/src/main/java/algebraflow/imp");
        if (Files.exists(impSubdir)) {
            Files.list(impSubdir).forEach(p -> {
                String name = p.getFileName().toString();
                System.out.println("Found: " + name);
                checkFile(p);
            });
        } else {
            System.out.println("Directory does not exist: " + impSubdir);
        }
    }
    
    private static void checkFile(Path file) throws Exception {
        String content = new String(Files.readAllBytes(file));
        
        // Look for problematic patterns
        if (content.contains("<algebra.imp.Algebra")) {
            System.out.println("\n=== ERROR in: " + file.getFileName() + " ===");
            
            // Find all occurrences
            int idx = 0;
            while ((idx = content.indexOf("<algebra", idx)) != -1) {
                // Show context
                int nlIdx = content.lastIndexOf('\n', idx);
                if (nlIdx == -1) nlIdx = 0;
                else nlIdx++;
                
                String line = content.substring(nlIdx, Math.min(content.length(), idx + 150));
                System.out.println(line.trim());
                
                // Check if this is a generic error
                if (content.indexOf("<", idx) != -1 && 
                    content.indexOf(">", content.indexOf("<", idx) + 1) == -1 ||
                    content.substring(content.indexOf("<", idx), 
                                    content.indexOf("<", idx) + 50).contains("> Algebra")) {
                    
                    System.out.println("^-- Potential generic usage issue");
                }
                
                idx += 30;
            }
        }
    }
}
