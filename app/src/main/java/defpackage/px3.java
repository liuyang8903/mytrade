package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class px3 extends bn2 {
    private final Object a = new Object();
    private final vw3 b = new vw3();
    private boolean c;
    private volatile boolean d;
    private Object e;
    private Exception f;

    px3() {
    }

    private final void t() {
        kw1.q(this.c, "Task is not yet complete");
    }

    private final void u() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void v() {
        if (this.c) {
            throw hg0.a(this);
        }
    }

    private final void w() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bn2
    public final bn2 a(Executor executor, gq1 gq1Var) {
        this.b.a(new gn3(executor, gq1Var));
        w();
        return this;
    }

    @Override // defpackage.bn2
    public final bn2 b(iq1 iq1Var) {
        this.b.a(new wp3(jn2.a, iq1Var));
        w();
        return this;
    }

    @Override // defpackage.bn2
    public final bn2 c(Executor executor, iq1 iq1Var) {
        this.b.a(new wp3(executor, iq1Var));
        w();
        return this;
    }

    @Override // defpackage.bn2
    public final bn2 d(Executor executor, nq1 nq1Var) {
        this.b.a(new zr3(executor, nq1Var));
        w();
        return this;
    }

    @Override // defpackage.bn2
    public final bn2 e(Executor executor, xq1 xq1Var) {
        this.b.a(new ut3(executor, xq1Var));
        w();
        return this;
    }

    @Override // defpackage.bn2
    public final bn2 f(Executor executor, o70 o70Var) {
        px3 px3Var = new px3();
        this.b.a(new ai3(executor, o70Var, px3Var));
        w();
        return px3Var;
    }

    @Override // defpackage.bn2
    public final bn2 g(Executor executor, o70 o70Var) {
        px3 px3Var = new px3();
        this.b.a(new ik3(executor, o70Var, px3Var));
        w();
        return px3Var;
    }

    @Override // defpackage.bn2
    public final Exception h() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.bn2
    public final Object i() {
        Object obj;
        synchronized (this.a) {
            try {
                t();
                u();
                Exception exc = this.f;
                if (exc != null) {
                    throw new m62(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.bn2
    public final Object j(Class cls) {
        Object obj;
        synchronized (this.a) {
            try {
                t();
                u();
                if (cls.isInstance(this.f)) {
                    throw ((Throwable) cls.cast(this.f));
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new m62(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.bn2
    public final boolean k() {
        return this.d;
    }

    @Override // defpackage.bn2
    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.bn2
    public final boolean m() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.bn2
    public final bn2 n(Executor executor, tj2 tj2Var) {
        px3 px3Var = new px3();
        this.b.a(new aw3(executor, tj2Var, px3Var));
        w();
        return px3Var;
    }

    public final void o(Exception exc) {
        kw1.m(exc, "Exception must not be null");
        synchronized (this.a) {
            v();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void p(Object obj) {
        synchronized (this.a) {
            v();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean q() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r(Exception exc) {
        kw1.m(exc, "Exception must not be null");
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean s(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
