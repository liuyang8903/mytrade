package defpackage;

import defpackage.b52;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xd0 extends an2 {
    public int o;

    public xd0(int i) {
        this.o = i;
    }

    public abstract void b(Object obj, Throwable th);

    public abstract n70 c();

    public Throwable d(Object obj) {
        f30 f30Var = obj instanceof f30 ? (f30) obj : null;
        if (f30Var != null) {
            return f30Var.a;
        }
        return null;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            ak0.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        v11.b(th);
        g80.a(c().e(), new q80("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        Object a;
        Object a2;
        en2 en2Var = this.n;
        try {
            n70 c = c();
            v11.c(c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            ud0 ud0Var = (ud0) c;
            n70 n70Var = ud0Var.q;
            Object obj = ud0Var.s;
            z70 e = n70Var.e();
            Object c2 = ap2.c(e, obj);
            hu2 g = c2 != ap2.a ? a80.g(n70Var, e, c2) : null;
            try {
                z70 e2 = n70Var.e();
                Object j = j();
                Throwable d = d(j);
                t21 t21Var = (d == null && yd0.b(this.o)) ? (t21) e2.b(t21.d) : null;
                if (t21Var != null && !t21Var.a()) {
                    CancellationException r = t21Var.r();
                    b(j, r);
                    b52.a aVar = b52.m;
                    n70Var.i(b52.a(g52.a(r)));
                } else if (d != null) {
                    b52.a aVar2 = b52.m;
                    n70Var.i(b52.a(g52.a(d)));
                } else {
                    b52.a aVar3 = b52.m;
                    n70Var.i(b52.a(f(j)));
                }
                qu2 qu2Var = qu2.a;
                if (g == null || g.X0()) {
                    ap2.a(e, c2);
                }
                try {
                    en2Var.a();
                    a2 = b52.a(qu2.a);
                } catch (Throwable th) {
                    b52.a aVar4 = b52.m;
                    a2 = b52.a(g52.a(th));
                }
                g(null, b52.b(a2));
            } catch (Throwable th2) {
                if (g == null || g.X0()) {
                    ap2.a(e, c2);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                b52.a aVar5 = b52.m;
                en2Var.a();
                a = b52.a(qu2.a);
            } catch (Throwable th4) {
                b52.a aVar6 = b52.m;
                a = b52.a(g52.a(th4));
            }
            g(th3, b52.b(a));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
