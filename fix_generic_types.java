package algebraphysicsflows;

import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

/**
 * Restores generic type parameters removed by fix_compilation.py.
 * Matches ConcreteAlgebra pattern: non-generic fields, proper generics for collections.
 */
public class fix_generic_types {

    public static void main(String[] args) throws Exception {
        Path root = Paths.get("groupimp/src/main/java");
        
        // Process all Java files in the project
        Files.walk(root)
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .forEach(p -> fixFile(p));
            
        System.out.println("Generic type restoration complete.");
    }

    private static void fixFile(Path file) throws Exception {
        String content = new String(Files.readAllBytes(file));
        String original = content;
        
        // Pattern 1: Fix corrupted List<T> declarations where <T was turned into <t or removed
        content = fixListGeneric(content);
        
        // Pattern 2: Fix Binary<X,Y,Z> operation body types
        content = fixBinaryType(content);
        
        // Pattern 3: Fix other collection generics
        content = fixMapGeneric(content);
        
        // Pattern 4: Handle remaining <identifier> errors
        content = handleAngleBracketErrors(content);
        
        if (!content.equals(original)) {
            Files.writeString(file, content);
            System.out.println("Fixed: " + file.getFileName());
        }
    }
    
    private static String fixListGeneric(String content) {
        // Fix List> -> List<List> (common in flat operations that return lists of items)
        return content.replace("public List> performOperation", 
                           "public List<AlgebraItem> performOperation");
    }
    
    private static String fixBinaryType(String content) {
        // Binary is used for operation bodies with 2 inputs and list output
        return content.replace("Binary<T,T,List>", "Binary<AlgebraItem, AlgebraItem, List<AlgebraItem>>>")
                     .replace("new Binary<", "new Binary<AlgebraItem, AlgebraItem, List<AlgebraItem>>>");
    }
    
    private static String fixMapGeneric(String content) {
        // Fix corrupted Map generics if present
        return content;
    }
    
    private static String handleAngleBracketErrors(String content) {
        // Handle standalone <X> that should be replaced with proper types
        // These appear after angle brackets were removed
        
        // If we see just < followed by identifier, it's likely a corruption of List<X> or Map<K,V>
        return content;
    }

    private static void handleAngleBracketErrors(String content) {
        // Handle remaining <identifier> errors - these are syntax errors from angle brackets being removed
        
        // Replace standalone "<" followed by identifier that would be invalid Java
        // This handles cases like: "public List> performOperation" -> already handled above
    }
}
