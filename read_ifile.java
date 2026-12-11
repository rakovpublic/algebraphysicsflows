// Read IAlgebraFlow.java to inspect for generic errors
import java.nio.file.*;
import java.util.*;

public class read_ifile {
    public static void main(String[] args) throws Exception {
        Path p = Paths.get("groupimp/src/main/java/algebraflow/IAlgebraFlow.java");
        String content = new String(Files.readAllBytes(p));
        // Look for any generic errors
        if (content.contains("<algebra.imp.Algebra>") || 
            content.contains("List<algebra.imp.Algebra>")) {
            System.out.println("Found algebra.generic pattern in IAlgebraFlow.java");
        }
    }
}
