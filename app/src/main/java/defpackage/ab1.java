package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ab1 {
    public static final ab1 m = new ab1("SYNCHRONIZED", 0);
    public static final ab1 n = new ab1("PUBLICATION", 1);
    public static final ab1 o = new ab1("NONE", 2);
    private static final /* synthetic */ ab1[] p;
    private static final /* synthetic */ ll0 q;

    static {
        ab1[] d = d();
        p = d;
        q = ml0.a(d);
    }

    private ab1(String str, int i) {
    }

    private static final /* synthetic */ ab1[] d() {
        return new ab1[]{m, n, o};
    }

    public static ab1 valueOf(String str) {
        return (ab1) Enum.valueOf(ab1.class, str);
    }

    public static ab1[] values() {
        return (ab1[]) p.clone();
    }
}
