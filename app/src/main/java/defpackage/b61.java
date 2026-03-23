package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b61 {
    public static final b61 m = new b61("SYNCHRONIZED", 0);
    public static final b61 n = new b61("PUBLICATION", 1);
    public static final b61 o = new b61("NONE", 2);
    private static final /* synthetic */ b61[] p;
    private static final /* synthetic */ yi0 q;

    static {
        b61[] a = a();
        p = a;
        q = zi0.a(a);
    }

    private b61(String str, int i) {
    }

    private static final /* synthetic */ b61[] a() {
        return new b61[]{m, n, o};
    }

    public static b61 valueOf(String str) {
        return (b61) Enum.valueOf(b61.class, str);
    }

    public static b61[] values() {
        return (b61[]) p.clone();
    }
}
