package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class qf extends g {
    private final Thread p;
    private final yl0 q;

    public qf(f90 f90Var, Thread thread, yl0 yl0Var) {
        super(f90Var, true, true);
        this.p = thread;
        this.q = yl0Var;
    }

    @Override // defpackage.e81
    protected void F(Object obj) {
        if (k61.a(Thread.currentThread(), this.p)) {
            return;
        }
        Thread thread = this.p;
        c0.a();
        LockSupport.unpark(thread);
    }

    public final Object Z0() {
        c0.a();
        try {
            yl0 yl0Var = this.q;
            if (yl0Var != null) {
                yl0.y0(yl0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    yl0 yl0Var2 = this.q;
                    long B0 = yl0Var2 != null ? yl0Var2.B0() : Long.MAX_VALUE;
                    if (d0()) {
                        yl0 yl0Var3 = this.q;
                        if (yl0Var3 != null) {
                            yl0.t0(yl0Var3, false, 1, null);
                        }
                        c0.a();
                        Object h = f81.h(n0());
                        f40 f40Var = h instanceof f40 ? (f40) h : null;
                        if (f40Var == null) {
                            return h;
                        }
                        throw f40Var.a;
                    }
                    c0.a();
                    LockSupport.parkNanos(this, B0);
                } catch (Throwable th) {
                    yl0 yl0Var4 = this.q;
                    if (yl0Var4 != null) {
                        yl0.t0(yl0Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            I(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c0.a();
            throw th2;
        }
    }

    @Override // defpackage.e81
    protected boolean u0() {
        return true;
    }
}
