package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pz2 {
    public static Object a(gz2 gz2Var) {
        x42.j();
        x42.h();
        x42.m(gz2Var, "Task must not be null");
        if (gz2Var.l()) {
            return f(gz2Var);
        }
        bs3 bs3Var = new bs3(null);
        g(gz2Var, bs3Var);
        bs3Var.b();
        return f(gz2Var);
    }

    public static Object b(gz2 gz2Var, long j, TimeUnit timeUnit) {
        x42.j();
        x42.h();
        x42.m(gz2Var, "Task must not be null");
        x42.m(timeUnit, "TimeUnit must not be null");
        if (gz2Var.l()) {
            return f(gz2Var);
        }
        bs3 bs3Var = new bs3(null);
        g(gz2Var, bs3Var);
        if (bs3Var.e(j, timeUnit)) {
            return f(gz2Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static gz2 c(Executor executor, Callable callable) {
        x42.m(executor, "Executor must not be null");
        x42.m(callable, "Callback must not be null");
        sd4 sd4Var = new sd4();
        executor.execute(new ae4(sd4Var, callable));
        return sd4Var;
    }

    public static gz2 d(Exception exc) {
        sd4 sd4Var = new sd4();
        sd4Var.o(exc);
        return sd4Var;
    }

    public static gz2 e(Object obj) {
        sd4 sd4Var = new sd4();
        sd4Var.p(obj);
        return sd4Var;
    }

    private static Object f(gz2 gz2Var) {
        if (gz2Var.m()) {
            return gz2Var.i();
        }
        if (gz2Var.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gz2Var.h());
    }

    private static void g(gz2 gz2Var, gs3 gs3Var) {
        Executor executor = mz2.b;
        gz2Var.e(executor, gs3Var);
        gz2Var.d(executor, gs3Var);
        gz2Var.a(executor, gs3Var);
    }
}
