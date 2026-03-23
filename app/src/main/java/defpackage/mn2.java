package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mn2 {
    public static Object a(bn2 bn2Var) {
        kw1.j();
        kw1.h();
        kw1.m(bn2Var, "Task must not be null");
        if (bn2Var.l()) {
            return f(bn2Var);
        }
        xb3 xb3Var = new xb3(null);
        g(bn2Var, xb3Var);
        xb3Var.b();
        return f(bn2Var);
    }

    public static Object b(bn2 bn2Var, long j, TimeUnit timeUnit) {
        kw1.j();
        kw1.h();
        kw1.m(bn2Var, "Task must not be null");
        kw1.m(timeUnit, "TimeUnit must not be null");
        if (bn2Var.l()) {
            return f(bn2Var);
        }
        xb3 xb3Var = new xb3(null);
        g(bn2Var, xb3Var);
        if (xb3Var.e(j, timeUnit)) {
            return f(bn2Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static bn2 c(Executor executor, Callable callable) {
        kw1.m(executor, "Executor must not be null");
        kw1.m(callable, "Callback must not be null");
        px3 px3Var = new px3();
        executor.execute(new xx3(px3Var, callable));
        return px3Var;
    }

    public static bn2 d(Exception exc) {
        px3 px3Var = new px3();
        px3Var.o(exc);
        return px3Var;
    }

    public static bn2 e(Object obj) {
        px3 px3Var = new px3();
        px3Var.p(obj);
        return px3Var;
    }

    private static Object f(bn2 bn2Var) {
        if (bn2Var.m()) {
            return bn2Var.i();
        }
        if (bn2Var.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(bn2Var.h());
    }

    private static void g(bn2 bn2Var, cc3 cc3Var) {
        Executor executor = jn2.b;
        bn2Var.e(executor, cc3Var);
        bn2Var.d(executor, cc3Var);
        bn2Var.a(executor, cc3Var);
    }
}
