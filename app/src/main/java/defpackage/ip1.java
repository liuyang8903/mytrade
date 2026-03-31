package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ip1 {
    public static final a e = new a(null);
    private final String a;
    private final int b;
    private final Bundle c;
    private final Bundle d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public ip1(cp1 cp1Var, int i) {
        i12[] i12VarArr;
        k61.e(cp1Var, "entry");
        this.a = cp1Var.g();
        this.b = i;
        this.c = cp1Var.c();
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
        mj2.a(a2);
        this.d = a2;
        cp1Var.p(a2);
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

    public final cp1 d(jp1 jp1Var, ar1 ar1Var, Bundle bundle, i.b bVar, iq1 iq1Var) {
        k61.e(jp1Var, "context");
        k61.e(ar1Var, "destination");
        k61.e(bVar, "hostLifecycleState");
        return cp1.v.a(jp1Var, ar1Var, bundle, bVar, iq1Var, this.a, this.d);
    }

    public final Bundle e() {
        i12[] i12VarArr;
        i12[] i12VarArr2;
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
        mj2.p(a3, "nav-entry-state:id", this.a);
        mj2.g(a3, "nav-entry-state:destination-id", this.b);
        Bundle bundle = this.c;
        if (bundle == null) {
            Map h2 = lh1.h();
            if (h2.isEmpty()) {
                i12VarArr2 = new i12[0];
            } else {
                ArrayList arrayList2 = new ArrayList(h2.size());
                for (Map.Entry entry2 : h2.entrySet()) {
                    arrayList2.add(f53.a((String) entry2.getKey(), entry2.getValue()));
                }
                i12VarArr2 = (i12[]) arrayList2.toArray(new i12[0]);
            }
            bundle = hi.a((i12[]) Arrays.copyOf(i12VarArr2, i12VarArr2.length));
            mj2.a(bundle);
        }
        mj2.n(a3, "nav-entry-state:args", bundle);
        mj2.n(a3, "nav-entry-state:saved-state", this.d);
        return a2;
    }

    public ip1(Bundle bundle) {
        k61.e(bundle, "state");
        this.a = bj2.r(bj2.a(bundle), "nav-entry-state:id");
        this.b = bj2.j(bj2.a(bundle), "nav-entry-state:destination-id");
        this.c = bj2.o(bj2.a(bundle), "nav-entry-state:args");
        this.d = bj2.o(bj2.a(bundle), "nav-entry-state:saved-state");
    }
}
