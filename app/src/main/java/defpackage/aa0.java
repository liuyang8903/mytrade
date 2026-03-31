package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class aa0 {
    public static final aa0 m = new aa0("DEFAULT", 0);
    public static final aa0 n = new aa0("LAZY", 1);
    public static final aa0 o = new aa0("ATOMIC", 2);
    public static final aa0 p = new aa0("UNDISPATCHED", 3);
    private static final /* synthetic */ aa0[] q;
    private static final /* synthetic */ ll0 r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[aa0.values().length];
            try {
                iArr[aa0.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[aa0.o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[aa0.p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[aa0.n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    static {
        aa0[] d = d();
        q = d;
        r = ml0.a(d);
    }

    private aa0(String str, int i) {
    }

    private static final /* synthetic */ aa0[] d() {
        return new aa0[]{m, n, o, p};
    }

    public static aa0 valueOf(String str) {
        return (aa0) Enum.valueOf(aa0.class, str);
    }

    public static aa0[] values() {
        return (aa0[]) q.clone();
    }

    public final void e(bw0 bw0Var, Object obj, s80 s80Var) {
        int i = a.a[ordinal()];
        if (i == 1) {
            rj.c(bw0Var, obj, s80Var);
            return;
        }
        if (i == 2) {
            w80.a(bw0Var, obj, s80Var);
        } else if (i == 3) {
            s73.a(bw0Var, obj, s80Var);
        } else if (i != 4) {
            throw new yv1();
        }
    }

    public final boolean f() {
        return this == n;
    }
}
