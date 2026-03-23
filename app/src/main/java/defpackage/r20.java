package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r20 {
    public static final r20 m = new r20("SPAM", 0);
    public static final r20 n = new r20("ABUSE", 1);
    public static final r20 o = new r20("ADVERT", 2);
    public static final r20 p = new r20("OTHER", 3);
    private static final /* synthetic */ r20[] q;
    private static final /* synthetic */ yi0 r;

    static {
        r20[] a = a();
        q = a;
        r = zi0.a(a);
    }

    private r20(String str, int i) {
    }

    private static final /* synthetic */ r20[] a() {
        return new r20[]{m, n, o, p};
    }

    public static r20 valueOf(String str) {
        return (r20) Enum.valueOf(r20.class, str);
    }

    public static r20[] values() {
        return (r20[]) q.clone();
    }
}
