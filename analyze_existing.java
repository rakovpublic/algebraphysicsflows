import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.*;

public class analyze_existing {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Analyzing Algebra Physics Flow Architecture ===\n");
        
        // Core interface files
        String[] coreFiles = {
            "groupimp/src/main/java/mathematics/core/AbstractAlgebra.java",
            "groupimp/src/main/java/mathematics/core/MathTool.java",
            "groupimp/src/main/java/mathematics/core/Domain.java",
            "groupimp/src/main/java/algebra/Algebra.java"
        };
        
        // MSC Algebra implementations  
        String[] mscFiles = {
            "groupimp/src/main/java/mathematics/numbers/MSC03Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC04Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC06Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC11Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC15Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC17Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC18Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC19Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC20Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC26Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC34Algebra.java",
            "groupimp/src/main/java/mathematics/numbers/MSC35Algebra.java"
        };
        
        // Domain implementations
        String[] numberFiles = {
            "groupimp/src/main/java/mathematics/numbers/Rational.java",
            "groupimp/src/main/java/mathematics/numbers/RationalComplex.java",
            "groupimp/src/main/java/mathematics/numbers/RationalQuaternion.java",
            "groupimp/src/main/java/mathematics/numbers/RationalOctonion.java"
        };
        
        // Structures  
        String[] structureFiles = {
            "groupimp/src/main/java/mathematics/structures/Group.java",
            "groupimp/src/main/java/mathematics/structures/Ring.java",
            "groupimp/src/main/java/mathematics/structures/Field.java",
            "groupimp/src/main/java/mathematics/structures/VectorSpace.java",
            "groupimp/src/main/java/mathematics/structures/LieAlgebra.java"
        };
        
        // Read core files and print summary
        for (String file : coreFiles) {
            System.out.println("\n--- Reading: " + file + "---");
            try {
                String content = new String(Files.readAllBytes(Paths.get(file)));
                long lines = content.lines().count();
                // Extract class name
                Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                if (m.find()) {
                    System.out.println("Class: " + m.group(1) + " (" + lines + " lines)");
                } else if (content.contains("interface")) {
                    Matcher iM = Pattern.compile("(?:public\\s+)?interface\\s+(\\w+)").matcher(content);
                    if (iM.find()) System.out.println("Interface: " + iM.group(1) + " (" + lines + " lines)");
                }
            } catch (Exception e) {
                System.out.println("  ERROR reading file");
            }
        }
        
        // Read MSC implementations
        for (String file : mscFiles) {
            System.out.println("\n--- MSC Implementation: " + file + "---");
            try {
                String content = new String(Files.readAllBytes(Paths.get(file)));
                long lines = content.lines().count();
                Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                if (m.find()) System.out.println("  Class: " + m.group(1) + " (" + lines + " lines)");
            } catch (Exception e) {
                System.out.println("  ERROR reading file");
            }
        }
        
        // Read structure implementations  
        for (String file : structureFiles) {
            System.out.println("\n--- Structure: " + file + "---");
            try {
                String content = new String(Files.readAllBytes(Paths.get(file)));
                long lines = content.lines().count();
                Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                if (m.find()) System.out.println("  Class: " + m.group(1) + " (" + lines + " lines)");
            } catch (Exception e) {
                System.out.println("  ERROR reading file");
            }
        }
        
        // Read number implementations
        for (String file : numberFiles) {
            System.out.println("\n--- Number: " + file + "---");
            try {
                String content = new String(Files.readAllBytes(Paths.get(file)));
                long lines = content.lines().count();
                Matcher m = Pattern.compile("(?:public\\s+)?class\\s+(\\w+)").matcher(content);
                if (m.find()) System.out.println("  Class: " + m.group(1) + " (" + lines + " lines)");
            } catch (Exception e) {
                System.out.println("  ERROR reading file");
            }
        }
        
        System.out.println("\n=== Analysis Complete ===");
    }
}
