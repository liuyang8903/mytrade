package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class y90 {
    public static final y90 m = new y90("COROUTINE_SUSPENDED", 0);
    public static final y90 n = new y90("UNDECIDED", 1);
    public static final y90 o = new y90("RESUMED", 2);
    private static final /* synthetic */ y90[] p;
    private static final /* synthetic */ ll0 q;

    static {
        y90[] d = d();
        p = d;
        q = ml0.a(d);
    }

    private y90(String str, int i) {
    }

    private static final /* synthetic */ y90[] d() {
        return new y90[]{m, n, o};
    }

    public static y90 valueOf(String str) {
        return (y90) Enum.valueOf(y90.class, str);
    }

    public static y90[] values() {
        return (y90[]) p.clone();
    }
}
