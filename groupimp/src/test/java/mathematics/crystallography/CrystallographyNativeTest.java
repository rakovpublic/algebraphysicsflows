package mathematics.crystallography;

import algebra.IAlgebraItem;
import algebra.imp.Algebra;
import algebra.concrete.*;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalTensor;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import operations.flat.*;
import operations.simple.*;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;

/**
 * Every operation registered by CrystalLatticeAlgebra, CrystalSymmetryAlgebra and CrystalPhysicsAlgebra is executed through the
 * native Algebra item API (dispatched by its registered operation kind); every result is validated by its result carrier, and
 * independently known values are asserted. Typed AlgebraFlow pipelines and MathFailure partiality are covered as well.
 */
public class CrystallographyNativeTest {
    static Rational q(long a) { return Rational.of(a); }
    static Rational q(long a,long b) { return Rational.of(a,b); }
    static RationalVector v(Rational... x) { return new RationalVector(x); }
    static RationalVector vi(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=q(x[i]); return new RationalVector(r); }
    static RationalMatrix m(long[][] a) { Rational[][] r=new Rational[a.length][]; for(int i=0;i<a.length;i++) { r[i]=new Rational[a[i].length]; for(int j=0;j<a[i].length;j++) r[i][j]=q(a[i][j]); } return new RationalMatrix(r); }
    static RationalMatrix rows(RationalVector... v) { Rational[][] r=new Rational[v.length][]; for(int i=0;i<v.length;i++) r[i]=CrystalSymmetryAlgebraAccess.arr(v[i]); return new RationalMatrix(r); }
    static final class CrystalSymmetryAlgebraAccess { static Rational[] arr(RationalVector x) { Rational[] r=new Rational[x.dimension()]; for(int i=0;i<r.length;i++) r[i]=x.get(i); return r; } }
    static final Rational[] CUB={q(1),q(1),q(1),q(0),q(0),q(0)};

