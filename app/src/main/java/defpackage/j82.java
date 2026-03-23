package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.x;
import defpackage.p82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class j82 implements p82.b {
    private final p82 a;
    private boolean b;
    private Bundle c;
    private final t51 d;

    public j82(p82 p82Var, final gy2 gy2Var) {
        v11.e(p82Var, "savedStateRegistry");
        v11.e(gy2Var, "viewModelStoreOwner");
        this.a = p82Var;
        this.d = w51.a(new jr0() { // from class: i82
            @Override // defpackage.jr0
            public final Object b() {
                k82 f;
                f = j82.f(gy2.this);
                return f;
            }
        });
    }

    private final k82 d() {
        return (k82) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k82 f(gy2 gy2Var) {
        return a0.e(gy2Var);
    }

    @Override // p82.b
    public Bundle a() {
        it1[] it1VarArr;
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
        Bundle a = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        Bundle a2 = w82.a(a);
        Bundle bundle = this.c;
        if (bundle != null) {
            w82.b(a2, bundle);
        }
        for (Map.Entry entry2 : d().m().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle a3 = ((x) entry2.getValue()).e().a();
            if (!l82.v(l82.a(a3))) {
                w82.n(a2, str, a3);
            }
        }
        this.b = false;
        return a;
    }

    public final Bundle c(String str) {
        it1[] it1VarArr;
        v11.e(str, "key");
        e();
        Bundle bundle = this.c;
        if (bundle == null || !l82.b(l82.a(bundle), str)) {
            return null;
        }
        Bundle q = l82.q(l82.a(bundle), str);
        if (q == null) {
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
            q = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
            w82.a(q);
        }
        w82.s(w82.a(bundle), str);
        if (l82.v(l82.a(bundle))) {
            this.c = null;
        }
        return q;
    }

    public final void e() {
        it1[] it1VarArr;
        if (this.b) {
            return;
        }
        Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle bundle = this.c;
        if (bundle != null) {
            w82.b(a3, bundle);
        }
        if (a != null) {
            w82.b(a3, a);
        }
        this.c = a2;
        this.b = true;
        d();
    }
}
