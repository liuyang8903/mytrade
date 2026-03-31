package com.google.android.gms.measurement.internal;

import defpackage.x42;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l4 extends h5 {
    private static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    private k4 c;
    private k4 d;
    private final PriorityBlockingQueue e;
    private final BlockingQueue f;
    private final Thread.UncaughtExceptionHandler g;
    private final Thread.UncaughtExceptionHandler h;
    private final Object i;
    private final Semaphore j;
    private volatile boolean k;

    l4(n4 n4Var) {
        super(n4Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new i4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new i4(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(l4 l4Var) {
        boolean z = l4Var.k;
        return false;
    }

    private final void D(j4 j4Var) {
        synchronized (this.i) {
            try {
                this.e.add(j4Var);
                k4 k4Var = this.c;
                if (k4Var == null) {
                    k4 k4Var2 = new k4(this, "Measurement Worker", this.e);
                    this.c = k4Var2;
                    k4Var2.setUncaughtExceptionHandler(this.g);
                    this.c.start();
                } else {
                    k4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) {
        k();
        x42.l(runnable);
        D(new j4(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.c;
    }

    @Override // com.google.android.gms.measurement.internal.g5
    public final void g() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.g5
    public final void h() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.h5
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.a.a().z(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        x42.l(callable);
        j4 j4Var = new j4(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.c) {
            D(j4Var);
            return j4Var;
        }
        if (!this.e.isEmpty()) {
            this.a.b().w().a("Callable skipped the worker queue.");
        }
        j4Var.run();
        return j4Var;
    }

    public final Future t(Callable callable) {
        k();
        x42.l(callable);
        j4 j4Var = new j4(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            j4Var.run();
            return j4Var;
        }
        D(j4Var);
        return j4Var;
    }

    public final void y(Runnable runnable) {
        k();
        x42.l(runnable);
        j4 j4Var = new j4(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            try {
                this.f.add(j4Var);
                k4 k4Var = this.d;
                if (k4Var == null) {
                    k4 k4Var2 = new k4(this, "Measurement Network", this.f);
                    this.d = k4Var2;
                    k4Var2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    k4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        x42.l(runnable);
        D(new j4(this, runnable, false, "Task exception on worker thread"));
    }
}
