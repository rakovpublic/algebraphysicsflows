package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.topology.CascadeHistory;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.EventResults;
import mathematics.topology.StructuralResults;
import mathematics.topology.S100Results;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 100 typed graph (resource {@code /mathematics/session100-typed-graph.tsv}): every S100 operation node with its algebra, input and output types and prerequisites. Used by the
 * pipeline runner and the typed flows to check output types and upstream order. Orchestration only.
 */
public final class Session100TypedGraph {
    private Session100TypedGraph() {}
    public static final class Node { public final String id, kind, family, algebra, input, output, rule; public final List<String> prerequisites;
        Node(String[] c) { id = c[0]; kind = c[1]; family = c[2]; algebra = c[3]; input = c[4]; output = c[5]; prerequisites = c[6].equals("-") ? Collections.emptyList() : Collections.unmodifiableList(Arrays.asList(c[6].split(","))); rule = c[7]; } }
    private static Map<String, Node> NODES;
    public static synchronized Map<String, Node> nodes() { if (NODES != null) return NODES; Map<String, Node> m = new LinkedHashMap<>();
        try (InputStream in = Session100TypedGraph.class.getResourceAsStream("/mathematics/session100-typed-graph.tsv")) { if (in == null) throw MathFailure.undefined("session100-typed-graph.tsv missing");
            BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)); String line; while ((line = r.readLine()) != null) { if (line.startsWith("#") || line.trim().isEmpty()) continue; String[] c = line.split("\t"); if (c.length != 8) throw MathFailure.invalid("typed graph row needs 8 columns: " + line); if (m.put(c[0], new Node(c)) != null) throw MathFailure.invalid("duplicate node " + c[0]); } }
        catch (IOException e) { throw MathFailure.undefined("typed graph unreadable: " + e.getMessage()); }
        for (Node n : m.values()) for (String p : n.prerequisites) if (!m.containsKey(p)) throw MathFailure.invalid("dangling prerequisite " + p + " of " + n.id);
        NODES = Collections.unmodifiableMap(m); return NODES; }
    public static Node node(String id) { Node n = nodes().get(id); if (n == null) throw MathFailure.invalid("operation not in the S100 typed graph: " + id); return n; }
    /** Resolve trusted graph declarations to actual classes;never admit a lookalike simple name. */
    public static Class<?> outputType(String op){Node n=node(op);if(n.kind.equals("REJECT"))throw MathFailure.invalid("rejection node has no producing output: "+op);switch(n.output){case "Boolean":return Boolean.class;case "RationalVector":return RationalVector.class;case "CascadeHistory":return CascadeHistory.class;case "LocalCarrierAtlas":return LocalCarrierAtlas.class;case "SST100Inputs":return SST100Inputs.class;case "SST100Result":return SST100Result.class;case "ResetMapResult":return EventResults.ResetMapResult.class;case "ConstraintPreservationResult":return EventResults.ConstraintPreservationResult.class;case "CascadeResult":return StructuralResults.CascadeResult.class;default:if(!n.output.matches("[A-Za-z][A-Za-z0-9]*"))throw MathFailure.invalid("invalid graph output type "+n.output);try{return Class.forName(S100Results.class.getName()+"$"+n.output,false,S100Results.class.getClassLoader());}catch(ClassNotFoundException e){throw MathFailure.undefined("no concrete graph output class for "+op+": "+n.output);}}}
    public static <T> T checkOutput(String op,T result){Class<?> expected=outputType(op);if(result==null||result.getClass()!=expected)throw MathFailure.invalid("typed graph: "+op+" declared "+expected.getName()+" but produced "+(result==null?"null":result.getClass().getName()));return result;}
}
