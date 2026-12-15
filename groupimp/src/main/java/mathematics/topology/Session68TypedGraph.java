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
 * Session 68 Block A (T2621-T2630) adoption-aware typed graph. Specification: classpath resource {@code /mathematics/session68-typed-graph.tsv} (the Session-67
 * 14 columns plus column 15 {@code adoption}: PROVISIONAL / ADOPTED / NONE on EXT rows, '-' elsewhere). Statuses are computed for an enabled extension set E:
 * <ul>
 * <li>EXT node X in E: CONDITIONAL with the tag X:STATE (STATE = the author adoption, or SCENARIO when the author state is NONE); X not in E: OPEN.</li>
 * <li>PROVED nodes: all_of and the best any_of alternative must hold (Session-67 rules: failing dependency gives BLOCKED, numerical NUMERICAL, conditional CONDITIONAL
 * with the union of the tags, continuum requirement met only by CONTINUUM nodes); other own claims are their own status.</li>
 * <li>Author state: E = {X : adoption PROVISIONAL or ADOPTED} (X1a, X3 PROVISIONAL; X4 ADOPTED; 15 Dec 2026, decided_by author). All-extension counterfactual: every
 * EXT enabled (Session-67 semantics). The legacy author_approved field is not read.</li>
 * </ul>
 * Status codes: 0 DERIVED, 1 CONDITIONAL, 2 NUMERICAL, 3 FALSIFIED, 4 NO_GO_SCOPED, 5 UNDERDETERMINED, 6 BLOCKED, 7 OPEN. Rank order for monotonicity:
 * DERIVED &lt; CONDITIONAL &lt; NUMERICAL &lt; FAIL (codes 3..7).
 */
public final class Session68TypedGraph {
    static final String[] STATUS={"DERIVED","CONDITIONAL","NUMERICAL","FALSIFIED","NO_GO_SCOPED","UNDERDETERMINED","BLOCKED","OPEN"};
    static final class Node { String id, path, regime, kind, own, level, adoption; List<String> all=new ArrayList<>(); List<List<String>> any=new ArrayList<>(); Set<String> creq=new HashSet<>(); }
    final List<Node> nodes=new ArrayList<>(); final Map<String,Node> byId=new LinkedHashMap<>(); final List<String> ext=new ArrayList<>(); final List<String> violations=new ArrayList<>();
    static Session68TypedGraph SPEC;
    static synchronized Session68TypedGraph spec() { if(SPEC==null) SPEC=load(); return SPEC; }
    static List<String> split(String s,String sep) { return Session67TypedGraph.split(s,sep); }
    static Session68TypedGraph load() { Session68TypedGraph g=new Session68TypedGraph();
        try(InputStream in=Session68TypedGraph.class.getResourceAsStream("/mathematics/session68-typed-graph.tsv")) { if(in==null) throw MathFailure.undefined("typed graph resource missing");
            BufferedReader r=new BufferedReader(new InputStreamReader(in,StandardCharsets.UTF_8)); String line;
            while((line=r.readLine())!=null) { if(line.startsWith("#")||line.trim().isEmpty()) continue; String[] c=line.split("\t",-1); if(c.length!=15) throw MathFailure.invalid("typed graph row needs 15 columns: "+line);
                Node n=new Node(); n.id=c[0]; n.path=c[1]; n.regime=c[3]; n.kind=c[4]; n.own=c[5]; n.all.addAll(split(c[7],",")); for(String alt:split(c[8],"|")) n.any.add(split(alt,",")); n.creq.addAll(split(c[9],",")); n.level=c[10]; n.adoption=c[14];
                if(n.kind.equals("EXT")&&!(n.adoption.equals("PROVISIONAL")||n.adoption.equals("ADOPTED")||n.adoption.equals("NONE"))) throw MathFailure.invalid("EXT adoption must be PROVISIONAL, ADOPTED or NONE: "+n.id);
                if(g.byId.containsKey(n.id)) throw MathFailure.invalid("duplicate node "+n.id); g.nodes.add(n); g.byId.put(n.id,n); if(n.kind.equals("EXT")) g.ext.add(n.id); } }
        catch(java.io.IOException e) { throw MathFailure.undefined("typed graph resource unreadable"); }
        g.validate(); return g; }
    List<String> deps(Node n) { List<String> d=new ArrayList<>(n.all); for(List<String> a:n.any) d.addAll(a); return d; }
    void validate() { for(Node n:nodes) { for(String d:deps(n)) { Node m=byId.get(d); if(m==null) { violations.add("missing:"+n.id+"->"+d); continue; }
                boolean cross=!n.path.equals(m.path)&&!n.path.equals("X")&&!m.path.equals("X"); if(cross&&!n.kind.equals("MAP")) violations.add("cross-path-without-map:"+n.id+"->"+d); }
            for(String c:n.creq) if(!deps(n).contains(c)) violations.add("continuum-req-not-dependency:"+n.id+"->"+c); }
        Map<String,Integer> col=new HashMap<>(); for(Node n:nodes) if(cyc(n.id,col)) { violations.add("cycle:"+n.id); break; } }
    boolean cyc(String id,Map<String,Integer> col) { Integer c=col.get(id); if(c!=null) return c==1; col.put(id,1); Node n=byId.get(id); if(n!=null) for(String d:deps(n)) if(byId.containsKey(d)&&cyc(d,col)) return true; col.put(id,2); return false; }

