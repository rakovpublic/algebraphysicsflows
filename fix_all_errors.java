import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.*;

public class fix_all_errors {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Fixing All Compilation Errors ===\n");
        
        // Find all files that implement Algebra
        String root = "groupimp/src/main/java/mathematics/numbers";
        Path path = Paths.get(root);
        
        Files.walk(path)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith("Algebra.java"))
            .sorted()
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    
                    // Check for imp.Algebra extension (wrong)
                    if (content.contains("extends imp.Algebra") || 
                        content.contains("extends algebra.imp.Algebra")) {
                        System.out.println("\n--- " + p.toString().replace("\\\\", "/") + "---");
                        System.out.println("ERROR: Extends imp.Algebra instead of implementing algebra.Algebra");
                        
                        // Need to find the class and fix it
                        Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                        if (m.find()) {
                            String className = m.group(1);
                            System.out.println("Class: " + className);
                            
                            // Replace extends imp.Algebra with implements algebra.Algebra
                            content = content.replaceAll(
                                "(public\\s+class\\s+" + className + "\\s+implements\\s+[^;]+)imp\\.Algebra",
                                "$1algebra.Algebra"
                            );
                        }
                    }
                    
                    // Check for toString signature mismatch
                    if (content.contains("@Override") && content.contains("toString")) {
                        System.out.println("- Has @Override on toString, checking signature...");
                    }
                } catch (Exception e) {
                    System.out.println("ERROR reading " + p);
                    e.printStackTrace();
                }
            });
        
        System.out.println("\n=== Fix Analysis Complete ===");
    }
}
