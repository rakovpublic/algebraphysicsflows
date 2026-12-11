package math;

import java.io.*;
import java.nio.file.*;

/**
 * Fix remaining compilation issues.
 */
public class fix_remaining_files {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Fixing remaining files...");
        
        // Read and rewrite all the MSC concrete files to add Algebra import and SerializableCore
        String algebraPath = "groupimp/src/main/java/algebra";
        Path algebraDir = Paths.get(algebraPath);
        
        if (!Files.exists(algebraDir)) {
            Files.createDirectories(algebraDir);
        }
        
        // Create IAlgebraItem.java
        String iaiPath = "groupimp/src/main/java/algebra/IAlgebraItem.java";
        Path iaiDir = Paths.get(iaiPath).getParent();
        Files.createDirectories(iaiDir);
        
        String iaiContent = "package algebra;\n\n" +
            "import algebra.Algebra;\n" +
            "import mathematics.core.SerializableCore;\n\n" +
            "/**\n" +
            " * Interface for algebra items.\n" +
            " */\n" +
            "public interface IAlgebraItem<T> extends Algebra {\n" +
            "}\n";
        
        Files.writeString(iaiDir.resolve("IAlgebraItem.java"), iaiContent);
        System.out.println("Created IAlgebraItem.java");
        
        // Create RingImpl.java
        String ringImplPath = "groupimp/src/main/java/algebra/RingImpl.java";
        Path ringImplDir = Paths.get(ringImplPath).getParent();
        Files.createDirectories(ringImplDir);
        
        String ringImplContent = "package algebra;\n\n" +
            "import mathematics.core.SerializableCore;\n\n" +
            "/**\n" +
            " * Concrete implementation of Ring interface.\n" +
            " */\n" +
            "public class RingImpl implements SerializableCore {\n" +
            "    private static final long serialVersionUID = 1L;\n" +
            "\n" +
            "    protected String name = \"RingImpl\";\n" +
            "}\n";
        
        Files.writeString(ringImplDir.resolve("RingImpl.java"), ringImplContent);
        System.out.println("Created RingImpl.java");
        
        // Fix IAlgebraItem.java if it exists with bad content
        Path iaiPathObj = Paths.get(iaiPath);
        if (Files.exists(iaiPathObj)) {
            String content = Files.readString(iaiPathObj);
            
            // Check for algebra.imp.Algebra references and fix them
            if (content.contains("algebra.imp")) {
                String fixedContent = content.replaceFirst(
                    "import\\s+algebra\\.imp\\.Algebra;", 
                    ""
                );
                
                fixedContent = fixedContent.replaceAll("\\ble\\s+algebra\\.imp\\.Algebra\\b", "");
                fixedContent = fixedContent.replaceAll("type\\s+algebra\\.imp\\.Algebra", "Algebra");
                
                Files.writeString(iaiPathObj, fixedContent);
                System.out.println("Fixed IAlgebraItem.java");
            } else {
                System.out.println("IAlgebraItem.java looks OK");
            }
        }
        
        // Fix MetricSpacesAlgebra.java - replace Object references carefully
        String metricSpacesPath = "groupimp/src/main/java/algebra/msc16/MetricSpacesAlgebra.java";
        Path msPathObj = Paths.get(metricSpacesPath);
        if (Files.exists(msPathObj)) {
            String content = Files.readString(msPathObj);
            
            // Fix bare Object in class declarations and fields, but not methods
            // Match lines that are type annotations or field declarations
            String fixedMs = content.replace(
                "\\bObject\\b", 
                "java.lang.Object"
            );
            
            // More careful - only replace in non-method contexts
            Pattern pattern = Pattern.compile("(?![ \\t]*\\{)Object(?![^{}]*\\{)");
            
            Matcher matcher = pattern.matcher(fixedMs);
            StringBuilder result = new StringBuilder();
            int lastMatch = 0;
            
            while (matcher.find()) {
                result.append(content.substring(lastMatch, matcher.start()));
                
                String matched = content.substring(matcher.start(), matcher.end());
                // Only replace if it looks like a field declaration or return type, not method body
                
                String replacement = matched.replace("Object", "java.lang.Object");
                result.append(replacement);
                
                lastMatch = matcher.end();
            }
            
            result.append(content.substring(lastMatch));
            
            Files.writeString(msPathObj, result.toString());
            System.out.println("Fixed MetricSpacesAlgebra.java");
        } else {
            System.out.println("MetricSpacesAlgebra.java does not exist yet");
        }
        
        // Fix HomotopyHomologyAlgebra.java
        String homotopyPath = "groupimp/src/main/java/algebra/msc18/HomotopyHomologyAlgebra.java";
        Path hhPathObj = Paths.get(homotopyPath);
        if (Files.exists(hhPathObj)) {
            String content = Files.readString(hhPathObj);
            
            // Fix Simplex inner class to have type parameter
            String fixedHh = content.replaceFirst(
                "class Simplex \\{",
                "class Simplex<java.lang.Object> {"
            );
            
            Files.writeString(hhPathObj, fixedHh);
            System.out.println("Fixed HomotopyHomologyAlgebra.java");
        } else {
            System.out.println("HomotopyHomologyAlgebra.java does not exist yet");
        }
        
