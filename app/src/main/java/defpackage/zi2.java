package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.x;
import defpackage.fj2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zi2 implements fj2.b {
    private final fj2 a;
    private boolean b;
    private Bundle c;
    private final ra1 d;

    public zi2(fj2 fj2Var, final yb3 yb3Var) {
        k61.e(fj2Var, "savedStateRegistry");
        k61.e(yb3Var, "viewModelStoreOwner");
        this.a = fj2Var;
        this.d = va1.a(new lv0() { // from class: yi2
            @Override // defpackage.lv0
            public final Object invoke() {
                aj2 f;
                f = zi2.f(yb3.this);
                return f;
            }
        });
    }

    private final aj2 d() {
        return (aj2) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final aj2 f(yb3 yb3Var) {
        return a0.e(yb3Var);
    }

    @Override // fj2.b
    public Bundle a() {
        i12[] i12VarArr;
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
        Bundle a = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        Bundle a2 = mj2.a(a);
        Bundle bundle = this.c;
        if (bundle != null) {
            mj2.b(a2, bundle);
        }
        for (Map.Entry entry2 : d().g().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle a3 = ((x) entry2.getValue()).e().a();
            if (!bj2.v(bj2.a(a3))) {
                mj2.n(a2, str, a3);
            }
        }
        this.b = false;
        return a;
    }

    public final Bundle c(String str) {
        i12[] i12VarArr;
        k61.e(str, "key");
        e();
        Bundle bundle = this.c;
        if (bundle == null || !bj2.b(bj2.a(bundle), str)) {
            return null;
        }
        Bundle q = bj2.q(bj2.a(bundle), str);
        if (q == null) {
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
            q = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
            mj2.a(q);
        }
        mj2.s(mj2.a(bundle), str);
        if (bj2.v(bj2.a(bundle))) {
            this.c = null;
        }
        return q;
    }

    public final void e() {
        i12[] i12VarArr;
        if (this.b) {
            return;
        }
        Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle a3 = mj2.a(a2);
        Bundle bundle = this.c;
        if (bundle != null) {
            mj2.b(a3, bundle);
        }
        if (a != null) {
            mj2.b(a3, a);
        }
        this.c = a2;
        this.b = true;
        d();
    }
}
