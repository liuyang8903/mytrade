package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class on2 implements nn2 {
    private final Executor n;
    private Runnable o;
    private final ArrayDeque m = new ArrayDeque();
    final Object p = new Object();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a implements Runnable {
        final on2 m;
        final Runnable n;

        a(on2 on2Var, Runnable runnable) {
            this.m = on2Var;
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

    public on2(Executor executor) {
        this.n = executor;
    }

    void a() {
        Runnable runnable = (Runnable) this.m.poll();
        this.o = runnable;
        if (runnable != null) {
            this.n.execute(runnable);
        }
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
