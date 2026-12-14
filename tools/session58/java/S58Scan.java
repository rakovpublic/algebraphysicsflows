package mathematics.topology;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Session 58 T1403/T1404 domain scan driver: args carrierList worker workers out.tsv. Carrier names fF_aP_Q(.json) = face F, alpha P/Q. One JVM per worker. */
public class S58Scan {
    public static void main(String[] a) throws Exception {
        List<String> names=Files.readAllLines(Paths.get(a[0])); int w=Integer.parseInt(a[1]), W=Integer.parseInt(a[2]);
        try(PrintWriter out=new PrintWriter(new FileWriter(a[3],true))) {
            for(int i=0;i<names.size();i++) { if(i%W!=w) continue; String nm=names.get(i).trim().replace(".json",""); if(nm.isEmpty()) continue;
                String[] p=nm.split("_"); int face=Integer.parseInt(p[0].substring(1)); long num=Long.parseLong(p[1].substring(1)), den=Long.parseLong(p[2]);
                long t=System.currentTimeMillis(); RationalMatrix r=Session58P1Integration.carrierScan58(new Rational[]{Rational.of(face),Rational.of(num,den)});
                StringBuilder sb=new StringBuilder(nm); for(int x=0;x<r.rows();x++) for(int y=0;y<r.columns();y++) sb.append('\t').append(r.get(x,y));
                sb.append('\t').append(System.currentTimeMillis()-t); out.println(sb); out.flush(); }
        }
    }
}
