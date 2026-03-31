package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v73 extends RuntimeException {
    private final List m;

    public v73(dk1 dk1Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.m = null;
    }

    public p61 a() {
        return new p61(getMessage());
    }
}
