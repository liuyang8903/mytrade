package defpackage;

import android.net.Uri;
import android.os.Bundle;
import defpackage.ar1;
import defpackage.uq1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fr1 {
    private final ar1 a;
    private String b;
    private final List c;
    private Map d;
    private int e;
    private String f;
    private ra1 g;

    public fr1(ar1 ar1Var) {
        k61.e(ar1Var, "destination");
        this.a = ar1Var;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(uq1 uq1Var, String str) {
        k61.e(str, "key");
        return !uq1Var.q().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uq1 f(String str) {
        return new uq1.a().d(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(uq1 uq1Var, String str) {
        k61.e(str, "key");
        return !uq1Var.q().contains(str);
    }

    private final boolean p(uq1 uq1Var, Uri uri, Map map) {
        final Bundle x = uq1Var.x(uri, map);
        return ap1.a(map, new nv0() { // from class: er1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean q;
                q = fr1.q(x, (String) obj);
                return Boolean.valueOf(q);
            }
        }).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(Bundle bundle, String str) {
        k61.e(str, "key");
        return !bj2.b(bj2.a(bundle), str);
    }

    public final void g(String str, zo1 zo1Var) {
        k61.e(str, "argumentName");
        k61.e(zo1Var, "argument");
        this.d.put(str, zo1Var);
    }

    public final void i(final uq1 uq1Var) {
        k61.e(uq1Var, "navDeepLink");
        List a = ap1.a(this.d, new nv0() { // from class: br1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean h;
                h = fr1.h(uq1.this, (String) obj);
                return Boolean.valueOf(h);
            }
        });
        if (a.isEmpty()) {
            this.c.add(uq1Var);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + uq1Var.G() + " can't be used to open destination " + this.a + ".\nFollowing required arguments are missing: " + a).toString());
    }

    public final Bundle j(Bundle bundle) {
        i12[] i12VarArr;
        if (bundle == null && this.d.isEmpty()) {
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
        Bundle a = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.a(a);
        for (Map.Entry entry2 : this.d.entrySet()) {
            ((zo1) entry2.getValue()).e((String) entry2.getKey(), a);
        }
        if (bundle != null) {
            mj2.b(mj2.a(a), bundle);
            for (Map.Entry entry3 : this.d.entrySet()) {
                String str = (String) entry3.getKey();
                zo1 zo1Var = (zo1) entry3.getValue();
                if (!zo1Var.c() && !zo1Var.f(str, a)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument savedState. " + zo1Var.a().b() + " expected.").toString());
                }
            }
        }
        return a;
    }

    public final Map k() {
        return this.d;
    }

    public final List l() {
        return this.c;
    }

    public final int m() {
        return this.e;
    }

    public final String n() {
        return this.b;
    }

    public final String o() {
        return this.f;
    }

    public final boolean r(String str, Bundle bundle) {
        k61.e(str, "route");
        if (k61.a(this.f, str)) {
            return true;
        }
        ar1.b t = t(str);
        if (k61.a(this.a, t != null ? t.e() : null)) {
            return t.g(bundle);
        }
        return false;
    }

    public final ar1.b s(yq1 yq1Var) {
        k61.e(yq1Var, "navDeepLinkRequest");
        if (this.c.isEmpty()) {
            return null;
        }
        ar1.b bVar = null;
        for (uq1 uq1Var : this.c) {
            Uri c = yq1Var.c();
            if (uq1Var.N(yq1Var)) {
                Bundle v = c != null ? uq1Var.v(c, this.d) : null;
                int k = uq1Var.k(c);
                String a = yq1Var.a();
                boolean z = a != null && k61.a(a, uq1Var.p());
                String b = yq1Var.b();
                int C = b != null ? uq1Var.C(b) : -1;
                if (v == null) {
                    if (z || C > -1) {
                        if (p(uq1Var, c, this.d)) {
                        }
                    }
                }
                ar1.b bVar2 = new ar1.b(this.a, v, uq1Var.H(), k, z, C);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            }
        }
        return bVar;
    }

    public final ar1.b t(String str) {
        uq1 uq1Var;
        Uri a;
        Bundle v;
        k61.e(str, "route");
        ra1 ra1Var = this.g;
        if (ra1Var == null || (uq1Var = (uq1) ra1Var.getValue()) == null || (v = uq1Var.v((a = wr1.a(ar1.r.c(str))), this.d)) == null) {
            return null;
        }
        return new ar1.b(this.a, v, uq1Var.H(), uq1Var.k(a), false, -1);
    }

    public final void u(int i) {
        this.e = i;
        this.b = null;
    }

    public final void v(String str) {
        this.b = str;
    }

    public final void w(String str) {
        if (str == null) {
            u(0);
        } else {
            if (vu2.W(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String c = ar1.r.c(str);
            final uq1 a = new uq1.a().d(c).a();
            List a2 = ap1.a(this.d, new nv0() { // from class: cr1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    boolean e;
                    e = fr1.e(uq1.this, (String) obj);
                    return Boolean.valueOf(e);
                }
            });
            if (!a2.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this.a + ". Following required arguments are missing: " + a2).toString());
            }
            this.g = va1.a(new lv0() { // from class: dr1
                @Override // defpackage.lv0
                public final Object invoke() {
                    uq1 f;
                    f = fr1.f(c);
                    return f;
                }
            });
            u(c.hashCode());
        }
        this.f = str;
    }
}
