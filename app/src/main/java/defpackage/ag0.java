package defpackage;

import defpackage.we2;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ag0 extends fz2 {
    public int o;

    public ag0(int i) {
        this.o = i;
    }

    public abstract s80 c();

    public Throwable d(Object obj) {
        f40 f40Var = obj instanceof f40 ? (f40) obj : null;
        if (f40Var != null) {
            return f40Var.a;
        }
        return null;
    }

    public final void g(Throwable th) {
        q90.a(c().getContext(), new ba0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            s80 c = c();
            k61.c(c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            xf0 xf0Var = (xf0) c;
            s80 s80Var = xf0Var.q;
            Object obj = xf0Var.s;
            f90 context = s80Var.getContext();
            Object i = g13.i(context, obj);
            p71 p71Var = null;
            r73 m = i != g13.a ? j90.m(s80Var, context, i) : null;
            try {
                f90 context2 = s80Var.getContext();
                Object h = h();
                Throwable d = d(h);
                if (d == null && bg0.b(this.o)) {
                    p71Var = (p71) context2.c(p71.d);
                }
                if (p71Var != null && !p71Var.b()) {
                    CancellationException v = p71Var.v();
                    b(h, v);
                    we2.a aVar = we2.n;
                    s80Var.resumeWith(we2.b(bf2.a(v)));
                } else if (d != null) {
                    we2.a aVar2 = we2.n;
                    s80Var.resumeWith(we2.b(bf2.a(d)));
                } else {
                    we2.a aVar3 = we2.n;
                    s80Var.resumeWith(we2.b(e(h)));
                }
                b83 b83Var = b83.a;
                if (m != null && !m.Z0()) {
                    return;
                }
                g13.f(context, i);
            } catch (Throwable th) {
                if (m == null || m.Z0()) {
                    g13.f(context, i);
                }
                throw th;
            }
        } catch (Throwable th2) {
            g(th2);
        }
    }

    public Object e(Object obj) {
        return obj;
    }

    public void b(Object obj, Throwable th) {
    }
}
