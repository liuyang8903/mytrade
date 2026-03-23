package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class kb {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static kb a() {
        return new ha(a.FATAL_ERROR, -1L);
    }

    public static kb d() {
        return new ha(a.INVALID_PAYLOAD, -1L);
    }

    public static kb e(long j) {
        return new ha(a.OK, j);
    }

    public static kb f() {
        return new ha(a.TRANSIENT_ERROR, -1L);
    }

    public abstract long b();

    public abstract a c();
}
