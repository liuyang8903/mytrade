package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j02 {
    public static final j02 m = new j02("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
    public static final j02 n = new j02("DROP_WORK_REQUEST", 1);
    private static final /* synthetic */ j02[] o;
    private static final /* synthetic */ ll0 p;

    static {
        j02[] d = d();
        o = d;
        p = ml0.a(d);
    }

    private j02(String str, int i) {
    }

    private static final /* synthetic */ j02[] d() {
        return new j02[]{m, n};
    }

    public static j02 valueOf(String str) {
        return (j02) Enum.valueOf(j02.class, str);
    }

    public static j02[] values() {
        return (j02[]) o.clone();
    }
}
