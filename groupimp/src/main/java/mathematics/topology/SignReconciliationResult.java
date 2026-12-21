package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7599): GR response of the Bianchi-I expansion law to an axis pressure versus the S50 T1166 stored row. */
public final class SignReconciliationResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int d; public final Rational grResponse, s50Response; public final boolean erratum, isotropicCheck, kasnerVacuumCheck;
    SignReconciliationResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int d, Rational gr, Rational s50, boolean iso, boolean kas) {
        super(op, p, st, a, q); this.d = d; this.grResponse = gr; this.s50Response = s50; this.erratum = gr.signum() != s50.signum(); this.isotropicCheck = iso; this.kasnerVacuumCheck = kas; }
    public static boolean isValid(SignReconciliationResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && d >= 4 && grResponse.equals(Rational.of(d - 3, d - 2)) && isotropicCheck && kasnerVacuumCheck && erratum == (grResponse.signum() != s50Response.signum()); }
    @Override protected void body(TypedJson j) { j.i("D", d).r("gr_response", grResponse).r("s50_response", s50Response).z("erratum", erratum).z("isotropic_check", isotropicCheck).z("kasner_vacuum_check", kasnerVacuumCheck); }
}
