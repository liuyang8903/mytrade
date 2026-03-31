package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gq2 {
    public static final gq2 m = new gq2("START", 0);
    public static final gq2 n = new gq2("STOP", 1);
    public static final gq2 o = new gq2("STOP_AND_RESET_REPLAY_CACHE", 2);
    private static final /* synthetic */ gq2[] p;
    private static final /* synthetic */ ll0 q;

    static {
        gq2[] d = d();
        p = d;
        q = ml0.a(d);
    }

    private gq2(String str, int i) {
    }

    private static final /* synthetic */ gq2[] d() {
        return new gq2[]{m, n, o};
    }

    public static gq2 valueOf(String str) {
        return (gq2) Enum.valueOf(gq2.class, str);
    }

    public static gq2[] values() {
        return (gq2[]) p.clone();
    }
}
