package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 67 (T2151-T2200, T2161-T2168) typed six-path graph. Specification: classpath resource {@code /mathematics/session67-typed-graph.tsv} (one row per node:
 * id, path, layer, regime, kind NODE/MAP/EXT/GATE/SINK, own-claim status, evidence grade, all_of, any_of (alternatives separated by '|', members by ','),
 * continuum_req, level, source, op, scope). The own claim of a node is the evidence for the node itself; its propagated status is computed here from the own claim and
 * the dependencies (never declared):
 * <ul>
 * <li>own INPUT (extension X): CONDITIONAL on {X}; own NUMERICAL / FALSIFIED / NO_GO_SCOPED / UNDERDETERMINED / BLOCKED / OPEN: that status.</li>
 * <li>own PROVED: every all_of dependency and the best any_of alternative must hold; a failing dependency gives BLOCKED, a numerical one NUMERICAL, conditional ones
 * CONDITIONAL with the union of the conditions, otherwise DERIVED. A dependency listed in continuum_req whose regime is not CONTINUUM never holds.</li>
 * <li>Scenario predicate sat(n, S): extension X holds iff X in S; a node with a PROVED own claim holds iff its dependencies hold; every other node fails.
 * Scenario evaluation is counterfactual and never changes statuses.</li>
 * <li>Validation: dependencies exist, the graph is acyclic, a dependency between two different paths (P1..P6) is only allowed from a MAP node, continuum_req is a
 * subset of the dependencies.</li>
 * </ul>
 * Status codes: 0 DERIVED, 1 CONDITIONAL, 2 NUMERICAL, 3 FALSIFIED, 4 NO_GO_SCOPED, 5 UNDERDETERMINED, 6 BLOCKED, 7 OPEN.
 */
public final class Session67TypedGraph {
    static final String[] STATUS={"DERIVED","CONDITIONAL","NUMERICAL","FALSIFIED","NO_GO_SCOPED","UNDERDETERMINED","BLOCKED","OPEN"};
    static final class Node { String id, path, layer, regime, kind, own, grade, level, source, op, scope; List<String> all=new ArrayList<>(); List<List<String>> any=new ArrayList<>(); Set<String> creq=new HashSet<>(); }
    final List<Node> nodes=new ArrayList<>(); final Map<String,Node> byId=new LinkedHashMap<>(); final List<String> ext=new ArrayList<>(); final List<String> violations=new ArrayList<>();

    static List<String> split(String s,String sep) { List<String> out=new ArrayList<>(); if(s.equals("-")||s.isEmpty()) return out; for(String x:s.split(java.util.regex.Pattern.quote(sep))) if(!x.isEmpty()) out.add(x.trim()); return out; }
    static Session67TypedGraph SPEC;
    static synchronized Session67TypedGraph spec() { if(SPEC==null) SPEC=load(); return SPEC; }
    static Session67TypedGraph load() {
        Session67TypedGraph g=new Session67TypedGraph();
        try(InputStream in=Session67TypedGraph.class.getResourceAsStream("/mathematics/session67-typed-graph.tsv")) { if(in==null) throw MathFailure.undefined("typed graph resource missing");
            BufferedReader r=new BufferedReader(new InputStreamReader(in,StandardCharsets.UTF_8)); String line;
            while((line=r.readLine())!=null) { if(line.startsWith("#")||line.trim().isEmpty()) continue; String[] c=line.split("\t",-1); if(c.length!=14) throw MathFailure.invalid("typed graph row needs 14 columns: "+line);
                Node n=new Node(); n.id=c[0]; n.path=c[1]; n.layer=c[2]; n.regime=c[3]; n.kind=c[4]; n.own=c[5]; n.grade=c[6]; n.all.addAll(split(c[7],","));
                for(String alt:split(c[8],"|")) n.any.add(split(alt,",")); n.creq.addAll(split(c[9],",")); n.level=c[10]; n.source=c[11]; n.op=c[12]; n.scope=c[13];
                g.add(n); } } catch(java.io.IOException e) { throw MathFailure.undefined("typed graph resource unreadable"); }
        g.validate(); return g; }
    void add(Node n) { if(byId.containsKey(n.id)) throw MathFailure.invalid("duplicate node "+n.id); nodes.add(n); byId.put(n.id,n); if(n.kind.equals("EXT")) ext.add(n.id); }
    List<String> deps(Node n) { List<String> d=new ArrayList<>(n.all); for(List<String> a:n.any) d.addAll(a); return d; }
    void validate() { violations.clear();
        for(Node n:nodes) { for(String d:deps(n)) { Node m=byId.get(d); if(m==null) { violations.add("missing:"+n.id+"->"+d); continue; }
                boolean cross=!n.path.equals(m.path)&&!n.path.equals("X")&&!m.path.equals("X"); if(cross&&!n.kind.equals("MAP")) violations.add("cross-path-without-map:"+n.id+"->"+d); }
            for(String c:n.creq) if(!deps(n).contains(c)) violations.add("continuum-req-not-dependency:"+n.id+"->"+c); }
        // acyclic (DFS)
        Map<String,Integer> col=new HashMap<>(); for(Node n:nodes) if(cyc(n.id,col)) { violations.add("cycle:"+n.id); break; } }
    boolean cyc(String id,Map<String,Integer> col) { Integer c=col.get(id); if(c!=null) return c==1; col.put(id,1); Node n=byId.get(id); if(n!=null) for(String d:deps(n)) if(byId.containsKey(d)&&cyc(d,col)) return true; col.put(id,2); return false; }

