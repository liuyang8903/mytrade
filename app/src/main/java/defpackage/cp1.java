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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cp1 implements ob1, yb3, g, kj2 {
    public static final a v = new a(null);
    private final jp1 m;
    private ar1 n;
    private final Bundle o;
    private i.b p;
    private final zr1 q;
    private final String r;
    private final Bundle s;
    private final gp1 t;
    private final ra1 u;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public static /* synthetic */ cp1 b(a aVar, jp1 jp1Var, ar1 ar1Var, Bundle bundle, i.b bVar, zr1 zr1Var, String str, Bundle bundle2, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            if ((i & 8) != 0) {
                bVar = i.b.o;
            }
            if ((i & 16) != 0) {
                zr1Var = null;
            }
            if ((i & 32) != 0) {
                str = aVar.c();
            }
            if ((i & 64) != 0) {
                bundle2 = null;
            }
            return aVar.a(jp1Var, ar1Var, bundle, bVar, zr1Var, str, bundle2);
        }

        public final cp1 a(jp1 jp1Var, ar1 ar1Var, Bundle bundle, i.b bVar, zr1 zr1Var, String str, Bundle bundle2) {
            k61.e(ar1Var, "destination");
            k61.e(bVar, "hostLifecycleState");
            k61.e(str, "id");
            return new cp1(jp1Var, ar1Var, bundle, bVar, zr1Var, str, bundle2, null);
        }

        public final String c() {
            String uuid = UUID.randomUUID().toString();
            k61.d(uuid, "toString(...)");
            return uuid;
        }

        private a() {
        }
    }

    public /* synthetic */ cp1(jp1 jp1Var, ar1 ar1Var, Bundle bundle, i.b bVar, zr1 zr1Var, String str, Bundle bundle2, qc0 qc0Var) {
        this(jp1Var, ar1Var, bundle, bVar, zr1Var, str, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x q(cp1 cp1Var) {
        return cp1Var.t.l();
    }

    @Override // defpackage.ob1
    public i G() {
        return this.t.i();
    }

    public final Bundle c() {
        return this.t.e();
    }

    public final jp1 d() {
        return this.m;
    }

    public final ar1 e() {
        return this.n;
    }

    public boolean equals(Object obj) {
        Set<String> keySet;
        if (obj != null && (obj instanceof cp1)) {
            cp1 cp1Var = (cp1) obj;
            if (k61.a(this.r, cp1Var.r) && k61.a(this.n, cp1Var.n) && k61.a(G(), cp1Var.G()) && k61.a(u(), cp1Var.u())) {
                if (k61.a(this.o, cp1Var.o)) {
                    return true;
                }
                Bundle bundle = this.o;
                if (bundle != null && (keySet = bundle.keySet()) != null) {
                    if (keySet.isEmpty()) {
                        return true;
                    }
                    for (String str : keySet) {
                        Object obj2 = this.o.get(str);
                        Bundle bundle2 = cp1Var.o;
                        if (!k61.a(obj2, bundle2 != null ? bundle2.get(str) : null)) {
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
        return (((hashCode * 31) + G().hashCode()) * 31) + u().hashCode();
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        return this.t.h();
    }

    @Override // androidx.lifecycle.g
    public la0 j() {
        do1 g = this.t.g();
        jp1 jp1Var = this.m;
        Object a2 = jp1Var != null ? jp1Var.a() : null;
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

    public final zr1 n() {
        return this.q;
    }

    public final void o(i.a aVar) {
        k61.e(aVar, "event");
        this.t.o(aVar);
    }

    public final void p(Bundle bundle) {
        k61.e(bundle, "outBundle");
        this.t.r(bundle);
    }

    @Override // defpackage.yb3
    public xb3 r() {
        return this.t.n();
    }

    public final void s(ar1 ar1Var) {
        k61.e(ar1Var, "<set-?>");
        this.n = ar1Var;
    }

    public final void t(i.b bVar) {
        k61.e(bVar, "<set-?>");
        this.p = bVar;
    }

    public String toString() {
        return this.t.toString();
    }

    @Override // defpackage.kj2
    public fj2 u() {
        return this.t.m();
    }

    public final void v(i.b bVar) {
        k61.e(bVar, "value");
        this.t.t(bVar);
    }

    public final void w() {
        this.t.u();
    }

    private cp1(jp1 jp1Var, ar1 ar1Var, Bundle bundle, i.b bVar, zr1 zr1Var, String str, Bundle bundle2) {
        this.m = jp1Var;
        this.n = ar1Var;
        this.o = bundle;
        this.p = bVar;
        this.q = zr1Var;
        this.r = str;
        this.s = bundle2;
        this.t = new gp1(this);
        this.u = va1.a(new lv0() { // from class: bp1
            @Override // defpackage.lv0
            public final Object invoke() {
                x q;
                q = cp1.q(cp1.this);
                return q;
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cp1(cp1 cp1Var, Bundle bundle) {
        this(cp1Var.m, cp1Var.n, bundle, cp1Var.p, cp1Var.q, cp1Var.r, cp1Var.s);
        k61.e(cp1Var, "entry");
        this.t.s(cp1Var.p);
        this.t.t(cp1Var.k());
    }
}