    /** Fixture of exact sample values. */
    static final class Fixture {
        final ConcreteMathematics math=new ConcreteMathematics();
        final Lattice sc=Lattice.fromCartesianBasis(RationalMatrix.identity(3));
        final Lattice fcc=Lattice.fromConventional('F',CUB);
        final PointGroup m3m=PointGroup.CrystalClasses.get("m-3m");
        final PointGroup fourOverM=PointGroup.CrystalClasses.get("4/m");
        final SymmetryOperation screw=new SymmetryOperation(Cx.mat(PointGroup.CrystalClasses.TWO_Y),v(q(0),q(1,2),q(1,2)));
        final SymmetryOperation inversion=new SymmetryOperation(Cx.mat(PointGroup.CrystalClasses.INV),vi(0,0,0));
        final SpaceGroup p21c=SpaceGroup.generate(Arrays.asList(screw,inversion));
        final SpaceGroup p2m=SpaceGroup.generate(Arrays.asList(new SymmetryOperation(Cx.mat(PointGroup.CrystalClasses.TWO_Y),vi(0,0,0)),inversion));
        final CrystalStructure cscl=new CrystalStructure(sc,Arrays.asList(new CrystalStructure.Site("Cs",vi(0,0,0),q(1)),new CrystalStructure.Site("Cl",v(q(1,2),q(1,2),q(1,2)),q(1))));
        final Diffraction.ScatteringModel neutron;
        final Diffraction.Experiment experiment;
        final Diffraction.Geometry geometry=new Diffraction.Geometry(sc,q(1),vi(1,0,0));
        final Phonons.ForceConstantModel chain;
        final Phonons.DynamicalMatrix dynamicalX;
        final Phonons.AnharmonicExpansion anharmonic;
        final RationalMatrix sigma5=Rotations.fromQuaternion(3,1,0,0);
        final MaterialTensor iso=MaterialTensor.isotropicStiffness(q(2),q(3));
        final PeriodicField field=PeriodicField.scalar(new int[]{2,2,1},new Rational[]{q(1),q(2),q(-1),q(1,2)});
        final RationalMatrix cubicVoigt;
        Fixture() {
            Map<String,Rational> w=new HashMap<>(); w.put("Cs",q(55)); w.put("Cl",q(17));
            neutron=Diffraction.ScatteringModel.constant(Diffraction.Modality.NEUTRON,w); experiment=new Diffraction.Experiment(cscl,neutron);
            RationalMatrix k=RationalMatrix.identity(3).scale(q(3)),mk=k.scale(q(-1)); Map<String,RationalMatrix> b=new TreeMap<>();
            b.put("0,1,0,0,0",mk); b.put("1,0,0,0,0",mk); b.put("0,1,-1,0,0",mk); b.put("1,0,1,0,0",mk); b.put("0,0,0,0,0",k.scale(q(2))); b.put("1,1,0,0,0",k.scale(q(2)));
            chain=new Phonons.ForceConstantModel(sc,Arrays.asList(q(2),q(5)),b,Arrays.asList(vi(0,0,0),v(q(1,2),q(0),q(0))));
            dynamicalX=new Phonons.DynamicalMatrix(new Phonons.Wavevector(chain,v(q(1,2),q(0),q(0))));
            anharmonic=new Phonons.AnharmonicExpansion(tensor(q(2),1,2),tensor(q(1),1,3),tensor(q(1),1,4));
            Rational[][] cv=new Rational[6][6]; for(Rational[] r:cv) Arrays.fill(r,q(0)); for(int i=0;i<3;i++) { for(int j=0;j<3;j++) cv[i][j]=i==j?q(5):q(3); cv[i+3][i+3]=q(2); } cubicVoigt=new RationalMatrix(cv);
        }
        static RationalTensor tensor(Rational x,int dim,int order) { int[] shape=new int[order]; Arrays.fill(shape,dim); int n=1; for(int i=0;i<order;i++) n*=dim; Rational[] e=new Rational[n]; Arrays.fill(e,x); return new RationalTensor(shape,e); }
        Object defaultSample(String carrier) {
            switch(carrier) {
                case "Lattice3": return sc;
                case "BravaisType": return BravaisType.classify(fcc);
                case "MillerIndex": return MillerIndex.normalize(sc,new Rational[]{q(1),q(1),q(0)});
                case "VoronoiCell3": return new VoronoiCell(fcc.reciprocal());
                case "SpaceGroup3": return p21c;
                case "SymOp3": return screw;
                case "PointGroup3": return m3m;
                case "CrystalStructure": return cscl;
                case "ScatteringModel": return neutron;
                case "DiffractionExperiment": return experiment;
                case "DiffractionGeometry": return geometry;
                case "Q(zeta_n)": return RationalCyclotomic.zeta(4);
                case "PointGroupRep(Q)": return Representation.vector(m3m);
                case "MaterialTensor3": return iso;
                case "PeriodicField": return field;
                case "ForceConstantModel": return chain;
                case "PhononWavevector": return new Phonons.Wavevector(chain,v(q(1,2),q(0),q(0)));
                case "DynamicalMatrix": return dynamicalX;
                case "CertifiedRealRoots": return new RealRoots(new Polynomial(q(-2),q(0),q(1)),q(1,1000));
                case "AnharmonicExpansion": return anharmonic;
                case "Bicrystal": return new Rotations.Bicrystal(sc,sigma5);
                case "Dislocation": return new Rotations.Dislocation(sc,vi(1,0,0),vi(0,0,1));
                case "Q": return q(1);
                case "N": return BigInteger.ZERO;
                default: return null;
            }
        }
        /** Explicit operands for operations whose operand carriers are shared (Vec/Mat/Q/N) or need a specific value. */
        Object[] operands(String id) {
            RationalVector chiVector=Representation.vector(m3m).character(); Rational[] ones=new Rational[m3m.order()]; Arrays.fill(ones,q(1));
            switch(id) {
                case "Lattice3.from-metric": return new Object[]{m(new long[][]{{1,0,0},{0,1,0},{0,0,2}}),null};
                case "Lattice3.from-cartesian-basis": return new Object[]{m(new long[][]{{1,0,0},{0,1,0},{1,1,2}}),null};
                case "Lattice3.transform": case "Lattice3.change-basis": case "Lattice3.supercell": return new Object[]{sc,m(new long[][]{{1,1,0},{0,1,0},{0,0,1}})};
                case "Lattice3.isometric": case "Lattice3.isometry-matrix": return new Object[]{sc,Lattice.fromConventional('P',CUB)};
                case "Lattice3.contains": return new Object[]{sc,vi(1,0,0)};
                case "Lattice3.length-squared": return new Object[]{sc,vi(1,2,2)};
                case "Lattice3.cosine-squared-and-sign": return new Object[]{sc,m(new long[][]{{1,0,0},{1,1,0}})};
                case "Lattice3.d-spacing-squared": return new Object[]{sc,vi(1,1,0)};
                case "Lattice3.sublattice-index": case "Lattice3.quotient-representatives": return new Object[]{sc,m(new long[][]{{2,0,0},{0,1,0},{0,0,1}})};
                case "Lattice3.bravais": return new Object[]{fcc,null};
                case "Lattice3.miller": return new Object[]{sc,vi(2,2,0)};
                case "Lattice3.zone-axis": case "Lattice3.plane-normal-cosine-squared-and-sign": return new Object[]{defaultSample("MillerIndex"),MillerIndex.normalize(sc,new Rational[]{q(0),q(0),q(1)})};
                case "Lattice3.weiss-zone-law": return new Object[]{defaultSample("MillerIndex"),vi(1,-1,0)};
                case "Lattice3.plane-of-directions": return new Object[]{sc,m(new long[][]{{1,0,0},{0,1,0}})};
                case "Lattice3.cell-contains": return new Object[]{defaultSample("VoronoiCell3"),v(q(1,4),q(0),q(0))};
                case "Lattice3.little-group-order": return new Object[]{new VoronoiCell(sc.reciprocal()),v(q(1,2),q(0),q(0))};
                case "SpaceGroup3.symmetry-operation": return new Object[]{Cx.mat(PointGroup.CrystalClasses.TWO_Y),v(q(0),q(1,2),q(1,2))};
                case "SpaceGroup3.op-apply": return new Object[]{screw,v(q(1,4),q(1,4),q(1,4))};
                case "SpaceGroup3.op-apply-reciprocal": return new Object[]{screw,vi(0,1,0)};
                case "SpaceGroup3.point-group-generate": return new Object[]{stack(PointGroup.CrystalClasses.FOUR_Z,PointGroup.CrystalClasses.INV),null};
                case "SpaceGroup3.crystal-class": return new Object[]{BigInteger.valueOf(PointGroup.CrystalClasses.symbols().indexOf("m-3m")),null};
                case "SpaceGroup3.point-group-conjugate": return new Object[]{m3m,m(new long[][]{{1,1,0},{0,1,0},{0,0,1}})};
                case "SpaceGroup3.point-orbit": case "SpaceGroup3.reciprocal-orbit": return new Object[]{m3m,vi(1,0,0)};
                case "SpaceGroup3.point-stabilizer": return new Object[]{m3m,vi(0,0,1)};
                case "SpaceGroup3.little-co-group": return new Object[]{m3m,v(q(1,2),q(0),q(0))};
                case "SpaceGroup3.space-group-generate": return new Object[]{new RationalMatrix(new Rational[][]{
                        {q(-1),q(0),q(0),q(0),q(1),q(0),q(0),q(0),q(-1),q(0),q(1,2),q(1,2)},{q(-1),q(0),q(0),q(0),q(-1),q(0),q(0),q(0),q(-1),q(0),q(0),q(0)}}),null};
                case "SpaceGroup3.symmorphic-origin": return new Object[]{p2m,null};
                case "SpaceGroup3.orbit": case "SpaceGroup3.multiplicity": return new Object[]{p21c,v(q(1,4),q(1,4),q(1,4))};
                case "SpaceGroup3.site-symmetry": return new Object[]{p21c,vi(0,0,0)};
                case "SpaceGroup3.systematically-absent": return new Object[]{p21c,vi(0,1,0)};
                case "SpaceGroup3.equivalent-reflections": return new Object[]{p21c,vi(1,2,3)};
                case "SpaceGroup3.translation-equivalence": return new Object[]{cscl,cscl};
                case "SpaceGroup3.structure-supercell": return new Object[]{cscl,m(new long[][]{{2,0,0},{0,1,0},{0,0,1}})};
                case "SpaceGroup3.structure-factor": case "SpaceGroup3.intensity": return new Object[]{experiment,vi(1,0,0)};
                case "SpaceGroup3.finite-crystal-amplitude": return new Object[]{experiment,new RationalMatrix(new Rational[][]{{q(1),q(0),q(0)},{q(2),q(1),q(1)}})};
                case "SpaceGroup3.diffraction-geometry-with-incident": return new Object[]{sc,m(new long[][]{{1,0,0,1}})};
                case "SpaceGroup3.bragg-sin-squared": return new Object[]{geometry,vi(1,0,0)};
                case "SpaceGroup3.on-ewald-sphere": return new Object[]{geometry,vi(-2,0,0)};
                case "SpaceGroup3.cyclotomic-to-rational": return new Object[]{RationalCyclotomic.fromRational(4,q(3)),null};
                case "SpaceGroup3.mechanical-representation": return new Object[]{p2m,m(new long[][]{{0,0,0}})};
                case "SpaceGroup3.restrict": return new Object[]{Representation.vector(m3m),fourOverM};
                case "SpaceGroup3.induce": return new Object[]{Representation.vector(fourOverM),m3m};
                case "SpaceGroup3.isotypic-projector": return new Object[]{Representation.vector(m3m),new RationalVector(ones)};
                case "SpaceGroup3.character-multiplicity": return new Object[]{Representation.vector(m3m),chiVector};
                case "SpaceGroup3.selection-rule-allowed": return new Object[]{m3m,rows(chiVector,chiVector,new RationalVector(ones))};
                case "MaterialTensor3.transform": return new Object[]{iso,sigma5};
                case "MaterialTensor3.stiffness-from-voigt": case "MaterialTensor3.compliance-from-voigt": return new Object[]{cubicVoigt,null};
                case "MaterialTensor3.youngs-modulus": return new Object[]{iso,vi(1,0,0)};
                case "MaterialTensor3.stress-from-strain": case "MaterialTensor3.elastic-energy-density": return new Object[]{iso,m(new long[][]{{1,0,0},{0,0,0},{0,0,0}})};
                case "MaterialTensor3.tensor-symmetric-part": case "MaterialTensor3.tensor-antisymmetric-part": case "MaterialTensor3.tensor-deviatoric-part": case "MaterialTensor3.tensor-invariants":
                    return new Object[]{m(new long[][]{{1,2,0},{0,3,0},{0,0,5}}),null};
                case "MaterialTensor3.principal-values": return new Object[]{m(new long[][]{{2,1,0},{1,2,0},{0,0,5}}),null};
                case "MaterialTensor3.rotate-tensor": return new Object[]{m(new long[][]{{1,0,0},{0,2,0},{0,0,3}}),sigma5};
                case "MaterialTensor3.isotropic-stiffness": return new Object[]{q(2),q(3)};
                case "MaterialTensor3.isolate-real-roots": return new Object[]{new Polynomial(q(-2),q(0),q(1)),q(1,1000)};
                case "MaterialTensor3.field-translate": return new Object[]{field,vi(1,0,0)};
                case "MaterialTensor3.field-symmetry-action": return new Object[]{field,Cx.mat(PointGroup.CrystalClasses.TWO_Z)};
                case "MaterialTensor3.force-constants-symmetric": return new Object[]{chain,p2m};
                case "MaterialTensor3.at-wavevector": return new Object[]{chain,v(q(1,2),q(0),q(0))};
                case "MaterialTensor3.phonon-spectrum": return new Object[]{dynamicalX,q(1,1000)};
                case "MaterialTensor3.phonon-eigenvectors": return new Object[]{dynamicalX,q(3)};
                case "MaterialTensor3.phonon-branches": return new Object[]{chain,new RationalMatrix(new Rational[][]{{q(0),q(0),q(0)},{q(1,2),q(0),q(0)}})};
                case "MaterialTensor3.anharmonic-energy": case "MaterialTensor3.anharmonic-translation-invariant": return new Object[]{anharmonic,vi(1)};
                case "MaterialTensor3.cubic-mode-coupling": return new Object[]{anharmonic,m(new long[][]{{1},{1},{1}})};
                case "MaterialTensor3.quartic-diagonal-coupling": return new Object[]{anharmonic,m(new long[][]{{1},{1}})};
                case "MaterialTensor3.quaternion-rotation": return new Object[]{vi(3,1,0,0),null};
                case "MaterialTensor3.rotation-cos-angle": case "MaterialTensor3.rotation-axis": return new Object[]{sigma5,null};
                case "MaterialTensor3.misorientation": return new Object[]{RationalMatrix.identity(3),sigma5};
                case "MaterialTensor3.disorientation": return new Object[]{sigma5,m3m};
                case "MaterialTensor3.bicrystal": return new Object[]{sc,sigma5};
                case "MaterialTensor3.boundary-plane-csl": case "MaterialTensor3.planar-sigma": case "MaterialTensor3.frank-bilby": return new Object[]{defaultSample("Bicrystal"),vi(1,0,0)};
                case "MaterialTensor3.dislocation": return new Object[]{sc,m(new long[][]{{1,0,0},{0,0,1}})};
                case "MaterialTensor3.dislocation-reaction-favourable": return new Object[]{fcc,m(new long[][]{{1,1,0},{2,1,-1},{-1,0,1}})};
                default: return null;
            }
        }
        static RationalMatrix stack(Rational[][]... g) { Rational[][] r=new Rational[3*g.length][]; for(int k=0;k<g.length;k++) for(int i=0;i<3;i++) r[3*k+i]=g[k][i].clone(); return new RationalMatrix(r); }
    }

