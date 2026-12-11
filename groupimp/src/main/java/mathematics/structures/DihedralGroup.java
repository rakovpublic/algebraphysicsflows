package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/**
 * Dihedral group D_n representing symmetries of a regular n-gon.
 * Contains 2n elements: n rotations and n reflections.
 */
public class DihedralGroup implements Group, Serializable {

    private static final long serialVersionUID = 1L;
    private final int n;
    private List<Object> identityCycles;
    
    /**
     * Creates dihedral group of order 2n (symmetries of n-gon).
     */
    public DihedralGroup(int n) {
        if (n < 3) {
            throw new IllegalArgumentException("n must be >= 3 for dihedral group");
        }
        this.n = n;
        identityCycles = new ArrayList<>();
        addElements();
    }

    /**
     * Gets the order of the group (2n).
     */
    public int getOrder() {
        return n * 2;
    }

    /**
     * Adds rotation elements to the group.
     */
    private void addRotationElements() {
        for (int i = 0; i < n; i++) {
            identityCycles.add(new RotationElement(i, n));
        }
    }

    /**
     * Adds reflection elements to the group.
     */
    private void addReflectionElements() {
        List<Object> rotations = (List<RotationElement>) identityCycles.stream()
            .filter(r -> r instanceof RotationElement)
            .collect(java.util.stream.Collectors.toList());

        for (int i = 0; i < n; i++) {
            identityCycles.add(new ReflectionElement(rotations.get(i), n));
        }
    }

    private void addElements() {
        addRotationElements();
        addReflectionElements();
    }

    /**
     * Gets the identity element (rotation by 0).
     */
    @Override
    public Object getIdentity() {
        return (Object) new RotationElement(0, n);
    }

    /**
     * Checks if two elements are equal.
     */
    @Override
    public boolean isEqual(Object a, Object b) {
        if (!(a instanceof AbstractSymmetricGroupElement) || 
            !(b instanceof AbstractSymmetricGroupElement)) {
            return false;
        }

        AbstractSymmetricGroupElement elemA = (AbstractSymmetricGroupElement) a;
        AbstractSymmetricGroupElement elemB = (AbstractSymmetricGroupElement) b;

        if (elemA.getType() != elemB.getType()) {
            return false;
        }

        if (elemA.getType() == ElementTypes.ROTATION) {
            RotationElement ra = (RotationElement) elemA;
            RotationElement rb = (RotationElement) elemB;
            return ra.getAngle() % n == rb.getAngle() % n;
        } else {
            ReflectionElement fa = (ReflectionElement) elemA;
            ReflectionElement fb = (ReflectionElement) elemB;
            return fa.getSource().equals(fb.getSource()) && 
                   fa.getType() == fb.getType();
        }
    }

    /**
     * Multiplies two elements (composition of symmetries).
     */
    @Override
    public Object multiply(Object a, Object b) {
        if (!(a instanceof AbstractSymmetricGroupElement) || 
            !(b instanceof AbstractSymmetricGroupElement)) {
            throw new IllegalArgumentException("Invalid element");
        }

        AbstractSymmetricGroupElement elemA = (AbstractSymemicGroupElement) a;
        AbstractSymmetricGroupElement elemB = (AbstractSymemicGroupElement) b;

        if (elemA.getType() == ElementTypes.ROTATION && 
            elemB.getType() == ElementTypes.ROTATION) {
            return new RotationElement(
                ((RotationElement) elemA).getAngle() + ((RotationElement) elemB).getAngle(), n);
        } else if (elemA.getType() == ElementTypes.REFLECTION && 
                   elemB.getType() == ElementTypes.REFLECTION) {
            // Composition of two reflections is a rotation
            RotationElement result = new RotationElement(
                2 * ((ReflectionElement) elemB).getAngle() - ((ReflectionElement) elemA).getAngle(), n);
            return result;
        } else {
            // Reflection after rotation, or vice versa - both give reflections
            ReflectionElement result;
            if (elemA.getType() == ElementTypes.ROTATION && 
                elemB.getType() == ElementTypes.REFLECTION) {
                result = new ReflectionElement(
                    ((RotationElement) elemA).getAngle() + ((ReflectionElement) elemB).getAngle(), n);
            } else {
                // Rotation after reflection
                result = new ReflectionElement(
                    -((ReflectionElement) elemA).getAngle() + ((RotationElement) elemB).getAngle(), n);
            }
            return result;
        }
    }

    /**
     * Gets the inverse of an element.
     */
    @Override
    public Object inverse(Object a) {
        if (!(a instanceof AbstractSymmetricGroupElement)) {
            throw new IllegalArgumentException("Invalid element");
        }

        AbstractSymmetricGroupElement elem = (AbstractSymmetricGroupElement) a;

        if (elem.getType() == ElementTypes.ROTATION) {
            RotationElement rotation = (RotationElement) elem;
            return new RotationElement((-rotation.getAngle()) % n + n, n);
        } else {
            // Reflection is its own inverse in dihedral groups
            return a;
        }
    }

    /**
     * Checks if this is a group.
     */
    @Override
    public boolean isGroup() {
        return true;
    }

    /**
     * Gets all elements of the group.
     */
    public List<Object> getElements() {
        return new ArrayList<>(identityCycles);
    }

    /**
     * Checks if this group is abelian (only D_2 and smaller are).
     */
    @Override
    public boolean isAbelian() {
        return n <= 2;
    }

    @Override
    public String toString() {
        return "D_" + n + " (dihedral group of order " + (n * 2) + ")";
    }

    /**
     * Element type enum.
     */
    private enum ElementTypes { ROTATION, REFLECTION }

    /**
     * Abstract base class for group elements.
     */
    private interface AbstractSymmetricGroupElement {
        ElementTypes getType();
        int getAngle(); // For rotations: angle in [0, n)
        Object getSource(); // For reflections: which axis
    }

    /**
     * Rotation element by k*2pi/n radians.
     */
    private static class RotationElement implements AbstractSymmetricGroupElement {
        private final int angle;
        private final int n;

        RotationElement(int angle, int n) {
            this.angle = angle;
            this.n = n;
        }

        ElementTypes getType() {
            return ElementTypes.ROTATION;
        }

        int getAngle() {
            return angle;
        }

        Object getSource() {
            // Not applicable for rotations
            return null;
        }
    }

    /**
     * Reflection element across specified axis.
     */
    private static class ReflectionElement implements AbstractSymmetricGroupElement {
        private final RotationElement sourceRotation;
        private final int n;
        private boolean type1; // Even or odd reflection type

        ReflectionElement(RotationElement source, int n) {
            this.sourceRotation = source;
            this.n = n;
            this.type1 = true; // Simplified: all reflections are equivalent up to rotation
        }

        ElementTypes getType() {
            return ElementTypes.REFLECTION;
        }

        int getAngle() {
            return sourceRotation.getAngle();
        }

        Object getSource() {
            return sourceRotation;
        }
    }
}
