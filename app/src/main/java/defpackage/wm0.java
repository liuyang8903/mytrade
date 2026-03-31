package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wm0 extends vm0 implements yd0 {
    private final Executor p;

    public wm0(Executor executor) {
        this.p = executor;
        if (s0() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) s0()).setRemoveOnCancelPolicy(true);
        }
    }

    private final void t0(f90 f90Var, RejectedExecutionException rejectedExecutionException) {
        x71.c(f90Var, mm0.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture u0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, f90 f90Var, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            t0(f90Var, e);
            return null;
        }
    }

    @Override // defpackage.yd0
    public void E(long j, mj mjVar) {
        long j2;
        Executor s0 = s0();
        ScheduledFuture scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = s0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) s0 : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            scheduledFuture = u0(scheduledExecutorService, new ef2(this, mjVar), mjVar.getContext(), j2);
        } else {
            j2 = j;
        }
        if (scheduledFuture != null) {
            qj.c(mjVar, new dj(scheduledFuture));
        } else {
            rc0.u.E(j2, mjVar);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor s0 = s0();
        ExecutorService executorService = s0 instanceof ExecutorService ? (ExecutorService) s0 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof wm0) && ((wm0) obj).s0() == s0();
    }

    public int hashCode() {
        return System.identityHashCode(s0());
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        try {
            Executor s0 = s0();
            c0.a();
            s0.execute(runnable);
        } catch (RejectedExecutionException e) {
            c0.a();
            t0(f90Var, e);
            dg0.b().m0(f90Var, runnable);
        }
    }

    @Override // defpackage.vm0
    public Executor s0() {
        return this.p;
    }

    @Override // defpackage.m90
    public String toString() {
        return s0().toString();
    }

    @Override // defpackage.yd0
    public og0 w(long j, Runnable runnable, f90 f90Var) {
        long j2;
        Runnable runnable2;
        f90 f90Var2;
        Executor s0 = s0();
        ScheduledFuture scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = s0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) s0 : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            runnable2 = runnable;
            f90Var2 = f90Var;
            scheduledFuture = u0(scheduledExecutorService, runnable2, f90Var2, j2);
        } else {
            j2 = j;
            runnable2 = runnable;
            f90Var2 = f90Var;
        }
        return scheduledFuture != null ? new ng0(scheduledFuture) : rc0.u.w(j2, runnable2, f90Var2);
    }
}
