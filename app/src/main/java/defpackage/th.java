package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class th {
    public static final th m = new th("SUSPEND", 0);
    public static final th n = new th("DROP_OLDEST", 1);
    public static final th o = new th("DROP_LATEST", 2);
    private static final /* synthetic */ th[] p;
    private static final /* synthetic */ ll0 q;

    static {
        th[] d = d();
        p = d;
        q = ml0.a(d);
    }

    private th(String str, int i) {
    }

    private static final /* synthetic */ th[] d() {
        return new th[]{m, n, o};
    }

    public static th valueOf(String str) {
        return (th) Enum.valueOf(th.class, str);
    }

    public static th[] values() {
        return (th[]) p.clone();
    }
}
