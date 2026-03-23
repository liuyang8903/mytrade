package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ej0 {
    public static final ej0 m = new ej0("NO_EULA", 0);
    public static final ej0 n = new ej0("ACCEPT_LICENSE", 1);
    public static final ej0 o = new ej0("OPEN_ACCOUNT", 2);
    public static final ej0 p = new ej0("COMPLETED", 3);
    private static final /* synthetic */ ej0[] q;
    private static final /* synthetic */ yi0 r;

    static {
        ej0[] a = a();
        q = a;
        r = zi0.a(a);
    }

    private ej0(String str, int i) {
    }

    private static final /* synthetic */ ej0[] a() {
        return new ej0[]{m, n, o, p};
    }

    public static yi0 b() {
        return r;
    }

    public static ej0 valueOf(String str) {
        return (ej0) Enum.valueOf(ej0.class, str);
    }

    public static ej0[] values() {
        return (ej0[]) q.clone();
    }
}