    // ---------------------------------------------------------------- propagation
    static final class Res { int kind; TreeSet<String> cond=new TreeSet<>(); Res(int k) { kind=k; } } // kind 0 OK, 1 NUM, 2 FAIL
    final Map<String,Integer> status=new HashMap<>(); final Map<String,TreeSet<String>> conds=new HashMap<>();
    int status(String id) { Integer s=status.get(id); if(s!=null) return s; Node n=byId.get(id); int st; TreeSet<String> cd=new TreeSet<>();
        switch(n.own) { case "INPUT": st=1; cd.add(id); break; case "NUMERICAL": st=2; break; case "FALSIFIED": st=3; break; case "NO_GO_SCOPED": st=4; break; case "UNDERDETERMINED": st=5; break; case "BLOCKED": st=6; break; case "OPEN": st=7; break;
            case "PROVED": { Res r=requirement(n); if(r.kind==2) st=6; else if(r.kind==1) st=2; else if(r.cond.isEmpty()) st=0; else { st=1; cd.addAll(r.cond); } break; }
            default: throw MathFailure.invalid("unknown own status "+n.own); }
        status.put(id,st); conds.put(id,cd); return st; }
    Res dep(Node n,String d) { Node m=byId.get(d); if(m==null) return new Res(2); if(n.creq.contains(d)&&!m.regime.equals("CONTINUUM")) return new Res(2); int s=status(d);
        if(s==0) return new Res(0); if(s==1) { Res r=new Res(0); r.cond.addAll(conds.get(d)); return r; } if(s==2) return new Res(1); return new Res(2); }
    Res and(Node n,List<String> ds) { Res r=new Res(0); for(String d:ds) { Res x=dep(n,d); if(x.kind>r.kind) r.kind=x.kind; r.cond.addAll(x.cond); } if(r.kind!=0) r.cond.clear(); return r; }
    Res requirement(Node n) { Res r=and(n,n.all); if(!n.any.isEmpty()) { Res best=null; for(List<String> alt:n.any) { Res a=and(n,alt); if(best==null||better(a,best)) best=a; }
            if(best.kind>r.kind) r.kind=best.kind; r.cond.addAll(best.cond); if(r.kind!=0) r.cond.clear(); } return r; }
    static boolean better(Res a,Res b) { if(a.kind!=b.kind) return a.kind<b.kind; if(a.cond.size()!=b.cond.size()) return a.cond.size()<b.cond.size(); return String.join(",",a.cond).compareTo(String.join(",",b.cond))<0; }

