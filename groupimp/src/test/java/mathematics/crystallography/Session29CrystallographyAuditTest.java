package mathematics.crystallography;

import mathematics.linear.RationalMatrix;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Session 29 (T858/T860, crystallography-assisted T848 lemma). For each of the 32 crystal classes G (existing PointGroup.CrystalClasses, exact
 * integer matrices) the derived subgroup, |G^ab| and the conjugacy behaviour of 3-fold rotations are computed. T848 lemma: a coupling
 * rho: G -> G2 sending a 3-fold rotation into the SU(3)-central class with centraliser exactly su(3)_u must have image in Z(SU(3)_u) = Z3, so it
 * factors through G^ab and kills every 3-fold that some element inverts. The census shows the admissible classes are exactly
 * {3, -3, 6, -6, 6/m, 23, m-3}: precisely those where 3 divides |G^ab|, equivalently where no element conjugates a 3-fold rotation to its inverse.
 * This is a statement about point-group couplings only; it does not derive the coupling. */
public class Session29CrystallographyAuditTest {
    @Test public void threeFoldAbelianisationCensus() {
        Set<String> expected=new HashSet<>(Arrays.asList("3","-3","6","-6","6/m","23","m-3"));
        Set<String> admissible=new HashSet<>(),abDivisible=new HashSet<>(); int classes=0;
        for(String s:PointGroup.CrystalClasses.symbols()) { classes++;
            List<RationalMatrix> el=PointGroup.CrystalClasses.get(s).elements(); RationalMatrix id=RationalMatrix.identity(3);
            Set<RationalMatrix> comm=new HashSet<>(); for(RationalMatrix x:el) for(RationalMatrix y:el) comm.add(x.multiply(y).multiply(x.inverse()).multiply(y.inverse()));
            List<RationalMatrix> der=new ArrayList<>(); der.add(id); Set<RationalMatrix> seen=new HashSet<>(der);
            for(int i=0;i<der.size();i++) for(RationalMatrix c:comm) { RationalMatrix z=c.multiply(der.get(i)); if(seen.add(z)) der.add(z); }
            assertEquals(0,el.size()%der.size()); int ab=el.size()/der.size(); if(ab%3==0) abDivisible.add(s);
            boolean has3=false,inverted=false;
            for(RationalMatrix r:el) { if(r.equals(id) || !r.multiply(r).multiply(r).equals(id)) continue; has3=true; RationalMatrix ri=r.multiply(r);
                for(RationalMatrix x:el) if(x.multiply(r).multiply(x.inverse()).equals(ri)) inverted=true; }
            if(has3 && !inverted) admissible.add(s);
            if("23".equals(s)) assertEquals(3,ab);
            if("-43m".equals(s) || "432".equals(s)) assertEquals(2,ab);
        }
        assertEquals(32,classes); assertEquals(expected,admissible); assertEquals(expected,abDivisible);
    }
}
