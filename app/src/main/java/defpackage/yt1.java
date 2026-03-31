package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yt1 {
    public static final yt1 m = new yt1("NOT_REQUIRED", 0);
    public static final yt1 n = new yt1("CONNECTED", 1);
    public static final yt1 o = new yt1("UNMETERED", 2);
    public static final yt1 p = new yt1("NOT_ROAMING", 3);
    public static final yt1 q = new yt1("METERED", 4);
    public static final yt1 r = new yt1("TEMPORARILY_UNMETERED", 5);
    private static final /* synthetic */ yt1[] s;
    private static final /* synthetic */ ll0 t;

    static {
        yt1[] d = d();
        s = d;
        t = ml0.a(d);
    }

    private yt1(String str, int i) {
    }

    private static final /* synthetic */ yt1[] d() {
        return new yt1[]{m, n, o, p, q, r};
    }

    public static yt1 valueOf(String str) {
        return (yt1) Enum.valueOf(yt1.class, str);
    }

    public static yt1[] values() {
        return (yt1[]) s.clone();
    }
}
