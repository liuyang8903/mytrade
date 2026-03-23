package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bp2 {
    public static final bp2 a = new bp2();
    private static final ThreadLocal b = cp2.a(new qk2("ThreadLocalEventLoop"));

    private bp2() {
    }

    public final lj0 a() {
        ThreadLocal threadLocal = b;
        lj0 lj0Var = (lj0) threadLocal.get();
        if (lj0Var != null) {
            return lj0Var;
        }
        lj0 a2 = oj0.a();
        threadLocal.set(a2);
        return a2;
    }

    public final void b() {
        b.set(null);
    }

    public final void c(lj0 lj0Var) {
        b.set(lj0Var);
    }
}
