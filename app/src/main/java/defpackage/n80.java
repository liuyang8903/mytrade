package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n80 {
    public static final n80 m = new n80("COROUTINE_SUSPENDED", 0);
    public static final n80 n = new n80("UNDECIDED", 1);
    public static final n80 o = new n80("RESUMED", 2);
    private static final /* synthetic */ n80[] p;
    private static final /* synthetic */ yi0 q;

    static {
        n80[] a = a();
        p = a;
        q = zi0.a(a);
    }

    private n80(String str, int i) {
    }

    private static final /* synthetic */ n80[] a() {
        return new n80[]{m, n, o};
    }

    public static n80 valueOf(String str) {
        return (n80) Enum.valueOf(n80.class, str);
    }

    public static n80[] values() {
        return (n80[]) p.clone();
    }
}
