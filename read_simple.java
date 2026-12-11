import java.nio.file.*;

public class read_simple {
    public static void main(String[] args) throws Exception {
        // Try to list files in the algebraflow directory
        System.out.println("=== Listing algebraflow contents ===");
        
        Path dir = Paths.get("groupimp/src/main/java/algebraflow");
        
        try {
            Files.list(dir).forEach(System.out::println);
        } catch (Exception e) {
            System.err.println("Error listing: " + e.getMessage());
            // Check if the directory exists by listing parent
            Path parent = dir.getParent();
            if (parent != null) {
                System.out.println("Trying to list parent: " + parent);
                Files.list(parent).forEach(p -> {
                    System.out.println(p.getFileName());
                    if (Files.isDirectory(p)) {
                        try {
                            Files.list(p).forEach(sub -> System.out.println("  - " + sub.getFileName()));
                        } catch (Exception ex) {}
                    }
                });
            }
        }
        
        // Now read AlgebraFlow.java directly
        System.out.println("\n=== Reading AlgebraFlow.java ===");
        Path algebraFlow = Paths.get("groupimp/src/main/java/algebraflow/AlgebraFlow.java");
        if (Files.exists(algebraFlow)) {
            String content = new String(Files.readAllBytes(algebraFlow));
            System.out.println("File exists, size: " + content.length());
            
            // Check for generic type errors
            checkContent(content, algebraFlow.getFileName().toString());
        } else {
            System.out.println("File not found: " + algebraFlow);
            
            // List contents of parent to see what's there
            Path impDir = Paths.get("groupimp/src/main/java/algebraflow/imp");
            if (Files.exists(impDir)) {
                try {
                    Files.list(impDir).forEach(p -> {
                        System.out.println("Found: " + p.getFileName());
                        checkIfError(p);
                    });
                } catch (Exception e) {}
            }
        }
    }
    
    private static void checkContent(String content, String fileName) throws Exception {
        // Look for List<algebra.imp.Algebra> pattern
        int idx = content.indexOf("List<algebra");
        if (idx != -1) {
            System.out.println("\n=== Found List<algebra in: " + fileName + " ===");
            
            // Find exact position of <
            int angleIdx = content.indexOf("<", idx);
            if (angleIdx != -1) {
                int end = content.indexOf(">", angleIdx + 1);
                String pattern = content.substring(angleIdx, end + 1);
                
                System.out.println("Pattern: " + pattern);
                
                // Check if it's using a concrete type as generic parameter
                if (pattern.contains("algebra.imp.Algebra>")) {
                    System.out.println("^ ERROR: Using concrete algebra type with generics!");
                    
                    // Show line context
                    int nlIdx = content.lastIndexOf('\n', angleIdx);
                    String line = content.substring(nlIdx + 1, Math.min(content.length(), end + 30));
                    System.out.println(line.trim());
                }
            }
        }
    }
    
    private static void checkIfError(Path p) throws Exception {
        String content = new String(Files.readAllBytes(p));
        
        if (content.contains("<algebra.imp.Algebra")) {
            System.out.println("ERROR in: " + p.getFileName());
            
            int idx = content.indexOf("<algebra.imp.Algebra");
            if (idx != -1) {
                int angleIdx = content.indexOf("<", idx);
                int end = content.indexOf(">", angleIdx + 1);
                String line = content.substring(
                    Math.max(0, content.lastIndexOf('\n', angleIdx)) + 1, 
                    Math.min(content.length(), end + 30)
                );
                System.out.println(line.trim());
            }
        }
    }
}
