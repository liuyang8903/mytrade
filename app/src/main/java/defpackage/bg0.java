package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bg0 {
    public static final void a(ag0 ag0Var, int i) {
        s80 c = ag0Var.c();
        boolean z = i == 4;
        if (z || !(c instanceof xf0) || b(i) != b(ag0Var.o)) {
            d(ag0Var, c, z);
            return;
        }
        xf0 xf0Var = (xf0) c;
        m90 m90Var = xf0Var.p;
        f90 context = xf0Var.getContext();
        if (m90Var.o0(context)) {
            m90Var.m0(context, ag0Var);
        } else {
            e(ag0Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final void d(ag0 ag0Var, s80 s80Var, boolean z) {
        Object e;
        Object h = ag0Var.h();
        Throwable d = ag0Var.d(h);
        if (d != null) {
            we2.a aVar = we2.n;
            e = bf2.a(d);
        } else {
            we2.a aVar2 = we2.n;
            e = ag0Var.e(h);
        }
        Object b = we2.b(e);
        if (!z) {
            s80Var.resumeWith(b);
            return;
        }
        k61.c(s80Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        xf0 xf0Var = (xf0) s80Var;
        s80 s80Var2 = xf0Var.q;
        Object obj = xf0Var.s;
        f90 context = s80Var2.getContext();
        Object i = g13.i(context, obj);
        r73 m = i != g13.a ? j90.m(s80Var2, context, i) : null;
        try {
            xf0Var.q.resumeWith(b);
            b83 b83Var = b83.a;
            if (m == null || m.Z0()) {
                g13.f(context, i);
            }
        } catch (Throwable th) {
            if (m == null || m.Z0()) {
                g13.f(context, i);
            }
            throw th;
        }
    }

    private static final void e(ag0 ag0Var) {
        yl0 b = i13.a.b();
        if (b.z0()) {
            b.v0(ag0Var);
            return;
        }
        b.x0(true);
        try {
            d(ag0Var, ag0Var.c(), true);
            do {
            } while (b.C0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
