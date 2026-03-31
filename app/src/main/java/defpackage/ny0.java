package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import defpackage.vh3;
import defpackage.z60;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ny0 implements sj2, my1, qm0 {
    private static final String A = ge1.i("GreedyScheduler");
    private final Context m;
    private ce0 o;
    private boolean p;
    private final q62 s;
    private final bi3 t;
    private final androidx.work.a u;
    Boolean w;
    private final rg3 x;
    private final kz2 y;
    private final z13 z;
    private final Map n = new HashMap();
    private final Object q = new Object();
    private final ss2 r = rs2.b();
    private final Map v = new HashMap();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b {
        final int a;
        final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public ny0(Context context, androidx.work.a aVar, n33 n33Var, q62 q62Var, bi3 bi3Var, kz2 kz2Var) {
        this.m = context;
        sg2 k = aVar.k();
        this.o = new ce0(this, k, aVar.a());
        this.z = new z13(k, bi3Var);
        this.y = kz2Var;
        this.x = new rg3(n33Var);
        this.u = aVar;
        this.s = q62Var;
        this.t = bi3Var;
    }

    private void f() {
        this.w = Boolean.valueOf(m62.b(this.m, this.u));
    }

    private void g() {
        if (this.p) {
            return;
        }
        this.s.e(this);
        this.p = true;
    }

    private void h(uh3 uh3Var) {
        p71 p71Var;
        synchronized (this.q) {
            p71Var = (p71) this.n.remove(uh3Var);
        }
        if (p71Var != null) {
            ge1.e().a(A, "Stopping tracking for " + uh3Var);
            p71Var.e(null);
        }
    }

    private long i(aj3 aj3Var) {
        long max;
        synchronized (this.q) {
            try {
                uh3 a2 = hk3.a(aj3Var);
                b bVar = (b) this.v.get(a2);
                if (bVar == null) {
                    bVar = new b(aj3Var.k, this.u.a().a());
                    this.v.put(a2, bVar);
                }
                max = bVar.b + (Math.max((aj3Var.k - bVar.a) - 5, 0) * 30000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }

    @Override // defpackage.my1
    public void a(aj3 aj3Var, z60 z60Var) {
        uh3 a2 = hk3.a(aj3Var);
        if (z60Var instanceof z60.a) {
            if (this.r.d(a2)) {
                return;
            }
            ge1.e().a(A, "Constraints met: Scheduling work ID " + a2);
            qs2 b2 = this.r.b(a2);
            this.z.c(b2);
            this.t.c(b2);
            return;
        }
        ge1.e().a(A, "Constraints not met: Cancelling work ID " + a2);
        qs2 c = this.r.c(a2);
        if (c != null) {
            this.z.b(c);
            this.t.d(c, ((z60.b) z60Var).a());
        }
    }

    @Override // defpackage.qm0
    public void b(uh3 uh3Var, boolean z) {
        qs2 c = this.r.c(uh3Var);
        if (c != null) {
            this.z.b(c);
        }
        h(uh3Var);
        if (z) {
            return;
        }
        synchronized (this.q) {
            this.v.remove(uh3Var);
        }
    }

    @Override // defpackage.sj2
    public boolean c() {
        return false;
    }

    @Override // defpackage.sj2
    public void d(String str) {
        if (this.w == null) {
            f();
        }
        if (!this.w.booleanValue()) {
            ge1.e().f(A, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        ge1.e().a(A, "Cancelling work ID " + str);
        ce0 ce0Var = this.o;
        if (ce0Var != null) {
            ce0Var.b(str);
        }
        for (qs2 qs2Var : this.r.remove(str)) {
            this.z.b(qs2Var);
            this.t.b(qs2Var);
        }
    }

    @Override // defpackage.sj2
    public void e(aj3... aj3VarArr) {
        if (this.w == null) {
            f();
        }
        if (!this.w.booleanValue()) {
            ge1.e().f(A, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<aj3> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (aj3 aj3Var : aj3VarArr) {
            if (!this.r.d(hk3.a(aj3Var))) {
                long max = Math.max(aj3Var.c(), i(aj3Var));
                long a2 = this.u.a().a();
                if (aj3Var.b == vh3.c.m) {
                    if (a2 < max) {
                        ce0 ce0Var = this.o;
                        if (ce0Var != null) {
                            ce0Var.a(aj3Var, max);
                        }
                    } else if (aj3Var.m()) {
                        x60 x60Var = aj3Var.j;
                        if (x60Var.j()) {
                            ge1.e().a(A, "Ignoring " + aj3Var + ". Requires device idle.");
                        } else if (Build.VERSION.SDK_INT < 24 || !x60Var.g()) {
                            hashSet.add(aj3Var);
                            hashSet2.add(aj3Var.a);
                        } else {
                            ge1.e().a(A, "Ignoring " + aj3Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.r.d(hk3.a(aj3Var))) {
                        ge1.e().a(A, "Starting work for " + aj3Var.a);
                        qs2 a3 = this.r.a(aj3Var);
                        this.z.c(a3);
                        this.t.c(a3);
                    }
                }
            }
        }
        synchronized (this.q) {
            try {
                if (!hashSet.isEmpty()) {
                    ge1.e().a(A, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (aj3 aj3Var2 : hashSet) {
                        uh3 a4 = hk3.a(aj3Var2);
                        if (!this.n.containsKey(a4)) {
                            this.n.put(a4, sg3.c(this.x, aj3Var2, this.y.a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
