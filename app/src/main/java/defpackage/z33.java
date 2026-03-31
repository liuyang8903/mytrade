package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z33 implements Executor {
    private final Executor m;
    private final ArrayDeque n;
    private Runnable o;
    private final Object p;

    public z33(Executor executor) {
        k61.e(executor, "executor");
        this.m = executor;
        this.n = new ArrayDeque();
        this.p = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable runnable, z33 z33Var) {
        try {
            runnable.run();
        } finally {
            z33Var.c();
        }
    }

    public final void c() {
        synchronized (this.p) {
            try {
                Object poll = this.n.poll();
                Runnable runnable = (Runnable) poll;
                this.o = runnable;
                if (poll != null) {
                    this.m.execute(runnable);
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        k61.e(runnable, "command");
        synchronized (this.p) {
            try {
                this.n.offer(new Runnable() { // from class: y33
                    @Override // java.lang.Runnable
                    public final void run() {
                        z33.b(runnable, this);
                    }
                });
                if (this.o == null) {
                    c();
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