    // ---------------------------------------------------------------- adoption-aware propagation for an enabled set
    final class Eval { final Set<String> E; final Map<String,Integer> st=new HashMap<>(); final Map<String,TreeSet<String>> cd=new HashMap<>(); Eval(Set<String> E) { this.E=E; }
        int status(String id) { Integer s=st.get(id); if(s!=null) return s; Node n=byId.get(id); int v; TreeSet<String> c=new TreeSet<>();
            switch(n.own) { case "INPUT": if(E.contains(id)) { v=1; c.add(id.substring(2)+":"+(n.adoption.equals("NONE")?"SCENARIO":n.adoption)); } else v=7; break;
                case "NUMERICAL": v=2; break; case "FALSIFIED": v=3; break; case "NO_GO_SCOPED": v=4; break; case "UNDERDETERMINED": v=5; break; case "BLOCKED": v=6; break; case "OPEN": v=7; break;
                case "PROVED": { int[] k=new int[1]; TreeSet<String> rc=req(n,k); if(k[0]==2) v=6; else if(k[0]==1) v=2; else if(rc.isEmpty()) v=0; else { v=1; c.addAll(rc); } break; }
                default: throw MathFailure.invalid("unknown own status "+n.own); }
            st.put(id,v); cd.put(id,c); return v; }
        /** kind[0]: 0 OK, 1 NUM, 2 FAIL; returns the condition tags when OK. */
        TreeSet<String> dep(Node n,String d,int[] kind) { Node m=byId.get(d); TreeSet<String> c=new TreeSet<>(); if(m==null||(n.creq.contains(d)&&!m.regime.equals("CONTINUUM"))) { kind[0]=2; return c; }
            int s=status(d); if(s==0) kind[0]=0; else if(s==1) { kind[0]=0; c.addAll(cd.get(d)); } else if(s==2) kind[0]=1; else kind[0]=2; return c; }
        TreeSet<String> and(Node n,List<String> ds,int[] kind) { kind[0]=0; TreeSet<String> c=new TreeSet<>(); for(String d:ds) { int[] k=new int[1]; c.addAll(dep(n,d,k)); kind[0]=Math.max(kind[0],k[0]); } if(kind[0]!=0) c.clear(); return c; }
        TreeSet<String> req(Node n,int[] kind) { TreeSet<String> c=and(n,n.all,kind); if(!n.any.isEmpty()) { int bk=3; TreeSet<String> bc=null;
                for(List<String> alt:n.any) { int[] k=new int[1]; TreeSet<String> a=and(n,alt,k); if(bc==null||k[0]<bk||(k[0]==bk&&(a.size()<bc.size()||(a.size()==bc.size()&&String.join(",",a).compareTo(String.join(",",bc))<0)))) { bk=k[0]; bc=a; } }
                kind[0]=Math.max(kind[0],bk); c.addAll(bc); if(kind[0]!=0) c.clear(); } return c; }
        int rank(String id) { int s=status(id); return s>=3?3:s; }
    }
    Set<String> author() { Set<String> E=new HashSet<>(); for(String x:ext) if(!byId.get(x).adoption.equals("NONE")) E.add(x); return E; }
    Set<String> mask(int m) { Set<String> E=new HashSet<>(); for(int i=0;i<ext.size();i++) if((m>>i&1)!=0) E.add(ext.get(i)); return E; }
    Set<String> enabled(int mode) { return mode==0?author():mode==1?new HashSet<>(ext):new HashSet<>(); }
    int authorMask() { int m=0; for(int i=0;i<ext.size();i++) if(!byId.get(ext.get(i)).adoption.equals("NONE")) m|=1<<i; return m; }
    /** Nodes (non-EXT) whose status is DERIVED or CONDITIONAL under E but not under the empty set (single-extension "changed" set). */
    Set<String> holds(Set<String> E) { Eval ev=new Eval(E); Set<String> o=new TreeSet<>(); for(Node n:nodes) if(!n.kind.equals("EXT")&&ev.status(n.id)<=1) o.add(n.id); return o; }

