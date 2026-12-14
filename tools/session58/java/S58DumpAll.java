package mathematics.topology;

import java.nio.file.*;
import java.util.*;

/** Session 58 audit tool (not production): one JVM dumping the raw native generators (S57Dump format) for every carrier in a list: args list outDir. */
public class S58DumpAll {
    public static void main(String[] a) throws Exception {
        for(String line:Files.readAllLines(Paths.get(a[0]))) { String nm=line.trim().replace(".json",""); if(nm.isEmpty()) continue; String[] p=nm.split("_");
            S57Dump.main(new String[]{p[0].substring(1),p[1].substring(1)+"/"+p[2],a[1]+"/"+nm+".json"}); }
    }
}
