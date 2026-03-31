package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ob {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static ob a() {
        return new ma(a.FATAL_ERROR, -1L);
    }

    public static ob d() {
        return new ma(a.INVALID_PAYLOAD, -1L);
    }

    public static ob e(long j) {
        return new ma(a.OK, j);
    }

    public static ob f() {
        return new ma(a.TRANSIENT_ERROR, -1L);
    }

    public abstract long b();

    public abstract a c();
}
