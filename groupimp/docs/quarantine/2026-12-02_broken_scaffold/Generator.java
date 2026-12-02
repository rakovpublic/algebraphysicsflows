package algebra.imp;

import algebra.IAlgebraItem;
import mathematics.numbers.*;
import mathematics.linear.*;
import java.util.*;

/** Minimal implementation of a Generator for the Dixon Z2 algebra. */
public class Generator implements IAlgebraItem<RationalDixonZ2> {
    private final RationalDixonZ2 element;

    public Generator(RationalDixonZ2 element) {
        this.element = Objects.requireNonNull(element);
    }

    @Override
    public RationalDixonZ2 getElement() {
        return element;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Generator)) return false;
        Generator that = (Generator) o;
        return Objects.equals(element, that.element);
    }

    @Override
    public int hashCode() {
        return Objects.hash(element);
    }

    @Override
    public String toString() {
        return "Generator(" + element + ")";
    }
}