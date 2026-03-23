package defpackage;

import defpackage.mj0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ta0 extends mj0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final ta0 u;
    private static final long v;

    static {
        Long l;
        ta0 ta0Var = new ta0();
        u = ta0Var;
        lj0.o0(ta0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        v = timeUnit.toNanos(l.longValue());
    }

    private ta0() {
    }

    private final synchronized void I0() {
        if (L0()) {
            debugStatus = 3;
            D0();
            v11.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread J0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean K0() {
        return debugStatus == 4;
    }

    private final boolean L0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean M0() {
        if (L0()) {
            return false;
        }
        debugStatus = 1;
        v11.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void N0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean A0;
        bp2.a.c(this);
        z.a();
        try {
            if (!M0()) {
                if (A0) {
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
                    z.a();
                    long nanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = v + nanoTime;
                    }
                    long j2 = j - nanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        I0();
                        z.a();
                        if (A0()) {
                            return;
                        }
                        s0();
                        return;
                    }
                    B0 = z22.d(B0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (B0 > 0) {
                    if (L0()) {
                        _thread = null;
                        I0();
                        z.a();
                        if (A0()) {
                            return;
                        }
                        s0();
                        return;
                    }
                    z.a();
                    LockSupport.parkNanos(this, B0);
                }
            }
        } finally {
            _thread = null;
            I0();
            z.a();
            if (!A0()) {
                s0();
            }
        }
    }

    @Override // defpackage.nj0
    protected Thread s0() {
        Thread thread = _thread;
        return thread == null ? J0() : thread;
    }

    @Override // defpackage.mj0, defpackage.lj0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.nj0
    protected void t0(long j, mj0.b bVar) {
        N0();
    }

    @Override // defpackage.mj0
    public void y0(Runnable runnable) {
        if (K0()) {
            N0();
        }
        super.y0(runnable);
    }
}
