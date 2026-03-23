package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class u7 extends in2 {
    private static volatile u7 c;
    private static final Executor d = new Executor() { // from class: s7
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            u7.g().c(runnable);
        }
    };
    private static final Executor e = new Executor() { // from class: t7
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            u7.g().a(runnable);
        }
    };
    private in2 a;
    private final in2 b;

    private u7() {
        pb0 pb0Var = new pb0();
        this.b = pb0Var;
        this.a = pb0Var;
    }

    public static Executor f() {
        return e;
    }

    public static u7 g() {
        if (c != null) {
            return c;
        }
        synchronized (u7.class) {
            try {
                if (c == null) {
                    c = new u7();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // defpackage.in2
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.in2
    public boolean b() {
        return this.a.b();
    }

    @Override // defpackage.in2
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
