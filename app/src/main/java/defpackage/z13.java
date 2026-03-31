package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z13 {
    private final sg2 a;
    private final bi3 b;
    private final long c;
    private final Object d;
    private final Map e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z13(sg2 sg2Var, bi3 bi3Var) {
        this(sg2Var, bi3Var, 0L, 4, null);
        k61.e(sg2Var, "runnableScheduler");
        k61.e(bi3Var, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(z13 z13Var, qs2 qs2Var) {
        z13Var.b.a(qs2Var, 3);
    }

    public final void b(qs2 qs2Var) {
        Runnable runnable;
        k61.e(qs2Var, "token");
        synchronized (this.d) {
            runnable = (Runnable) this.e.remove(qs2Var);
        }
        if (runnable != null) {
            this.a.b(runnable);
        }
    }

    public final void c(final qs2 qs2Var) {
        k61.e(qs2Var, "token");
        Runnable runnable = new Runnable() { // from class: y13
            @Override // java.lang.Runnable
            public final void run() {
                z13.d(z13.this, qs2Var);
            }
        };
        synchronized (this.d) {
        }
        this.a.a(this.c, runnable);
    }

    public z13(sg2 sg2Var, bi3 bi3Var, long j) {
        k61.e(sg2Var, "runnableScheduler");
        k61.e(bi3Var, "launcher");
        this.a = sg2Var;
        this.b = bi3Var;
        this.c = j;
        this.d = new Object();
        this.e = new LinkedHashMap();
    }

    public /* synthetic */ z13(sg2 sg2Var, bi3 bi3Var, long j, int i, qc0 qc0Var) {
        this(sg2Var, bi3Var, (i & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j);
    }
}