    static Rational R(long v) { return Rational.of(v); }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static int adoptCode(Node n) { if(!n.kind.equals("EXT")) return 0; switch(n.adoption) { case "NONE": return 1; case "PROVISIONAL": return 2; default: return 3; } }

    /**
     * ({@code CCDRFinitePath.typed-graph-68}). Input [query, mode] (mode 0 author state, 1 all-extension counterfactual, 2 no extension). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, flag(acyclic), #gates, #ADOPTED, #PROVISIONAL]; [#status 0..7]; [#gates DERIVED, #gates CONDITIONAL, #gates FAIL, #sinks DERIVED or CONDITIONAL, mode, |E|, 0, 0]
     * query 1: one row per node [index, status, adoption code (0 non-EXT, 1 NONE, 2 PROVISIONAL, 3 ADOPTED), #condition tags, flag(tags only adopted/provisional), kind code, 0, 0]
     * query 2: per path P1..P6 [path, status N1..N6, status LEVEL_A] for the given mode
     * query 3: [#masks, #single-bit pairs checked, #holds-monotonicity violations, #rank-monotonicity violations, flag(monotone), #EXT, 0, 0]
     * query 4: single-extension changed-set sizes in EXT order (two rows of 8, padded) and [#synergetic pairs, #pairs, #EXT, 0...]
     * </pre>
     */
    public static RationalMatrix typedGraph68(Rational[] in) { return Session60P1Derivation.memo("typedGraph68",in,()->typedGraph68Impl(in)); }
    static RationalMatrix typedGraph68Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [query, mode]"); int q=Session63Derivation.intIn(in[0],0,4,"query"), mode=Session63Derivation.intIn(in[1],0,2,"mode"); Session68TypedGraph g=spec();
        Set<String> E=g.enabled(mode); Eval ev=g.new Eval(E); List<Rational[]> out=new ArrayList<>();
        switch(q) {
            case 0: { int edges=0, gates=0, ad=0, pr=0; for(Node n:g.nodes) { edges+=g.deps(n).size(); if(n.kind.equals("GATE")) gates++; if(n.kind.equals("EXT")) { if(n.adoption.equals("ADOPTED")) ad++; if(n.adoption.equals("PROVISIONAL")) pr++; } }
                out.add(row(R(g.nodes.size()),R(edges),R(g.ext.size()),R(g.violations.size()),fl(g.violations.stream().noneMatch(v->v.startsWith("cycle"))),R(gates),R(ad),R(pr)));
                int[] c=new int[8]; for(Node n:g.nodes) c[ev.status(n.id)]++; Rational[] r=new Rational[8]; for(int i=0;i<8;i++) r[i]=R(c[i]); out.add(r);
                int gd=0, gc=0, gf=0, sk=0; for(Node n:g.nodes) { int s=ev.status(n.id); if(n.kind.equals("GATE")) { if(s==0) gd++; else if(s==1) gc++; else gf++; } if(n.kind.equals("SINK")&&s<=1) sk++; }
                out.add(row(R(gd),R(gc),R(gf),R(sk),R(mode),R(E.size()),Rational.ZERO,Rational.ZERO)); break; }
            case 1: { int i=0; for(Node n:g.nodes) { int s=ev.status(n.id); TreeSet<String> t=ev.cd.get(n.id); boolean onlyAdopted=true; for(String x:t) onlyAdopted&=!x.endsWith(":SCENARIO");
                    int kc=Arrays.asList("NODE","MAP","EXT","GATE","SINK").indexOf(n.kind); out.add(row(R(i++),R(s),R(adoptCode(n)),R(t.size()),fl(onlyAdopted),R(kc),Rational.ZERO,Rational.ZERO)); } break; }
            case 2: { for(int p=1;p<=6;p++) { Rational[] r=new Rational[8]; r[0]=R(p); for(int k=1;k<=6;k++) r[k]=R(ev.status("P"+p+".N"+k)); r[7]=R(ev.status("P"+p+".LEVEL_A")); out.add(r); } break; }
            case 3: { int k=g.ext.size(), M=1<<k, N=g.nodes.size(); byte[][] rk=new byte[M][N]; for(int m=0;m<M;m++) { Eval e=g.new Eval(g.mask(m)); for(int j=0;j<N;j++) rk[m][j]=(byte)e.rank(g.nodes.get(j).id); }
                long pairs=0, hv=0, rv=0; for(int m=0;m<M;m++) for(int b=0;b<k;b++) { if((m>>b&1)!=0) continue; int m2=m|1<<b; pairs++; for(int j=0;j<N;j++) { if(rk[m2][j]>rk[m][j]) rv++; if(rk[m][j]<=1&&rk[m2][j]>1) hv++; } }
                out.add(row(R(M),R(pairs),R(hv),R(rv),fl(hv==0&&rv==0),R(k),Rational.ZERO,Rational.ZERO)); break; }
            default: { int k=g.ext.size(); Set<String> base=g.holds(new HashSet<>()); List<Set<String>> single=new ArrayList<>(); Rational[] r1=new Rational[8], r2=new Rational[8]; Arrays.fill(r1,Rational.ZERO); Arrays.fill(r2,Rational.ZERO);
                for(int i=0;i<k;i++) { Set<String> h=g.holds(Collections.singleton(g.ext.get(i))); h.removeAll(base); single.add(h); if(i<8) r1[i]=R(h.size()); else r2[i-8]=R(h.size()); }
                out.add(r1); out.add(r2); int syn=0, pr=0; for(int i=0;i<k;i++) for(int j=i+1;j<k;j++) { pr++; Set<String> h=g.holds(new HashSet<>(Arrays.asList(g.ext.get(i),g.ext.get(j)))); h.removeAll(base); Set<String> u=new HashSet<>(single.get(i)); u.addAll(single.get(j)); if(!u.containsAll(h)) syn++; }
                out.add(row(R(syn),R(pr),R(k),R(g.authorMask()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO)); }
        }
        return Session60P1Derivation.rows(out); }

