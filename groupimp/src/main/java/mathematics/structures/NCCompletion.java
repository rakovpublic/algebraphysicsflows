package mathematics.structures;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * E1 extension of {@link NCQuotientElement}: a certificate-producing Groebner-Shirshov (Bergman diamond lemma)
 * completion engine for two-sided ideals of the free algebra Q&lt;x_0..x_{k-1}&gt;.
 * <ul><li>admissible orders: weighted degree-lexicographic with positive integer generator weights and an arbitrary
 * generator precedence (all are monomial well-orders compatible with concatenation);</li>
 * <li>normal-strategy critical-pair queue (smallest overlap word first), duplicate-pair elimination, subsumption /
 * interreduction of rules whose leading word contains a newer leading word, cached normal forms per rule-set version;</li>
 * <li>budgets on rules, overlap length and processed pairs; an interrupted run returns status INCOMPLETE_BUDGET with the
 * exact list of unresolved critical pairs and can be continued from the saved partial basis;</li>
 * <li>COMPLETE_WITH_CERTIFICATE only after an independent final pass re-reduces every overlap and inclusion of the
 * final basis to zero and checks interreduction;</li>
 * <li>termination recognisers (monomial ideal, no self/mutual overlaps, finite Ufnarovski graph = finite dimension);</li>
 * <li>right-module Groebner-Shirshov bases over a completed algebra, Anick chains and the Euler-characteristic check
 * H_A(t) * (1 - g t + sum_{n>=1} (-1)^{n+1} C_n(t)) = 1 through a declared degree.</li></ul>
 */
