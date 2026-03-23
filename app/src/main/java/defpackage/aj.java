package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class aj {
    private static final void a(n70 n70Var, Throwable th) {
        b52.a aVar = b52.m;
        n70Var.i(b52.a(g52.a(th)));
        throw th;
    }

    public static final void b(n70 n70Var, n70 n70Var2) {
        try {
            n70 b = w11.b(n70Var);
            b52.a aVar = b52.m;
            vd0.c(b, b52.a(qu2.a), null, 2, null);
        } catch (Throwable th) {
            a(n70Var2, th);
        }
    }

    public static final void c(zr0 zr0Var, Object obj, n70 n70Var, lr0 lr0Var) {
        try {
            n70 b = w11.b(w11.a(zr0Var, obj, n70Var));
            b52.a aVar = b52.m;
            vd0.b(b, b52.a(qu2.a), lr0Var);
        } catch (Throwable th) {
            a(n70Var, th);
        }
    }

    public static /* synthetic */ void d(zr0 zr0Var, Object obj, n70 n70Var, lr0 lr0Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            lr0Var = null;
        }
        c(zr0Var, obj, n70Var, lr0Var);
    }
}
