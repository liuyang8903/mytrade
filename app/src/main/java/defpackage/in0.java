package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class in0 {
    public static final in0 m = new in0("REPLACE", 0);
    public static final in0 n = new in0("KEEP", 1);
    public static final in0 o = new in0("APPEND", 2);
    public static final in0 p = new in0("APPEND_OR_REPLACE", 3);
    private static final /* synthetic */ in0[] q;
    private static final /* synthetic */ ll0 r;

    static {
        in0[] d = d();
        q = d;
        r = ml0.a(d);
    }

    private in0(String str, int i) {
    }

    private static final /* synthetic */ in0[] d() {
        return new in0[]{m, n, o, p};
    }

    public static in0 valueOf(String str) {
        return (in0) Enum.valueOf(in0.class, str);
    }

    public static in0[] values() {
        return (in0[]) q.clone();
    }
}
