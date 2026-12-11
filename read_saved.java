import java.nio.file.*;
import java.io.*;
import java.util.regex.Pattern;

public class read_saved {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Reading saved scan results ===\n");
        
        Path file = Paths.get("C:/Users/dmytro/AppData/Local/Temp/.tmpJsUQxI/stdout-1");
        
        if (!Files.exists(file)) {
            System.err.println("File not found: " + file);
            return;
        }
        
        // Read the entire file and look for errors
        String content = new String(Files.readAllBytes(file));
        
        // Look for error messages
        Pattern errorPattern = Pattern.compile("error|ERROR");
        Matcher m = errorPattern.matcher(content);
        
        while (m.find()) {
            int start = Math.max(0, m.start() - 100);
            int end = Math.min(content.length(), m.end() + 100);
            
            System.out.println("\n=== Context around position " + m.start() + " ===");
            String snippet = content.substring(start, end);
            
            // Print the snippet with line numbers
            printWithLineNumbers(snippet);
        }
        
        System.out.println("\n=== Complete file length: " + content.length() + " bytes ===");
    }
    
    private static void printWithLineNumbers(String text) throws Exception {
        String[] lines = text.split("\n", -1);
        int lineNum = 1;
        
        for (String line : lines) {
            System.out.println("Line " + lineNum + ": " + line.trim());
            lineNum++;
        }
    }
}
