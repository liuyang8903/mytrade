package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class l43 {
    private static final String e = e91.i("WorkTimer");
    final l62 a;
    final Map b = new HashMap();
    final Map c = new HashMap();
    final Object d = new Object();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void b(x23 x23Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b implements Runnable {
        private final l43 m;
        private final x23 n;

        b(l43 l43Var, x23 x23Var) {
            this.m = l43Var;
            this.n = x23Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.m.d) {
                try {
                    if (((b) this.m.b.remove(this.n)) != null) {
                        a aVar = (a) this.m.c.remove(this.n);
                        if (aVar != null) {
                            aVar.b(this.n);
                        }
                    } else {
                        e91.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.n));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public l43(l62 l62Var) {
        this.a = l62Var;
    }

    public void a(x23 x23Var, long j, a aVar) {
        synchronized (this.d) {
            e91.e().a(e, "Starting timer for " + x23Var);
            b(x23Var);
            b bVar = new b(this, x23Var);
            this.b.put(x23Var, bVar);
            this.c.put(x23Var, aVar);
            this.a.a(j, bVar);
        }
    }

    public void b(x23 x23Var) {
        synchronized (this.d) {
            try {
                if (((b) this.b.remove(x23Var)) != null) {
                    e91.e().a(e, "Stopping timer for " + x23Var);
                    this.c.remove(x23Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
