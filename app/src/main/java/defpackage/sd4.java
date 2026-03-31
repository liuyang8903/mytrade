package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class sd4 extends gz2 {
    private final Object a = new Object();
    private final yc4 b = new yc4();
    private boolean c;
    private volatile boolean d;
    private Object e;
    private Exception f;

    sd4() {
    }

    private final void t() {
        x42.q(this.c, "Task is not yet complete");
    }

    private final void u() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void v() {
        if (this.c) {
            throw ki0.a(this);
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

    @Override // defpackage.gz2
    public final gz2 a(Executor executor, hy1 hy1Var) {
        this.b.a(new k34(executor, hy1Var));
        w();
        return this;
    }

    @Override // defpackage.gz2
    public final gz2 b(jy1 jy1Var) {
        this.b.a(new z54(mz2.a, jy1Var));
        w();
        return this;
    }

    @Override // defpackage.gz2
    public final gz2 c(Executor executor, jy1 jy1Var) {
        this.b.a(new z54(executor, jy1Var));
        w();
        return this;
    }

    @Override // defpackage.gz2
    public final gz2 d(Executor executor, oy1 oy1Var) {
        this.b.a(new c84(executor, oy1Var));
        w();
        return this;
    }

    @Override // defpackage.gz2
    public final gz2 e(Executor executor, yy1 yy1Var) {
        this.b.a(new x94(executor, yy1Var));
        w();
        return this;
    }

    @Override // defpackage.gz2
    public final gz2 f(Executor executor, t80 t80Var) {
        sd4 sd4Var = new sd4();
        this.b.a(new ey3(executor, t80Var, sd4Var));
        w();
        return sd4Var;
    }

    @Override // defpackage.gz2
    public final gz2 g(Executor executor, t80 t80Var) {
        sd4 sd4Var = new sd4();
        this.b.a(new m04(executor, t80Var, sd4Var));
        w();
        return sd4Var;
    }

    @Override // defpackage.gz2
    public final Exception h() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.gz2
    public final Object i() {
        Object obj;
        synchronized (this.a) {
            try {
                t();
                u();
                Exception exc = this.f;
                if (exc != null) {
                    throw new tg2(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.gz2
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
                    throw new tg2(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.gz2
    public final boolean k() {
        return this.d;
    }

    @Override // defpackage.gz2
    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.gz2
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

    @Override // defpackage.gz2
    public final gz2 n(Executor executor, sv2 sv2Var) {
        sd4 sd4Var = new sd4();
        this.b.a(new dc4(executor, sv2Var, sd4Var));
        w();
        return sd4Var;
    }

    public final void o(Exception exc) {
        x42.m(exc, "Exception must not be null");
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
        x42.m(exc, "Exception must not be null");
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
