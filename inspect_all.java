import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.*;

public class inspect_all {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Inspecting MSC Algebra Implementations ===\n");
        
        String root = "groupimp/src/main/java/mathematics/numbers";
        Path path = Paths.get(root);
        
        // Find all .java files in numbers directory
        Files.walk(path)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .sorted()
            .forEach(p -> {
                try {
                    String content = new String(Files.readAllBytes(p));
                    // Check if it implements Algebra interface
                    if (content.contains("implements Algebra")) {
                        System.out.println("\n--- " + p.toString().replace("\\\\", "/") + " ---");
                        
                        // Extract class name
                        Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                        if (m.find()) {
                            System.out.println("Class: " + m.group(1));
                        }
                        
                        // Check for common issues
                        if (content.contains("imp.Algebra")) {
                            System.out.println("  WARNING: Extends imp.Algebra instead of implementing algebra.Algebra");
                        }
                        if (content.contains("abstract class") && !content.contains("extends")) {
                            System.out.println("  INFO: Abstract class definition");
                        }
                        
                        // Check for zero/one method signatures
                        String name = m.find() ? m.group(1) : "unknown";
                        if (name.contains("Algebra")) {
                            // Show key methods
                            Matcher mz = Pattern.compile(".*\\bpublic Object\\s+zero\\(\\).*").matcher(content);
                            Matcher mo = Pattern.compile(".*\\bpublic Object\\s+one\\(\\).*").matcher(content);
                            
                            if (!mz.find()) System.out.println("  WARNING: Missing public Object zero()");
                            if (!mo.find()) System.out.println("  WARNING: Missing public Object one()");
                        }
                    }
                } catch (Exception e) {
                    // ignore
                }
            });
        
        System.out.println("\n=== Inspection Complete ===");
    }
}
