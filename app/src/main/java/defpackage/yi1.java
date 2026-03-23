package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import defpackage.yi1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yi1 {
    private final ui1 a;
    private final bj1 b;
    private sk1 c;
    private final Bundle d;
    private i.b e;
    private final rl1 f;
    private final String g;
    private final Bundle h;
    private final r82 i;
    private boolean j;
    private final t51 k;
    private final n l;
    private i.b m;
    private final f0.c n;
    private final t51 o;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends tx2 {
        private final x n;

        public a(x xVar) {
            v11.e(xVar, "handle");
            this.n = xVar;
        }

        public final x m() {
            return this.n;
        }
    }

    public yi1(ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        this.a = ui1Var;
        this.b = ui1Var.d();
        this.c = ui1Var.e();
        this.d = ui1Var.h();
        this.e = ui1Var.f();
        this.f = ui1Var.n();
        this.g = ui1Var.g();
        this.h = ui1Var.l();
        this.i = r82.c.b(ui1Var);
        this.k = w51.a(new jr0() { // from class: vi1
            @Override // defpackage.jr0
            public final Object b() {
                b0 d;
                d = yi1.d();
                return d;
            }
        });
        this.l = new n(ui1Var);
        this.m = i.b.n;
        this.n = f();
        this.o = w51.a(new jr0() { // from class: wi1
            @Override // defpackage.jr0
            public final Object b() {
                f0.c p;
                p = yi1.p();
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
        q01 q01Var = new q01();
        q01Var.a(s32.b(a.class), new lr0() { // from class: xi1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                yi1.a q;
                q = yi1.q((z80) obj);
                return q;
            }
        });
        return q01Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q(z80 z80Var) {
        v11.e(z80Var, "$this$initializer");
        return new a(a0.a(z80Var));
    }

    public final Bundle e() {
        it1[] it1VarArr;
        if (this.d == null) {
            return null;
        }
        Map h = dc1.h();
        if (h.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
            }
            it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
        }
        Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.b(w82.a(a2), this.d);
        return a2;
    }

    public final b0 f() {
        return (b0) this.k.getValue();
    }

    public final fi1 g() {
        fi1 fi1Var = new fi1(null, 1, null);
        fi1Var.c(a0.a, this.a);
        fi1Var.c(a0.b, this.a);
        Bundle e = e();
        if (e != null) {
            fi1Var.c(a0.c, e);
        }
        return fi1Var;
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
            return ((a) f0.b.d(f0.b, this.a, k(), null, 4, null).a(s32.b(a.class))).m();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    public final p82 m() {
        return this.i.b();
    }

    public final fy2 n() {
        if (!this.j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.l.b() == i.b.m) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        rl1 rl1Var = this.f;
        if (rl1Var != null) {
            return rl1Var.a(this.g);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final void o(i.a aVar) {
        v11.e(aVar, "event");
        this.a.t(aVar.b());
        this.e = aVar.b();
        u();
    }

    public final void r(Bundle bundle) {
        v11.e(bundle, "outBundle");
        this.i.e(bundle);
    }

    public final void s(i.b bVar) {
        v11.e(bVar, "<set-?>");
        this.e = bVar;
    }

    public final void t(i.b bVar) {
        v11.e(bVar, "maxState");
        this.m = bVar;
        u();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(s32.b(this.a.getClass()).b());
        sb.append('(' + this.g + ')');
        sb.append(" destination=");
        sb.append(this.c);
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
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
