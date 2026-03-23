package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import defpackage.el2;
import defpackage.kb;
import defpackage.v81;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nv2 {
    private final Context a;
    private final ib b;
    private final rj0 c;
    private final x33 d;
    private final Executor e;
    private final el2 f;
    private final p00 g;
    private final p00 h;
    private final j00 i;

    public nv2(Context context, ib ibVar, rj0 rj0Var, x33 x33Var, Executor executor, el2 el2Var, p00 p00Var, p00 p00Var2, j00 j00Var) {
        this.a = context;
        this.b = ibVar;
        this.c = rj0Var;
        this.d = x33Var;
        this.e = executor;
        this.f = el2Var;
        this.g = p00Var;
        this.h = p00Var2;
        this.i = j00Var;
    }

    public static /* synthetic */ Object b(nv2 nv2Var, Iterable iterable, zr2 zr2Var, long j) {
        nv2Var.c.e0(iterable);
        nv2Var.c.Z(zr2Var, nv2Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object c(nv2 nv2Var) {
        nv2Var.i.a();
        return null;
    }

    public static /* synthetic */ Object e(nv2 nv2Var, Iterable iterable) {
        nv2Var.c.k(iterable);
        return null;
    }

    public static /* synthetic */ Object f(nv2 nv2Var, zr2 zr2Var, int i) {
        nv2Var.d.a(zr2Var, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(nv2 nv2Var, zr2 zr2Var, long j) {
        nv2Var.c.Z(zr2Var, nv2Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object h(nv2 nv2Var, Map map) {
        nv2Var.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            nv2Var.i.d(((Integer) r0.getValue()).intValue(), v81.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final nv2 nv2Var, final zr2 zr2Var, final int i, Runnable runnable) {
        nv2Var.getClass();
        try {
            try {
                el2 el2Var = nv2Var.f;
                final rj0 rj0Var = nv2Var.c;
                Objects.requireNonNull(rj0Var);
                el2Var.c(new el2.a() { // from class: ev2
                    @Override // el2.a
                    public final Object a() {
                        return Integer.valueOf(rj0.this.h());
                    }
                });
                if (nv2Var.k()) {
                    nv2Var.l(zr2Var, i);
                } else {
                    nv2Var.f.c(new el2.a() { // from class: fv2
                        @Override // el2.a
                        public final Object a() {
                            return nv2.f(nv2.this, zr2Var, i);
                        }
                    });
                }
                runnable.run();
            } catch (dl2 unused) {
                nv2Var.d.a(zr2Var, i + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public kj0 j(yr2 yr2Var) {
        el2 el2Var = this.f;
        final j00 j00Var = this.i;
        Objects.requireNonNull(j00Var);
        return yr2Var.b(kj0.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new di0(gi0.b("proto"), ((l00) el2Var.c(new el2.a() { // from class: dv2
            @Override // el2.a
            public final Object a() {
                return j00.this.b();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public kb l(final zr2 zr2Var, int i) {
        kb a;
        yr2 a2 = this.b.a(zr2Var.b());
        kb e = kb.e(0L);
        final long j = 0;
        while (((Boolean) this.f.c(new el2.a() { // from class: gv2
            @Override // el2.a
            public final Object a() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(nv2.this.c.R(zr2Var));
                return valueOf;
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.c(new el2.a() { // from class: hv2
                @Override // el2.a
                public final Object a() {
                    Iterable m;
                    m = nv2.this.c.m(zr2Var);
                    return m;
                }
            });
            if (!iterable.iterator().hasNext()) {
                return e;
            }
            if (a2 == null) {
                h91.b("Uploader", "Unknown backend for %s, deleting event batch for it...", zr2Var);
                a = kb.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xt1) it.next()).b());
                }
                if (zr2Var.e()) {
                    arrayList.add(j(a2));
                }
                a = a2.a(jb.a().b(arrayList).c(zr2Var.c()).a());
            }
            e = a;
            if (e.c() == kb.a.TRANSIENT_ERROR) {
                final zr2 zr2Var2 = zr2Var;
                this.f.c(new el2.a() { // from class: iv2
                    @Override // el2.a
                    public final Object a() {
                        return nv2.b(nv2.this, iterable, zr2Var2, j);
                    }
                });
                this.d.b(zr2Var2, i + 1, true);
                return e;
            }
            zr2 zr2Var3 = zr2Var;
            this.f.c(new el2.a() { // from class: jv2
                @Override // el2.a
                public final Object a() {
                    return nv2.e(nv2.this, iterable);
                }
            });
            if (e.c() == kb.a.OK) {
                long max = Math.max(j, e.b());
                if (zr2Var3.e()) {
                    this.f.c(new el2.a() { // from class: kv2
                        @Override // el2.a
                        public final Object a() {
                            return nv2.c(nv2.this);
                        }
                    });
                }
                j = max;
            } else if (e.c() == kb.a.INVALID_PAYLOAD) {
                final HashMap hashMap = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String j2 = ((xt1) it2.next()).b().j();
                    if (hashMap.containsKey(j2)) {
                        hashMap.put(j2, Integer.valueOf(((Integer) hashMap.get(j2)).intValue() + 1));
                    } else {
                        hashMap.put(j2, 1);
                    }
                }
                this.f.c(new el2.a() { // from class: lv2
                    @Override // el2.a
                    public final Object a() {
                        return nv2.h(nv2.this, hashMap);
                    }
                });
            }
            zr2Var = zr2Var3;
        }
        final zr2 zr2Var4 = zr2Var;
        this.f.c(new el2.a() { // from class: mv2
            @Override // el2.a
            public final Object a() {
                return nv2.g(nv2.this, zr2Var4, j);
            }
        });
        return e;
    }

    public void m(final zr2 zr2Var, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: cv2
            @Override // java.lang.Runnable
            public final void run() {
                nv2.i(nv2.this, zr2Var, i, runnable);
            }
        });
    }
}
