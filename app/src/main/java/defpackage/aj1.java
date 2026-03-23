package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class aj1 {
    public static final a e = new a(null);
    private final String a;
    private final int b;
    private final Bundle c;
    private final Bundle d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public aj1(ui1 ui1Var, int i) {
        it1[] it1VarArr;
        v11.e(ui1Var, "entry");
        this.a = ui1Var.g();
        this.b = i;
        this.c = ui1Var.c();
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
        w82.a(a2);
        this.d = a2;
        ui1Var.p(a2);
    }

    public final Bundle a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final ui1 d(bj1 bj1Var, sk1 sk1Var, Bundle bundle, i.b bVar, ak1 ak1Var) {
        v11.e(bj1Var, "context");
        v11.e(sk1Var, "destination");
        v11.e(bVar, "hostLifecycleState");
        return ui1.v.a(bj1Var, sk1Var, bundle, bVar, ak1Var, this.a, this.d);
    }

    public final Bundle e() {
        it1[] it1VarArr;
        it1[] it1VarArr2;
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
        Bundle a3 = w82.a(a2);
        w82.p(a3, "nav-entry-state:id", this.a);
        w82.g(a3, "nav-entry-state:destination-id", this.b);
        Bundle bundle = this.c;
        if (bundle == null) {
            Map h2 = dc1.h();
            if (h2.isEmpty()) {
                it1VarArr2 = new it1[0];
            } else {
                ArrayList arrayList2 = new ArrayList(h2.size());
                for (Map.Entry entry2 : h2.entrySet()) {
                    arrayList2.add(ms2.a((String) entry2.getKey(), entry2.getValue()));
                }
                it1VarArr2 = (it1[]) arrayList2.toArray(new it1[0]);
            }
            bundle = th.a((it1[]) Arrays.copyOf(it1VarArr2, it1VarArr2.length));
            w82.a(bundle);
        }
        w82.n(a3, "nav-entry-state:args", bundle);
        w82.n(a3, "nav-entry-state:saved-state", this.d);
        return a2;
    }

    public aj1(Bundle bundle) {
        v11.e(bundle, "state");
        this.a = l82.r(l82.a(bundle), "nav-entry-state:id");
        this.b = l82.j(l82.a(bundle), "nav-entry-state:destination-id");
        this.c = l82.o(l82.a(bundle), "nav-entry-state:args");
        this.d = l82.o(l82.a(bundle), "nav-entry-state:saved-state");
    }
}
