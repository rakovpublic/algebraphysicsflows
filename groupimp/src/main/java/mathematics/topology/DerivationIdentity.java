package mathematics.topology;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/** Immutable execution identity. Mathematical payload hashes exclude volatile invocation ordinals. */
public final class DerivationIdentity implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final AtomicLong RUNS = new AtomicLong();
    public final String operationId, runId, inputHash, outputHash, region;
    public final DerivationProvenance provenance;

    public DerivationIdentity(String operation, String input, String output, String region, DerivationProvenance provenance) {
        this.operationId = requireText(operation);
        this.region = requireText(region);
        this.provenance = Objects.requireNonNull(provenance);
        this.inputHash = digest(Objects.requireNonNull(input));
        this.outputHash = digest(operation + "\n" + inputHash + "\n" + region + "\n" + provenance + "\n" + Objects.requireNonNull(output));
        this.runId = operation + ":" + RUNS.incrementAndGet();
    }
    public static String requireText(String text) {
        if (text == null || text.trim().isEmpty()) throw new IllegalArgumentException("nonempty identity required");
        return text;
    }
    public static String digest(String text) {
        try {
            byte[] d = MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : d) b.append(String.format("%02x", x & 255));
            return b.toString();
        } catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
    public boolean validFor(String operation, String input, String output, String expectedRegion, DerivationProvenance expectedProvenance) {
        return operationId.equals(operation) && region.equals(expectedRegion) && provenance == expectedProvenance
            && inputHash.equals(digest(input)) && outputHash.equals(digest(operation + "\n" + inputHash + "\n" + region + "\n" + provenance + "\n" + output));
    }
}