    /** Dispatch a registered operation by its native operation kind, returning the result(s). */
    @SuppressWarnings({"rawtypes","unchecked"})
    static Object invoke(ConcreteMathematics math,OperationRegistration entry,Object first,Object second) {
        Algebra source=math.mathTool.getAlgebra(entry.first.getAlgebraName());
        IAlgebraItem item=source.buildAlgebraItem(first); String alias=entry.alias; Object operation=entry.operation;
        if(entry.flat) {
            List<IAlgebraItem> results;
            if(operation instanceof IOneOperandFlatOperation) results=item.performOneOperandFlatOperation(alias);
            else if(operation instanceof ITransferFlatOperation) results=item.performAlgebraFlatTransfer(alias);
            else if(operation instanceof IFlatOperation) results=item.performFlatOperation(alias,second);
            else if(operation instanceof ICustomMemberFlatOperation) results=item.performCustomMemberFlatOperation(alias,second);
            else if(operation instanceof ILeftProjectionFlatOperation) results=item.performLeftProjectionFlatOperation(alias,second);
            else if(operation instanceof ICustomResultFlatOperation) results=item.performCustomResultFlatOperation(alias,second);
            else results=item.performUnsafeFlatOperation(alias,second);
            List<Object> values=new ArrayList<>(); for(IAlgebraItem r:results) values.add(r.perform().getResult()); return values;
        }
        if(operation instanceof IOneOperandOperation) return item.performOneOperandOperation(alias).perform().getResult();
        if(operation instanceof ITransferOperation) return item.performAlgebraTransfer(alias).perform().getResult();
        IAlgebraItem result;
        if(operation instanceof IOperation) result=item.performOperation(alias,second);
        else if(operation instanceof ICustomResultOperation) result=item.performCustomResultOperation(alias,second);
        else if(operation instanceof ICustomMemberOperation) result=item.performCustomMemberOperation(alias,second);
        else if(operation instanceof ILeftProjectionOperation) result=item.performLeftProjectionOperation(alias,second);
        else result=item.performUnsafeOperation(alias,second);
        return result.perform().getResult();
    }

