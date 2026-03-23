package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mr2 implements Executor {
    private final Executor m;
    private final ArrayDeque n;
    private Runnable o;
    private final Object p;

    public mr2(Executor executor) {
        v11.e(executor, "executor");
        this.m = executor;
        this.n = new ArrayDeque();
        this.p = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable runnable, mr2 mr2Var) {
        v11.e(runnable, "$command");
        v11.e(mr2Var, "this$0");
        try {
            runnable.run();
        } finally {
            mr2Var.c();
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
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        v11.e(runnable, "command");
        synchronized (this.p) {
            try {
                this.n.offer(new Runnable() { // from class: lr2
                    @Override // java.lang.Runnable
                    public final void run() {
                        mr2.b(runnable, this);
                    }
                });
                if (this.o == null) {
                    c();
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
