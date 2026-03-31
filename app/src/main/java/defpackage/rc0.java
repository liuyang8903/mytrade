package defpackage;

import defpackage.zl0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rc0 extends zl0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final rc0 u;
    private static final long v;

    static {
        Long l;
        rc0 rc0Var = new rc0();
        u = rc0Var;
        yl0.y0(rc0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        v = timeUnit.toNanos(l.longValue());
    }

    private rc0() {
    }

    private final synchronized void Y0() {
        if (b1()) {
            debugStatus = 3;
            S0();
            k61.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread Z0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(u.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean a1() {
        return debugStatus == 4;
    }

    private final boolean b1() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean c1() {
        if (b1()) {
            return false;
        }
        debugStatus = 1;
        k61.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void d1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.am0
    protected Thread E0() {
        Thread thread = _thread;
        return thread == null ? Z0() : thread;
    }

    @Override // defpackage.am0
    protected void F0(long j, zl0.c cVar) {
        d1();
    }

    @Override // defpackage.zl0
    public void K0(Runnable runnable) {
        if (a1()) {
            d1();
        }
        super.K0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean Q0;
        i13.a.d(this);
        c0.a();
        try {
            if (!c1()) {
                if (Q0) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long B0 = B0();
                if (B0 == Long.MAX_VALUE) {
                    c0.a();
                    long nanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = v + nanoTime;
                    }
                    long j2 = j - nanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        Y0();
                        c0.a();
                        if (Q0()) {
                            return;
                        }
                        E0();
                        return;
                    }
                    B0 = jc2.d(B0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (B0 > 0) {
                    if (b1()) {
                        _thread = null;
                        Y0();
                        c0.a();
                        if (Q0()) {
                            return;
                        }
                        E0();
                        return;
                    }
                    c0.a();
                    LockSupport.parkNanos(this, B0);
                }
            }
        } finally {
            _thread = null;
            Y0();
            c0.a();
            if (!Q0()) {
                E0();
            }
        }
    }

    @Override // defpackage.zl0, defpackage.yl0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.m90
    public String toString() {
        return "DefaultExecutor";
    }

    @Override // defpackage.zl0, defpackage.yd0
    public og0 w(long j, Runnable runnable, f90 f90Var) {
        return V0(j, runnable);
    }
}
