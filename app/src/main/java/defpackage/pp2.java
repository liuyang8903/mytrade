package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pp2 {
    private final l62 a;
    private final f33 b;
    private final long c;
    private final Object d;
    private final Map e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pp2(l62 l62Var, f33 f33Var) {
        this(l62Var, f33Var, 0L, 4, null);
        v11.e(l62Var, "runnableScheduler");
        v11.e(f33Var, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(pp2 pp2Var, gh2 gh2Var) {
        pp2Var.b.a(gh2Var, 3);
    }

    public final void b(gh2 gh2Var) {
        Runnable runnable;
        v11.e(gh2Var, "token");
        synchronized (this.d) {
            runnable = (Runnable) this.e.remove(gh2Var);
        }
        if (runnable != null) {
            this.a.b(runnable);
        }
    }

    public final void c(final gh2 gh2Var) {
        v11.e(gh2Var, "token");
        Runnable runnable = new Runnable() { // from class: op2
            @Override // java.lang.Runnable
            public final void run() {
                pp2.d(pp2.this, gh2Var);
            }
        };
        synchronized (this.d) {
        }
        this.a.a(this.c, runnable);
    }

    public pp2(l62 l62Var, f33 f33Var, long j) {
        v11.e(l62Var, "runnableScheduler");
        v11.e(f33Var, "launcher");
        this.a = l62Var;
        this.b = f33Var;
        this.c = j;
        this.d = new Object();
        this.e = new LinkedHashMap();
    }

    public /* synthetic */ pp2(l62 l62Var, f33 f33Var, long j, int i, sa0 sa0Var) {
        this(l62Var, f33Var, (i & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j);
    }
}
