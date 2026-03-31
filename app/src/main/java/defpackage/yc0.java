package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yc0 extends vm0 implements Executor {
    public static final yc0 p = new yc0();
    private static final m90 q;

    static {
        int e;
        g83 g83Var = g83.o;
        e = ny2.e("kotlinx.coroutines.io.parallelism", jc2.a(64, ly2.a()), 0, 0, 12, null);
        q = m90.r0(g83Var, e, null, 2, null);
    }

    private yc0() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m0(fk0.m, runnable);
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        q.m0(f90Var, runnable);
    }

    @Override // defpackage.m90
    public void n0(f90 f90Var, Runnable runnable) {
        q.n0(f90Var, runnable);
    }

    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        return g83.o.q0(i, str);
    }

    @Override // defpackage.m90
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.vm0
    public Executor s0() {
        return this;
    }
}
