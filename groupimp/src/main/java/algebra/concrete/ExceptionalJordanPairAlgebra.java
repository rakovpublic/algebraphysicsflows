package algebra.concrete;

import mathematics.jordan.JordanPairElement;
import mathematics.jordan.Session69Certificates;
import mathematics.jordan.Session70ExceptionalAlgebra;
import mathematics.jordan.Session71StructuralChain;
import mathematics.jordan.Session71Families;
import mathematics.jordan.Session72Selection;
import mathematics.jordan.Session72Witness;

/**
 * Session 69 (T2801-T2915): Jordan pairs over Q(i) with distinct carriers V+ and V- (matrix control pair, Albert pair, bi-Cayley pair) and
 * their exact certificate operations. Element operations go through Algebra -> AlgebraFlow; certificate operations are Vec(Q) -> Mat(Q)
 * transfers whose rows begin with the certified task number.
 */
public final class ExceptionalJordanPairAlgebra extends ConcreteAlgebra<JordanPairElement> {
    public ExceptionalJordanPairAlgebra(ConcreteMathematics m) {
        super(carrier("ExceptionalJordanPair(Q(i))", JordanPairElement.class, "Element of V+ or V- of an exact Jordan pair over Q(i) (matrix, Albert or bi-Cayley)", x -> true), m.unit);
        unary("from-coordinates", m.finiteVectors.algebra(), algebra(), true, JordanPairElement::fromSpec);
        unary("coordinates", algebra(), m.finiteVectors.algebra(), false, JordanPairElement::coordinateVector);
        closed("add", true, JordanPairElement::add);
        unary("kappa", algebra(), algebra(), true, JordanPairElement::kappa);
        binary("quadratic", algebra(), algebra(), algebra(), true, JordanPairElement::quadratic);
        binary("d-operator-realified", algebra(), algebra(), m.rectangularMatrices.algebra(), true, JordanPairElement::dMatrix);
        unary("peirce-dimensions", algebra(), m.finiteVectors.algebra(), true, JordanPairElement::peirceDimensions);
        binary("equal", algebra(), algebra(), m.booleans.algebra(), false, JordanPairElement::equals);
        unary("ejp-pair-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::pairCertificate);
        unary("ejp-literal-formula-audit", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::literalAudit);
        unary("ejp-peirce-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::peirceCertificate);
        unary("ejp-frame-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::frameCertificate);
        unary("ejp-albert-rank-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::albertRankCertificate);
        unary("ejp-bicayley-embedding-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::embeddingCertificate);
        unary("ejp-nested-peirce-flag", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::nestedFlag);
        unary("ejp-inner-structure-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::innerCertificate);
        unary("ejp-tkk-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::tkkCertificate);
        unary("ejp-f4-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::f4Certificate);
        unary("ejp-standard-model-chain", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::standardModelChain);
        unary("ejp-so10-spinor-certificate", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::so10Certificate);
        unary("ejp-e6-discriminator", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session69Certificates::e6Discriminator);
        unary("ejp-global-form-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::globalForm);
        unary("ejp-albert-higgs-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::albertHiggs);
        unary("ejp-chirality-anomaly-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::chiralityAnomaly);
        unary("ejp-yukawa-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::yukawa);
        unary("ejp-structure-group-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::structureGroup);
        unary("ejp-tripotent-order-70", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session70ExceptionalAlgebra::tripotentOrder);
        unary("ejp-stabiliser-chain-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::stabiliserChain);
        unary("ejp-albert-isotropy-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::albertIsotropy);
        unary("ejp-real-structure-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::realStructure);
        unary("ejp-higgs-sector-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::higgsSector);
        unary("ejp-yukawa-inventory-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::yukawaInventory);
        unary("ejp-native-potential-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71StructuralChain::nativePotential);
        unary("ejp-fts-e7-71", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session71Families::ftsE7);
        unary("ejp-selection-class-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::selectionClass72);
        unary("ejp-higgs-real-structure-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::higgsRealStructure72);
        unary("ejp-doublet-triplet-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::doubletTriplet72);
        unary("ejp-bergman-links-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::bergmanLinks72);
        unary("ejp-freudenthal-symbolic-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::freudenthalSymbolic72);
        unary("ejp-cfs-connection-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::cfsConnection72);
        unary("ejp-triality-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Selection::triality72);
        unary("ejp-struct-witness-72", m.finiteVectors.algebra(), m.rectangularMatrices.algebra(), true, Session72Witness::structWitness72);
        unary("star-joint-peirce",m.naturals.algebra(),m.finiteVectors.algebra(),true,mathematics.jordan.HIsoFrame::starJointPeirce);
        law("star-joint-peirce(s) (Session 95 extension) computes, for native star s, the Peirce spaces of its labels as rank-one tripotents of the alternating pair Lambda^2 C^5: [dim joint V2 span, dim joint V0 intersection, #pairs in V2+V1, #pairs in V2+V0].");
        law("V+ and V- are distinct carriers; {x,y,z}_sigma takes (V_sigma, V_-sigma, V_sigma). Structure tensors are rational Q-forms; Q(i) enters through coordinates and the antilinear involution kappa = K o conj.");
        law("Pair identity checked exhaustively on basis 5-tuples in the linear form {a,b,{c,d,e}} - {c,d,{a,b,e}} = {{a,b,c},d,e} - {c,{b,a,d},e} plus outer symmetry; hermitian triple on W = V-: [x,y,z] = {x, kappa y, z}.");
        law("Certificate rows begin with the task number they certify; statuses are assigned in docs from these exact values, never from literature dimensions.");
    }
}
