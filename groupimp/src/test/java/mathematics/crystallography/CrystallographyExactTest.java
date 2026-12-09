package mathematics.crystallography;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;

/** Exact, independently known crystallographic and solid-state results (no floating point anywhere). */
public class CrystallographyExactTest {
    static Rational q(long a) { return Rational.of(a); }
    static Rational q(long a,long b) { return Rational.of(a,b); }
    static final Rational[] CUB={q(1),q(1),q(1),q(0),q(0),q(0)};
    static final Rational[][] HEX_G={{q(1),q(-1,2),q(0)},{q(-1,2),q(1),q(0)},{q(0),q(0),q(2)}};

    @Test public void allFourteenBravaisTypesAreRecoveredFromRandomizedPrimitiveBases() {
        Object[][] cases={{'P',CUB,"cP"},{'I',CUB,"cI"},{'F',CUB,"cF"},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(0)},"tP"},{'I',new Rational[]{q(1),q(1),q(3),q(0),q(0),q(0)},"tI"},
            {'P',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oP"},{'I',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oI"},{'F',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oF"},
            {'C',new Rational[]{q(1),q(2),q(3),q(0),q(0),q(0)},"oS"},{'P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(-1,2)},"hP"},{'R',new Rational[]{q(1),q(1),q(5),q(0),q(0),q(-1,2)},"hR"},
            {'P',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mP"},{'C',new Rational[]{q(2),q(3),q(5),q(0),q(1,3),q(0)},"mS"},{'P',new Rational[]{q(2),q(3),q(5),q(1,5),q(1,3),q(1,7)},"aP"}};
        RationalMatrix skew=Cx.mat(new Rational[][]{{q(1),q(1),q(0)},{q(0),q(1),q(1)},{q(0),q(0),q(1)}});
        Set<String> seen=new HashSet<>();
        for(Object[] c:cases) {
            Lattice l=Lattice.fromConventional((Character)c[0],(Rational[])c[1]);
            BravaisType t=BravaisType.classify(l.changeBasis(skew));
            assertEquals(c[2],t.symbol()); seen.add(t.symbol());
            assertTrue(l.isometricTo(l.changeBasis(skew)));
            // conventional basis is integral over the primitive basis, with index = number of lattice points per conventional cell
            assertEquals(t.multiplicity(),Cx.abs(Cx.det(Cx.arr(t.conventionalBasis()))));
        }
        assertEquals(14,seen.size());
        assertEquals(BravaisType.ALL_SYMBOLS.size(),seen.size());
    }

    @Test public void reciprocalLatticeIdentities() {
        Lattice hex=Lattice.fromConventional('P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(-1,2)});
        assertEquals(hex.metric(),hex.reciprocal().reciprocal().metric());
        assertEquals(q(1),hex.volumeSquared().multiply(hex.reciprocal().volumeSquared()));
        assertEquals(q(3,2),hex.volumeSquared());
        MathFailure e=assertThrows(MathFailure.class,() -> hex.volume()); assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind()); // sqrt(3/2) is irrational
        assertThrows(MathFailure.class,() -> new Lattice(Cx.mat(new Rational[][]{{q(1),q(2),q(0)},{q(2),q(1),q(0)},{q(0),q(0),q(1)}})));
    }

    @Test public void thirtyTwoCrystalClassesAndTheirExtensionCohomology() {
        List<String> symbols=PointGroup.CrystalClasses.symbols(); assertEquals(32,symbols.size());
        Set<String> census=new HashSet<>(); int[] orders={1,2,3,4,6,8,12,16,24,48}; Set<Integer> allowed=new HashSet<>(); for(int o:orders) allowed.add(o);
        for(String s:symbols) { PointGroup g=PointGroup.CrystalClasses.get(s); assertTrue(g.satisfiesGroupAxioms()); assertTrue(allowed.contains(g.order())); census.add(g.typeCensus().toString()); assertEquals(s,g.geometricClass()); }
        assertEquals(32,census.size());
        assertEquals(48,PointGroup.CrystalClasses.get("m-3m").order()); assertEquals(24,PointGroup.CrystalClasses.get("6/mmm").order());
        assertEquals(10,PointGroup.CrystalClasses.get("m-3m").conjugacyClasses().size());
        // H^1(P, R^3/Z^3) for the (primitive) arithmetic class: classical values
        String[][] h1={{"2","[2]"},{"4","[4]"},{"3","[3]"},{"6","[6]"},{"222","[2, 2, 2]"},{"432","[4]"},{"m-3m","[2, 2]"},{"-4","[]"},{"2/m","[2, 2, 2]"},{"1","[]"},{"-1","[]"}}; // -1: (W-1)s = -2s is onto R^3/Z^3, so only P-1 exists
        for(String[] c:h1) assertEquals(c[0],c[1],SpaceGroup.h1InvariantFactors(PointGroup.CrystalClasses.get(c[0]).els()).toString());
    }

    @Test public void spaceGroupsSymmorphyAbsencesAndWyckoffData() {
        SymmetryOperation s21=new SymmetryOperation(PointGroup.CrystalClasses.TWO_Y,new Rational[]{q(0),q(1,2),q(1,2)}),inv=new SymmetryOperation(PointGroup.CrystalClasses.INV,Cx.ints(0,0,0));
        SpaceGroup p21c=SpaceGroup.generate(Arrays.asList(s21,inv));
        assertEquals(4,p21c.representativeCount()); assertFalse(p21c.isSymmorphic()); assertNull(p21c.symmorphicOrigin());
        assertEquals(2,p21c.screwAndGlideOperations().size()); assertTrue(p21c.factorSystemSatisfiesCocycleIdentity());
        assertTrue(p21c.isSystematicallyAbsent(Cx.ints(0,1,0))); assertFalse(p21c.isSystematicallyAbsent(Cx.ints(0,2,0)));
        assertTrue(p21c.isSystematicallyAbsent(Cx.ints(1,0,1))); assertFalse(p21c.isSystematicallyAbsent(Cx.ints(1,0,2)));
        assertEquals(4,p21c.multiplicity(new Rational[]{q(1,8),q(1,4),q(3,8)})); assertEquals(2,p21c.multiplicity(Cx.ints(0,0,0)));
        // a 2-fold with a translation that can be removed by an origin shift is symmorphic in disguise
        SpaceGroup shifted=SpaceGroup.generate(Arrays.asList(new SymmetryOperation(PointGroup.CrystalClasses.TWO_Y,new Rational[]{q(1,2),q(0),q(0)})));
        assertTrue(shifted.isSymmorphic()); assertNotNull(shifted.symmorphicOrigin());
        // P2/a: 2y with (1/2,0,0) combined with inversion at the origin is a genuine glide group
        SpaceGroup p2a=SpaceGroup.generate(Arrays.asList(new SymmetryOperation(PointGroup.CrystalClasses.TWO_Y,new Rational[]{q(1,2),q(0),q(0)}),inv));
        assertFalse(p2a.isSymmorphic());
        List<SymmetryOperation> gens=new ArrayList<>(); for(Rational[][] g:new Rational[][][]{PointGroup.CrystalClasses.FOUR_Z,PointGroup.CrystalClasses.THREE_111,PointGroup.CrystalClasses.INV}) gens.add(new SymmetryOperation(g,Cx.ints(0,0,0)));
        gens.add(SymmetryOperation.translation(new Rational[]{q(1,2),q(1,2),q(1,2)}));
        SpaceGroup im3m=SpaceGroup.generate(gens);
        assertEquals(96,im3m.representativeCount()); assertTrue(im3m.isSymmorphic());
        assertTrue(im3m.isSystematicallyAbsent(Cx.ints(1,0,0))); assertFalse(im3m.isSystematicallyAbsent(Cx.ints(1,1,0)));
        assertEquals(6,im3m.multiplicity(new Rational[]{q(0),q(1,2),q(1,2)})); assertEquals(16,im3m.siteSymmetry(new Rational[]{q(0),q(1,2),q(1,2)}).size());
        assertEquals(2,im3m.multiplicity(Cx.ints(0,0,0))); assertEquals(96,im3m.multiplicity(new Rational[]{q(1,7),q(2,7),q(3,11)}));
    }

    @Test public void brillouinZonesAndWignerSeitzCellsAreExact() {
        int[][] expect={{6,8,12},{12,14,24},{14,24,36}}; char[] c={'P','I','F'};
        for(int i=0;i<3;i++) {
            VoronoiCell bz=new VoronoiCell(Lattice.fromConventional(c[i],CUB).reciprocal());
            assertEquals(expect[i][0],bz.faceCount()); assertEquals(expect[i][1],bz.vertexCount()); assertEquals(expect[i][2],bz.edgeCount());
            assertTrue(bz.satisfiesEuler()); assertEquals(q(1),bz.fractionalVolume());
        }
        VoronoiCell hex=new VoronoiCell(Lattice.fromConventional('P',new Rational[]{q(1),q(1),q(2),q(0),q(0),q(-1,2)}).reciprocal());
        assertEquals(8,hex.faceCount()); assertEquals(12,hex.vertexCount()); assertEquals(18,hex.edgeCount()); assertEquals(q(1),hex.fractionalVolume());
        // the bcc Wigner-Seitz cell is the fcc Brillouin zone shape (truncated octahedron)
        VoronoiCell ws=new VoronoiCell(Lattice.fromConventional('I',CUB)); assertEquals(14,ws.faceCount()); assertEquals(24,ws.vertexCount());
    }

    @Test public void exactNeutronStructureFactorsAndPowderPattern() {
        Lattice sc=Lattice.fromConventional('P',CUB);
        CrystalStructure cscl=new CrystalStructure(sc,Arrays.asList(new CrystalStructure.Site("Cs",new Rational[]{q(0),q(0),q(0)},q(1)),new CrystalStructure.Site("Cl",new Rational[]{q(1,2),q(1,2),q(1,2)},q(1))));
        Map<String,Rational> w=new HashMap<>(); w.put("Cs",q(55)); w.put("Cl",q(17));
        Diffraction.Experiment ex=new Diffraction.Experiment(cscl,Diffraction.ScatteringModel.constant(Diffraction.Modality.NEUTRON,w));
        assertEquals(q(38),Diffraction.structureFactor(ex,Cx.ints(1,0,0)).toRational()); assertEquals(q(72),Diffraction.structureFactor(ex,Cx.ints(1,1,0)).toRational());
        assertEquals(q(1444),Diffraction.intensity(ex,Cx.ints(1,0,0)).toRational());
        // Friedel's law for a real structure factor and centrosymmetric motif: I(h) = I(-h)
        assertEquals(Diffraction.intensity(ex,Cx.ints(1,2,3)),Diffraction.intensity(ex,Cx.ints(-1,-2,-3)));
        RationalMatrix powder=Diffraction.powderPattern(ex,q(1));
        long[][] rows={{1,1,4,6,8664},{2,1,2,12,62208},{3,3,4,8,11552},{4,1,1,6,31104}};
        assertEquals(rows.length,powder.rows());
        for(int i=0;i<rows.length;i++) { assertEquals(q(rows[i][0]),powder.get(i,0)); assertEquals(q(rows[i][1],rows[i][2]),powder.get(i,1)); assertEquals(q(rows[i][3]),powder.get(i,2)); assertEquals(q(rows[i][4]),powder.get(i,3)); }
        // bcc with identical atoms: h+k+l odd is extinct, exactly
        CrystalStructure bcc=new CrystalStructure(sc,Arrays.asList(new CrystalStructure.Site("Fe",new Rational[]{q(0),q(0),q(0)},q(1)),new CrystalStructure.Site("Fe",new Rational[]{q(1,2),q(1,2),q(1,2)},q(1))));
        Map<String,Rational> fe=new HashMap<>(); fe.put("Fe",q(1));
        Diffraction.Experiment exFe=new Diffraction.Experiment(bcc,Diffraction.ScatteringModel.constant(Diffraction.Modality.NEUTRON,fe));
        assertTrue(Diffraction.structureFactor(exFe,Cx.ints(1,0,0)).isZero()); assertEquals(q(2),Diffraction.structureFactor(exFe,Cx.ints(1,1,0)).toRational());
        // a phase that needs Q(zeta_3): site at 1/3 gives F = 1 + zeta_3^h
        CrystalStructure third=new CrystalStructure(sc,Arrays.asList(new CrystalStructure.Site("A",new Rational[]{q(0),q(0),q(0)},q(1)),new CrystalStructure.Site("A",new Rational[]{q(1,3),q(0),q(0)},q(1))));
        Map<String,Rational> a=new HashMap<>(); a.put("A",q(1));
        RationalCyclotomic f=Diffraction.structureFactor(new Diffraction.Experiment(third,Diffraction.ScatteringModel.constant(Diffraction.Modality.NEUTRON,a)),Cx.ints(1,0,0));
        assertEquals(q(1),f.multiply(f.conjugate()).toRational()); // |1 + zeta_3|^2 = 1
        assertThrows(MathFailure.class,() -> Diffraction.dSpacingSquared(sc,Cx.ints(0,0,0)));
    }

    static Phonons.ForceConstantModel diatomicChain() {
        Lattice sc=Lattice.fromConventional('P',CUB); Map<String,Rational[][]> b=new TreeMap<>(); Rational[][] k=Cx.scale(Cx.id(3),q(3)),mk=Cx.scale(k,q(-1));
        b.put("0,1,0,0,0",mk); b.put("1,0,0,0,0",mk); b.put("0,1,-1,0,0",mk); b.put("1,0,1,0,0",mk); b.put("0,0,0,0,0",Cx.scale(k,q(2))); b.put("1,1,0,0,0",Cx.scale(k,q(2)));
        return new Phonons.ForceConstantModel(sc,new Rational[]{q(2),q(5)},b);
    }

    @Test public void harmonicPhononSpectraAreCertified() {
        Phonons.ForceConstantModel fc=diatomicChain(); assertTrue(fc.satisfiesAcousticSumRule());
        RealRoots gamma=new Phonons.DynamicalMatrix(new Phonons.Wavevector(fc,Cx.vec(Cx.ints(0,0,0)))).spectrum(q(1,1000));
        assertEquals(2,gamma.roots().size()); assertEquals(q(0),gamma.roots().get(0).value()); assertEquals(3,gamma.roots().get(0).multiplicity());
        assertEquals(q(21,5),gamma.roots().get(1).value()); assertEquals(3,gamma.roots().get(1).multiplicity());
        RealRoots x=new Phonons.DynamicalMatrix(new Phonons.Wavevector(fc,Cx.vec(new Rational[]{q(1,2),q(0),q(0)}))).spectrum(q(1,1000));
        assertEquals(q(6,5),x.roots().get(0).value()); assertEquals(q(3),x.roots().get(1).value());
        for(Rational[] k:new Rational[][]{{q(1,3),q(0),q(0)},{q(1,4),q(0),q(0)}}) {
            Phonons.DynamicalMatrix d=new Phonons.DynamicalMatrix(new Phonons.Wavevector(fc,Cx.vec(k)));
            assertTrue(d.isHermitian()); assertTrue(d.isStable());
            RealRoots r=d.spectrum(q(1,1000000)); assertEquals(6,r.realRootCount());
            // secular equation 10 l^2 - 42 l + 18 (1 - cos 2 pi q) = 0: roots are irrational at q = 1/3, 1/4 and certified by intervals
            Rational cos=k[0].equals(q(1,3))?q(-1,2):q(0); Polynomial secular=new Polynomial(q(18).multiply(q(1).subtract(cos)),q(-42),q(10));
            for(RealRoots.Root root:r.roots()) { assertFalse(root.isExactRational()); assertTrue(root.upper().subtract(root.lower()).compareTo(q(1,1000000))<=0);
                assertTrue(secular.evaluate(root.lower()).signum()*secular.evaluate(root.upper()).signum()<=0); }
        }
        // breaking the acoustic sum rule is detected and repaired exactly
        Map<String,RationalMatrix> b=new TreeMap<>(); b.put("0,0,0,0,0",RationalMatrix.identity(3));
        Phonons.ForceConstantModel bad=new Phonons.ForceConstantModel(Lattice.fromConventional('P',CUB),Arrays.asList(q(1)),b);
        assertFalse(bad.satisfiesAcousticSumRule()); assertTrue(bad.withAcousticSumRule().satisfiesAcousticSumRule());
    }

    @Test public void invariantTensorCountsMatchNyeTables() {
        Object[][] t={{"-1",21,6},{"2/m",13,4},{"mmm",9,3},{"4/mmm",6,2},{"6/mmm",5,2},{"-3m",6,2},{"m-3m",3,1}}; // centrosymmetric: no piezoelectricity
        for(Object[] c:t) { PointGroup p=PointGroup.CrystalClasses.get((String)c[0]); RationalMatrix g=Cx.mat(PointGroup.CrystalClasses.hexagonalBasis((String)c[0])?HEX_G:Cx.id(3));
            assertEquals(c[0]+" elastic",c[1],MaterialTensor.invariantBasis(MaterialTensor.Kind.ELASTIC_STIFFNESS,g,p).size());
            assertEquals(c[0]+" piezo",0,MaterialTensor.invariantBasis(MaterialTensor.Kind.PIEZOELECTRIC,g,p).size());
            assertEquals(c[0]+" dielectric",c[2],MaterialTensor.invariantBasis(MaterialTensor.Kind.DIELECTRIC,g,p).size()); }
        Object[][] piezo={{"-43m",1},{"4mm",3},{"6mm",3},{"32",2},{"1",18}};
        for(Object[] c:piezo) { RationalMatrix g=Cx.mat(PointGroup.CrystalClasses.hexagonalBasis((String)c[0])?HEX_G:Cx.id(3));
            assertEquals(c[0]+" piezo",c[1],MaterialTensor.invariantBasis(MaterialTensor.Kind.PIEZOELECTRIC,g,PointGroup.CrystalClasses.get((String)c[0])).size()); }
        Object[][] gyr={{"32",2},{"1",6},{"-43m",0},{"4mm",0},{"6mm",0}};
        for(Object[] c:gyr) { RationalMatrix g=Cx.mat(PointGroup.CrystalClasses.hexagonalBasis((String)c[0])?HEX_G:Cx.id(3));
            assertEquals(c[0]+" gyration",c[1],MaterialTensor.invariantBasis(MaterialTensor.Kind.OPTICAL_GYRATION,g,PointGroup.CrystalClasses.get((String)c[0])).size()); }
        int pyro=0; for(String s:PointGroup.CrystalClasses.symbols()) { RationalMatrix g=Cx.mat(PointGroup.CrystalClasses.hexagonalBasis(s)?HEX_G:Cx.id(3));
            if(!MaterialTensor.invariantBasis(MaterialTensor.Kind.PYROELECTRIC,g,PointGroup.CrystalClasses.get(s)).isEmpty()) pyro++; }
        assertEquals(10,pyro); // the ten polar classes
    }

    @Test public void exactElasticity() {
        MaterialTensor iso=MaterialTensor.isotropicStiffness(q(2),q(3));
        assertEquals(Cx.vec(new Rational[]{q(4),q(3),q(4),q(3),q(4),q(3)}),iso.bulkShearModuli());
        assertEquals(q(36,5),iso.youngsModulus(Cx.vec(Cx.ints(1,0,0)))); assertEquals(q(36,5),iso.youngsModulus(Cx.vec(Cx.ints(1,1,1))));
        Rational[][] cv=Cx.zeros(6,6); for(int i=0;i<3;i++) { for(int j=0;j<3;j++) cv[i][j]=i==j?q(5):q(3); cv[i+3][i+3]=q(2); }
        MaterialTensor cubic=MaterialTensor.fromVoigt(MaterialTensor.Kind.ELASTIC_STIFFNESS,Cx.mat(cv));
        assertTrue(cubic.isPositiveDefinite()); assertEquals(q(11,4),cubic.youngsModulus(Cx.vec(Cx.ints(1,0,0)))); assertEquals(q(66,13),cubic.youngsModulus(Cx.vec(Cx.ints(1,1,1))));
        assertEquals(cubic,cubic.invert().invert()); assertTrue(cubic.isInvariantUnder(PointGroup.CrystalClasses.get("m-3m")));
        // rational rotation of an anisotropic tensor changes Voigt components but preserves the energy of rotated strain
        RationalMatrix r=Rotations.fromQuaternion(3,1,0,0),eps=Cx.mat(new Rational[][]{{q(1),q(1,2),q(0)},{q(1,2),q(0),q(0)},{q(0),q(0),q(2)}});
        assertEquals(cubic.energyDensity(eps),cubic.transform(r).energyDensity(r.multiply(eps).multiply(r.transpose())));
        cv[0][0]=q(1); MaterialTensor unstable=MaterialTensor.fromVoigt(MaterialTensor.Kind.ELASTIC_STIFFNESS,Cx.mat(cv)); assertFalse(unstable.isPositiveDefinite());
    }

    @Test public void coincidenceSiteLatticesFollowTheQuaternionSigmaRule() {
        Lattice cart=Lattice.fromCartesianBasis(RationalMatrix.identity(3));
        long[][] qs={{2,1,1,1},{3,1,0,0},{2,1,0,0},{5,1,1,1},{3,1,1,0},{1,1,0,0}};
        for(long[] x:qs) { Rotations.Bicrystal bc=new Rotations.Bicrystal(cart,Rotations.fromQuaternion(x[0],x[1],x[2],x[3]));
            long n=x[0]*x[0]+x[1]*x[1]+x[2]*x[2]+x[3]*x[3]; while(n%2==0) n/=2;
            assertEquals(BigInteger.valueOf(n),bc.sigma()); assertEquals(q(1,n),Cx.abs(Cx.det(Cx.arr(bc.dscBasis())))); assertEquals(BigInteger.valueOf(n*n),bc.translationStateCount()); }
        assertEquals(q(4,5),Rotations.cosAngle(Rotations.fromQuaternion(3,1,0,0)));
        // disorientation is a minimal-angle representative of the m-3m coset
        RationalMatrix d=Rotations.disorientation(Rotations.fromQuaternion(1,1,0,0),PointGroup.CrystalClasses.get("m-3m")); assertEquals(RationalMatrix.identity(3),d);
        assertThrows(MathFailure.class,() -> Rotations.cosAngle(RationalMatrix.identity(3).scale(q(2))));
    }

    @Test public void finiteFourierAnalysisLaws() {
        PeriodicField f=PeriodicField.scalar(new int[]{3,2,1},new Rational[]{q(1),q(2),q(0),q(-1),q(5),q(1,2)}),g=PeriodicField.scalar(new int[]{3,2,1},new Rational[]{q(0),q(1),q(1,3),q(0),q(0),q(-2)});
        PeriodicField fF=f.fourier(),gF=g.fourier();
        assertEquals(f,fF.inverseFourier());
        assertTrue(f.normSquared().scale(q(6)).subtract(fF.normSquared()).isZero());
        assertEquals(f.convolve(g).fourier(),fF.multiplyPointwise(gF));
        assertEquals(f.add(g).fourier(),fF.add(gF));
        assertThrows(MathFailure.class,() -> f.add(PeriodicField.scalar(new int[]{2,1,1},new Rational[]{q(1),q(1)})));
    }

    @Test public void representationsSelectionRulesAndLittleGroups() {
        PointGroup m3m=PointGroup.CrystalClasses.get("m-3m");
        Representation vec=Representation.vector(m3m),ax=Representation.axialVector(m3m);
        assertTrue(vec.isAbsolutelyIrreducible()); assertTrue(ax.isAbsolutelyIrreducible()); assertEquals(0,vec.intertwiners(ax).size());
        Representation sq=vec.tensorProduct(vec); assertEquals(q(1),sq.multiplicity(Cx.arr(Representation.trivial(m3m).character())));
        // dipole selection rule: T1u x T1u contains A1g; T1u x A1g does not
        Rational[] t1u=Cx.arr(vec.character()),a1g=Cx.arr(Representation.trivial(m3m).character());
        assertTrue(Representation.allowedBySymmetry(m3m,a1g,t1u,t1u)); assertFalse(Representation.allowedBySymmetry(m3m,a1g,t1u,a1g));
        assertEquals(16,Representation.littleCoGroup(m3m,new Rational[]{q(1,2),q(0),q(0)}).order());
        assertEquals(48,Representation.littleCoGroup(m3m,new Rational[]{q(1,2),q(1,2),q(1,2)}).order());
        // Frobenius reciprocity: <Ind chi, psi>_G = <chi, Res psi>_H
        PointGroup h=PointGroup.CrystalClasses.get("4/m"); Representation res=vec.restrict(h),ind=Representation.vector(h).induce(m3m);
        assertEquals(ind.multiplicity(t1u),Representation.characterInnerProduct(h,Cx.arr(Representation.vector(h).character()),Cx.arr(res.character())));
    }
}
