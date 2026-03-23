package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yd0 {
    public static final void a(xd0 xd0Var, int i) {
        n70 c = xd0Var.c();
        boolean z = i == 4;
        if (z || !(c instanceof ud0) || b(i) != b(xd0Var.o)) {
            d(xd0Var, c, z);
            return;
        }
        c80 c80Var = ((ud0) c).p;
        z70 e = c.e();
        if (c80Var.h0(e)) {
            c80Var.X(e, xd0Var);
        } else {
            e(xd0Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final void d(xd0 xd0Var, n70 n70Var, boolean z) {
        Object f;
        Object j = xd0Var.j();
        Throwable d = xd0Var.d(j);
        if (d != null) {
            b52.a aVar = b52.m;
            f = g52.a(d);
        } else {
            b52.a aVar2 = b52.m;
            f = xd0Var.f(j);
        }
        Object a = b52.a(f);
        if (!z) {
            n70Var.i(a);
            return;
        }
        v11.c(n70Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        ud0 ud0Var = (ud0) n70Var;
        n70 n70Var2 = ud0Var.q;
        Object obj = ud0Var.s;
        z70 e = n70Var2.e();
        Object c = ap2.c(e, obj);
        hu2 g = c != ap2.a ? a80.g(n70Var2, e, c) : null;
        try {
            ud0Var.q.i(a);
            qu2 qu2Var = qu2.a;
            if (g == null || g.X0()) {
                ap2.a(e, c);
            }
        } catch (Throwable th) {
            if (g == null || g.X0()) {
                ap2.a(e, c);
            }
            throw th;
        }
    }

    private static final void e(xd0 xd0Var) {
        lj0 a = bp2.a.a();
        if (a.p0()) {
            a.l0(xd0Var);
            return;
        }
        a.n0(true);
        try {
            d(xd0Var, xd0Var.c(), true);
            do {
            } while (a.r0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
