package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i13 {
    public static final i13 a = new i13();
    private static final ThreadLocal b = k13.a(new sw2("ThreadLocalEventLoop"));

    private i13() {
    }

    public final yl0 a() {
        return (yl0) b.get();
    }

    public final yl0 b() {
        ThreadLocal threadLocal = b;
        yl0 yl0Var = (yl0) threadLocal.get();
        if (yl0Var != null) {
            return yl0Var;
        }
        yl0 a2 = bm0.a();
        threadLocal.set(a2);
        return a2;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(yl0 yl0Var) {
        b.set(yl0Var);
    }
}
