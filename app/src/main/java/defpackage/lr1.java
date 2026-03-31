package defpackage;

import android.os.Bundle;
import defpackage.ar1;
import defpackage.rs1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@rs1.b("navigation")
/* loaded from: classes.dex */
public class lr1 extends rs1 {
    public static final a e = new a(null);
    private final ts1 d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr1(ts1 ts1Var) {
        super("navigation");
        k61.e(ts1Var, "navigatorProvider");
        this.d = ts1Var;
    }

    private final void r(cp1 cp1Var, rr1 rr1Var, rs1.a aVar) {
        i12[] i12VarArr;
        ar1 e2 = cp1Var.e();
        k61.c(e2, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        hr1 hr1Var = (hr1) e2;
        final hd2 hd2Var = new hd2();
        hd2Var.m = cp1Var.c();
        int S = hr1Var.S();
        String T = hr1Var.T();
        if (S == 0 && T == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + hr1Var.p()).toString());
        }
        ar1 O = T != null ? hr1Var.O(T, false) : (ar1) hr1Var.Q().g(S);
        if (O == null) {
            throw new IllegalArgumentException("navigation destination " + hr1Var.R() + " is not a direct child of this NavGraph");
        }
        if (T != null) {
            if (!k61.a(T, O.x())) {
                ar1.b B = O.B(T);
                Bundle f = B != null ? B.f() : null;
                if (f != null && !bj2.v(bj2.a(f))) {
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
                    mj2.b(a3, f);
                    Bundle bundle = (Bundle) hd2Var.m;
                    if (bundle != null) {
                        mj2.b(a3, bundle);
                    }
                    hd2Var.m = a2;
                }
            }
            if (!O.n().isEmpty()) {
                List a4 = ap1.a(O.n(), new nv0() { // from class: kr1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        boolean s;
                        s = lr1.s(hd2.this, (String) obj);
                        return Boolean.valueOf(s);
                    }
                });
                if (!a4.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + O + ". Missing required arguments [" + a4 + ']').toString());
                }
            }
        }
        this.d.d(O.t()).g(j20.d(d().b(O, O.h((Bundle) hd2Var.m))), rr1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(hd2 hd2Var, String str) {
        k61.e(str, "key");
        Object obj = hd2Var.m;
        return obj == null || !bj2.b(bj2.a((Bundle) obj), str);
    }

    @Override // defpackage.rs1
    public void g(List list, rr1 rr1Var, rs1.a aVar) {
        k61.e(list, "entries");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r((cp1) it.next(), rr1Var, aVar);
        }
    }

    @Override // defpackage.rs1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public hr1 c() {
        return new hr1(this);
    }
}
