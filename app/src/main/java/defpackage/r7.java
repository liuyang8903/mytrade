package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class r7 extends lz2 {
    private static volatile r7 c;
    private static final Executor d = new Executor() { // from class: p7
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            r7.g().c(runnable);
        }
    };
    private static final Executor e = new Executor() { // from class: q7
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            r7.g().a(runnable);
        }
    };
    private lz2 a;
    private final lz2 b;

    private r7() {
        nd0 nd0Var = new nd0();
        this.b = nd0Var;
        this.a = nd0Var;
    }

    public static Executor f() {
        return e;
    }

    public static r7 g() {
        if (c != null) {
            return c;
        }
        synchronized (r7.class) {
            try {
                if (c == null) {
                    c = new r7();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // defpackage.lz2
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.lz2
    public boolean b() {
        return this.a.b();
    }

    @Override // defpackage.lz2
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