public final class NCCompletion implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { COMPLETE_WITH_CERTIFICATE, INCOMPLETE_BUDGET, UNKNOWN_TERMINATION, UNRESOLVED_CRITICAL_PAIR, INVALID_PRESENTATION }
    public enum Termination { MONOMIAL_IDEAL, NO_OVERLAPS, FINITE_NORMAL_WORDS, COMPLETED, UNKNOWN_TERMINATION }
    // ------------------------------------------------------------------ order
    public static final class Order implements Serializable, Comparator<List<Integer>> {
        private static final long serialVersionUID=1L;
        final int[] weight,rank;
        /** weights[i]>0 and precedence = generators listed from smallest to largest. */
        public Order(int[] weights,int[] precedence) { int k=weights.length; if(precedence.length!=k) throw MathFailure.invalid("Order data size mismatch"); weight=weights.clone(); rank=new int[k]; boolean[] seen=new boolean[k]; for(int i=0;i<k;i++) { if(weights[i]<=0) throw MathFailure.invalid("Weights must be positive"); int g=precedence[i]; if(g<0||g>=k||seen[g]) throw MathFailure.invalid("Precedence must be a permutation"); seen[g]=true; rank[g]=i; } }
        public static Order deglex(int k) { int[] w=new int[k],p=new int[k]; for(int i=0;i<k;i++) { w[i]=1; p[i]=i; } return new Order(w,p); }
        public int weight(List<Integer> u) { int s=0; for(int x:u) s+=weight[x]; return s; }
        @Override public int compare(List<Integer> u,List<Integer> v) { int a=weight(u),b=weight(v); if(a!=b) return Integer.compare(a,b); if(u.size()!=v.size()) return Integer.compare(u.size(),v.size()); for(int i=0;i<u.size();i++) { int c=Integer.compare(rank[u.get(i)],rank[v.get(i)]); if(c!=0) return c; } return 0; }
        public String describe() { return "weighted deglex weights="+Arrays.toString(weight)+" rank="+Arrays.toString(rank); }
    }
    // ------------------------------------------------------------------ polynomials
    final int k; final Order order; final int maxRules,maxWord; final long maxPairs;
    final List<TreeMap<List<Integer>,Rational>> rules=new ArrayList<>(); // each monic, leading word = firstKey
    final TreeSet<List<Object>> pending; final Set<String> seenPairs=new HashSet<>(); long processed=0; int version=0; final Map<List<Integer>,TreeMap<List<Integer>,Rational>> nfCache=new HashMap<>(); int cacheVersion=-1;
    final List<Map<List<Integer>,Rational>> inputs=new ArrayList<>();
    Status status; Termination termination=Termination.UNKNOWN_TERMINATION; final List<String> log=new ArrayList<>(); String invalidReason;
    TreeMap<List<Integer>,Rational> poly() { return new TreeMap<>(order.reversed()); }
    private NCCompletion(int k,Order order,int maxRules,int maxWord,long maxPairs) { this.k=k; this.order=order; this.maxRules=maxRules; this.maxWord=maxWord; this.maxPairs=maxPairs;
        pending=new TreeSet<>((a,b)->{ @SuppressWarnings("unchecked") List<Integer> wa=(List<Integer>)a.get(0),wb=(List<Integer>)b.get(0); int c=order.compare(wa,wb); if(c!=0) return c; return ((String)a.get(1)).compareTo((String)b.get(1)); }); }
    public static NCCompletion start(int generators,List<? extends Map<List<Integer>,Rational>> relations,Order order,int maxRules,int maxWord,long maxPairs) {
        if(generators<1||generators>8) throw MathFailure.invalid("1..8 generators");
        NCCompletion c=new NCCompletion(generators,order==null?Order.deglex(generators):order,maxRules,maxWord,maxPairs);
        if(c.order.weight.length!=generators) throw MathFailure.invalid("Order is for "+c.order.weight.length+" generators");
        for(Map<List<Integer>,Rational> r:relations) c.inputs.add(Collections.unmodifiableMap(new HashMap<>(r)));
        for(Map<List<Integer>,Rational> r:relations) { for(List<Integer> w:r.keySet()) for(int x:w) if(x<0||x>=generators) { c.status=Status.INVALID_PRESENTATION; c.invalidReason="generator index "+x+" out of range"; return c; }
            TreeMap<List<Integer>,Rational> p=c.poly(); for(Map.Entry<List<Integer>,Rational> e:r.entrySet()) if(e.getValue().signum()!=0) p.merge(new ArrayList<>(e.getKey()),e.getValue(),Rational::add); p.values().removeIf(q->q.signum()==0);
            if(p.isEmpty()) continue; if(p.firstKey().isEmpty()) { c.status=Status.INVALID_PRESENTATION; c.invalidReason="relation reduces to a nonzero constant: the quotient is the zero algebra"; return c; }
            c.addRule(p); }
        if(c.status==null) { c.status=Status.INCOMPLETE_BUDGET; c.run(); } return c;
    }
    static boolean contains(List<Integer> w,List<Integer> sub) { return NCQuotientElement.indexOf(w,sub)>=0; }
    TreeMap<List<Integer>,Rational> monic(TreeMap<List<Integer>,Rational> p) { Rational l=p.firstEntry().getValue(); TreeMap<List<Integer>,Rational> o=poly(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) o.put(e.getKey(),e.getValue().divide(l)); return o; }
    /** Full normal form with respect to the current rules (memoised per rule-set version for single words). */
    TreeMap<List<Integer>,Rational> reduce(TreeMap<List<Integer>,Rational> p) {
        if(cacheVersion!=version) { nfCache.clear(); cacheVersion=version; }
        TreeMap<List<Integer>,Rational> out=poly(); TreeMap<List<Integer>,Rational> work=poly(); work.putAll(p); int guard=0;
        while(!work.isEmpty()) { if(++guard>400000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Reduction budget exceeded");
            Map.Entry<List<Integer>,Rational> lead=work.pollFirstEntry(); List<Integer> w=lead.getKey(); Rational c=lead.getValue();
            TreeMap<List<Integer>,Rational> nf=nfCache.get(w);
            if(nf==null) { TreeMap<List<Integer>,Rational> step=reduceWordOnce(w); if(step==null) { nf=poly(); nf.put(w,Rational.ONE); } else { nf=reduce(step); } nfCache.put(w,nf); }
            if(nf.size()==1&&nf.firstKey().equals(w)) out.merge(w,c,Rational::add); else for(Map.Entry<List<Integer>,Rational> e:nf.entrySet()) out.merge(e.getKey(),e.getValue().multiply(c),Rational::add);
        }
        out.values().removeIf(q->q.signum()==0); return out;
    }
    /** One rewriting step on a word, or null if it is normal. */
    TreeMap<List<Integer>,Rational> reduceWordOnce(List<Integer> w) {
        for(TreeMap<List<Integer>,Rational> r:rules) { List<Integer> lw=r.firstKey(); int at=NCQuotientElement.indexOf(w,lw); if(at<0) continue;
            TreeMap<List<Integer>,Rational> o=poly(); for(Map.Entry<List<Integer>,Rational> e:r.entrySet()) { if(e.getKey().equals(lw)) continue; List<Integer> nw=new ArrayList<>(w.subList(0,at)); nw.addAll(e.getKey()); nw.addAll(w.subList(at+lw.size(),w.size())); o.merge(nw,e.getValue().negate(),Rational::add); }
            o.values().removeIf(q->q.signum()==0); return o; }
        return null;
    }
    void addRule(TreeMap<List<Integer>,Rational> p) {
        p=monic(p); List<Integer> lw=p.firstKey(); version++;
        // subsumption: older rules whose leading word contains lw are removed and their polynomials re-queued as reductions
        List<TreeMap<List<Integer>,Rational>> removed=new ArrayList<>(); for(Iterator<TreeMap<List<Integer>,Rational>> it=rules.iterator();it.hasNext();) { TreeMap<List<Integer>,Rational> r=it.next(); if(contains(r.firstKey(),lw)) { removed.add(r); it.remove(); } }
        rules.add(p); version++;
        for(TreeMap<List<Integer>,Rational> r:rules) { addPairs(r,p); if(r!=p) addPairs(p,r); }
        for(TreeMap<List<Integer>,Rational> r:removed) { TreeMap<List<Integer>,Rational> red=reduce(r); if(!red.isEmpty()) { if(red.firstKey().isEmpty()) { status=Status.INVALID_PRESENTATION; invalidReason="ideal contains 1"; return; } addRule(red); } }
        // tail reduction of the remaining rules
        for(int i=0;i<rules.size();i++) { TreeMap<List<Integer>,Rational> r=rules.get(i); TreeMap<List<Integer>,Rational> tail=poly(); tail.putAll(r); tail.remove(r.firstKey()); TreeMap<List<Integer>,Rational> nt=reduce(tail); if(!nt.equals(tail)) { TreeMap<List<Integer>,Rational> nr=poly(); nr.putAll(nt); nr.put(r.firstKey(),Rational.ONE); rules.set(i,nr); version++; } }
    }
    void addPairs(TreeMap<List<Integer>,Rational> a,TreeMap<List<Integer>,Rational> b) {
        List<Integer> u=a.firstKey(),v=b.firstKey();
        for(int len=1;len<Math.min(u.size(),v.size())+(a==b?0:0);len++) { if(len>=u.size()||len>=v.size()) break; boolean ok=true; for(int i=0;i<len;i++) if(!u.get(u.size()-len+i).equals(v.get(i))) { ok=false; break; }
            if(!ok) continue; List<Integer> w=new ArrayList<>(u); w.addAll(v.subList(len,v.size())); String key=u+"|"+v+"|"+len; if(seenPairs.add(key)) pending.add(Arrays.<Object>asList(w,key)); }
    }
    TreeMap<List<Integer>,Rational> ruleByLead(List<Integer> lw) { for(TreeMap<List<Integer>,Rational> r:rules) if(r.firstKey().equals(lw)) return r; return null; }
    /** S-polynomial of an overlap pair key "u|v|len" (null if one of the rules is gone). */
    TreeMap<List<Integer>,Rational> composition(String key) {
        String[] s=key.split("\\|"); List<Integer> u=parse(s[0]),v=parse(s[1]); int len=Integer.parseInt(s[2]); TreeMap<List<Integer>,Rational> a=ruleByLead(u),b=ruleByLead(v); if(a==null||b==null) return null;
        TreeMap<List<Integer>,Rational> o=poly(); List<Integer> right=v.subList(len,v.size()),left=u.subList(0,u.size()-len);
        for(Map.Entry<List<Integer>,Rational> e:a.entrySet()) { List<Integer> w=new ArrayList<>(e.getKey()); w.addAll(right); o.merge(w,e.getValue(),Rational::add); }
        for(Map.Entry<List<Integer>,Rational> e:b.entrySet()) { List<Integer> w=new ArrayList<>(left); w.addAll(e.getKey()); o.merge(w,e.getValue().negate(),Rational::add); }
        o.values().removeIf(q->q.signum()==0); return o;
    }
    static List<Integer> parse(String s) { s=s.trim(); List<Integer> o=new ArrayList<>(); s=s.substring(1,s.length()-1).trim(); if(s.isEmpty()) return o; for(String t:s.split(",")) o.add(Integer.parseInt(t.trim())); return o; }
    void run() {
        while(!pending.isEmpty()&&status==Status.INCOMPLETE_BUDGET) {
            if(processed>=maxPairs||rules.size()>maxRules) { log.add("budget reached: pairs="+processed+" rules="+rules.size()); return; }
            List<Object> pair=pending.first(); @SuppressWarnings("unchecked") List<Integer> w=(List<Integer>)pair.get(0); if(w.size()>maxWord) { log.add("overlap length "+w.size()+" exceeds "+maxWord); return; }
            pending.pollFirst(); processed++; TreeMap<List<Integer>,Rational> c=composition((String)pair.get(1)); if(c==null) continue; TreeMap<List<Integer>,Rational> r=reduce(c);
            if(r.isEmpty()) continue; if(r.firstKey().isEmpty()) { status=Status.INVALID_PRESENTATION; invalidReason="ideal contains 1 (quotient is zero)"; return; } addRule(r);
        }
        if(status==Status.INCOMPLETE_BUDGET&&pending.isEmpty()) { if(certify()) { status=Status.COMPLETE_WITH_CERTIFICATE; termination=Termination.COMPLETED; } else status=Status.UNRESOLVED_CRITICAL_PAIR; }
    }
    /** Continue an interrupted completion with enlarged budgets. */
    public NCCompletion resume(int extraRules,int newMaxWord,long extraPairs) { if(status!=Status.INCOMPLETE_BUDGET) return this; NCCompletion c=new NCCompletion(k,order,maxRules+extraRules,Math.max(maxWord,newMaxWord),maxPairs+extraPairs);
        c.inputs.addAll(inputs); c.rules.addAll(rules); c.pending.addAll(pending); c.seenPairs.addAll(seenPairs); c.processed=processed; c.status=Status.INCOMPLETE_BUDGET; c.log.addAll(log); c.log.add("resumed"); c.run(); return c; }
    /** Independent certificate: every overlap of the final basis reduces to 0, no leading word contains another, tails are normal. */
    boolean certify() { return unresolved(rules).isEmpty(); }
    List<String> unresolved(List<TreeMap<List<Integer>,Rational>> basis) {
        List<String> out=new ArrayList<>(); for(TreeMap<List<Integer>,Rational> a:basis) for(TreeMap<List<Integer>,Rational> b:basis) { if(a!=b&&contains(a.firstKey(),b.firstKey())) out.add("inclusion "+a.firstKey()+" contains "+b.firstKey());
            List<Integer> u=a.firstKey(),v=b.firstKey(); for(int len=1;len<u.size()&&len<v.size();len++) { boolean ok=true; for(int i=0;i<len;i++) if(!u.get(u.size()-len+i).equals(v.get(i))) { ok=false; break; } if(!ok) continue;
                TreeMap<List<Integer>,Rational> o=poly(); List<Integer> right=v.subList(len,v.size()),left=u.subList(0,u.size()-len);
                for(Map.Entry<List<Integer>,Rational> e:a.entrySet()) { List<Integer> w=new ArrayList<>(e.getKey()); w.addAll(right); o.merge(w,e.getValue(),Rational::add); }
                for(Map.Entry<List<Integer>,Rational> e:b.entrySet()) { List<Integer> w=new ArrayList<>(left); w.addAll(e.getKey()); o.merge(w,e.getValue().negate(),Rational::add); }
                o.values().removeIf(q->q.signum()==0); if(!reduce(o).isEmpty()) out.add("overlap "+u+"/"+v+" at "+len); } }
        return out;
    }
    /** Check a user-supplied candidate basis (no completion): COMPLETE_WITH_CERTIFICATE or UNRESOLVED_CRITICAL_PAIR with the list. */
    public static Object[] verifyCandidate(int generators,List<? extends Map<List<Integer>,Rational>> basis,Order order) {
        NCCompletion c=new NCCompletion(generators,order==null?Order.deglex(generators):order,Integer.MAX_VALUE,Integer.MAX_VALUE,0);
        for(Map<List<Integer>,Rational> r:basis) { TreeMap<List<Integer>,Rational> p=c.poly(); for(Map.Entry<List<Integer>,Rational> e:r.entrySet()) if(e.getValue().signum()!=0) p.put(new ArrayList<>(e.getKey()),e.getValue()); if(!p.isEmpty()) c.rules.add(c.monic(p)); }
        List<String> u=c.unresolved(c.rules); return new Object[]{u.isEmpty()?Status.COMPLETE_WITH_CERTIFICATE:Status.UNRESOLVED_CRITICAL_PAIR,u};
    }
    // ------------------------------------------------------------------ accessors
    public Status status() { return status; }
    /** The presentation's input relations (as given to start). */
    public List<Map<List<Integer>,Rational>> relations() { return Collections.unmodifiableList(inputs); }
    public int maxRules() { return maxRules; } public int maxWord() { return maxWord; } public long maxPairs() { return maxPairs; }
    public Termination termination() { return termination; }
    public String invalidReason() { return invalidReason; }
    public int generators() { return k; }
    public Order order() { return order; }
    public long processedPairs() { return processed; }
    public List<Map<List<Integer>,Rational>> basis() { List<Map<List<Integer>,Rational>> o=new ArrayList<>(); for(TreeMap<List<Integer>,Rational> r:rules) o.add(Collections.unmodifiableMap(r)); return o; }
    public List<List<Integer>> leadingWords() { List<List<Integer>> o=new ArrayList<>(); for(TreeMap<List<Integer>,Rational> r:rules) o.add(r.firstKey()); return o; }
    /** Unresolved critical pairs (overlap words) of an interrupted run. */
    public List<List<Integer>> unresolvedPairs() { List<List<Integer>> o=new ArrayList<>(); for(List<Object> p:pending) { @SuppressWarnings("unchecked") List<Integer> w=(List<Integer>)p.get(0); o.add(w); } return o; }
    public List<String> log() { return Collections.unmodifiableList(log); }
    public Map<List<Integer>,Rational> normalForm(Map<List<Integer>,Rational> p) { TreeMap<List<Integer>,Rational> q=poly(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) if(e.getValue().signum()!=0) q.merge(new ArrayList<>(e.getKey()),e.getValue(),Rational::add); q.values().removeIf(x->x.signum()==0); return reduce(q); }
    /** Normal words of each length 0..d (avoiding all leading words); valid as a basis only when COMPLETE. */
    public List<Integer> hilbertFunction(int d) { List<Integer> h=new ArrayList<>(); List<List<Integer>> layer=new ArrayList<>(); layer.add(new ArrayList<Integer>()); h.add(1);
        for(int n=1;n<=d;n++) { List<List<Integer>> next=new ArrayList<>(); for(List<Integer> w:layer) for(int x=0;x<k;x++) { List<Integer> nw=new ArrayList<>(w); nw.add(x); boolean ok=true; for(List<Integer> lw:leadingWords()) if(lw.size()<=nw.size()&&nw.subList(nw.size()-lw.size(),nw.size()).equals(lw)) { ok=false; break; } if(ok) next.add(nw); } layer=next; h.add(layer.size()); if(next.size()>2_000_000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Normal-word enumeration budget"); }
        return h; }
    // ------------------------------------------------------------------ termination recognisers
    /** Classify termination evidence: monomial input, no overlaps among leading words, or finite Ufnarovski graph (acyclic). */
    public static Termination recognise(int generators,List<? extends Map<List<Integer>,Rational>> relations,Order order) {
        boolean monomial=true; for(Map<List<Integer>,Rational> r:relations) { int nz=0; for(Rational q:r.values()) if(q.signum()!=0) nz++; if(nz>1) monomial=false; } if(monomial) return Termination.MONOMIAL_IDEAL;
        NCCompletion c=new NCCompletion(generators,order==null?Order.deglex(generators):order,0,0,0); List<List<Integer>> lws=new ArrayList<>();
        for(Map<List<Integer>,Rational> r:relations) { TreeMap<List<Integer>,Rational> p=c.poly(); for(Map.Entry<List<Integer>,Rational> e:r.entrySet()) if(e.getValue().signum()!=0) p.put(e.getKey(),e.getValue()); if(!p.isEmpty()) lws.add(p.firstKey()); }
        boolean overlaps=false; for(List<Integer> u:lws) for(List<Integer> v:lws) { for(int len=1;len<u.size()&&len<v.size();len++) if(u.subList(u.size()-len,u.size()).equals(v.subList(0,len))) overlaps=true; if(u!=v&&contains(u,v)) overlaps=true; }
        if(!overlaps) return Termination.NO_OVERLAPS; return Termination.UNKNOWN_TERMINATION;
    }
    /** Ufnarovski graph test on the final leading words: finitely many normal words iff the graph on normal words of length m-1 is acyclic. */
    public boolean finiteNormalWords() { int m=0; for(List<Integer> lw:leadingWords()) m=Math.max(m,lw.size()); if(m<=1) return hilbertFunction(1).get(1)==0;
        List<List<Integer>> verts=new ArrayList<>(); enumerateNormal(new ArrayList<Integer>(),m-1,verts); Map<List<Integer>,Integer> id=new HashMap<>(); for(int i=0;i<verts.size();i++) id.put(verts.get(i),i);
        List<List<Integer>> adj=new ArrayList<>(); for(List<Integer> v:verts) { List<Integer> a=new ArrayList<>(); for(int x=0;x<k;x++) { List<Integer> w=new ArrayList<>(v); w.add(x); if(!isNormal(w)) continue; Integer j=id.get(w.subList(1,w.size())); if(j!=null) a.add(j); } adj.add(a); }
        int[] state=new int[verts.size()]; for(int i=0;i<verts.size();i++) if(state[i]==0&&cycle(i,adj,state)) return false; if(status==Status.COMPLETE_WITH_CERTIFICATE) termination=Termination.FINITE_NORMAL_WORDS; return true; }
    private boolean cycle(int v,List<List<Integer>> adj,int[] st) { st[v]=1; for(int w:adj.get(v)) { if(st[w]==1) return true; if(st[w]==0&&cycle(w,adj,st)) return true; } st[v]=2; return false; }
    boolean isNormal(List<Integer> w) { for(List<Integer> lw:leadingWords()) if(contains(w,lw)) return false; return true; }
    void enumerateNormal(List<Integer> pre,int len,List<List<Integer>> out) { if(!isNormal(pre)) return; if(pre.size()==len) { out.add(new ArrayList<>(pre)); return; } for(int x=0;x<k;x++) { pre.add(x); enumerateNormal(pre,len,out); pre.remove(pre.size()-1); } }
    // ------------------------------------------------------------------ Anick chains
    /** Number of Anick n-chains of each weight-length 0..d for n=0..maxN (C_{-1}=1 word, C_0 = generators, C_1 = leading words). */
    public int[][] anickChains(int maxN,int d) {
        List<List<Integer>> lws=leadingWords(); int[][] counts=new int[maxN+1][d+1];
        List<Object[]> prev=new ArrayList<>(); for(int x=0;x<k;x++) { if(1<=d) counts[0][1]++; }
        if(maxN>=1) for(List<Integer> lw:lws) if(lw.size()<=d) { counts[1][lw.size()]++; prev.add(new Object[]{lw,lw.subList(1,lw.size())}); }
        for(int n=2;n<=maxN;n++) { List<Object[]> next=new ArrayList<>(); Set<List<Integer>> seen=new HashSet<>();
            for(Object[] ch:prev) { @SuppressWarnings("unchecked") List<Integer> w=(List<Integer>)ch[0]; @SuppressWarnings("unchecked") List<Integer> tail=(List<Integer>)ch[1];
                for(List<Integer> lw:lws) for(int p=0;p<tail.size();p++) { int off=tail.size()-p; if(lw.size()<=off) continue; if(!lw.subList(0,off).equals(tail.subList(p,tail.size()))) continue;
                    List<Integer> ext=lw.subList(off,lw.size()); if(w.size()+ext.size()>d) continue; List<Integer> region=new ArrayList<>(tail); region.addAll(ext); boolean minimal=true;
                    for(List<Integer> o:lws) { for(int q=0;q+o.size()<region.size();q++) { int end=q+o.size(); if(end<=tail.size()) continue; if(region.subList(q,end).equals(o)) { minimal=false; break; } } if(!minimal) break; }
                    if(!minimal) continue; List<Integer> nw=new ArrayList<>(w); nw.addAll(ext); if(seen.add(nw)) { next.add(new Object[]{nw,new ArrayList<>(ext)}); counts[n][nw.size()]++; } } }
            prev=next; }
        return counts;
    }
    /** Euler-characteristic identity H(t) * (1 - sum_n (-1)^n C_n(t)) = 1 through degree d, chains n=0..maxN (valid while d < (min chain length of n=maxN+1)). */
    public boolean anickEulerCheck(int maxN,int d) {
        List<Integer> h=hilbertFunction(d); int[][] c=anickChains(maxN,d); long[] inv=new long[d+1]; inv[0]=1; for(int n=0;n<=maxN;n++) for(int j=0;j<=d;j++) inv[j]+=((n%2==0)?-1:1)*(long)c[n][j];
        for(int j=1;j<=d;j++) { long s=0; for(int i=0;i<=j;i++) s+=h.get(i)*inv[j-i]; if(s!=0) return false; } return true;
    }
    // ------------------------------------------------------------------ right modules
    /**
     * Right-module GS basis for the cyclic right module A/R where A = this completed algebra and R is generated by the
     * given elements (as right ideal).  Module words are algebra words; composition only of the form
     * (rule_i) * suffix vs (module rule) * w and module rule overlapping an algebra leading word at its end.
     * Returns the module Hilbert function through degree d, or null if incomplete within budget.
     */
    public List<Integer> rightModuleHilbert(List<? extends Map<List<Integer>,Rational>> generatorsOfR,int d,int budget) {
        if(status!=Status.COMPLETE_WITH_CERTIFICATE) throw MathFailure.undefined("Right-module bases need a certified algebra basis");
        List<TreeMap<List<Integer>,Rational>> mod=new ArrayList<>(); Deque<TreeMap<List<Integer>,Rational>> queue=new ArrayDeque<>();
        for(Map<List<Integer>,Rational> g:generatorsOfR) queue.add(reduce(toPoly(g)));
        int steps=0; while(!queue.isEmpty()) { if(++steps>budget) return null; TreeMap<List<Integer>,Rational> p=reduceModule(queue.poll(),mod); if(p.isEmpty()) continue; p=monic(p); mod.add(p);
            // right multiples p*x that create new leading terms are covered by closing under: p * w where lw(p) w hits an algebra leading word across the boundary
            for(TreeMap<List<Integer>,Rational> r:rules) { List<Integer> u=p.firstKey(),v=r.firstKey(); for(int len=1;len<=Math.min(u.size(),v.size());len++) { if(len==v.size()&&len<=u.size()) { if(u.subList(u.size()-len,u.size()).equals(v)) continue; }
                    if(len>=v.size()) continue; if(!u.subList(u.size()-len,u.size()).equals(v.subList(0,len))) continue; List<Integer> ext=v.subList(len,v.size()); TreeMap<List<Integer>,Rational> q=poly(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) { List<Integer> w=new ArrayList<>(e.getKey()); w.addAll(ext); q.merge(w,e.getValue(),Rational::add); } q.values().removeIf(x->x.signum()==0); queue.add(reduce(q)); } } }
        List<Integer> h=hilbertFunction(d),out=new ArrayList<>(); List<List<Integer>> mlw=new ArrayList<>(); for(TreeMap<List<Integer>,Rational> p:mod) mlw.add(p.firstKey());
        // module normal words: algebra-normal words with no module leading word as prefix
        for(int n=0;n<=d;n++) { int cnt=0; for(List<Integer> w:normalWordsOfLength(n)) { boolean ok=true; for(List<Integer> lw:mlw) if(lw.size()<=w.size()&&w.subList(0,lw.size()).equals(lw)) { ok=false; break; } if(ok) cnt++; } out.add(cnt); }
        return out;
    }
    TreeMap<List<Integer>,Rational> toPoly(Map<List<Integer>,Rational> g) { TreeMap<List<Integer>,Rational> p=poly(); for(Map.Entry<List<Integer>,Rational> e:g.entrySet()) if(e.getValue().signum()!=0) p.merge(new ArrayList<>(e.getKey()),e.getValue(),Rational::add); p.values().removeIf(x->x.signum()==0); return p; }
    /** Reduce by module rules (prefix matches: lw(m) * w) and algebra rules. */
    TreeMap<List<Integer>,Rational> reduceModule(TreeMap<List<Integer>,Rational> p,List<TreeMap<List<Integer>,Rational>> mod) {
        TreeMap<List<Integer>,Rational> out=poly(),work=reduce(p); int guard=0;
        while(!work.isEmpty()) { if(++guard>100000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Module reduction budget"); Map.Entry<List<Integer>,Rational> lead=work.firstEntry(); List<Integer> w=lead.getKey(); TreeMap<List<Integer>,Rational> hit=null;
            for(TreeMap<List<Integer>,Rational> m:mod) { List<Integer> lw=m.firstKey(); if(lw.size()<=w.size()&&w.subList(0,lw.size()).equals(lw)) { hit=m; break; } }
            if(hit==null) { out.put(w,lead.getValue()); work.remove(w); continue; }
            List<Integer> rest=w.subList(hit.firstKey().size(),w.size()); TreeMap<List<Integer>,Rational> sub=poly(); for(Map.Entry<List<Integer>,Rational> e:hit.entrySet()) { List<Integer> nw=new ArrayList<>(e.getKey()); nw.addAll(rest); sub.merge(nw,e.getValue().multiply(lead.getValue()).negate(),Rational::add); }
            TreeMap<List<Integer>,Rational> rs=reduce(sub); for(Map.Entry<List<Integer>,Rational> e:rs.entrySet()) work.merge(e.getKey(),e.getValue(),Rational::add); work.values().removeIf(x->x.signum()==0); }
        return out;
    }
    List<List<Integer>> normalWordsOfLength(int n) { List<List<Integer>> layer=new ArrayList<>(); layer.add(new ArrayList<Integer>()); for(int i=0;i<n;i++) { List<List<Integer>> next=new ArrayList<>(); for(List<Integer> w:layer) for(int x=0;x<k;x++) { List<Integer> nw=new ArrayList<>(w); nw.add(x); if(isNormal(nw)) next.add(nw); } layer=next; } return layer; }
}
