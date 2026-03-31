package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r30 {
    public static final r30 m = new r30("SPAM", 0);
    public static final r30 n = new r30("ABUSE", 1);
    public static final r30 o = new r30("ADVERT", 2);
    public static final r30 p = new r30("OTHER", 3);
    private static final /* synthetic */ r30[] q;
    private static final /* synthetic */ ll0 r;

    static {
        r30[] d = d();
        q = d;
        r = ml0.a(d);
    }

    private r30(String str, int i) {
    }

    private static final /* synthetic */ r30[] d() {
        return new r30[]{m, n, o, p};
    }

    public static r30 valueOf(String str) {
        return (r30) Enum.valueOf(r30.class, str);
    }

    public static r30[] values() {
        return (r30[]) q.clone();
    }
}
