package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ab0 extends gk0 implements Executor {
    public static final ab0 p = new ab0();
    private static final c80 q;

    static {
        int e;
        su2 su2Var = su2.o;
        e = im2.e("kotlinx.coroutines.io.parallelism", z22.a(64, gm2.a()), 0, 0, 12, null);
        q = su2Var.i0(e);
    }

    private ab0() {
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        q.X(z70Var, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        X(sh0.m, runnable);
    }

    @Override // defpackage.c80
    public void g0(z70 z70Var, Runnable runnable) {
        q.g0(z70Var, runnable);
    }

    @Override // defpackage.c80
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.gk0
    public Executor j0() {
        return this;
    }
}
