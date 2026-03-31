package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ce0 {
    static final String e = ge1.i("DelayedWorkTracker");
    final sj2 a;
    private final sg2 b;
    private final l10 c;
    private final Map d = new HashMap();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ aj3 m;

        a(aj3 aj3Var) {
            this.m = aj3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ge1.e().a(ce0.e, "Scheduling work " + this.m.a);
            ce0.this.a.e(this.m);
        }
    }

    public ce0(sj2 sj2Var, sg2 sg2Var, l10 l10Var) {
        this.a = sj2Var;
        this.b = sg2Var;
        this.c = l10Var;
    }

    public void a(aj3 aj3Var, long j) {
        Runnable runnable = (Runnable) this.d.remove(aj3Var.a);
        if (runnable != null) {
            this.b.b(runnable);
        }
        a aVar = new a(aj3Var);
        this.d.put(aj3Var.a, aVar);
        this.b.a(j - this.c.a(), aVar);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.d.remove(str);
        if (runnable != null) {
            this.b.b(runnable);
        }
    }
}
