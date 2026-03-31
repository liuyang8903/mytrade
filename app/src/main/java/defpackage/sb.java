package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sb {
    public static final sb m = new sb("EXPONENTIAL", 0);
    public static final sb n = new sb("LINEAR", 1);
    private static final /* synthetic */ sb[] o;
    private static final /* synthetic */ ll0 p;

    static {
        sb[] d = d();
        o = d;
        p = ml0.a(d);
    }

    private sb(String str, int i) {
    }

    private static final /* synthetic */ sb[] d() {
        return new sb[]{m, n};
    }

    public static sb valueOf(String str) {
        return (sb) Enum.valueOf(sb.class, str);
    }

    public static sb[] values() {
        return (sb[]) o.clone();
    }
}
