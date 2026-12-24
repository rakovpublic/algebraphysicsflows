package mathematics.topology;

import java.io.Serializable;

/** An audit query identifying an existing shared raw fibre, never an assigned Q plane or a physical selector. */
public final class SharedFibreRequest implements Serializable {
    private static final long serialVersionUID=1L;
    private final LocalCarrierAtlas source;
    public final String fibreSha256;
    public SharedFibreRequest(LocalCarrierAtlas source,String fibreSha256){
        this.source=source==null?null:new LocalCarrierAtlas(source.id,source.complexes,source.totalComplexes,source.provenance);
        this.fibreSha256=fibreSha256;
        if(!isValid())throw new IllegalArgumentException("valid atlas and shared raw-fibre SHA-256 required");
    }
    public LocalCarrierAtlas atlas(){return new LocalCarrierAtlas(source.id,source.complexes,source.totalComplexes,source.provenance);}
    public boolean isValid(){return source!=null&&source.isValid()&&fibreSha256!=null&&fibreSha256.matches("[0-9a-f]{64}");}
}