    /**
     * ({@code CCDRFinitePath.extension-register-68}). Input [mode]. mode 0: one row per EXT [index, adoption code, flag(decided_by author: adoption != NONE),
     * #direct dependants, status under author state, status under all-extension counterfactual, flag(X1a/X3 PROVISIONAL, X4 ADOPTED, others NONE), 0];
     * mode 1: [#EXT, #ADOPTED, #PROVISIONAL, #NONE, flag(H1, H2, Y1 present and NONE), author mask, 0, 0].
     */
    public static RationalMatrix extensionRegister68(Rational[] in) { return Session60P1Derivation.memo("extensionRegister68",in,()->extensionRegister68Impl(in)); }
    static RationalMatrix extensionRegister68Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [mode]"); int mode=Session63Derivation.intIn(in[0],0,1,"mode"); Session68TypedGraph g=spec(); List<Rational[]> out=new ArrayList<>();
        Eval a=g.new Eval(g.author()), all=g.new Eval(new HashSet<>(g.ext)); Map<String,String> want=new HashMap<>(); want.put("X.X1a","PROVISIONAL"); want.put("X.X3","PROVISIONAL"); want.put("X.X4","ADOPTED");
        if(mode==0) { int i=0; for(String x:g.ext) { Node n=g.byId.get(x); int dd=0; for(Node m:g.nodes) if(g.deps(m).contains(x)) dd++; boolean ok=n.adoption.equals(want.getOrDefault(x,"NONE"));
                out.add(row(R(i++),R(adoptCode(n)),fl(!n.adoption.equals("NONE")),R(dd),R(a.status(x)),R(all.status(x)),fl(ok),Rational.ZERO)); } }
        else { int ad=0, pr=0, no=0; for(String x:g.ext) { String s=g.byId.get(x).adoption; if(s.equals("ADOPTED")) ad++; else if(s.equals("PROVISIONAL")) pr++; else no++; }
            boolean h=true; for(String x:new String[]{"X.H1","X.H2","X.Y1"}) h&=g.byId.containsKey(x)&&g.byId.get(x).adoption.equals("NONE");
            out.add(row(R(g.ext.size()),R(ad),R(pr),R(no),fl(h),R(g.authorMask()),Rational.ZERO,Rational.ZERO)); }
        return Session60P1Derivation.rows(out); }
}