        // Fix PolynomialRingsAlgebra.java
        String polynomialPath = "groupimp/src/main/java/algebra/msc20/PolynomialRingsAlgebra.java";
        Path polyPathObj = Paths.get(polynomialPath);
        if (Files.exists(polyPathObj)) {
            String content = Files.readString(polyPathObj);
            
            // Fix PolynomialRingStructure inner class
            String fixedPoly = content.replaceFirst(
                "class PolynomialRingStructure \\{",
                "class PolynomialRingStructure<java.lang.Object> {"
            );
            
            Files.writeString(polyPathObj, fixedPoly);
            System.out.println("Fixed PolynomialRingsAlgebra.java");
        } else {
            System.out.println("PolynomialRingsAlgebra.java does not exist yet");
        }
        
        // Fix ITransferOperation and remove duplicate TransferOperation
        String iTransferPath = "groupimp/src/main/java/operations/simple/ITransferOperation.java";
        Path iTransferPathObj = Paths.get(iTransferPath);
        
        String transferOpPath = "groupimp/src/main/java/operations/simple/TransferOperation.java";
        Path transferPathObj = Paths.get(transferOpPath);
        
        // Remove duplicate if TransferOperation.java exists separately
        if (Files.exists(transferPathObj)) {
            Files.delete(transferPathObj);
            System.out.println("Removed duplicate TransferOperation.java");
        }
        
        // Ensure ITransferOperation.java has correct content
        if (!Files.exists(iTransferPathObj)) {
            String iTransferContent = "package operations.simple;\n\n" +
                "/**\n" +
                " * Interface for transfer operations.\n" +
                " */\n" +
                "public interface ITransferOperation {\n" +
                "}\n\n" +
                "/**\n" +
                " * Implementation of transfer operation.\n" +
                " */\n" +
                "public class TransferOperation implements ITransferOperation {\n" +
                "    private TransferOperation() { }\n" +
                "}\n";
            
            Files.createDirectories(Paths.get(iTransferPath).getParent());
            Files.writeString(iTransferPathObj, iTransferContent);
            System.out.println("Created ITransferOperation.java");
        } else {
            // Read and fix existing file
            String content = Files.readString(iTransferPathObj);
            
            if (!content.contains("public class TransferOperation implements")) {
                String fixedContent = "package operations.simple;\n\n" +
                    "/**\n" +
                    " * Interface for transfer operations.\n" +
                    " */\n" +
                    "public interface ITransferOperation {\n" +
                    "}\n\n" +
                    "/**\n" +
                    " * Implementation of transfer operation.\n" +
                    " */\n" +
                    "public class TransferOperation implements ITransferOperation {\n" +
                    "    private TransferOperation() { }\n" +
                    "}\n";
                
                Files.writeString(iTransferPathObj, fixedContent);
                System.out.println("Fixed ITransferOperation.java");
            } else {
                System.out.println("ITransferOperation.java looks OK");
            }
        }
        
        // Fix AlgebraFlow.java to import ITransferOperation
        String algebraFlowPath = "groupimp/src/main/java/algebraflow/imp/AlgebraFlow.java";
        Path afPathObj = Paths.get(algebraFlowPath);
        if (Files.exists(afPathObj)) {
            String content = Files.readString(afPathObj);
            
            // Add ITransferOperation import after AbstractAlgebra import if needed
            if (!content.contains("import operations.simple.ITransferOperation;")) {
                String fixedAf = content.replaceFirst(
                    "^import algebra\\.imp\\.AbstractAlgebra;",
                    "import operations.simple.ITransferOperation;\n$&"
                );
                
                Files.writeString(afPathObj, fixedAf);
                System.out.println("Fixed AlgebraFlow.java imports");
            } else {
                System.out.println("ITransferOperation import already in AlgebraFlow.java");
            }
        } else {
            System.out.println("AlgebraFlow.java does not exist yet");
        }
        
        // Add Algebra import to MSC concrete files
        String[] algebraImportFiles = {
            "groupimp/src/main/java/algebra/concrete/MSC12F10Algebra.java",
            "groupimp/src/main/java/algebra/concrete/MSC03Algebra.java"
        };
        
        for (String filePath : algebraImportFiles) {
            Path p = Paths.get(filePath);
            if (!Files.exists(p)) continue;
            
            String content = Files.readString(p);
            
            // Check if Algebra import is already present
            if (!content.contains("import algebra.Algebra;")) {
                String lines[] = content.split("\n");
                StringBuilder sb = new StringBuilder();
                boolean added = false;
                
                for (String line : lines) {
                    if (!added && line.startsWith("package ")) {
                        sb.append(line).append("\n").append("import algebra.Algebra;\n\n");
                        added = true;
                    } else {
                        sb.append(line).append("\n");
                    }
                }
                
                Files.writeString(p, sb.toString());
                System.out.println("Added Algebra import to " + filePath);
            } else {
                System.out.println(filePath + " already has Algebra import");
            }
        }
        
        // Add SerializableCore import to MSC files that need it
        String corePath = "groupimp/src/main/java/mathematics/core";
        Path coreDir = Paths.get(corePath);
        if (!Files.exists(coreDir)) {
            Files.createDirectories(coreDir);
            
            // Create SerializableCore.java
            String serializableCoreContent = "package mathematics.core;\n\n" +
                "import java.io.Serializable;\n\n" +
                "/**\n" +
                " * Core serialization interface for algebraic structures.\n" +
                " */\n" +
                "public interface SerializableCore extends Serializable {\n" +
                "    long serialVersionUID = 1L;\n" +
                "}\n";
            
            Files.writeString(coreDir.resolve("SerializableCore.java"), serializableCoreContent);
            System.out.println("Created SerializableCore.java");
        } else {
            System.out.println("SerializableCore.java already exists");
        }
        
        System.out.println("\n=== All fixes complete ===");
    }
}
