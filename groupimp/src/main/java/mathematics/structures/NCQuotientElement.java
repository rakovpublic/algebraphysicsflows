package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of a finitely presented associative algebra Q&lt;x_0..x_{k-1}&gt;/(R), stored as a normal form with respect to a
 * Groebner-Shirshov basis for the degree-lexicographic order.  The basis is completed by resolving all overlap
 * compositions (Bergman's diamond lemma) up to explicit bounds (word length, basis size, compositions); a presentation
 * whose completion is not finished is marked INCOMPLETE and arithmetic on it is refused, so normal forms are never
 * reported from a partial basis.  Finite-dimensional quotients are bridged to {@link FiniteAssociativeElement}.
 */
public final class NCQuotientElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_GENERATORS=6, MAX_WORD=14, MAX_BASIS=160, MAX_COMPOSITIONS=20000;
    /** Words are int lists; polynomials are sorted maps word -> coefficient (descending deglex). */
    public static final Comparator<List<Integer>> DEGLEX=(u,v)->{ if(u.size()!=v.size()) return Integer.compare(u.size(),v.size()); for(int i=0;i<u.size();i++) if(!u.get(i).equals(v.get(i))) return Integer.compare(u.get(i),v.get(i)); return 0; };
    static TreeMap<List<Integer>,Rational> poly() { return new TreeMap<>(DEGLEX.reversed()); }

    public static final class Presentation implements Serializable {
        private static final long serialVersionUID=1L;
        final int k; final List<TreeMap<List<Integer>,Rational>> relations; final List<TreeMap<List<Integer>,Rational>> basis; final boolean complete;
        public Presentation(int generators,List<? extends Map<List<Integer>,Rational>> rels) {
            if(generators<1||generators>MAX_GENERATORS) throw MathFailure.undefined("Generators 1.."+MAX_GENERATORS);
            k=generators; relations=new ArrayList<>(); for(Map<List<Integer>,Rational> r:rels) { TreeMap<List<Integer>,Rational> p=poly(); for(Map.Entry<List<Integer>,Rational> e:r.entrySet()) { for(int g:e.getKey()) if(g<0||g>=k) throw MathFailure.invalid("Generator index out of range"); if(e.getValue().signum()!=0) p.put(new ArrayList<>(e.getKey()),e.getValue()); } if(!p.isEmpty()) relations.add(p); }
            List<TreeMap<List<Integer>,Rational>> g=new ArrayList<>(); boolean done=complete(relations,g); basis=g; complete=done;
        }
        public int generators() { return k; }
        public boolean isComplete() { return complete; }
        public int basisSize() { return basis.size(); }
        public List<Map<List<Integer>,Rational>> groebnerBasis() { return new ArrayList<>(basis); }
        public List<Map<List<Integer>,Rational>> relations() { return new ArrayList<>(relations); }
        public NCQuotientElement generator(int i) { if(i<0||i>=k) throw MathFailure.undefined("Generator out of range"); TreeMap<List<Integer>,Rational> p=poly(); p.put(Collections.singletonList(i),Rational.ONE); return element(p); }
        public NCQuotientElement one() { TreeMap<List<Integer>,Rational> p=poly(); p.put(new ArrayList<>(),Rational.ONE); return element(p); }
        public NCQuotientElement element(Map<List<Integer>,Rational> p) { requireComplete(); TreeMap<List<Integer>,Rational> q=poly(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) if(e.getValue().signum()!=0) q.merge(new ArrayList<>(e.getKey()),e.getValue(),Rational::add); q.values().removeIf(r->r.signum()==0); return new NCQuotientElement(this,reduce(q,basis)); }
        void requireComplete() { if(!complete) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Groebner-Shirshov completion did not finish within the bounds (word<="+MAX_WORD+", basis<="+MAX_BASIS+"); normal forms are not available"); }
        boolean reducible(List<Integer> w) { for(TreeMap<List<Integer>,Rational> g:basis) if(indexOf(w,g.firstKey())>=0) return true; return false; }
        /** Normal words (not containing any leading word) of length <= d. */
        public List<List<Integer>> normalWords(int d) { requireComplete(); if(d<0||d>MAX_WORD) throw MathFailure.undefined("Length bound 0.."+MAX_WORD);
            List<List<Integer>> out=new ArrayList<>(),layer=new ArrayList<>(); if(reducible(new ArrayList<>())) return out; layer.add(new ArrayList<>()); out.add(new ArrayList<>());
            for(int len=1;len<=d;len++) { List<List<Integer>> next=new ArrayList<>(); for(List<Integer> w:layer) for(int g=0;g<k;g++) { List<Integer> x=new ArrayList<>(w); x.add(g); if(!reducible(x)) next.add(x); } out.addAll(next); layer=next; if(out.size()>100000) throw MathFailure.undefined("Too many normal words"); if(layer.isEmpty()) break; }
            return out; }
        /** Hilbert function of the filtration: number of normal words of each length 0..d. */
        public List<Integer> hilbertFunction(int d) { if(d<0||d>MAX_WORD) throw MathFailure.undefined("Length bound 0.."+MAX_WORD); List<Integer> h=new ArrayList<>(Collections.nCopies(d+1,0)); for(List<Integer> w:normalWords(d)) h.set(w.size(),h.get(w.size())+1); return h; }
        /** Finite dimension when no normal word of length L exists for some L<=MAX_WORD (then none longer), else -1. */
        public int finiteDimension() { requireComplete(); List<Integer> h=hilbertFunction(MAX_WORD); int s=0; for(int i=0;i<h.size();i++) { if(h.get(i)==0) return s; s+=h.get(i); } return -1; }
        /** Structure constants on the normal-word basis (unit = empty word = basis 0), validated by FiniteAssociativeElement. */
        public FiniteAssociativeElement.Presentation toFiniteAssociative() {
            int n=finiteDimension(); if(n<0) throw MathFailure.undefined("Quotient is not finite-dimensional within the length bound"); if(n==0) throw MathFailure.undefined("The quotient is the zero algebra"); if(n>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"FiniteAssociative supports dimension<=8");
            List<List<Integer>> words=normalWords(MAX_WORD); Map<List<Integer>,Integer> idx=new HashMap<>(); for(int i=0;i<words.size();i++) idx.put(words.get(i),i);
            Rational[] e=new Rational[n*n*n]; Arrays.fill(e,Rational.ZERO);
            for(int a=0;a<n;a++) for(int b=0;b<n;b++) { TreeMap<List<Integer>,Rational> p=poly(); List<Integer> w=new ArrayList<>(words.get(a)); w.addAll(words.get(b)); p.put(w,Rational.ONE);
                for(Map.Entry<List<Integer>,Rational> t:reduce(p,basis).entrySet()) e[(idx.get(t.getKey())*n+a)*n+b]=t.getValue(); }
            return new FiniteAssociativeElement.Presentation(new RationalTensor(new int[]{n,n,n},e));
        }
        @Override public boolean equals(Object o) { return o instanceof Presentation&&k==((Presentation)o).k&&basis.equals(((Presentation)o).basis); }
        @Override public int hashCode() { return Objects.hash(k,basis); }
    }

    static int indexOf(List<Integer> w,List<Integer> sub) { outer: for(int i=0;i+sub.size()<=w.size();i++) { for(int j=0;j<sub.size();j++) if(!w.get(i+j).equals(sub.get(j))) continue outer; return i; } return -1; }
    static TreeMap<List<Integer>,Rational> monic(TreeMap<List<Integer>,Rational> p) { Rational l=p.firstEntry().getValue(); TreeMap<List<Integer>,Rational> o=poly(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) o.put(e.getKey(),e.getValue().divide(l)); return o; }
    /** Full reduction modulo monic polynomials (leading words removed left to right until normal). */
    static TreeMap<List<Integer>,Rational> reduce(TreeMap<List<Integer>,Rational> p,List<TreeMap<List<Integer>,Rational>> g) {
        TreeMap<List<Integer>,Rational> rem=poly(),cur=poly(); cur.putAll(p); int guard=0;
        while(!cur.isEmpty()) { if(++guard>2_000_000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Reduction exceeded its step budget");
            Map.Entry<List<Integer>,Rational> top=cur.pollFirstEntry(); List<Integer> w=top.getKey(); boolean done=false;
            for(TreeMap<List<Integer>,Rational> f:g) { List<Integer> lw=f.firstKey(); int i=indexOf(w,lw); if(i<0) continue;
                List<Integer> left=w.subList(0,i),right=w.subList(i+lw.size(),w.size()); Rational c=top.getValue();
                for(Map.Entry<List<Integer>,Rational> t:f.entrySet()) { if(t.getKey().equals(lw)) continue; List<Integer> nw=new ArrayList<>(left); nw.addAll(t.getKey()); nw.addAll(right); cur.merge(nw,c.multiply(t.getValue()).negate(),Rational::add); if(cur.get(nw).signum()==0) cur.remove(nw); }
                done=true; break; }
            if(!done) rem.put(w,top.getValue()); }
        return rem;
    }
    /** Buchberger-Shirshov completion with inter-reduction; returns whether it finished within the bounds. */
    static boolean complete(List<TreeMap<List<Integer>,Rational>> rels,List<TreeMap<List<Integer>,Rational>> out) {
        List<TreeMap<List<Integer>,Rational>> g=new ArrayList<>(); for(TreeMap<List<Integer>,Rational> r:rels) { TreeMap<List<Integer>,Rational> x=reduce(r,g); if(!x.isEmpty()) { if(x.firstKey().isEmpty()) { g.clear(); g.add(monic(x)); out.addAll(g); return true; } g.add(monic(x)); } }
        g=interreduce(g); int comps=0; boolean changed=true;
        while(changed) { changed=false;
            List<TreeMap<List<Integer>,Rational>> snapshot=new ArrayList<>(g);
            search: for(TreeMap<List<Integer>,Rational> f:snapshot) for(TreeMap<List<Integer>,Rational> h:snapshot) { List<Integer> u=f.firstKey(),v=h.firstKey();
                for(int ov=1;ov<Math.min(u.size(),v.size());ov++) {
                    if(!u.subList(u.size()-ov,u.size()).equals(v.subList(0,ov))) continue;
                    if(u.size()+v.size()-ov>MAX_WORD) { out.clear(); out.addAll(g); return false; }
                    if(++comps>MAX_COMPOSITIONS) { out.clear(); out.addAll(g); return false; }
                    // S = f * v[ov:] - u[:len-ov] * h
                    TreeMap<List<Integer>,Rational> s=poly(); List<Integer> vr=v.subList(ov,v.size()),ul=u.subList(0,u.size()-ov);
                    for(Map.Entry<List<Integer>,Rational> t:f.entrySet()) { List<Integer> w=new ArrayList<>(t.getKey()); w.addAll(vr); s.merge(w,t.getValue(),Rational::add); }
                    for(Map.Entry<List<Integer>,Rational> t:h.entrySet()) { List<Integer> w=new ArrayList<>(ul); w.addAll(t.getKey()); s.merge(w,t.getValue().negate(),Rational::add); }
                    s.values().removeIf(r->r.signum()==0); TreeMap<List<Integer>,Rational> r=reduce(s,g);
                    if(!r.isEmpty()) { if(r.firstKey().isEmpty()) { out.clear(); TreeMap<List<Integer>,Rational> one=poly(); one.put(new ArrayList<>(),Rational.ONE); out.add(one); return true; }
                        g.add(monic(r)); g=interreduce(g); if(g.size()>MAX_BASIS) { out.clear(); out.addAll(g); return false; } changed=true; break search; } } } }
        out.clear(); out.addAll(g); return true;
    }
    static List<TreeMap<List<Integer>,Rational>> interreduce(List<TreeMap<List<Integer>,Rational>> g) {
        List<TreeMap<List<Integer>,Rational>> cur=new ArrayList<>(g); boolean changed=true;
        while(changed) { changed=false; for(int i=0;i<cur.size();i++) { List<TreeMap<List<Integer>,Rational>> others=new ArrayList<>(cur); others.remove(i); TreeMap<List<Integer>,Rational> r=reduce(cur.get(i),others);
                if(!r.equals(cur.get(i))) { cur=others; if(!r.isEmpty()) cur.add(monic(r)); changed=true; break; } } }
        cur.sort((a,b)->DEGLEX.compare(a.firstKey(),b.firstKey())); return cur;
    }

    private final Presentation presentation; private final TreeMap<List<Integer>,Rational> normal;
    NCQuotientElement(Presentation p,TreeMap<List<Integer>,Rational> nf) { presentation=p; normal=nf; }
    public Presentation presentation() { return presentation; }
    public Map<List<Integer>,Rational> normalForm() { return Collections.unmodifiableMap(normal); }
    public boolean isZero() { return normal.isEmpty(); }
    private void same(NCQuotientElement b) { if(!presentation.equals(b.presentation)) throw MathFailure.undefined("Elements of different presentations"); }
    public NCQuotientElement add(NCQuotientElement b) { same(b); TreeMap<List<Integer>,Rational> p=poly(); p.putAll(normal); for(Map.Entry<List<Integer>,Rational> e:b.normal.entrySet()) p.merge(e.getKey(),e.getValue(),Rational::add); p.values().removeIf(r->r.signum()==0); return new NCQuotientElement(presentation,p); }
    public NCQuotientElement scale(Rational q) { TreeMap<List<Integer>,Rational> p=poly(); if(q.signum()!=0) for(Map.Entry<List<Integer>,Rational> e:normal.entrySet()) p.put(e.getKey(),e.getValue().multiply(q)); return new NCQuotientElement(presentation,p); }
    public NCQuotientElement multiply(NCQuotientElement b) { same(b); TreeMap<List<Integer>,Rational> p=poly();
        for(Map.Entry<List<Integer>,Rational> x:normal.entrySet()) for(Map.Entry<List<Integer>,Rational> y:b.normal.entrySet()) { List<Integer> w=new ArrayList<>(x.getKey()); w.addAll(y.getKey()); if(w.size()>4*MAX_WORD) throw MathFailure.undefined("Word too long"); p.merge(w,x.getValue().multiply(y.getValue()),Rational::add); }
        p.values().removeIf(r->r.signum()==0); return new NCQuotientElement(presentation,reduce(p,presentation.basis)); }
    public NCQuotientElement commutator(NCQuotientElement b) { return multiply(b).add(b.multiply(this).scale(Rational.of(-1))); }
    public NCQuotientElement pow(int e) { if(e<0) throw MathFailure.undefined("Negative power"); NCQuotientElement r=presentation.one(); for(int i=0;i<e;i++) r=r.multiply(this); return r; }
    /** Add this element (taken as a free-algebra polynomial in normal form) as a new relation of the presentation. */
    public Presentation asRelationOf(Presentation p) { List<Map<List<Integer>,Rational>> rels=new ArrayList<>(p.relations); rels.add(normal); return new Presentation(p.k,rels); }
    /** Coordinates on the normal-word basis of a finite-dimensional quotient (bridge to FiniteAssociative). */
    public FiniteAssociativeElement toFiniteAssociative() { FiniteAssociativeElement.Presentation f=presentation.toFiniteAssociative(); List<List<Integer>> words=presentation.normalWords(MAX_WORD); Rational[] c=FiniteAssociativeElement.zeros(f.dimension());
        for(Map.Entry<List<Integer>,Rational> e:normal.entrySet()) c[words.indexOf(e.getKey())]=e.getValue(); return new FiniteAssociativeElement(f,new RationalVector(c)); }
    /** Image of this element under the quotient map to a presentation with more relations on the same generators. */
    public NCQuotientElement imageIn(Presentation q) { if(q.k!=presentation.k) throw MathFailure.undefined("Generator count mismatch"); return q.element(normal); }
    public int degree() { return normal.isEmpty()?-1:normal.firstKey().size(); }
    @Override public boolean equals(Object o) { return o instanceof NCQuotientElement&&presentation.equals(((NCQuotientElement)o).presentation)&&normal.equals(((NCQuotientElement)o).normal); }
    @Override public int hashCode() { return Objects.hash(presentation,normal); }
    @Override public String toString() { return "NC"+normal; }
    /** Free algebra on k generators. */
    public static Presentation free(int k) { return new Presentation(k,new ArrayList<Map<List<Integer>,Rational>>()); }
}
