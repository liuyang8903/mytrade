package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rl0 {
    public static final rl0 m = new rl0("NO_EULA", 0);
    public static final rl0 n = new rl0("ACCEPT_LICENSE", 1);
    public static final rl0 o = new rl0("OPEN_ACCOUNT", 2);
    public static final rl0 p = new rl0("COMPLETED", 3);
    private static final /* synthetic */ rl0[] q;
    private static final /* synthetic */ ll0 r;

    static {
        rl0[] d = d();
        q = d;
        r = ml0.a(d);
    }

    private rl0(String str, int i) {
    }

    private static final /* synthetic */ rl0[] d() {
        return new rl0[]{m, n, o, p};
    }

    public static ll0 e() {
        return r;
    }

    public static rl0 valueOf(String str) {
        return (rl0) Enum.valueOf(rl0.class, str);
    }

    public static rl0[] values() {
        return (rl0[]) q.clone();
    }
}
