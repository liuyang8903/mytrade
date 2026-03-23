package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import defpackage.sk1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class sk1 {
    public static final a r = new a(null);
    private static final Map s = new LinkedHashMap();
    private final String m;
    private final xk1 n;
    private zk1 o;
    private CharSequence p;
    private final ug2 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final sk1 b(sk1 sk1Var) {
            v11.e(sk1Var, "it");
            return sk1Var.v();
        }

        public final String c(String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        public final String d(bj1 bj1Var, int i) {
            v11.e(bj1Var, "context");
            return i <= 16777215 ? String.valueOf(i) : bj1Var.c(i);
        }

        public final vb2 e(sk1 sk1Var) {
            v11.e(sk1Var, "<this>");
            return wb2.d(sk1Var, new lr0() { // from class: rk1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    sk1 b;
                    b = sk1.a.b((sk1) obj);
                    return b;
                }
            });
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements Comparable {
        private final sk1 m;
        private final Bundle n;
        private final boolean o;
        private final int p;
        private final boolean q;
        private final int r;

        public b(sk1 sk1Var, Bundle bundle, boolean z, int i, boolean z2, int i2) {
            v11.e(sk1Var, "destination");
            this.m = sk1Var;
            this.n = bundle;
            this.o = z;
            this.p = i;
            this.q = z2;
            this.r = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            v11.e(bVar, "other");
            boolean z = this.o;
            if (z && !bVar.o) {
                return 1;
            }
            if (!z && bVar.o) {
                return -1;
            }
            int i = this.p - bVar.p;
            if (i > 0) {
                return 1;
            }
            if (i < 0) {
                return -1;
            }
            Bundle bundle = this.n;
            if (bundle != null && bVar.n == null) {
                return 1;
            }
            if (bundle == null && bVar.n != null) {
                return -1;
            }
            if (bundle != null) {
                int x = l82.x(l82.a(bundle));
                Bundle bundle2 = bVar.n;
                v11.b(bundle2);
                int x2 = x - l82.x(l82.a(bundle2));
                if (x2 > 0) {
                    return 1;
                }
                if (x2 < 0) {
                    return -1;
                }
            }
            boolean z2 = this.q;
            if (z2 && !bVar.q) {
                return 1;
            }
            if (z2 || !bVar.q) {
                return this.r - bVar.r;
            }
            return -1;
        }

        public final sk1 b() {
            return this.m;
        }

        public final Bundle c() {
            return this.n;
        }

        public final boolean d(Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || (bundle2 = this.n) == null) {
                return false;
            }
            Set<String> keySet = bundle2.keySet();
            v11.d(keySet, "keySet(...)");
            for (String str : keySet) {
                Bundle a = l82.a(bundle);
                v11.b(str);
                if (!l82.b(a, str)) {
                    return false;
                }
                ri1 ri1Var = (ri1) this.m.o().get(str);
                ml1 a2 = ri1Var != null ? ri1Var.a() : null;
                Object a3 = a2 != null ? a2.a(this.n, str) : null;
                Object a4 = a2 != null ? a2.a(bundle, str) : null;
                if (a2 != null && !a2.j(a3, a4)) {
                    return false;
                }
            }
            return true;
        }
    }

    public sk1(String str) {
        v11.e(str, "navigatorName");
        this.m = str;
        this.n = new xk1(this);
        this.q = new ug2(0, 1, null);
    }

    private final void E(String str) {
        this.n.v(str);
    }

    public static /* synthetic */ int[] l(sk1 sk1Var, sk1 sk1Var2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i & 1) != 0) {
            sk1Var2 = null;
        }
        return sk1Var.k(sk1Var2);
    }

    private final List p() {
        return this.n.l();
    }

    private final String t() {
        return this.n.n();
    }

    public final b A(String str) {
        v11.e(str, "route");
        return this.n.t(str);
    }

    public void B(Context context, AttributeSet attributeSet) {
        v11.e(context, "context");
        v11.e(attributeSet, "attrs");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, u22.x);
        v11.d(obtainAttributes, "obtainAttributes(...)");
        G(obtainAttributes.getString(u22.A));
        int i = u22.z;
        if (obtainAttributes.hasValue(i)) {
            D(obtainAttributes.getResourceId(i, 0));
            E(r.d(new bj1(context), s()));
        }
        this.p = obtainAttributes.getText(u22.y);
        qu2 qu2Var = qu2.a;
        obtainAttributes.recycle();
    }

    public final void C(int i, qi1 qi1Var) {
        v11.e(qi1Var, "action");
        if (H()) {
            if (i == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.q.o(i, qi1Var);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public final void D(int i) {
        this.n.u(i);
    }

    public final void F(zk1 zk1Var) {
        this.o = zk1Var;
    }

    public final void G(String str) {
        this.n.w(str);
    }

    public boolean H() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r9 == 0) goto Lce
            boolean r2 = r9 instanceof defpackage.sk1
            if (r2 != 0) goto Ld
            goto Lce
        Ld:
            java.util.List r2 = r8.p()
            sk1 r9 = (defpackage.sk1) r9
            java.util.List r3 = r9.p()
            boolean r2 = defpackage.v11.a(r2, r3)
            ug2 r3 = r8.q
            int r3 = r3.r()
            ug2 r4 = r9.q
            int r4 = r4.r()
            if (r3 != r4) goto L5c
            ug2 r3 = r8.q
            o11 r3 = defpackage.wg2.a(r3)
            vb2 r3 = defpackage.wb2.b(r3)
            java.util.Iterator r3 = r3.iterator()
        L37:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            ug2 r5 = r8.q
            java.lang.Object r5 = r5.g(r4)
            ug2 r6 = r9.q
            java.lang.Object r4 = r6.g(r4)
            boolean r4 = defpackage.v11.a(r5, r4)
            if (r4 != 0) goto L37
            goto L5c
        L5a:
            r3 = 1
            goto L5d
        L5c:
            r3 = 0
        L5d:
            java.util.Map r4 = r8.o()
            int r4 = r4.size()
            java.util.Map r5 = r9.o()
            int r5 = r5.size()
            if (r4 != r5) goto Lae
            java.util.Map r4 = r8.o()
            vb2 r4 = defpackage.dc1.q(r4)
            java.util.Iterator r4 = r4.iterator()
        L7b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lac
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map r6 = r9.o()
            java.lang.Object r7 = r5.getKey()
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto Lae
            java.util.Map r6 = r9.o()
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r6 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = defpackage.v11.a(r6, r5)
            if (r5 == 0) goto Lae
            goto L7b
        Lac:
            r4 = 1
            goto Laf
        Lae:
            r4 = 0
        Laf:
            int r5 = r8.s()
            int r6 = r9.s()
            if (r5 != r6) goto Lce
            java.lang.String r5 = r8.w()
            java.lang.String r9 = r9.w()
            boolean r9 = defpackage.v11.a(r5, r9)
            if (r9 == 0) goto Lce
            if (r2 == 0) goto Lce
            if (r3 == 0) goto Lce
            if (r4 == 0) goto Lce
            return r0
        Lce:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk1.equals(java.lang.Object):boolean");
    }

    public final void f(String str, ri1 ri1Var) {
        v11.e(str, "argumentName");
        v11.e(ri1Var, "argument");
        this.n.g(str, ri1Var);
    }

    public final void h(mk1 mk1Var) {
        v11.e(mk1Var, "navDeepLink");
        this.n.i(mk1Var);
    }

    public int hashCode() {
        int s2 = s() * 31;
        String w = w();
        int hashCode = s2 + (w != null ? w.hashCode() : 0);
        for (mk1 mk1Var : p()) {
            int i = hashCode * 31;
            String G = mk1Var.G();
            int hashCode2 = (i + (G != null ? G.hashCode() : 0)) * 31;
            String p = mk1Var.p();
            int hashCode3 = (hashCode2 + (p != null ? p.hashCode() : 0)) * 31;
            String B = mk1Var.B();
            hashCode = hashCode3 + (B != null ? B.hashCode() : 0);
        }
        Iterator b2 = wg2.b(this.q);
        while (b2.hasNext()) {
            qi1 qi1Var = (qi1) b2.next();
            int b3 = ((hashCode * 31) + qi1Var.b()) * 31;
            jl1 c = qi1Var.c();
            hashCode = b3 + (c != null ? c.hashCode() : 0);
            Bundle a2 = qi1Var.a();
            if (a2 != null) {
                hashCode = (hashCode * 31) + l82.d(l82.a(a2));
            }
        }
        for (String str : o().keySet()) {
            int hashCode4 = ((hashCode * 31) + str.hashCode()) * 31;
            Object obj = o().get(str);
            hashCode = hashCode4 + (obj != null ? obj.hashCode() : 0);
        }
        return hashCode;
    }

    public final Bundle i(Bundle bundle) {
        return this.n.j(bundle);
    }

    public final int[] k(sk1 sk1Var) {
        y7 y7Var = new y7();
        sk1 sk1Var2 = this;
        while (true) {
            v11.b(sk1Var2);
            zk1 zk1Var = sk1Var2.o;
            if ((sk1Var != null ? sk1Var.o : null) != null) {
                zk1 zk1Var2 = sk1Var.o;
                v11.b(zk1Var2);
                if (zk1Var2.K(sk1Var2.s()) == sk1Var2) {
                    y7Var.addFirst(sk1Var2);
                    break;
                }
            }
            if (zk1Var == null || zk1Var.R() != sk1Var2.s()) {
                y7Var.addFirst(sk1Var2);
            }
            if (v11.a(zk1Var, sk1Var) || zk1Var == null) {
                break;
            }
            sk1Var2 = zk1Var;
        }
        List o0 = j10.o0(y7Var);
        ArrayList arrayList = new ArrayList(j10.q(o0, 10));
        Iterator it = o0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((sk1) it.next()).s()));
        }
        return j10.n0(arrayList);
    }

    public final qi1 m(int i) {
        qi1 qi1Var = this.q.j() ? null : (qi1) this.q.g(i);
        if (qi1Var != null) {
            return qi1Var;
        }
        zk1 zk1Var = this.o;
        if (zk1Var != null) {
            return zk1Var.m(i);
        }
        return null;
    }

    public final Map o() {
        return dc1.o(this.n.k());
    }

    public String r() {
        String t = t();
        return t == null ? String.valueOf(s()) : t;
    }

    public final int s() {
        return this.n.m();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        if (t() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(s()));
        } else {
            sb.append(t());
        }
        sb.append(")");
        String w = w();
        if (w != null && !yi2.O(w)) {
            sb.append(" route=");
            sb.append(w());
        }
        if (this.p != null) {
            sb.append(" label=");
            sb.append(this.p);
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    public final String u() {
        return this.m;
    }

    public final zk1 v() {
        return this.o;
    }

    public final String w() {
        return this.n.o();
    }

    public final boolean y(String str, Bundle bundle) {
        v11.e(str, "route");
        return this.n.r(str, bundle);
    }

    public b z(qk1 qk1Var) {
        v11.e(qk1Var, "navDeepLinkRequest");
        return this.n.s(qk1Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sk1(fm1 fm1Var) {
        this(hm1.b.a(fm1Var.getClass()));
        v11.e(fm1Var, "navigator");
    }
}
