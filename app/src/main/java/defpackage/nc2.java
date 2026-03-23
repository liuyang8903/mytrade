package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nc2 implements mc2 {
    private final Executor n;
    private Runnable o;
    private final ArrayDeque m = new ArrayDeque();
    final Object p = new Object();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a implements Runnable {
        final nc2 m;
        final Runnable n;

        a(nc2 nc2Var, Runnable runnable) {
            this.m = nc2Var;
            this.n = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.n.run();
                synchronized (this.m.p) {
                    this.m.a();
                }
            } catch (Throwable th) {
                synchronized (this.m.p) {
                    this.m.a();
                    throw th;
                }
            }
        }
    }

    public nc2(Executor executor) {
        this.n = executor;
    }

    void a() {
        Runnable runnable = (Runnable) this.m.poll();
        this.o = runnable;
        if (runnable != null) {
            this.n.execute(runnable);
        }
    }

    @Override // defpackage.mc2
    public boolean e() {
        boolean z;
        synchronized (this.p) {
            z = !this.m.isEmpty();
        }
        return z;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.p) {
            try {
                this.m.add(new a(this, runnable));
                if (this.o == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