    static Map<String,Object> runAll(Fixture f) {
        Map<String,Object> results=new LinkedHashMap<>();
        for(ConcreteAlgebra<?> owner:Arrays.<ConcreteAlgebra<?>>asList(f.math.crystalLattices,f.math.crystalSymmetry,f.math.crystalPhysics))
            for(OperationRegistration entry:owner.operations().values()) {
                Object[] in=f.operands(entry.id); Object first=in!=null?in[0]:f.defaultSample(entry.first.getAlgebraName());
                Object second=in!=null?in[1]:entry.second==null?null:f.defaultSample(entry.second.getAlgebraName());
                assertNotNull(entry.id+" first operand",first); if(entry.second!=null) assertNotNull(entry.id+" second operand",second);
                Object r;
                try { r=invoke(f.math,entry,first,second); } catch(RuntimeException e) { throw new AssertionError(entry.id+" failed: "+e,e); }
                @SuppressWarnings("unchecked") Algebra<Object> result=(Algebra<Object>)entry.result;
                if(entry.flat) for(Object x:(List<?>)r) assertTrue(entry.id+" result member",result.validate(x)); else assertTrue(entry.id+" result member "+r,result.validate(r));
                results.put(entry.id,r);
            }
        return results;
    }

    @Test public void everyRegisteredCrystallographyOperationRunsNativelyWithIndependentValues() {
        Fixture f=new Fixture(); Map<String,Object> r=runAll(f);
        assertEquals(f.math.crystalLattices.operations().size()+f.math.crystalSymmetry.operations().size()+f.math.crystalPhysics.operations().size(),r.size());
        // lattices
        assertEquals(q(1),r.get("Lattice3.volume-squared"));
        assertEquals(q(1),r.get("Lattice3.volume")); assertEquals(BigInteger.ONE,r.get("Lattice3.handedness"));
        assertEquals(BigInteger.valueOf(48),r.get("Lattice3.holohedry-order")); assertEquals(48,((List<?>)r.get("Lattice3.holohedry")).size());
        assertEquals(Boolean.TRUE,r.get("Lattice3.isometric")); assertEquals(Boolean.TRUE,r.get("Lattice3.contains"));
        assertEquals(q(9),r.get("Lattice3.length-squared")); assertEquals(v(q(1,2),q(1)),r.get("Lattice3.cosine-squared-and-sign"));
        assertEquals(q(1,2),r.get("Lattice3.d-spacing-squared")); assertEquals(q(2),r.get("Lattice3.sublattice-index"));
        assertEquals(2,((List<?>)r.get("Lattice3.quotient-representatives")).size());
        assertEquals(BigInteger.valueOf(BravaisType.ALL_SYMBOLS.indexOf("cF")),r.get("Lattice3.bravais-index"));
        assertEquals(q(4),r.get("Lattice3.conventional-multiplicity"));
        assertEquals(vi(1,1,0),r.get("Lattice3.miller-indices")); assertEquals(q(1,2),r.get("Lattice3.miller-d-spacing-squared"));
        assertEquals(Boolean.TRUE,r.get("Lattice3.weiss-zone-law"));
        RationalVector zone=(RationalVector)r.get("Lattice3.zone-axis"); assertTrue(zone.equals(vi(1,-1,0)) || zone.equals(vi(-1,1,0)));
        assertEquals(v(q(0),q(0)),r.get("Lattice3.plane-normal-cosine-squared-and-sign")); // perpendicular normals: cos^2 = 0, sign 0
        assertEquals(vi(0,0,1),((MillerIndex)r.get("Lattice3.plane-of-directions")).indices());
        // fcc BZ (default VoronoiCell3 sample is the reciprocal of fcc): truncated octahedron
        assertEquals(BigInteger.valueOf(14),r.get("Lattice3.face-count")); assertEquals(BigInteger.valueOf(24),r.get("Lattice3.vertex-count"));
        assertEquals(BigInteger.valueOf(36),r.get("Lattice3.edge-count")); assertEquals(Boolean.TRUE,r.get("Lattice3.euler-characteristic-holds"));
        assertEquals(q(1),r.get("Lattice3.fractional-volume")); assertEquals(Boolean.TRUE,r.get("Lattice3.cell-contains"));
        assertEquals(BigInteger.valueOf(16),r.get("Lattice3.little-group-order"));
        // symmetry
        assertEquals(BigInteger.valueOf(2),r.get("SpaceGroup3.op-rotation-order")); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.op-screw-or-glide"));
        assertEquals(v(q(0),q(1,2),q(0)),r.get("SpaceGroup3.op-intrinsic-translation"));
        assertEquals(8,((PointGroup)r.get("SpaceGroup3.point-group-generate")).order());
        assertEquals(BigInteger.valueOf(48),r.get("SpaceGroup3.point-group-order")); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.group-axioms"));
        assertEquals(Boolean.TRUE,r.get("SpaceGroup3.centrosymmetric")); assertEquals(BigInteger.valueOf(10),r.get("SpaceGroup3.conjugacy-class-count"));
        assertEquals(Arrays.asList(BigInteger.valueOf(2),BigInteger.valueOf(2)),r.get("SpaceGroup3.point-group-extension-cohomology"));
        assertEquals(6,((List<?>)r.get("SpaceGroup3.point-orbit")).size()); assertEquals(8,((PointGroup)r.get("SpaceGroup3.point-stabilizer")).order());
        assertEquals(16,((PointGroup)r.get("SpaceGroup3.little-co-group")).order());
        assertEquals(BigInteger.valueOf(4),r.get("SpaceGroup3.representative-count")); assertEquals(Boolean.FALSE,r.get("SpaceGroup3.symmorphic"));
        assertEquals(vi(0,0,0),r.get("SpaceGroup3.symmorphic-origin")); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.factor-system-cocycle-identity"));
        assertEquals(Boolean.TRUE,r.get("SpaceGroup3.quotient-is-point-group")); assertEquals(2,((List<?>)r.get("SpaceGroup3.screw-and-glide-operations")).size());
        assertEquals(4,((List<?>)r.get("SpaceGroup3.orbit")).size()); assertEquals(BigInteger.valueOf(4),r.get("SpaceGroup3.multiplicity"));
        assertEquals(2,((List<?>)r.get("SpaceGroup3.site-symmetry")).size()); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.systematically-absent"));
        assertEquals(4,((List<?>)r.get("SpaceGroup3.equivalent-reflections")).size());
        assertEquals(vi(0,0,0),r.get("SpaceGroup3.translation-equivalence")); assertEquals(4,((CrystalStructure)r.get("SpaceGroup3.structure-supercell")).siteCount());
        assertEquals(q(38),((RationalCyclotomic)r.get("SpaceGroup3.structure-factor")).toRational());
        assertEquals(q(1444),((RationalCyclotomic)r.get("SpaceGroup3.intensity")).toRational());
        assertEquals(q(1,4),r.get("SpaceGroup3.bragg-sin-squared")); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.on-ewald-sphere"));
        assertEquals(q(3),r.get("SpaceGroup3.cyclotomic-to-rational")); assertEquals(Boolean.FALSE,r.get("SpaceGroup3.cyclotomic-is-zero"));
        assertEquals(BigInteger.valueOf(3),r.get("SpaceGroup3.representation-dimension")); assertEquals(Boolean.TRUE,r.get("SpaceGroup3.absolutely-irreducible"));
        assertEquals(1,((List<?>)r.get("SpaceGroup3.intertwiners")).size()); assertEquals(q(1),r.get("SpaceGroup3.character-multiplicity"));
        assertTrue(((RationalMatrix)r.get("SpaceGroup3.isotypic-projector")).equals(Cx.mat(Cx.zeros(3,3))));
        assertEquals(Boolean.TRUE,r.get("SpaceGroup3.selection-rule-allowed")); assertEquals(18,((Representation)r.get("SpaceGroup3.induce")).dimension());
        // physics
        assertEquals(Boolean.TRUE,r.get("MaterialTensor3.invariant-under")); assertEquals(BigInteger.valueOf(3),r.get("MaterialTensor3.independent-constant-count"));
        assertEquals(r.get("MaterialTensor3.transform"),((MaterialTensor)r.get("MaterialTensor3.transform")).transform(RationalMatrix.identity(3)));
        assertEquals(v(q(4),q(3),q(4),q(3),q(4),q(3)),r.get("MaterialTensor3.bulk-shear-moduli")); // (K,G) Voigt, Reuss, Hill coincide for isotropic media assertEquals(q(36,5),r.get("MaterialTensor3.youngs-modulus"));
        assertEquals(m(new long[][]{{8,0,0},{0,2,0},{0,0,2}}),r.get("MaterialTensor3.stress-from-strain")); assertEquals(q(4),r.get("MaterialTensor3.elastic-energy-density"));
        assertEquals(Boolean.TRUE,r.get("MaterialTensor3.elastic-positive-definite"));
        assertEquals(v(q(9),q(23),q(15)),r.get("MaterialTensor3.tensor-invariants"));
        assertEquals(BigInteger.valueOf(3),BigInteger.valueOf(((RealRoots)r.get("MaterialTensor3.principal-values")).realRootCount()));
        assertEquals(BigInteger.valueOf(2),r.get("MaterialTensor3.real-root-count")); assertEquals(BigInteger.ONE,r.get("MaterialTensor3.negative-root-count"));
        assertEquals(f.field,((PeriodicField)r.get("MaterialTensor3.fourier")).inverseFourier());
        assertEquals(Boolean.TRUE,r.get("MaterialTensor3.acoustic-sum-rule")); assertEquals(Boolean.TRUE,r.get("MaterialTensor3.hermitian"));
        assertEquals(Boolean.TRUE,r.get("MaterialTensor3.dynamically-stable")); assertEquals(Boolean.TRUE,r.get("MaterialTensor3.force-constants-symmetric"));
        assertEquals(6,((List<?>)r.get("MaterialTensor3.phonon-eigenvectors")).size()); // realified (Re,Im) basis: real dimension 2 x complex multiplicity 3
        assertEquals(q(1).add(q(1,6)).add(q(1,24)),r.get("MaterialTensor3.anharmonic-energy")); assertEquals(q(1),r.get("MaterialTensor3.cubic-mode-coupling"));
        assertEquals(q(4,5),r.get("MaterialTensor3.rotation-cos-angle")); assertEquals(f.sigma5,r.get("MaterialTensor3.quaternion-rotation"));
        assertEquals(BigInteger.valueOf(5),r.get("MaterialTensor3.sigma")); assertEquals(BigInteger.valueOf(25),r.get("MaterialTensor3.translation-state-count"));
        assertEquals(Boolean.TRUE,r.get("MaterialTensor3.dislocation-perfect")); assertEquals(BigInteger.ZERO,r.get("MaterialTensor3.dislocation-character-index"));
        assertEquals(q(1),r.get("MaterialTensor3.dislocation-energy-measure"));
    }

