package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class iu2 {
    public static final void a(zr0 zr0Var, Object obj, n70 n70Var) {
        n70 a = la0.a(n70Var);
        try {
            z70 e = n70Var.e();
            Object c = ap2.c(e, null);
            try {
                Object r = ((zr0) qs2.d(zr0Var, 2)).r(obj, a);
                if (r != w11.c()) {
                    a.i(b52.a(r));
                }
            } finally {
                ap2.a(e, c);
            }
        } catch (Throwable th) {
            b52.a aVar = b52.m;
            a.i(b52.a(g52.a(th)));
        }
    }

    public static final Object b(s92 s92Var, Object obj, zr0 zr0Var) {
        Object f30Var;
        try {
            f30Var = ((zr0) qs2.d(zr0Var, 2)).r(obj, s92Var);
        } catch (Throwable th) {
            f30Var = new f30(th, false, 2, null);
        }
        if (f30Var == w11.c()) {
            return w11.c();
        }
        Object w0 = s92Var.w0(f30Var);
        if (w0 == l31.b) {
            return w11.c();
        }
        if (w0 instanceof f30) {
            throw ((f30) w0).a;
        }
        return l31.h(w0);
    }
}