    // ---------------------------------------------------------------- scenario predicate
    boolean sat(String id,Set<String> S,Set<String> forceProved,Set<String> forceFail,Map<String,Boolean> memo) { Boolean b=memo.get(id); if(b!=null) return b; Node n=byId.get(id); boolean v;
        if(forceFail.contains(id)) v=false; else if(n.own.equals("INPUT")) v=S.contains(id); else if(!n.own.equals("PROVED")&&!forceProved.contains(id)) v=false;
        else { v=true; for(String d:n.all) v&=satDep(n,d,S,forceProved,forceFail,memo); if(v&&!n.any.isEmpty()) { boolean any=false; for(List<String> alt:n.any) { boolean a=true; for(String d:alt) a&=satDep(n,d,S,forceProved,forceFail,memo); any|=a; } v=any; } }
        memo.put(id,v); return v; }
    boolean satDep(Node n,String d,Set<String> S,Set<String> fp,Set<String> ff,Map<String,Boolean> memo) { Node m=byId.get(d); if(m==null) return false; if(n.creq.contains(d)&&!m.regime.equals("CONTINUUM")) return false; return sat(d,S,fp,ff,memo); }
    boolean sat(String id,Set<String> S) { return sat(id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),new HashMap<>()); }
    Set<String> scenario(int mask) { Set<String> S=new HashSet<>(); for(int i=0;i<ext.size();i++) if((mask>>i&1)!=0) S.add(ext.get(i)); return S; }
    Set<String> changed(int mask) { Set<String> S=scenario(mask), out=new TreeSet<>(); Map<String,Boolean> m0=new HashMap<>(), m1=new HashMap<>();
        for(Node n:nodes) if(!n.kind.equals("EXT")&&sat(n.id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),m1)&&!sat(n.id,Collections.<String>emptySet(),Collections.<String>emptySet(),Collections.<String>emptySet(),m0)) out.add(n.id); return out; }
    Set<String> ancestors(String id) { Set<String> out=new TreeSet<>(); Deque<String> st=new ArrayDeque<>(); st.push(id); while(!st.isEmpty()) { Node n=byId.get(st.pop()); for(String d:deps(n)) if(out.add(d)) st.push(d); } return out; }
    /** Minimum repair set under all extensions: smallest set of non-proved, non-extension ancestors whose own claims, if proved, make the sink hold (size, then lexicographic). */
    List<String> minRepair(String sink,int maxK) { Set<String> all=scenario((1<<ext.size())-1); List<String> cand=new ArrayList<>(); for(String a:ancestors(sink)) { Node n=byId.get(a); if(!n.own.equals("PROVED")&&!n.own.equals("INPUT")) cand.add(a); }
        Collections.sort(cand); for(int k=0;k<=Math.min(maxK,cand.size());k++) { List<String> r=firstSubset(cand,k,x->sat(sink,all,new HashSet<>(x),Collections.<String>emptySet(),new HashMap<>())); if(r!=null) return r; } return null; }
    /** Structural minimum cut: every node proved, all extensions on; smallest set of non-extension ancestors whose failure makes the sink fail. */
    List<String> minCut(String sink,int maxK) { Set<String> all=scenario((1<<ext.size())-1); List<String> cand=new ArrayList<>(); for(String a:ancestors(sink)) { String k=byId.get(a).kind; if(!k.equals("EXT")&&!k.equals("GATE")&&!k.equals("SINK")) cand.add(a); }
        Collections.sort(cand); Set<String> every=new HashSet<>(byId.keySet()); for(int k=1;k<=maxK;k++) { List<String> r=firstSubset(cand,k,x->!sat(sink,all,every,new HashSet<>(x),new HashMap<>())); if(r!=null) return r; } return null; }
    /** Non-gate ancestors whose failure alone makes the sink fail (single points of failure, structural). */
    List<String> singleCuts(String sink) { Set<String> all=scenario((1<<ext.size())-1); Set<String> every=new HashSet<>(byId.keySet()); List<String> out=new ArrayList<>();
        for(String a:ancestors(sink)) { String k=byId.get(a).kind; if(k.equals("EXT")||k.equals("GATE")||k.equals("SINK")) continue; if(!sat(sink,all,every,Collections.singleton(a),new HashMap<>())) out.add(a); } return out; }
    static List<String> firstSubset(List<String> c,int k,java.util.function.Predicate<List<String>> p) { int[] idx=new int[k]; for(int i=0;i<k;i++) idx[i]=i; if(k>c.size()) return null;
        while(true) { List<String> s=new ArrayList<>(); for(int i:idx) s.add(c.get(i)); if(p.test(s)) return s; int i=k-1; while(i>=0&&idx[i]==c.size()-k+i) i--; if(i<0) return null; idx[i]++; for(int j=i+1;j<k;j++) idx[j]=idx[j-1]+1; } }
    int index(String id) { int i=0; for(Node n:nodes) { if(n.id.equals(id)) return i; i++; } return -1; }

    // ---------------------------------------------------------------- operations
    static Rational R(long v) { return Rational.of(v); }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static final String[] GATE_PATHS={"P1","P2","P3","P4","P5","P6"};
    /**
     * ({@code CCDRFinitePath.typed-graph-67}). Input [query, scenarioMask] (mask bit i = extension i in specification order X1a, X1b, X2, X3, X4, X5, X6, X7a, X7b, X8, X9). Rows:
     * <pre>
     * query 0: row 0 [#nodes, #dependency edges, #MAP nodes, #CONTINUUM nodes, #EXT nodes, #violations, flag(acyclic), #gates (kind GATE)];
     *          row 1 [#status 0..7 (8 entries)]; row 2 [#gates DERIVED (no scenario), #gates sat under mask, #Level-A gates sat under mask, #sinks sat under mask, #nodes sat under mask, mask, 0, 0]
     * query 1: one row per node [index, status, flag(sat under mask), #all_of, #alternatives, flag(own PROVED), regime code (0 FINITE_EXACT 1 NUMERICAL_FINITE 2 ALGEBRAIC 3 CONTINUUM 4 SCENARIO), kind code (0 NODE 1 MAP 2 EXT 3 GATE 4 SINK)]
     * query 2: one row per path P1..P6 [path, status N1..N6, #N1..N6 sat under mask]
     * query 3 (rule probes on synthetic graphs): [status of a PROVED node whose continuum dependency is a FINITE node (expect 6), flag(validator rejects a cross-path edge from a non-MAP node),
     *          status of PROVED node with a NUMERICAL dependency (expect 2), status of PROVED node with alternatives {OPEN} | {DERIVED} (expect 0), status with alternatives {OPEN} | {EXT} (expect 1),
     *          flag(scenario evaluation leaves statuses unchanged), status of a PROVED node with a NO_GO_SCOPED dependency (expect 6), flag(validator rejects a cycle)]
     * query 4 (P1 sink): [|minimum repair set| under all extensions (-1 if &gt; 8), indices of up to 4 repair nodes, |structural minimum cut over non-gate ancestors| (-1 if &gt; 4), #single-node cuts, index of the first cut node]
     * </pre>
     */
    public static RationalMatrix typedGraph67(Rational[] in) { return Session60P1Derivation.memo("typedGraph67",in,()->typedGraph67Impl(in)); }
    static RationalMatrix typedGraph67Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [query, scenarioMask]"); int q=Session63Derivation.intIn(in[0],0,4,"query"); Session67TypedGraph g=spec(); int mask=Session63Derivation.intIn(in[1],0,(1<<g.ext.size())-1,"scenarioMask");
        Set<String> S=g.scenario(mask); List<Rational[]> out=new ArrayList<>(); Map<String,Boolean> memo=new HashMap<>();
        if(q==0) { int edges=0, maps=0, cont=0, gates=0; for(Node n:g.nodes) { edges+=g.deps(n).size(); if(n.kind.equals("MAP")) maps++; if(n.regime.equals("CONTINUUM")) cont++; if(n.kind.equals("GATE")) gates++; }
            out.add(row(R(g.nodes.size()),R(edges),R(maps),R(cont),R(g.ext.size()),R(g.violations.size()),fl(g.violations.stream().noneMatch(v->v.startsWith("cycle"))),R(gates)));
            int[] c=new int[8]; for(Node n:g.nodes) c[g.status(n.id)]++; Rational[] r=new Rational[8]; for(int i=0;i<8;i++) r[i]=R(c[i]); out.add(r);
            int gd=0, gs=0, ga=0, ss=0, ns=0; for(Node n:g.nodes) { boolean s=g.sat(n.id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),memo); if(s&&!n.kind.equals("EXT")) ns++; if(n.kind.equals("GATE")) { if(g.status(n.id)==0) gd++; if(s) { gs++; if(n.level.equals("A")) ga++; } } if(n.kind.equals("SINK")&&s) ss++; }
            out.add(row(R(gd),R(gs),R(ga),R(ss),R(ns),R(mask),R(0),R(0))); }
        else if(q==1) { int i=0; for(Node n:g.nodes) { out.add(row(R(i++),R(g.status(n.id)),fl(g.sat(n.id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),memo)),R(n.all.size()),R(n.any.size()),fl(n.own.equals("PROVED")),R(regime(n.regime)),R(kind(n.kind)))); } }
        else if(q==2) { for(int p=0;p<6;p++) { Rational[] r=new Rational[8]; r[0]=R(p+1); int sat=0; for(int k=1;k<=6;k++) { String id=GATE_PATHS[p]+".N"+k; r[k]=R(g.status(id)); if(g.sat(id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),memo)) sat++; } r[7]=R(sat); out.add(r); } }
        else if(q==3) out.add(probes(g));
        else { List<String> rep=g.minRepair("P1.LEVEL_A",8), cut=g.minCut("P1.LEVEL_A",4); Rational[] r=new Rational[8]; Arrays.fill(r,Rational.ZERO); r[0]=R(rep==null?-1:rep.size());
            for(int i=0;i<4;i++) r[1+i]=R(rep!=null&&i<rep.size()?g.index(rep.get(i)):-1); r[5]=R(cut==null?-1:cut.size()); r[6]=R(g.singleCuts("P1.LEVEL_A").size()); r[7]=R(cut==null?-1:g.index(cut.get(0))); out.add(r); }
        return Session60P1Derivation.rows(out); }
    static int regime(String r) { switch(r) { case "FINITE_EXACT": return 0; case "NUMERICAL_FINITE": return 1; case "ALGEBRAIC": return 2; case "CONTINUUM": return 3; default: return 4; } }
    static int kind(String k) { switch(k) { case "NODE": return 0; case "MAP": return 1; case "EXT": return 2; case "GATE": return 3; default: return 4; } }
    static Node mk(String id,String path,String regime,String kind,String own,String all,String any,String creq) { Node n=new Node(); n.id=id; n.path=path; n.layer="L0"; n.regime=regime; n.kind=kind; n.own=own; n.grade="EXACT"; n.level="-"; n.source="probe"; n.op="-"; n.scope="probe";
        n.all.addAll(split(all,",")); for(String a:split(any,"|")) n.any.add(split(a,",")); n.creq.addAll(split(creq,",")); return n; }
    static Rational[] probes(Session67TypedGraph spec) {
        Session67TypedGraph a=new Session67TypedGraph(); a.add(mk("f","P1","FINITE_EXACT","NODE","PROVED","-","-","-")); a.add(mk("c","P1","CONTINUUM","NODE","PROVED","f","-","f")); a.validate(); int s1=a.status("c");
        Session67TypedGraph b=new Session67TypedGraph(); b.add(mk("p","P1","FINITE_EXACT","NODE","PROVED","-","-","-")); b.add(mk("q","P2","FINITE_EXACT","NODE","PROVED","p","-","-")); b.validate(); boolean crossRej=b.violations.stream().anyMatch(v->v.startsWith("cross-path"));
        Session67TypedGraph c=new Session67TypedGraph(); c.add(mk("n","P1","NUMERICAL_FINITE","NODE","NUMERICAL","-","-","-")); c.add(mk("t","P1","FINITE_EXACT","NODE","PROVED","n","-","-")); c.validate(); int s3=c.status("t");
        Session67TypedGraph d=new Session67TypedGraph(); d.add(mk("o","P1","FINITE_EXACT","NODE","OPEN","-","-","-")); d.add(mk("dd","P1","FINITE_EXACT","NODE","PROVED","-","-","-")); d.add(mk("x","X","SCENARIO","EXT","INPUT","-","-","-"));
        d.add(mk("t1","P1","FINITE_EXACT","NODE","PROVED","-","o|dd","-")); d.add(mk("t2","P1","FINITE_EXACT","NODE","PROVED","-","o|x","-")); d.add(mk("ng","P1","FINITE_EXACT","NODE","NO_GO_SCOPED","-","-","-")); d.add(mk("t3","P1","FINITE_EXACT","NODE","PROVED","ng","-","-")); d.validate();
        int s4=d.status("t1"), s5=d.status("t2"), s7=d.status("t3");
        Map<String,Integer> before=new HashMap<>(); for(Node n:spec.nodes) before.put(n.id,spec.status(n.id)); for(int m=0;m<(1<<spec.ext.size());m+=97) spec.changed(m); boolean same=true; for(Node n:spec.nodes) same&=before.get(n.id)==spec.status(n.id);
        Session67TypedGraph e=new Session67TypedGraph(); e.add(mk("u","P1","FINITE_EXACT","NODE","PROVED","v","-","-")); e.add(mk("v","P1","FINITE_EXACT","NODE","PROVED","u","-","-")); e.validate(); boolean cyc=e.violations.stream().anyMatch(v->v.startsWith("cycle"));
        return row(R(s1),fl(crossRej),R(s3),R(s4),R(s5),fl(same),R(s7),fl(cyc)); }

    /**
     * ({@code CCDRFinitePath.extension-register-67}). Counterfactual load-bearing analysis of the 11 extensions on the typed graph. Input [mode]. Rows:
     * <pre>
     * mode 0: one row per extension i [i, #nodes made sat by {i} alone, #Level-A gates made sat, #sinks made sat, #Level-B gates made sat, flag(load-bearing alone: &gt;= 1 gate), 0, 0]
     * mode 1: 11 rows of 11 entries (padded to 11 columns): synergy(i, j) = |changed({i, j})| - |changed(i) U changed(j)| (diagonal 0)
     * mode 2: one row per gate (P1.N1 .. P6.N6, 36 rows) [path, gate, minimal scenario size (-1 if none even with all), mask of the first minimal scenario, flag(sat with all), status, 0, 0]
     * mode 3: [#nodes not sat with all extensions on (non-EXT), #sinks sat with all on, #Level-A gates sat with all on, #gates sat with all on, |changed(all)|, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix extensionRegister67(Rational[] in) { return Session60P1Derivation.memo("extensionRegister67",in,()->extensionRegister67Impl(in)); }
    static RationalMatrix extensionRegister67Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [mode]"); int mode=Session63Derivation.intIn(in[0],0,3,"mode"); Session67TypedGraph g=spec(); int E=g.ext.size(); List<Rational[]> out=new ArrayList<>();
        if(mode==0) for(int i=0;i<E;i++) { Set<String> ch=g.changed(1<<i); int ga=0, si=0, gb=0; for(String id:ch) { Node n=g.byId.get(id); if(n.kind.equals("GATE")) { if(n.level.equals("A")) ga++; else gb++; } if(n.kind.equals("SINK")) si++; }
            out.add(row(R(i),R(ch.size()),R(ga),R(si),R(gb),fl(ga+gb>0),Rational.ZERO,Rational.ZERO)); }
        else if(mode==1) { List<Set<String>> single=new ArrayList<>(); for(int i=0;i<E;i++) single.add(g.changed(1<<i));
            for(int i=0;i<E;i++) { Rational[] r=new Rational[E]; for(int j=0;j<E;j++) { if(i==j) { r[j]=Rational.ZERO; continue; } Set<String> u=new HashSet<>(single.get(i)); u.addAll(single.get(j)); r[j]=R(g.changed((1<<i)|(1<<j)).size()-u.size()); } out.add(r); } }
        else if(mode==2) { int all=(1<<E)-1; for(int p=0;p<6;p++) for(int k=1;k<=6;k++) { String id=GATE_PATHS[p]+".N"+k; int best=-1, bm=-1;
                for(int sz=0;sz<=E&&best<0;sz++) for(int m=0;m<=all;m++) if(Integer.bitCount(m)==sz&&g.sat(id,g.scenario(m))) { best=sz; bm=m; break; }
                out.add(row(R(p+1),R(k),R(best),R(bm),fl(g.sat(id,g.scenario(all))),R(g.status(id)),Rational.ZERO,Rational.ZERO)); } }
        else { Set<String> S=g.scenario((1<<E)-1); int ns=0, si=0, ga=0, gt=0; Map<String,Boolean> memo=new HashMap<>(); for(Node n:g.nodes) { if(n.kind.equals("EXT")) continue; boolean s=g.sat(n.id,S,Collections.<String>emptySet(),Collections.<String>emptySet(),memo); if(!s) ns++; if(s&&n.kind.equals("SINK")) si++; if(s&&n.kind.equals("GATE")) { gt++; if(n.level.equals("A")) ga++; } }
            out.add(row(R(ns),R(si),R(ga),R(gt),R(g.changed((1<<E)-1).size()),Rational.ZERO,Rational.ZERO,Rational.ZERO)); }
        return Session60P1Derivation.rows(out); }
}
