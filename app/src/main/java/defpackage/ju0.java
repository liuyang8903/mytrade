package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import defpackage.s50;
import defpackage.z23;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ju0 implements b92, lq1, ck0 {
    private static final String A = e91.i("GreedyScheduler");
    private final Context m;
    private gc0 o;
    private boolean p;
    private final mx1 s;
    private final f33 t;
    private final androidx.work.a u;
    Boolean w;
    private final l23 x;
    private final hn2 y;
    private final pp2 z;
    private final Map n = new HashMap();
    private final Object q = new Object();
    private final ih2 r = hh2.b();
    private final Map v = new HashMap();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b {
        final int a;
        final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public ju0(Context context, androidx.work.a aVar, br2 br2Var, mx1 mx1Var, f33 f33Var, hn2 hn2Var) {
        this.m = context;
        l62 k = aVar.k();
        this.o = new gc0(this, k, aVar.a());
        this.z = new pp2(k, f33Var);
        this.y = hn2Var;
        this.x = new l23(br2Var);
        this.u = aVar;
        this.s = mx1Var;
        this.t = f33Var;
    }

    private void f() {
        this.w = Boolean.valueOf(ix1.b(this.m, this.u));
    }

    private void g() {
        if (this.p) {
            return;
        }
        this.s.e(this);
        this.p = true;
    }

    private void h(x23 x23Var) {
        t21 t21Var;
        synchronized (this.q) {
            t21Var = (t21) this.n.remove(x23Var);
        }
        if (t21Var != null) {
            e91.e().a(A, "Stopping tracking for " + x23Var);
            t21Var.c(null);
        }
    }

    private long i(a43 a43Var) {
        long max;
        synchronized (this.q) {
            try {
                x23 a2 = g43.a(a43Var);
                b bVar = (b) this.v.get(a2);
                if (bVar == null) {
                    bVar = new b(a43Var.k, this.u.a().a());
                    this.v.put(a2, bVar);
                }
                max = bVar.b + (Math.max((a43Var.k - bVar.a) - 5, 0) * 30000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }

    @Override // defpackage.lq1
    public void a(a43 a43Var, s50 s50Var) {
        x23 a2 = g43.a(a43Var);
        if (s50Var instanceof s50.a) {
            if (this.r.d(a2)) {
                return;
            }
            e91.e().a(A, "Constraints met: Scheduling work ID " + a2);
            gh2 b2 = this.r.b(a2);
            this.z.c(b2);
            this.t.c(b2);
            return;
        }
        e91.e().a(A, "Constraints not met: Cancelling work ID " + a2);
        gh2 c = this.r.c(a2);
        if (c != null) {
            this.z.b(c);
            this.t.d(c, ((s50.b) s50Var).a());
        }
    }

    @Override // defpackage.ck0
    public void b(x23 x23Var, boolean z) {
        gh2 c = this.r.c(x23Var);
        if (c != null) {
            this.z.b(c);
        }
        h(x23Var);
        if (z) {
            return;
        }
        synchronized (this.q) {
            this.v.remove(x23Var);
        }
    }

    @Override // defpackage.b92
    public boolean c() {
        return false;
    }

    @Override // defpackage.b92
    public void d(String str) {
        if (this.w == null) {
            f();
        }
        if (!this.w.booleanValue()) {
            e91.e().f(A, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        e91.e().a(A, "Cancelling work ID " + str);
        gc0 gc0Var = this.o;
        if (gc0Var != null) {
            gc0Var.b(str);
        }
        for (gh2 gh2Var : this.r.remove(str)) {
            this.z.b(gh2Var);
            this.t.b(gh2Var);
        }
    }

    @Override // defpackage.b92
    public void e(a43... a43VarArr) {
        if (this.w == null) {
            f();
        }
        if (!this.w.booleanValue()) {
            e91.e().f(A, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<a43> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (a43 a43Var : a43VarArr) {
            if (!this.r.d(g43.a(a43Var))) {
                long max = Math.max(a43Var.c(), i(a43Var));
                long a2 = this.u.a().a();
                if (a43Var.b == z23.c.ENQUEUED) {
                    if (a2 < max) {
                        gc0 gc0Var = this.o;
                        if (gc0Var != null) {
                            gc0Var.a(a43Var, max);
                        }
                    } else if (a43Var.l()) {
                        q50 q50Var = a43Var.j;
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 23 && q50Var.j()) {
                            e91.e().a(A, "Ignoring " + a43Var + ". Requires device idle.");
                        } else if (i < 24 || !q50Var.g()) {
                            hashSet.add(a43Var);
                            hashSet2.add(a43Var.a);
                        } else {
                            e91.e().a(A, "Ignoring " + a43Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.r.d(g43.a(a43Var))) {
                        e91.e().a(A, "Starting work for " + a43Var.a);
                        gh2 a3 = this.r.a(a43Var);
                        this.z.c(a3);
                        this.t.c(a3);
                    }
                }
            }
        }
        synchronized (this.q) {
            try {
                if (!hashSet.isEmpty()) {
                    e91.e().a(A, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (a43 a43Var2 : hashSet) {
                        x23 a4 = g43.a(a43Var2);
                        if (!this.n.containsKey(a4)) {
                            this.n.put(a4, m23.c(this.x, a43Var2, this.y.a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
