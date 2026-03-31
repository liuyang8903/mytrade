package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import defpackage.gx2;
import defpackage.ob;
import defpackage.xd1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d93 {
    private final Context a;
    private final mb b;
    private final em0 c;
    private final xi3 d;
    private final Executor e;
    private final gx2 f;
    private final i10 g;
    private final i10 h;
    private final c10 i;

    public d93(Context context, mb mbVar, em0 em0Var, xi3 xi3Var, Executor executor, gx2 gx2Var, i10 i10Var, i10 i10Var2, c10 c10Var) {
        this.a = context;
        this.b = mbVar;
        this.c = em0Var;
        this.d = xi3Var;
        this.e = executor;
        this.f = gx2Var;
        this.g = i10Var;
        this.h = i10Var2;
        this.i = c10Var;
    }

    public static /* synthetic */ Object b(d93 d93Var, Iterable iterable, p43 p43Var, long j) {
        d93Var.c.j0(iterable);
        d93Var.c.f0(p43Var, d93Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object c(d93 d93Var) {
        d93Var.i.b();
        return null;
    }

    public static /* synthetic */ Object e(d93 d93Var, Iterable iterable) {
        d93Var.c.n(iterable);
        return null;
    }

    public static /* synthetic */ Object f(d93 d93Var, p43 p43Var, int i) {
        d93Var.d.a(p43Var, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(d93 d93Var, p43 p43Var, long j) {
        d93Var.c.f0(p43Var, d93Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object h(d93 d93Var, Map map) {
        d93Var.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            d93Var.i.g(((Integer) r0.getValue()).intValue(), xd1.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final d93 d93Var, final p43 p43Var, final int i, Runnable runnable) {
        d93Var.getClass();
        try {
            try {
                gx2 gx2Var = d93Var.f;
                final em0 em0Var = d93Var.c;
                Objects.requireNonNull(em0Var);
                gx2Var.e(new gx2.a() { // from class: u83
                    @Override // gx2.a
                    public final Object h() {
                        return Integer.valueOf(em0.this.k());
                    }
                });
                if (d93Var.k()) {
                    d93Var.l(p43Var, i);
                } else {
                    d93Var.f.e(new gx2.a() { // from class: v83
                        @Override // gx2.a
                        public final Object h() {
                            return d93.f(d93.this, p43Var, i);
                        }
                    });
                }
                runnable.run();
            } catch (fx2 unused) {
                d93Var.d.a(p43Var, i + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public xl0 j(o43 o43Var) {
        gx2 gx2Var = this.f;
        final c10 c10Var = this.i;
        Objects.requireNonNull(c10Var);
        return o43Var.b(xl0.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new qk0(tk0.b("proto"), ((e10) gx2Var.e(new gx2.a() { // from class: t83
            @Override // gx2.a
            public final Object h() {
                return c10.this.c();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public ob l(final p43 p43Var, int i) {
        ob a;
        o43 a2 = this.b.a(p43Var.b());
        ob e = ob.e(0L);
        final long j = 0;
        while (((Boolean) this.f.e(new gx2.a() { // from class: w83
            @Override // gx2.a
            public final Object h() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(d93.this.c.X(p43Var));
                return valueOf;
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.e(new gx2.a() { // from class: x83
                @Override // gx2.a
                public final Object h() {
                    Iterable p;
                    p = d93.this.c.p(p43Var);
                    return p;
                }
            });
            if (!iterable.iterator().hasNext()) {
                return e;
            }
            if (a2 == null) {
                je1.b("Uploader", "Unknown backend for %s, deleting event batch for it...", p43Var);
                a = ob.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d22) it.next()).b());
                }
                if (p43Var.e()) {
                    arrayList.add(j(a2));
                }
                a = a2.a(nb.a().b(arrayList).c(p43Var.c()).a());
            }
            e = a;
            if (e.c() == ob.a.TRANSIENT_ERROR) {
                final p43 p43Var2 = p43Var;
                this.f.e(new gx2.a() { // from class: y83
                    @Override // gx2.a
                    public final Object h() {
                        return d93.b(d93.this, iterable, p43Var2, j);
                    }
                });
                this.d.b(p43Var2, i + 1, true);
                return e;
            }
            p43 p43Var3 = p43Var;
            this.f.e(new gx2.a() { // from class: z83
                @Override // gx2.a
                public final Object h() {
                    return d93.e(d93.this, iterable);
                }
            });
            if (e.c() == ob.a.OK) {
                long max = Math.max(j, e.b());
                if (p43Var3.e()) {
                    this.f.e(new gx2.a() { // from class: a93
                        @Override // gx2.a
                        public final Object h() {
                            return d93.c(d93.this);
                        }
                    });
                }
                j = max;
            } else if (e.c() == ob.a.INVALID_PAYLOAD) {
                final HashMap hashMap = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String j2 = ((d22) it2.next()).b().j();
                    if (hashMap.containsKey(j2)) {
                        hashMap.put(j2, Integer.valueOf(((Integer) hashMap.get(j2)).intValue() + 1));
                    } else {
                        hashMap.put(j2, 1);
                    }
                }
                this.f.e(new gx2.a() { // from class: b93
                    @Override // gx2.a
                    public final Object h() {
                        return d93.h(d93.this, hashMap);
                    }
                });
            }
            p43Var = p43Var3;
        }
        final p43 p43Var4 = p43Var;
        this.f.e(new gx2.a() { // from class: c93
            @Override // gx2.a
            public final Object h() {
                return d93.g(d93.this, p43Var4, j);
            }
        });
        return e;
    }

    public void m(final p43 p43Var, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: s83
            @Override // java.lang.Runnable
            public final void run() {
                d93.i(d93.this, p43Var, i, runnable);
            }
        });
    }
}
