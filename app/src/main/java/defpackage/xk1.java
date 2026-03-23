package defpackage;

import android.net.Uri;
import android.os.Bundle;
import defpackage.mk1;
import defpackage.sk1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xk1 {
    private final sk1 a;
    private String b;
    private final List c;
    private Map d;
    private int e;
    private String f;
    private t51 g;

    public xk1(sk1 sk1Var) {
        v11.e(sk1Var, "destination");
        this.a = sk1Var;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(mk1 mk1Var, String str) {
        v11.e(str, "key");
        return !mk1Var.q().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mk1 f(String str) {
        return new mk1.a().d(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(mk1 mk1Var, String str) {
        v11.e(str, "key");
        return !mk1Var.q().contains(str);
    }

    private final boolean p(mk1 mk1Var, Uri uri, Map map) {
        final Bundle x = mk1Var.x(uri, map);
        return si1.a(map, new lr0() { // from class: wk1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                boolean q;
                q = xk1.q(x, (String) obj);
                return Boolean.valueOf(q);
            }
        }).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(Bundle bundle, String str) {
        v11.e(str, "key");
        return !l82.b(l82.a(bundle), str);
    }

    public final void g(String str, ri1 ri1Var) {
        v11.e(str, "argumentName");
        v11.e(ri1Var, "argument");
        this.d.put(str, ri1Var);
    }

    public final void i(final mk1 mk1Var) {
        v11.e(mk1Var, "navDeepLink");
        List a = si1.a(this.d, new lr0() { // from class: tk1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                boolean h;
                h = xk1.h(mk1.this, (String) obj);
                return Boolean.valueOf(h);
            }
        });
        if (a.isEmpty()) {
            this.c.add(mk1Var);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + mk1Var.G() + " can't be used to open destination " + this.a + ".\nFollowing required arguments are missing: " + a).toString());
    }

    public final Bundle j(Bundle bundle) {
        it1[] it1VarArr;
        if (bundle == null && this.d.isEmpty()) {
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
        Bundle a = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.a(a);
        for (Map.Entry entry2 : this.d.entrySet()) {
            ((ri1) entry2.getValue()).e((String) entry2.getKey(), a);
        }
        if (bundle != null) {
            w82.b(w82.a(a), bundle);
            for (Map.Entry entry3 : this.d.entrySet()) {
                String str = (String) entry3.getKey();
                ri1 ri1Var = (ri1) entry3.getValue();
                if (!ri1Var.c() && !ri1Var.f(str, a)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument savedState. " + ri1Var.a().b() + " expected.").toString());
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
        v11.e(str, "route");
        if (v11.a(this.f, str)) {
            return true;
        }
        sk1.b t = t(str);
        if (v11.a(this.a, t != null ? t.b() : null)) {
            return t.d(bundle);
        }
        return false;
    }

    public final sk1.b s(qk1 qk1Var) {
        v11.e(qk1Var, "navDeepLinkRequest");
        if (this.c.isEmpty()) {
            return null;
        }
        sk1.b bVar = null;
        for (mk1 mk1Var : this.c) {
            Uri c = qk1Var.c();
            if (mk1Var.N(qk1Var)) {
                Bundle v = c != null ? mk1Var.v(c, this.d) : null;
                int k = mk1Var.k(c);
                String a = qk1Var.a();
                boolean z = a != null && v11.a(a, mk1Var.p());
                String b = qk1Var.b();
                int C = b != null ? mk1Var.C(b) : -1;
                if (v == null) {
                    if (z || C > -1) {
                        if (p(mk1Var, c, this.d)) {
                        }
                    }
                }
                sk1.b bVar2 = new sk1.b(this.a, v, mk1Var.H(), k, z, C);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            }
        }
        return bVar;
    }

    public final sk1.b t(String str) {
        mk1 mk1Var;
        Uri a;
        Bundle v;
        v11.e(str, "route");
        t51 t51Var = this.g;
        if (t51Var == null || (mk1Var = (mk1) t51Var.getValue()) == null || (v = mk1Var.v((a = ol1.a(sk1.r.c(str))), this.d)) == null) {
            return null;
        }
        return new sk1.b(this.a, v, mk1Var.H(), mk1Var.k(a), false, -1);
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
            if (yi2.O(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String c = sk1.r.c(str);
            final mk1 a = new mk1.a().d(c).a();
            List a2 = si1.a(this.d, new lr0() { // from class: uk1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    boolean e;
                    e = xk1.e(mk1.this, (String) obj);
                    return Boolean.valueOf(e);
                }
            });
            if (!a2.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this.a + ". Following required arguments are missing: " + a2).toString());
            }
            this.g = w51.a(new jr0() { // from class: vk1
                @Override // defpackage.jr0
                public final Object b() {
                    mk1 f;
                    f = xk1.f(c);
                    return f;
                }
            });
            u(c.hashCode());
        }
        this.f = str;
    }
}
