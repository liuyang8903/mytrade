package defpackage;

import android.net.Uri;
import android.os.Bundle;
import defpackage.u32;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mk1 {
    private static final b q = new b(null);
    private static final u32 r = new u32("^[a-zA-Z]+[+\\w\\-.]*:");
    private static final u32 s = new u32("\\{(.+?)\\}");
    private static final u32 t = new u32("http[s]?://");
    private static final u32 u = new u32(".*");
    private static final u32 v = new u32("([^/]*?|)");
    private static final u32 w = new u32("^[^?#]+\\?([^#]*).*");
    private final String a;
    private final String b;
    private final String c;
    private String e;
    private final t51 h;
    private boolean i;
    private final t51 j;
    private final t51 k;
    private final t51 l;
    private final t51 m;
    private String n;
    private final t51 o;
    private boolean p;
    private final List d = new ArrayList();
    private final t51 f = w51.a(new jr0() { // from class: dk1
        @Override // defpackage.jr0
        public final Object b() {
            u32 W;
            W = mk1.W(mk1.this);
            return W;
        }
    });
    private final t51 g = w51.a(new jr0() { // from class: ek1
        @Override // defpackage.jr0
        public final Object b() {
            boolean J;
            J = mk1.J(mk1.this);
            return Boolean.valueOf(J);
        }
    });

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static final C0117a d = new C0117a(null);
        private String a;
        private String b;
        private String c;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: mk1$a$a, reason: collision with other inner class name */
        public static final class C0117a {
            public /* synthetic */ C0117a(sa0 sa0Var) {
                this();
            }

            private C0117a() {
            }
        }

        public final mk1 a() {
            return new mk1(this.a, this.b, this.c);
        }

        public final a b(String str) {
            v11.e(str, "action");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.b = str;
            return this;
        }

        public final a c(String str) {
            v11.e(str, "mimeType");
            this.c = str;
            return this;
        }

        public final a d(String str) {
            v11.e(str, "uriPattern");
            this.a = str;
            return this;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements Comparable {
        private String m;
        private String n;

        public c(String str) {
            List h;
            v11.e(str, "mimeType");
            List g = new u32("/").g(str, 0);
            if (!g.isEmpty()) {
                ListIterator listIterator = g.listIterator(g.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        h = j10.i0(g, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            h = j10.h();
            this.m = (String) h.get(0);
            this.n = (String) h.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            v11.e(cVar, "other");
            int i = v11.a(this.m, cVar.m) ? 2 : 0;
            return v11.a(this.n, cVar.n) ? i + 1 : i;
        }

        public final String b() {
            return this.n;
        }

        public final String c() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class d {
        private String a;
        private final List b = new ArrayList();

        public final void a(String str) {
            v11.e(str, "name");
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

    public mk1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        b61 b61Var = b61.o;
        this.h = w51.b(b61Var, new jr0() { // from class: fk1
            @Override // defpackage.jr0
            public final Object b() {
                Map X;
                X = mk1.X(mk1.this);
                return X;
            }
        });
        this.j = w51.b(b61Var, new jr0() { // from class: gk1
            @Override // defpackage.jr0
            public final Object b() {
                it1 l;
                l = mk1.l(mk1.this);
                return l;
            }
        });
        this.k = w51.b(b61Var, new jr0() { // from class: hk1
            @Override // defpackage.jr0
            public final Object b() {
                List m;
                m = mk1.m(mk1.this);
                return m;
            }
        });
        this.l = w51.b(b61Var, new jr0() { // from class: ik1
            @Override // defpackage.jr0
            public final Object b() {
                String o;
                o = mk1.o(mk1.this);
                return o;
            }
        });
        this.m = w51.a(new jr0() { // from class: jk1
            @Override // defpackage.jr0
            public final Object b() {
                u32 n;
                n = mk1.n(mk1.this);
                return n;
            }
        });
        this.o = w51.a(new jr0() { // from class: kk1
            @Override // defpackage.jr0
            public final Object b() {
                u32 O;
                O = mk1.O(mk1.this);
                return O;
            }
        });
        U();
        T();
    }

    private final void A(String str, Bundle bundle, Map map) {
        pc1 e;
        String a2;
        u32 t2 = t();
        if (t2 == null || (e = t2.e(String.valueOf(str))) == null) {
            return;
        }
        List r2 = r();
        ArrayList arrayList = new ArrayList(j10.q(r2, 10));
        int i = 0;
        for (Object obj : r2) {
            int i2 = i + 1;
            if (i < 0) {
                j10.p();
            }
            String str2 = (String) obj;
            nc1 nc1Var = e.a().get(i2);
            String a3 = (nc1Var == null || (a2 = nc1Var.a()) == null) ? null : pl1.a.a(a2);
            if (a3 == null) {
                a3 = "";
            }
            try {
                P(bundle, str2, a3, (ri1) map.get(str2));
                arrayList.add(qu2.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    private final u32 D() {
        return (u32) this.o.getValue();
    }

    private final u32 E() {
        return (u32) this.f.getValue();
    }

    private final Map F() {
        return (Map) this.h.getValue();
    }

    private final boolean I() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(mk1 mk1Var) {
        String str = mk1Var.a;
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
        return v11.a(str2, str);
    }

    private final boolean L(String str) {
        if (this.c == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        u32 D = D();
        v11.b(D);
        return D.f(str);
    }

    private final boolean M(Uri uri) {
        if (E() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        u32 E = E();
        v11.b(E);
        return E.f(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u32 O(mk1 mk1Var) {
        String str = mk1Var.n;
        if (str != null) {
            return new u32(str);
        }
        return null;
    }

    private final void P(Bundle bundle, String str, String str2, ri1 ri1Var) {
        if (ri1Var != null) {
            ri1Var.a().d(bundle, str, str2);
        } else {
            w82.p(w82.a(bundle), str, str2);
        }
    }

    private final boolean Q(Bundle bundle, String str, String str2, ri1 ri1Var) {
        if (!l82.b(l82.a(bundle), str)) {
            return true;
        }
        if (ri1Var == null) {
            return false;
        }
        ml1 a2 = ri1Var.a();
        a2.e(bundle, str, str2, a2.a(bundle, str));
        return false;
    }

    private final it1 R() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        pl1 pl1Var = pl1.a;
        if (pl1Var.d(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = pl1Var.d(this.a).getFragment();
        StringBuilder sb = new StringBuilder();
        v11.b(fragment);
        j(fragment, arrayList, sb);
        return ms2.a(arrayList, sb.toString());
    }

    private final boolean S(List list, d dVar, Bundle bundle, Map map) {
        it1[] it1VarArr;
        Object obj;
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
        Iterator it = dVar.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            ri1 ri1Var = (ri1) map.get(str);
            ml1 a3 = ri1Var != null ? ri1Var.a() : null;
            if ((a3 instanceof g10) && !ri1Var.b()) {
                g10 g10Var = (g10) a3;
                g10Var.h(a2, str, g10Var.k());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            String c2 = dVar.c();
            pc1 e = c2 != null ? new u32(c2).e(str2) : null;
            if (e == null) {
                return false;
            }
            List b2 = dVar.b();
            ArrayList arrayList2 = new ArrayList(j10.q(b2, 10));
            int i = 0;
            for (Object obj2 : b2) {
                int i2 = i + 1;
                if (i < 0) {
                    j10.p();
                }
                String str3 = (String) obj2;
                nc1 nc1Var = e.a().get(i2);
                String a4 = nc1Var != null ? nc1Var.a() : null;
                if (a4 == null) {
                    a4 = "";
                }
                ri1 ri1Var2 = (ri1) map.get(str3);
                try {
                    if (l82.b(l82.a(a2), str3)) {
                        obj = Boolean.valueOf(Q(a2, str3, a4, ri1Var2));
                    } else {
                        P(a2, str3, a4, ri1Var2);
                        obj = qu2.a;
                    }
                } catch (IllegalArgumentException unused) {
                    obj = qu2.a;
                }
                arrayList2.add(obj);
                i = i2;
            }
        }
        w82.b(w82.a(bundle), a2);
        return true;
    }

    private final void T() {
        if (this.c == null) {
            return;
        }
        if (!new u32("^[\\s\\S]+/[\\s\\S]+$").f(this.c)) {
            throw new IllegalArgumentException(("The given mimeType " + this.c + " does not match to required \"type/subtype\" format").toString());
        }
        c cVar = new c(this.c);
        this.n = yi2.x("^(" + cVar.c() + "|[*]+)/(" + cVar.b() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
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
        pc1 c2 = u32.c(new u32("(\\?|#|$)"), this.a, 0, 2, null);
        if (c2 != null) {
            String substring = this.a.substring(0, c2.b().i());
            v11.d(substring, "substring(...)");
            j(substring, this.d, sb);
            if (!u.a(sb) && !v.a(sb)) {
                z = true;
            }
            this.p = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        this.e = Y(sb2);
    }

    private final Map V() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (I()) {
            pl1 pl1Var = pl1.a;
            String str = this.a;
            v11.b(str);
            Uri d2 = pl1Var.d(str);
            for (String str2 : d2.getQueryParameterNames()) {
                StringBuilder sb = new StringBuilder();
                List<String> queryParameters = d2.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + str2 + " must only be present once in " + this.a + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) j10.Q(queryParameters);
                if (str3 == null) {
                    this.i = true;
                    str3 = str2;
                }
                int i = 0;
                d dVar = new d();
                for (pc1 c2 = u32.c(s, str3, 0, 2, null); c2 != null; c2 = c2.next()) {
                    nc1 nc1Var = c2.a().get(1);
                    v11.b(nc1Var);
                    dVar.a(nc1Var.a());
                    if (c2.b().i() > i) {
                        String substring = str3.substring(i, c2.b().i());
                        v11.d(substring, "substring(...)");
                        sb.append(u32.n.c(substring));
                    }
                    sb.append("([\\s\\S]+?)?");
                    i = c2.b().k() + 1;
                }
                if (i < str3.length()) {
                    u32.a aVar = u32.n;
                    String substring2 = str3.substring(i);
                    v11.d(substring2, "substring(...)");
                    sb.append(aVar.c(substring2));
                }
                sb.append("$");
                String sb2 = sb.toString();
                v11.d(sb2, "toString(...)");
                dVar.d(Y(sb2));
                linkedHashMap.put(str2, dVar);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u32 W(mk1 mk1Var) {
        String str = mk1Var.e;
        if (str != null) {
            return new u32(str, w32.o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map X(mk1 mk1Var) {
        return mk1Var.V();
    }

    private final String Y(String str) {
        return (yi2.E(str, "\\Q", false, 2, null) && yi2.E(str, "\\E", false, 2, null)) ? yi2.x(str, ".*", "\\E.*\\Q", false, 4, null) : yi2.E(str, "\\.\\*", false, 2, null) ? yi2.x(str, "\\.\\*", ".*", false, 4, null) : str;
    }

    private final void j(String str, List list, StringBuilder sb) {
        int i = 0;
        for (pc1 c2 = u32.c(s, str, 0, 2, null); c2 != null; c2 = c2.next()) {
            nc1 nc1Var = c2.a().get(1);
            v11.b(nc1Var);
            list.add(nc1Var.a());
            if (c2.b().i() > i) {
                u32.a aVar = u32.n;
                String substring = str.substring(i, c2.b().i());
                v11.d(substring, "substring(...)");
                sb.append(aVar.c(substring));
            }
            sb.append(v.d());
            i = c2.b().k() + 1;
        }
        if (i < str.length()) {
            u32.a aVar2 = u32.n;
            String substring2 = str.substring(i);
            v11.d(substring2, "substring(...)");
            sb.append(aVar2.c(substring2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final it1 l(mk1 mk1Var) {
        return mk1Var.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m(mk1 mk1Var) {
        List list;
        it1 s2 = mk1Var.s();
        return (s2 == null || (list = (List) s2.c()) == null) ? new ArrayList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u32 n(mk1 mk1Var) {
        String u2 = mk1Var.u();
        if (u2 != null) {
            return new u32(u2, w32.o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(mk1 mk1Var) {
        it1 s2 = mk1Var.s();
        if (s2 != null) {
            return (String) s2.d();
        }
        return null;
    }

    private final List r() {
        return (List) this.k.getValue();
    }

    private final it1 s() {
        return (it1) this.j.getValue();
    }

    private final u32 t() {
        return (u32) this.m.getValue();
    }

    private final String u() {
        return (String) this.l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Bundle bundle, String str) {
        v11.e(str, "argName");
        return !l82.b(l82.a(bundle), str);
    }

    private final boolean y(pc1 pc1Var, Bundle bundle, Map map) {
        String a2;
        List list = this.d;
        ArrayList arrayList = new ArrayList(j10.q(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                j10.p();
            }
            String str = (String) obj;
            nc1 nc1Var = pc1Var.a().get(i2);
            String a3 = (nc1Var == null || (a2 = nc1Var.a()) == null) ? null : pl1.a.a(a2);
            if (a3 == null) {
                a3 = "";
            }
            try {
                P(bundle, str, a3, (ri1) map.get(str));
                arrayList.add(qu2.a);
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
            if (this.i && (query = uri.getQuery()) != null && !v11.a(query, uri.toString())) {
                queryParameters = j10.d(query);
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
        v11.e(str, "mimeType");
        if (this.c == null) {
            return -1;
        }
        u32 D = D();
        v11.b(D);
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

    public final boolean N(qk1 qk1Var) {
        v11.e(qk1Var, "deepLinkRequest");
        return M(qk1Var.c()) && K(qk1Var.a()) && L(qk1Var.b());
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof mk1)) {
            mk1 mk1Var = (mk1) obj;
            if (v11.a(this.a, mk1Var.a) && v11.a(this.b, mk1Var.b) && v11.a(this.c, mk1Var.c)) {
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
        return j10.T(uri.getPathSegments(), pl1.a.d(this.a).getPathSegments()).size();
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
            j10.t(arrayList, ((d) it.next()).b());
        }
        return j10.c0(j10.c0(list, arrayList), r());
    }

    public final Bundle v(Uri uri, Map map) {
        pc1 e;
        it1[] it1VarArr;
        v11.e(uri, "deepLink");
        v11.e(map, "arguments");
        u32 E = E();
        if (E == null || (e = E.e(uri.toString())) == null) {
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
        final Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.a(a2);
        if (!y(e, a2, map)) {
            return null;
        }
        if (I() && !z(uri, a2, map)) {
            return null;
        }
        A(uri.getFragment(), a2, map);
        if (si1.a(map, new lr0() { // from class: lk1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                boolean w2;
                w2 = mk1.w(a2, (String) obj);
                return Boolean.valueOf(w2);
            }
        }).isEmpty()) {
            return a2;
        }
        return null;
    }

    public final Bundle x(Uri uri, Map map) {
        it1[] it1VarArr;
        u32 E;
        pc1 e;
        v11.e(map, "arguments");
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
        if (uri != null && (E = E()) != null && (e = E.e(uri.toString())) != null) {
            y(e, a2, map);
            if (I()) {
                z(uri, a2, map);
            }
        }
        return a2;
    }
}
