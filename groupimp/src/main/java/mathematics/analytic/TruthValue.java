package mathematics.analytic;

/** Three-valued answer for identity tests: UNKNOWN is returned whenever neither equality nor inequality is proved. */
public enum TruthValue {
    TRUE, FALSE, UNKNOWN;
    public static TruthValue of(boolean b) { return b?TRUE:FALSE; }
    public TruthValue and(TruthValue o) { if(this==FALSE||o==FALSE) return FALSE; if(this==TRUE&&o==TRUE) return TRUE; return UNKNOWN; }
}
