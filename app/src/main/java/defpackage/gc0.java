package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gc0 {
    static final String e = e91.i("DelayedWorkTracker");
    final b92 a;
    private final l62 b;
    private final s00 c;
    private final Map d = new HashMap();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        final /* synthetic */ a43 m;

        a(a43 a43Var) {
            this.m = a43Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            e91.e().a(gc0.e, "Scheduling work " + this.m.a);
            gc0.this.a.e(this.m);
        }
    }

    public gc0(b92 b92Var, l62 l62Var, s00 s00Var) {
        this.a = b92Var;
        this.b = l62Var;
        this.c = s00Var;
    }

    public void a(a43 a43Var, long j) {
        Runnable runnable = (Runnable) this.d.remove(a43Var.a);
        if (runnable != null) {
            this.b.b(runnable);
        }
        a aVar = new a(a43Var);
        this.d.put(a43Var.a, aVar);
        this.b.a(j - this.c.a(), aVar);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.d.remove(str);
        if (runnable != null) {
            this.b.b(runnable);
        }
    }
}
