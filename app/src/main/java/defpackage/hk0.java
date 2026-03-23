package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hk0 extends gk0 implements ac0 {
    private final Executor p;

    public hk0(Executor executor) {
        this.p = executor;
        q40.a(j0());
    }

    private final void k0(z70 z70Var, RejectedExecutionException rejectedExecutionException) {
        c31.c(z70Var, zj0.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture l0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, z70 z70Var, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            k0(z70Var, e);
            return null;
        }
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        try {
            Executor j0 = j0();
            z.a();
            j0.execute(runnable);
        } catch (RejectedExecutionException e) {
            z.a();
            k0(z70Var, e);
            ae0.b().X(z70Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor j0 = j0();
        ExecutorService executorService = j0 instanceof ExecutorService ? (ExecutorService) j0 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof hk0) && ((hk0) obj).j0() == j0();
    }

    public int hashCode() {
        return System.identityHashCode(j0());
    }

    @Override // defpackage.gk0
    public Executor j0() {
        return this.p;
    }

    @Override // defpackage.c80
    public String toString() {
        return j0().toString();
    }

    @Override // defpackage.ac0
    public void x(long j, wi wiVar) {
        long j2;
        Executor j0 = j0();
        ScheduledFuture scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = j0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) j0 : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            scheduledFuture = l0(scheduledExecutorService, new j52(this, wiVar), wiVar.e(), j2);
        } else {
            j2 = j;
        }
        if (scheduledFuture != null) {
            c31.e(wiVar, scheduledFuture);
        } else {
            ta0.u.x(j2, wiVar);
        }
    }
}
