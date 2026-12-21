package mathematics.topology;

/** Session 97 (Rule 147, AD-173): the three occupancy branches, never merged. SOURCE_FAITHFUL: U_a exactly as written (Q-3.7.2a), whose averaging domain, origin and normalisation the source does not state;
 *  SIGNED: the signed symmetric tensor matter + signed Weyl summand on declared data; POSITIVE_MEASURE: a positive replacement of the Weyl density (premise, not source-defined). */
public enum OccupancyBranch { SOURCE_FAITHFUL, SIGNED, POSITIVE_MEASURE;
    public static OccupancyBranch of(int c) { if (c < 0 || c > 2) throw mathematics.core.MathFailure.invalid("occupancy branch code 0..2"); return values()[c]; } }