    @Test public void typedFlowsAndPartiality() {
        Fixture f=new Fixture(); ConcreteMathematics math=f.math;
        BravaisType t=math.flow(math.crystalLattices,Collections.singletonList(f.fcc)).<BravaisType>performAlgebraTransfer("bravais").<BravaisType>collectAlgebraItems().get(0).getResult();
        assertEquals("cF",t.symbol());
        Lattice back=math.flow(math.crystalLattices,Collections.singletonList(f.fcc)).performOneOperandOperation("reciprocal").performOneOperandOperation("reciprocal").<Lattice>collectAlgebraItems().get(0).getResult();
        assertTrue(back.isometricTo(f.fcc));
        Boolean symmorphic=math.flow(math.crystalSymmetry,Collections.singletonList(f.p21c)).<Boolean>performAlgebraTransfer("symmorphic").<Boolean>collectAlgebraItems().get(0).getResult();
        assertFalse(symmorphic);
        BigInteger sigma=math.crystalPhysics.bicrystals.buildAlgebraItem(new Rotations.Bicrystal(f.sc,Rotations.fromQuaternion(5,1,1,1))).<BigInteger>performAlgebraTransfer("MaterialTensor3.sigma").perform().getResult();
        assertEquals(BigInteger.valueOf(7),sigma);
        // failures are MathFailures of the documented kind
        MathFailure e=assertThrows(MathFailure.class,() -> math.crystalSymmetry.algebra().buildAlgebraItem(f.p21c).performAlgebraTransfer("symmorphic-origin").perform());
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind());
        e=assertThrows(MathFailure.class,() -> math.crystalLattices.algebra().buildAlgebraItem(f.sc).performUnsafeOperation("contains",vi(1,0)).perform());
        assertEquals(MathFailure.Kind.INVALID_MEMBER,e.kind());
        e=assertThrows(MathFailure.class,() -> math.rectangularMatrices.algebra().buildAlgebraItem(m(new long[][]{{1,0,0},{0,1,0},{0,0,-1}})).performAlgebraTransfer("Lattice3.from-metric").perform());
        assertEquals(MathFailure.Kind.INVALID_MEMBER,e.kind());
        e=assertThrows(MathFailure.class,() -> math.crystalSymmetry.cyclotomicValues.buildAlgebraItem(RationalCyclotomic.zeta(4)).performAlgebraTransfer("SpaceGroup3.cyclotomic-to-rational").perform());
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind());
        e=assertThrows(MathFailure.class,() -> math.crystalSymmetry.geometries.buildAlgebraItem(new Diffraction.Geometry(f.sc,q(1),null)).performUnsafeOperation("SpaceGroup3.on-ewald-sphere",vi(1,0,0)).perform());
        assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,e.kind());
        e=assertThrows(MathFailure.class,() -> math.crystalPhysics.dynamicalMatrices.buildAlgebraItem(new Phonons.DynamicalMatrix(new Phonons.Wavevector(f.chain,v(q(1,3),q(0),q(0))))).performUnsafeFlatOperation("MaterialTensor3.phonon-eigenvectors",q(1)).get(0).perform());
        assertNotNull(e.kind());
    }
}
