package defpackage;

import android.net.Uri;
import android.os.Bundle;
import defpackage.md2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class uq1 {
    private static final b q = new b(null);
    private static final md2 r = new md2("^[a-zA-Z]+[+\\w\\-.]*:");
    private static final md2 s = new md2("\\{(.+?)\\}");
    private static final md2 t = new md2("http[s]?://");
    private static final md2 u = new md2(".*");
    private static final md2 v = new md2("([^/]*?|)");
    private static final md2 w = new md2("^[^?#]+\\?([^#]*).*");
    private final String a;
    private final String b;
    private final String c;
    private String e;
    private final ra1 h;
    private boolean i;
    private final ra1 j;
    private final ra1 k;
    private final ra1 l;
    private final ra1 m;
    private String n;
    private final ra1 o;
    private boolean p;
    private final List d = new ArrayList();
    private final ra1 f = va1.a(new lv0() { // from class: lq1
        @Override // defpackage.lv0
        public final Object invoke() {
            md2 W;
            W = uq1.W(uq1.this);
            return W;
        }
    });
    private final ra1 g = va1.a(new lv0() { // from class: mq1
        @Override // defpackage.lv0
        public final Object invoke() {
            boolean J;
            J = uq1.J(uq1.this);
            return Boolean.valueOf(J);
        }
    });

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final C0190a d = new C0190a(null);
        private String a;
        private String b;
        private String c;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: uq1$a$a, reason: collision with other inner class name */
        public static final class C0190a {
            public /* synthetic */ C0190a(qc0 qc0Var) {
                this();
            }

            private C0190a() {
            }
        }

        public final uq1 a() {
            return new uq1(this.a, this.b, this.c);
        }

        public final a b(String str) {
            k61.e(str, "action");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.b = str;
            return this;
        }

        public final a c(String str) {
            k61.e(str, "mimeType");
            this.c = str;
            return this;
        }

        public final a d(String str) {
            k61.e(str, "uriPattern");
            this.a = str;
            return this;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements Comparable {
        private String m;
        private String n;

        public c(String str) {
            List j;
            k61.e(str, "mimeType");
            List g = new md2("/").g(str, 0);
            if (!g.isEmpty()) {
                ListIterator listIterator = g.listIterator(g.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        j = j20.p0(g, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            j = j20.j();
            this.m = (String) j.get(0);
            this.n = (String) j.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            k61.e(cVar, "other");
            int i = k61.a(this.m, cVar.m) ? 2 : 0;
            return k61.a(this.n, cVar.n) ? i + 1 : i;
        }

        public final String e() {
            return this.n;
        }

        public final String f() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class d {
        private String a;
        private final List b = new ArrayList();

        public final void a(String str) {
            k61.e(str, "name");
            this.b.add(str);
        }

        public final List b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }

        public final void d(String str) {
            this.a = str;
        }
    }

    public uq1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        ab1 ab1Var = ab1.o;
        this.h = va1.b(ab1Var, new lv0() { // from class: nq1
            @Override // defpackage.lv0
            public final Object invoke() {
                Map X;
                X = uq1.X(uq1.this);
                return X;
            }
        });
        this.j = va1.b(ab1Var, new lv0() { // from class: oq1
            @Override // defpackage.lv0
            public final Object invoke() {
                i12 l;
                l = uq1.l(uq1.this);
                return l;
            }
        });
        this.k = va1.b(ab1Var, new lv0() { // from class: pq1
            @Override // defpackage.lv0
            public final Object invoke() {
                List m;
                m = uq1.m(uq1.this);
                return m;
            }
        });
        this.l = va1.b(ab1Var, new lv0() { // from class: qq1
            @Override // defpackage.lv0
            public final Object invoke() {
                String o;
                o = uq1.o(uq1.this);
                return o;
            }
        });
        this.m = va1.a(new lv0() { // from class: rq1
            @Override // defpackage.lv0
            public final Object invoke() {
                md2 n;
                n = uq1.n(uq1.this);
                return n;
            }
        });
        this.o = va1.a(new lv0() { // from class: sq1
            @Override // defpackage.lv0
            public final Object invoke() {
                md2 O;
                O = uq1.O(uq1.this);
                return O;
            }
        });
        U();
        T();
    }

    private final void A(String str, Bundle bundle, Map map) {
        wh1 e;
        String a2;
        md2 t2 = t();
        if (t2 == null || (e = t2.e(String.valueOf(str))) == null) {
            return;
        }
        List r2 = r();
        ArrayList arrayList = new ArrayList(j20.t(r2, 10));
        int i = 0;
        for (Object obj : r2) {
            int i2 = i + 1;
            if (i < 0) {
                j20.s();
            }
            String str2 = (String) obj;
            uh1 uh1Var = e.a().get(i2);
            String a3 = (uh1Var == null || (a2 = uh1Var.a()) == null) ? null : xr1.a.a(a2);
            if (a3 == null) {
                a3 = "";
            }
            try {
                P(bundle, str2, a3, (zo1) map.get(str2));
                arrayList.add(b83.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    private final md2 D() {
        return (md2) this.o.getValue();
    }

    private final md2 E() {
        return (md2) this.f.getValue();
    }

    private final Map F() {
        return (Map) this.h.getValue();
    }

    private final boolean I() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(uq1 uq1Var) {
        String str = uq1Var.a;
        return str != null && w.f(str);
    }

    private final boolean K(String str) {
        String str2 = this.b;
        if (str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return k61.a(str2, str);
    }

    private final boolean L(String str) {
        if (this.c == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        md2 D = D();
        k61.b(D);
        return D.f(str);
    }

    private final boolean M(Uri uri) {
        if (E() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        md2 E = E();
        k61.b(E);
        return E.f(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final md2 O(uq1 uq1Var) {
        String str = uq1Var.n;
        if (str != null) {
            return new md2(str);
        }
        return null;
    }

    private final void P(Bundle bundle, String str, String str2, zo1 zo1Var) {
        if (zo1Var != null) {
            zo1Var.a().d(bundle, str, str2);
        } else {
            mj2.p(mj2.a(bundle), str, str2);
        }
    }

    private final boolean Q(Bundle bundle, String str, String str2, zo1 zo1Var) {
        if (!bj2.b(bj2.a(bundle), str)) {
            return true;
        }
        if (zo1Var == null) {
            return false;
        }
        ur1 a2 = zo1Var.a();
        a2.e(bundle, str, str2, a2.a(bundle, str));
        return false;
    }

    private final i12 R() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        xr1 xr1Var = xr1.a;
        if (xr1Var.d(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = xr1Var.d(this.a).getFragment();
        StringBuilder sb = new StringBuilder();
        k61.b(fragment);
        j(fragment, arrayList, sb);
        return f53.a(arrayList, sb.toString());
    }

    private final boolean S(List list, d dVar, Bundle bundle, Map map) {
        i12[] i12VarArr;
        Object obj;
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
        Iterator it = dVar.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            zo1 zo1Var = (zo1) map.get(str);
            ur1 a3 = zo1Var != null ? zo1Var.a() : null;
            if ((a3 instanceof f20) && !zo1Var.b()) {
                f20 f20Var = (f20) a3;
                f20Var.h(a2, str, f20Var.k());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            String c2 = dVar.c();
            wh1 e = c2 != null ? new md2(c2).e(str2) : null;
            if (e == null) {
                return false;
            }
            List b2 = dVar.b();
            ArrayList arrayList2 = new ArrayList(j20.t(b2, 10));
            int i = 0;
            for (Object obj2 : b2) {
                int i2 = i + 1;
                if (i < 0) {
                    j20.s();
                }
                String str3 = (String) obj2;
                uh1 uh1Var = e.a().get(i2);
                String a4 = uh1Var != null ? uh1Var.a() : null;
                if (a4 == null) {
                    a4 = "";
                }
                zo1 zo1Var2 = (zo1) map.get(str3);
                try {
                    if (bj2.b(bj2.a(a2), str3)) {
                        obj = Boolean.valueOf(Q(a2, str3, a4, zo1Var2));
                    } else {
                        P(a2, str3, a4, zo1Var2);
                        obj = b83.a;
                    }
                } catch (IllegalArgumentException unused) {
                    obj = b83.a;
                }
                arrayList2.add(obj);
                i = i2;
            }
        }
        mj2.b(mj2.a(bundle), a2);
        return true;
    }

    private final void T() {
        if (this.c == null) {
            return;
        }
        if (!new md2("^[\\s\\S]+/[\\s\\S]+$").f(this.c)) {
            throw new IllegalArgumentException(("The given mimeType " + this.c + " does not match to required \"type/subtype\" format").toString());
        }
        c cVar = new c(this.c);
        this.n = vu2.D("^(" + cVar.f() + "|[*]+)/(" + cVar.e() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
    }

    private final void U() {
        if (this.a == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("^");
        if (!r.a(this.a)) {
            sb.append(t.d());
        }
        boolean z = false;
        wh1 c2 = md2.c(new md2("(\\?|#|$)"), this.a, 0, 2, null);
        if (c2 != null) {
            String substring = this.a.substring(0, c2.b().h());
            k61.d(substring, "substring(...)");
            j(substring, this.d, sb);
            if (!u.a(sb) && !v.a(sb)) {
                z = true;
            }
            this.p = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        this.e = Y(sb2);
    }

    private final Map V() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (I()) {
            xr1 xr1Var = xr1.a;
            String str = this.a;
            k61.b(str);
            Uri d2 = xr1Var.d(str);
            for (String str2 : d2.getQueryParameterNames()) {
                StringBuilder sb = new StringBuilder();
                List<String> queryParameters = d2.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + str2 + " must only be present once in " + this.a + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) j20.V(queryParameters);
                if (str3 == null) {
                    this.i = true;
                    str3 = str2;
                }
                int i = 0;
                d dVar = new d();
                for (wh1 c2 = md2.c(s, str3, 0, 2, null); c2 != null; c2 = c2.next()) {
                    uh1 uh1Var = c2.a().get(1);
                    k61.b(uh1Var);
                    dVar.a(uh1Var.a());
                    if (c2.b().h() > i) {
                        String substring = str3.substring(i, c2.b().h());
                        k61.d(substring, "substring(...)");
                        sb.append(md2.n.c(substring));
                    }
                    sb.append("([\\s\\S]+?)?");
                    i = c2.b().i() + 1;
                }
                if (i < str3.length()) {
                    md2.a aVar = md2.n;
                    String substring2 = str3.substring(i);
                    k61.d(substring2, "substring(...)");
                    sb.append(aVar.c(substring2));
                }
                sb.append("$");
                String sb2 = sb.toString();
                k61.d(sb2, "toString(...)");
                dVar.d(Y(sb2));
                linkedHashMap.put(str2, dVar);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final md2 W(uq1 uq1Var) {
        String str = uq1Var.e;
        if (str != null) {
            return new md2(str, od2.o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map X(uq1 uq1Var) {
        return uq1Var.V();
    }

    private final String Y(String str) {
        return (vu2.M(str, "\\Q", false, 2, null) && vu2.M(str, "\\E", false, 2, null)) ? vu2.D(str, ".*", "\\E.*\\Q", false, 4, null) : vu2.M(str, "\\.\\*", false, 2, null) ? vu2.D(str, "\\.\\*", ".*", false, 4, null) : str;
    }

    private final void j(String str, List list, StringBuilder sb) {
        int i = 0;
        for (wh1 c2 = md2.c(s, str, 0, 2, null); c2 != null; c2 = c2.next()) {
            uh1 uh1Var = c2.a().get(1);
            k61.b(uh1Var);
            list.add(uh1Var.a());
            if (c2.b().h() > i) {
                md2.a aVar = md2.n;
                String substring = str.substring(i, c2.b().h());
                k61.d(substring, "substring(...)");
                sb.append(aVar.c(substring));
            }
            sb.append(v.d());
            i = c2.b().i() + 1;
        }
        if (i < str.length()) {
            md2.a aVar2 = md2.n;
            String substring2 = str.substring(i);
            k61.d(substring2, "substring(...)");
            sb.append(aVar2.c(substring2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i12 l(uq1 uq1Var) {
        return uq1Var.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m(uq1 uq1Var) {
        List list;
        i12 s2 = uq1Var.s();
        return (s2 == null || (list = (List) s2.c()) == null) ? new ArrayList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final md2 n(uq1 uq1Var) {
        String u2 = uq1Var.u();
        if (u2 != null) {
            return new md2(u2, od2.o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(uq1 uq1Var) {
        i12 s2 = uq1Var.s();
        if (s2 != null) {
            return (String) s2.d();
        }
        return null;
    }

    private final List r() {
        return (List) this.k.getValue();
    }

    private final i12 s() {
        return (i12) this.j.getValue();
    }

    private final md2 t() {
        return (md2) this.m.getValue();
    }

    private final String u() {
        return (String) this.l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Bundle bundle, String str) {
        k61.e(str, "argName");
        return !bj2.b(bj2.a(bundle), str);
    }

    private final boolean y(wh1 wh1Var, Bundle bundle, Map map) {
        String a2;
        List list = this.d;
        ArrayList arrayList = new ArrayList(j20.t(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                j20.s();
            }
            String str = (String) obj;
            uh1 uh1Var = wh1Var.a().get(i2);
            String a3 = (uh1Var == null || (a2 = uh1Var.a()) == null) ? null : xr1.a.a(a2);
            if (a3 == null) {
                a3 = "";
            }
            try {
                P(bundle, str, a3, (zo1) map.get(str));
                arrayList.add(b83.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    private final boolean z(Uri uri, Bundle bundle, Map map) {
        String query;
        for (Map.Entry entry : F().entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.i && (query = uri.getQuery()) != null && !k61.a(query, uri.toString())) {
                queryParameters = j20.d(query);
            }
            if (!S(queryParameters, dVar, bundle, map)) {
                return false;
            }
        }
        return true;
    }

    public final String B() {
        return this.c;
    }

    public final int C(String str) {
        k61.e(str, "mimeType");
        if (this.c == null) {
            return -1;
        }
        md2 D = D();
        k61.b(D);
        if (D.f(str)) {
            return new c(this.c).compareTo(new c(str));
        }
        return -1;
    }

    public final String G() {
        return this.a;
    }

    public final boolean H() {
        return this.p;
    }

    public final boolean N(yq1 yq1Var) {
        k61.e(yq1Var, "deepLinkRequest");
        return M(yq1Var.c()) && K(yq1Var.a()) && L(yq1Var.b());
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof uq1)) {
            uq1 uq1Var = (uq1) obj;
            if (k61.a(this.a, uq1Var.a) && k61.a(this.b, uq1Var.b) && k61.a(this.c, uq1Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final int k(Uri uri) {
        if (uri == null || this.a == null) {
            return 0;
        }
        return j20.Y(uri.getPathSegments(), xr1.a.d(this.a).getPathSegments()).size();
    }

    public final String p() {
        return this.b;
    }

    public final List q() {
        List list = this.d;
        Collection values = F().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            j20.w(arrayList, ((d) it.next()).b());
        }
        return j20.i0(j20.i0(list, arrayList), r());
    }

    public final Bundle v(Uri uri, Map map) {
        wh1 e;
        i12[] i12VarArr;
        k61.e(uri, "deepLink");
        k61.e(map, "arguments");
        md2 E = E();
        if (E == null || (e = E.e(uri.toString())) == null) {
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
        final Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.a(a2);
        if (!y(e, a2, map)) {
            return null;
        }
        if (I() && !z(uri, a2, map)) {
            return null;
        }
        A(uri.getFragment(), a2, map);
        if (ap1.a(map, new nv0() { // from class: tq1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean w2;
                w2 = uq1.w(a2, (String) obj);
                return Boolean.valueOf(w2);
            }
        }).isEmpty()) {
            return a2;
        }
        return null;
    }

    public final Bundle x(Uri uri, Map map) {
        i12[] i12VarArr;
        md2 E;
        wh1 e;
        k61.e(map, "arguments");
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
        if (uri != null && (E = E()) != null && (e = E.e(uri.toString())) != null) {
            y(e, a2, map);
            if (I()) {
                z(uri, a2, map);
            }
        }
        return a2;
    }
}
