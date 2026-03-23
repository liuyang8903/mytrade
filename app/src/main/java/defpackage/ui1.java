package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.f0;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ui1 implements p61, gy2, g, u82 {
    public static final a v = new a(null);
    private final bj1 m;
    private sk1 n;
    private final Bundle o;
    private i.b p;
    private final rl1 q;
    private final String r;
    private final Bundle s;
    private final yi1 t;
    private final t51 u;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public static /* synthetic */ ui1 b(a aVar, bj1 bj1Var, sk1 sk1Var, Bundle bundle, i.b bVar, rl1 rl1Var, String str, Bundle bundle2, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            if ((i & 8) != 0) {
                bVar = i.b.o;
            }
            if ((i & 16) != 0) {
                rl1Var = null;
            }
            if ((i & 32) != 0) {
                str = aVar.c();
            }
            if ((i & 64) != 0) {
                bundle2 = null;
            }
            return aVar.a(bj1Var, sk1Var, bundle, bVar, rl1Var, str, bundle2);
        }

        public final ui1 a(bj1 bj1Var, sk1 sk1Var, Bundle bundle, i.b bVar, rl1 rl1Var, String str, Bundle bundle2) {
            v11.e(sk1Var, "destination");
            v11.e(bVar, "hostLifecycleState");
            v11.e(str, "id");
            return new ui1(bj1Var, sk1Var, bundle, bVar, rl1Var, str, bundle2, null);
        }

        public final String c() {
            String uuid = UUID.randomUUID().toString();
            v11.d(uuid, "toString(...)");
            return uuid;
        }

        private a() {
        }
    }

    public /* synthetic */ ui1(bj1 bj1Var, sk1 sk1Var, Bundle bundle, i.b bVar, rl1 rl1Var, String str, Bundle bundle2, sa0 sa0Var) {
        this(bj1Var, sk1Var, bundle, bVar, rl1Var, str, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x q(ui1 ui1Var) {
        return ui1Var.t.l();
    }

    @Override // defpackage.p61
    public i E() {
        return this.t.i();
    }

    public final Bundle c() {
        return this.t.e();
    }

    public final bj1 d() {
        return this.m;
    }

    public final sk1 e() {
        return this.n;
    }

    public boolean equals(Object obj) {
        Set<String> keySet;
        if (obj != null && (obj instanceof ui1)) {
            ui1 ui1Var = (ui1) obj;
            if (v11.a(this.r, ui1Var.r) && v11.a(this.n, ui1Var.n) && v11.a(E(), ui1Var.E()) && v11.a(u(), ui1Var.u())) {
                if (v11.a(this.o, ui1Var.o)) {
                    return true;
                }
                Bundle bundle = this.o;
                if (bundle != null && (keySet = bundle.keySet()) != null) {
                    if (keySet.isEmpty()) {
                        return true;
                    }
                    for (String str : keySet) {
                        Object obj2 = this.o.get(str);
                        Bundle bundle2 = ui1Var.o;
                        if (!v11.a(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final i.b f() {
        return this.p;
    }

    public final String g() {
        return this.r;
    }

    public final Bundle h() {
        return this.o;
    }

    public int hashCode() {
        Set<String> keySet;
        int hashCode = (this.r.hashCode() * 31) + this.n.hashCode();
        Bundle bundle = this.o;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i = hashCode * 31;
                Object obj = this.o.get((String) it.next());
                hashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((hashCode * 31) + E().hashCode()) * 31) + u().hashCode();
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        return this.t.h();
    }

    @Override // androidx.lifecycle.g
    public z80 j() {
        fi1 g = this.t.g();
        bj1 bj1Var = this.m;
        Object a2 = bj1Var != null ? bj1Var.a() : null;
        Application application = a2 instanceof Application ? (Application) a2 : null;
        if (application != null) {
            g.c(f0.a.g, application);
        }
        return g;
    }

    public final i.b k() {
        return this.t.j();
    }

    public final Bundle l() {
        return this.s;
    }

    public final x m() {
        return (x) this.u.getValue();
    }

    public final rl1 n() {
        return this.q;
    }

    public final void o(i.a aVar) {
        v11.e(aVar, "event");
        this.t.o(aVar);
    }

    public final void p(Bundle bundle) {
        v11.e(bundle, "outBundle");
        this.t.r(bundle);
    }

    @Override // defpackage.gy2
    public fy2 r() {
        return this.t.n();
    }

    public final void s(sk1 sk1Var) {
        v11.e(sk1Var, "<set-?>");
        this.n = sk1Var;
    }

    public final void t(i.b bVar) {
        v11.e(bVar, "<set-?>");
        this.p = bVar;
    }

    public String toString() {
        return this.t.toString();
    }

    @Override // defpackage.u82
    public p82 u() {
        return this.t.m();
    }

    public final void v(i.b bVar) {
        v11.e(bVar, "value");
        this.t.t(bVar);
    }

    public final void w() {
        this.t.u();
    }

    private ui1(bj1 bj1Var, sk1 sk1Var, Bundle bundle, i.b bVar, rl1 rl1Var, String str, Bundle bundle2) {
        this.m = bj1Var;
        this.n = sk1Var;
        this.o = bundle;
        this.p = bVar;
        this.q = rl1Var;
        this.r = str;
        this.s = bundle2;
        this.t = new yi1(this);
        this.u = w51.a(new jr0() { // from class: ti1
            @Override // defpackage.jr0
            public final Object b() {
                x q;
                q = ui1.q(ui1.this);
                return q;
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ui1(ui1 ui1Var, Bundle bundle) {
        this(ui1Var.m, ui1Var.n, bundle, ui1Var.p, ui1Var.q, ui1Var.r, ui1Var.s);
        v11.e(ui1Var, "entry");
        this.t.s(ui1Var.p);
        this.t.t(ui1Var.k());
    }
}
