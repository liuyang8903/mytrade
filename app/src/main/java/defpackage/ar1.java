package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import defpackage.ar1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ar1 {
    public static final a r = new a(null);
    private static final Map s = new LinkedHashMap();
    private final String m;
    private final fr1 n;
    private hr1 o;
    private CharSequence p;
    private final cs2 q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ar1 b(ar1 ar1Var) {
            k61.e(ar1Var, "it");
            return ar1Var.w();
        }

        public final String c(String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        public final String d(jp1 jp1Var, int i) {
            k61.e(jp1Var, "context");
            return i <= 16777215 ? String.valueOf(i) : jp1Var.c(i);
        }

        public final um2 e(ar1 ar1Var) {
            k61.e(ar1Var, "<this>");
            return xm2.f(ar1Var, new nv0() { // from class: zq1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    ar1 b;
                    b = ar1.a.b((ar1) obj);
                    return b;
                }
            });
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Comparable {
        private final ar1 m;
        private final Bundle n;
        private final boolean o;
        private final int p;
        private final boolean q;
        private final int r;

        public b(ar1 ar1Var, Bundle bundle, boolean z, int i, boolean z2, int i2) {
            k61.e(ar1Var, "destination");
            this.m = ar1Var;
            this.n = bundle;
            this.o = z;
            this.p = i;
            this.q = z2;
            this.r = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            k61.e(bVar, "other");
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
                int x = bj2.x(bj2.a(bundle));
                Bundle bundle2 = bVar.n;
                k61.b(bundle2);
                int x2 = x - bj2.x(bj2.a(bundle2));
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

        public final ar1 e() {
            return this.m;
        }

        public final Bundle f() {
            return this.n;
        }

        public final boolean g(Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || (bundle2 = this.n) == null) {
                return false;
            }
            Set<String> keySet = bundle2.keySet();
            k61.d(keySet, "keySet(...)");
            for (String str : keySet) {
                Bundle a = bj2.a(bundle);
                k61.b(str);
                if (!bj2.b(a, str)) {
                    return false;
                }
                zo1 zo1Var = (zo1) this.m.n().get(str);
                ur1 a2 = zo1Var != null ? zo1Var.a() : null;
                Object a3 = a2 != null ? a2.a(this.n, str) : null;
                Object a4 = a2 != null ? a2.a(bundle, str) : null;
                if (a2 != null && !a2.j(a3, a4)) {
                    return false;
                }
            }
            return true;
        }
    }

    public ar1(String str) {
        k61.e(str, "navigatorName");
        this.m = str;
        this.n = new fr1(this);
        this.q = new cs2(0, 1, null);
    }

    private final void G(String str) {
        this.n.v(str);
    }

    public static /* synthetic */ int[] k(ar1 ar1Var, ar1 ar1Var2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i & 1) != 0) {
            ar1Var2 = null;
        }
        return ar1Var.i(ar1Var2);
    }

    private final List o() {
        return this.n.l();
    }

    private final String s() {
        return this.n.n();
    }

    public final b B(String str) {
        k61.e(str, "route");
        return this.n.t(str);
    }

    public void C(Context context, AttributeSet attributeSet) {
        k61.e(context, "context");
        k61.e(attributeSet, "attrs");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, ec2.x);
        k61.d(obtainAttributes, "obtainAttributes(...)");
        I(obtainAttributes.getString(ec2.A));
        int i = ec2.z;
        if (obtainAttributes.hasValue(i)) {
            F(obtainAttributes.getResourceId(i, 0));
            G(r.d(new jp1(context), r()));
        }
        this.p = obtainAttributes.getText(ec2.y);
        b83 b83Var = b83.a;
        obtainAttributes.recycle();
    }

    public final void D(int i, yo1 yo1Var) {
        k61.e(yo1Var, "action");
        if (J()) {
            if (i == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.q.p(i, yo1Var);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public final void F(int i) {
        this.n.u(i);
    }

    public final void H(hr1 hr1Var) {
        this.o = hr1Var;
    }

    public final void I(String str) {
        this.n.w(str);
    }

    public boolean J() {
        return true;
    }

    public final void a(String str, zo1 zo1Var) {
        k61.e(str, "argumentName");
        k61.e(zo1Var, "argument");
        this.n.g(str, zo1Var);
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
            boolean r2 = r9 instanceof defpackage.ar1
            if (r2 != 0) goto Ld
            goto Lce
        Ld:
            java.util.List r2 = r8.o()
            ar1 r9 = (defpackage.ar1) r9
            java.util.List r3 = r9.o()
            boolean r2 = defpackage.k61.a(r2, r3)
            cs2 r3 = r8.q
            int r3 = r3.s()
            cs2 r4 = r9.q
            int r4 = r4.s()
            if (r3 != r4) goto L5c
            cs2 r3 = r8.q
            z51 r3 = defpackage.es2.a(r3)
            um2 r3 = defpackage.xm2.d(r3)
            java.util.Iterator r3 = r3.iterator()
        L37:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            cs2 r5 = r8.q
            java.lang.Object r5 = r5.g(r4)
            cs2 r6 = r9.q
            java.lang.Object r4 = r6.g(r4)
            boolean r4 = defpackage.k61.a(r5, r4)
            if (r4 != 0) goto L37
            goto L5c
        L5a:
            r3 = r0
            goto L5d
        L5c:
            r3 = r1
        L5d:
            java.util.Map r4 = r8.n()
            int r4 = r4.size()
            java.util.Map r5 = r9.n()
            int r5 = r5.size()
            if (r4 != r5) goto Lae
            java.util.Map r4 = r8.n()
            um2 r4 = defpackage.lh1.s(r4)
            java.util.Iterator r4 = r4.iterator()
        L7b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lac
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map r6 = r9.n()
            java.lang.Object r7 = r5.getKey()
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto Lae
            java.util.Map r6 = r9.n()
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r6 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = defpackage.k61.a(r6, r5)
            if (r5 == 0) goto Lae
            goto L7b
        Lac:
            r4 = r0
            goto Laf
        Lae:
            r4 = r1
        Laf:
            int r5 = r8.r()
            int r6 = r9.r()
            if (r5 != r6) goto Lce
            java.lang.String r5 = r8.x()
            java.lang.String r9 = r9.x()
            boolean r9 = defpackage.k61.a(r5, r9)
            if (r9 == 0) goto Lce
            if (r2 == 0) goto Lce
            if (r3 == 0) goto Lce
            if (r4 == 0) goto Lce
            return r0
        Lce:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar1.equals(java.lang.Object):boolean");
    }

    public final void f(uq1 uq1Var) {
        k61.e(uq1Var, "navDeepLink");
        this.n.i(uq1Var);
    }

    public final Bundle h(Bundle bundle) {
        return this.n.j(bundle);
    }

    public int hashCode() {
        int r2 = r() * 31;
        String x = x();
        int hashCode = r2 + (x != null ? x.hashCode() : 0);
        for (uq1 uq1Var : o()) {
            int i = hashCode * 31;
            String G = uq1Var.G();
            int hashCode2 = (i + (G != null ? G.hashCode() : 0)) * 31;
            String p = uq1Var.p();
            int hashCode3 = (hashCode2 + (p != null ? p.hashCode() : 0)) * 31;
            String B = uq1Var.B();
            hashCode = hashCode3 + (B != null ? B.hashCode() : 0);
        }
        Iterator b2 = es2.b(this.q);
        while (b2.hasNext()) {
            yo1 yo1Var = (yo1) b2.next();
            int b3 = ((hashCode * 31) + yo1Var.b()) * 31;
            rr1 c = yo1Var.c();
            hashCode = b3 + (c != null ? c.hashCode() : 0);
            Bundle a2 = yo1Var.a();
            if (a2 != null) {
                hashCode = (hashCode * 31) + bj2.d(bj2.a(a2));
            }
        }
        for (String str : n().keySet()) {
            int hashCode4 = ((hashCode * 31) + str.hashCode()) * 31;
            Object obj = n().get(str);
            hashCode = hashCode4 + (obj != null ? obj.hashCode() : 0);
        }
        return hashCode;
    }

    public final int[] i(ar1 ar1Var) {
        v7 v7Var = new v7();
        ar1 ar1Var2 = this;
        while (true) {
            k61.b(ar1Var2);
            hr1 hr1Var = ar1Var2.o;
            if ((ar1Var != null ? ar1Var.o : null) != null) {
                hr1 hr1Var2 = ar1Var.o;
                k61.b(hr1Var2);
                if (hr1Var2.M(ar1Var2.r()) == ar1Var2) {
                    v7Var.addFirst(ar1Var2);
                    break;
                }
            }
            if (hr1Var == null || hr1Var.S() != ar1Var2.r()) {
                v7Var.addFirst(ar1Var2);
            }
            if (k61.a(hr1Var, ar1Var) || hr1Var == null) {
                break;
            }
            ar1Var2 = hr1Var;
        }
        List v0 = j20.v0(v7Var);
        ArrayList arrayList = new ArrayList(j20.t(v0, 10));
        Iterator it = v0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ar1) it.next()).r()));
        }
        return j20.u0(arrayList);
    }

    public final yo1 m(int i) {
        yo1 yo1Var = this.q.i() ? null : (yo1) this.q.g(i);
        if (yo1Var != null) {
            return yo1Var;
        }
        hr1 hr1Var = this.o;
        if (hr1Var != null) {
            return hr1Var.m(i);
        }
        return null;
    }

    public final Map n() {
        return lh1.q(this.n.k());
    }

    public String p() {
        String s2 = s();
        return s2 == null ? String.valueOf(r()) : s2;
    }

    public final int r() {
        return this.n.m();
    }

    public final String t() {
        return this.m;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        if (s() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(r()));
        } else {
            sb.append(s());
        }
        sb.append(")");
        String x = x();
        if (x != null && !vu2.W(x)) {
            sb.append(" route=");
            sb.append(x());
        }
        if (this.p != null) {
            sb.append(" label=");
            sb.append(this.p);
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    public final hr1 w() {
        return this.o;
    }

    public final String x() {
        return this.n.o();
    }

    public final boolean y(String str, Bundle bundle) {
        k61.e(str, "route");
        return this.n.r(str, bundle);
    }

    public b z(yq1 yq1Var) {
        k61.e(yq1Var, "navDeepLinkRequest");
        return this.n.s(yq1Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ar1(rs1 rs1Var) {
        this(ts1.b.a(rs1Var.getClass()));
        k61.e(rs1Var, "navigator");
    }
}
