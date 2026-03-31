package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import defpackage.gp1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gp1 {
    private final cp1 a;
    private final jp1 b;
    private ar1 c;
    private final Bundle d;
    private i.b e;
    private final zr1 f;
    private final String g;
    private final Bundle h;
    private final hj2 i;
    private boolean j;
    private final ra1 k;
    private final n l;
    private i.b m;
    private final f0.c n;
    private final ra1 o;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends lb3 {
        private final x b;

        public a(x xVar) {
            k61.e(xVar, "handle");
            this.b = xVar;
        }

        public final x g() {
            return this.b;
        }
    }

    public gp1(cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        this.a = cp1Var;
        this.b = cp1Var.d();
        this.c = cp1Var.e();
        this.d = cp1Var.h();
        this.e = cp1Var.f();
        this.f = cp1Var.n();
        this.g = cp1Var.g();
        this.h = cp1Var.l();
        this.i = hj2.c.b(cp1Var);
        this.k = va1.a(new lv0() { // from class: dp1
            @Override // defpackage.lv0
            public final Object invoke() {
                b0 d;
                d = gp1.d();
                return d;
            }
        });
        this.l = new n(cp1Var);
        this.m = i.b.n;
        this.n = f();
        this.o = va1.a(new lv0() { // from class: ep1
            @Override // defpackage.lv0
            public final Object invoke() {
                f0.c p;
                p = gp1.p();
                return p;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 d() {
        return new b0();
    }

    private final f0.c k() {
        return (f0.c) this.o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0.c p() {
        b51 b51Var = new b51();
        b51Var.a(kd2.b(a.class), new nv0() { // from class: fp1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                gp1.a q;
                q = gp1.q((la0) obj);
                return q;
            }
        });
        return b51Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q(la0 la0Var) {
        k61.e(la0Var, "$this$initializer");
        return new a(a0.a(la0Var));
    }

    public final Bundle e() {
        i12[] i12VarArr;
        if (this.d == null) {
            return null;
        }
        Map h = lh1.h();
        if (h.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
            }
            i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
        }
        Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.b(mj2.a(a2), this.d);
        return a2;
    }

    public final b0 f() {
        return (b0) this.k.getValue();
    }

    public final do1 g() {
        do1 do1Var = new do1(null, 1, null);
        do1Var.c(a0.a, this.a);
        do1Var.c(a0.b, this.a);
        Bundle e = e();
        if (e != null) {
            do1Var.c(a0.c, e);
        }
        return do1Var;
    }

    public final f0.c h() {
        return this.n;
    }

    public final n i() {
        return this.l;
    }

    public final i.b j() {
        return this.m;
    }

    public final x l() {
        if (!this.j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.l.b() != i.b.m) {
            return ((a) f0.b.d(f0.b, this.a, k(), null, 4, null).a(kd2.b(a.class))).g();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    public final fj2 m() {
        return this.i.b();
    }

    public final xb3 n() {
        if (!this.j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.l.b() == i.b.m) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        zr1 zr1Var = this.f;
        if (zr1Var != null) {
            return zr1Var.a(this.g);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final void o(i.a aVar) {
        k61.e(aVar, "event");
        this.a.t(aVar.e());
        this.e = aVar.e();
        u();
    }

    public final void r(Bundle bundle) {
        k61.e(bundle, "outBundle");
        this.i.e(bundle);
    }

    public final void s(i.b bVar) {
        k61.e(bVar, "<set-?>");
        this.e = bVar;
    }

    public final void t(i.b bVar) {
        k61.e(bVar, "maxState");
        this.m = bVar;
        u();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(kd2.b(this.a.getClass()).b());
        sb.append('(' + this.g + ')');
        sb.append(" destination=");
        sb.append(this.c);
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    public final void u() {
        if (!this.j) {
            this.i.c();
            this.j = true;
            if (this.f != null) {
                a0.c(this.a);
            }
            this.i.d(this.h);
        }
        if (this.e.ordinal() < this.m.ordinal()) {
            this.l.n(this.e);
        } else {
            this.l.n(this.m);
        }
    }
}
