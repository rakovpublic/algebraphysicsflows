package algebra.concrete;

import algebra.imp.MathTool;

/** Delegates to ConcreteAlgebra's native registration, without inheriting the final descriptor. */
public final class DAODecompositionRegistration {
    private DAODecompositionRegistration() { }
    public static void register(ConcreteMathematics math,MathTool tool) { math.daoModules.register(tool); }
}
