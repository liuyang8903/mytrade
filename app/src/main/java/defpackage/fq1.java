package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.ar1;
import defpackage.cp1;
import defpackage.iq1;
import defpackage.qp1;
import defpackage.rs1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fq1 {
    public static final a B = new a(null);
    private final lo1 A;
    private final qp1 a;
    private lv0 b;
    private hr1 c;
    private Bundle d;
    private Bundle[] e;
    private final v7 f;
    private final mo1 g;
    private final lt2 h;
    private final mo1 i;
    private final lt2 j;
    private final Map k;
    private final Map l;
    private final Map m;
    private final Map n;
    private ob1 o;
    private iq1 p;
    private final List q;
    private i.b r;
    private final nb1 s;
    private ts1 t;
    private final Map u;
    private nv0 v;
    private nv0 w;
    private final Map x;
    private int y;
    private final List z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public fq1(qp1 qp1Var, lv0 lv0Var) {
        k61.e(qp1Var, "navController");
        k61.e(lv0Var, "updateOnBackPressedCallbackEnabledCallback");
        this.a = qp1Var;
        this.b = lv0Var;
        this.f = new v7();
        mo1 a2 = nt2.a(j20.j());
        this.g = a2;
        this.h = tr0.b(a2);
        mo1 a3 = nt2.a(j20.j());
        this.i = a3;
        this.j = tr0.b(a3);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new ArrayList();
        this.r = i.b.n;
        this.s = new l() { // from class: wp1
            @Override // androidx.lifecycle.l
            public final void b(ob1 ob1Var, i.a aVar) {
                fq1.X(fq1.this, ob1Var, aVar);
            }
        };
        this.t = new ts1();
        this.u = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.z = new ArrayList();
        this.A = wp2.b(1, 0, th.n, 2, null);
    }

    private final boolean A(final List list, final Bundle bundle, rr1 rr1Var, rs1.a aVar) {
        cp1 cp1Var;
        ar1 e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!(((cp1) obj).e() instanceof hr1)) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            cp1 cp1Var2 = (cp1) obj2;
            List list2 = (List) j20.f0(arrayList);
            if (k61.a((list2 == null || (cp1Var = (cp1) j20.e0(list2)) == null || (e = cp1Var.e()) == null) ? null : e.t(), cp1Var2.e().t())) {
                list2.add(cp1Var2);
            } else {
                arrayList.add(j20.o(cp1Var2));
            }
        }
        final ed2 ed2Var = new ed2();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            List list3 = (List) obj3;
            rs1 d = this.t.d(((cp1) j20.T(list3)).e().t());
            final fd2 fd2Var = new fd2();
            e0(d, list3, rr1Var, aVar, new nv0() { // from class: vp1
                @Override // defpackage.nv0
                public final Object invoke(Object obj4) {
                    b83 B2;
                    B2 = fq1.B(ed2.this, list, fd2Var, this, bundle, (cp1) obj4);
                    return B2;
                }
            });
        }
        return ed2Var.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(String str, String str2) {
        return k61.a(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 B(ed2 ed2Var, List list, fd2 fd2Var, fq1 fq1Var, Bundle bundle, cp1 cp1Var) {
        List j;
        k61.e(cp1Var, "entry");
        ed2Var.m = true;
        int indexOf = list.indexOf(cp1Var);
        if (indexOf != -1) {
            int i = indexOf + 1;
            j = list.subList(fd2Var.m, i);
            fd2Var.m = i;
        } else {
            j = j20.j();
        }
        fq1Var.m(cp1Var.e(), bundle, cp1Var, j);
        return b83.a;
    }

    public static /* synthetic */ ar1 D(fq1 fq1Var, int i, ar1 ar1Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            ar1Var = null;
        }
        return fq1Var.C(i, ar1Var);
    }

    public static /* synthetic */ ar1 F(fq1 fq1Var, ar1 ar1Var, int i, boolean z, ar1 ar1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            ar1Var2 = null;
        }
        return fq1Var.E(ar1Var, i, z, ar1Var2);
    }

    private final List U(v7 v7Var) {
        ar1 M;
        ArrayList arrayList = new ArrayList();
        cp1 cp1Var = (cp1) this.f.p();
        if (cp1Var == null || (M = cp1Var.e()) == null) {
            M = M();
        }
        if (v7Var != null) {
            Iterator<E> it = v7Var.iterator();
            ar1 ar1Var = M;
            while (it.hasNext()) {
                hp1 hp1Var = (hp1) it.next();
                ar1 F = F(this, ar1Var, hp1Var.b(), true, null, 8, null);
                if (F == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + ar1.r.d(O(), hp1Var.b()) + " cannot be found from the current destination " + ar1Var).toString());
                }
                arrayList.add(hp1Var.d(O(), F, N(), this.p));
                ar1Var = F;
            }
        }
        return arrayList;
    }

    private final boolean V(ar1 ar1Var, Bundle bundle) {
        int i;
        ar1 e;
        cp1 K = K();
        v7 v7Var = this.f;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                i = -1;
                break;
            }
            if (((cp1) listIterator.previous()).e() == ar1Var) {
                i = listIterator.nextIndex();
                break;
            }
        }
        if (i == -1) {
            return false;
        }
        if (ar1Var instanceof hr1) {
            List w = xm2.w(xm2.t(hr1.u.b((hr1) ar1Var), new nv0() { // from class: up1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    int W;
                    W = fq1.W((ar1) obj);
                    return Integer.valueOf(W);
                }
            }));
            if (this.f.size() - i != w.size()) {
                return false;
            }
            v7 v7Var2 = this.f;
            List subList = v7Var2.subList(i, v7Var2.size());
            ArrayList arrayList = new ArrayList(j20.t(subList, 10));
            Iterator it = subList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((cp1) it.next()).e().r()));
            }
            if (!k61.a(arrayList, w)) {
                return false;
            }
        } else if (K == null || (e = K.e()) == null || ar1Var.r() != e.r()) {
            return false;
        }
        v7<cp1> v7Var3 = new v7();
        while (j20.l(this.f) >= i) {
            cp1 cp1Var = (cp1) j20.D(this.f);
            G0(cp1Var);
            v7Var3.addFirst(new cp1(cp1Var, cp1Var.e().h(bundle)));
        }
        for (cp1 cp1Var2 : v7Var3) {
            hr1 w2 = cp1Var2.e().w();
            if (w2 != null) {
                Y(cp1Var2, J(w2.r()));
            }
            this.f.add(cp1Var2);
        }
        for (cp1 cp1Var3 : v7Var3) {
            this.t.d(cp1Var3.e().t()).j(cp1Var3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int W(ar1 ar1Var) {
        k61.e(ar1Var, "it");
        return ar1Var.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(fq1 fq1Var, ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "<unused var>");
        k61.e(aVar, "event");
        fq1Var.r = aVar.e();
        if (fq1Var.c != null) {
            Iterator it = j20.y0(fq1Var.f).iterator();
            while (it.hasNext()) {
                ((cp1) it.next()).o(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 a0(ed2 ed2Var, fq1 fq1Var, ar1 ar1Var, Bundle bundle, cp1 cp1Var) {
        k61.e(cp1Var, "it");
        ed2Var.m = true;
        n(fq1Var, ar1Var, bundle, cp1Var, null, 8, null);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 g0(lv0 lv0Var) {
        lv0Var.invoke();
        return b83.a;
    }

    private final void m(ar1 ar1Var, Bundle bundle, cp1 cp1Var, List list) {
        Bundle bundle2;
        v7<cp1> v7Var;
        ar1 ar1Var2;
        List list2;
        cp1 cp1Var2;
        hr1 hr1Var;
        Object obj;
        Object obj2;
        List list3 = list;
        ar1 e = cp1Var.e();
        if (!(e instanceof lr0)) {
            while (!this.f.isEmpty() && (((cp1) this.f.last()).e() instanceof lr0) && r0(this, ((cp1) this.f.last()).e().r(), true, false, 4, null)) {
            }
        }
        v7 v7Var2 = new v7();
        Object obj3 = null;
        if (ar1Var instanceof hr1) {
            ar1 ar1Var3 = e;
            while (true) {
                k61.b(ar1Var3);
                hr1 w = ar1Var3.w();
                if (w != null) {
                    ListIterator listIterator = list3.listIterator(list3.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj2 = listIterator.previous();
                            if (k61.a(((cp1) obj2).e(), w)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    cp1 cp1Var3 = (cp1) obj2;
                    if (cp1Var3 == null) {
                        bundle2 = bundle;
                        ar1Var2 = e;
                        cp1Var3 = cp1.a.b(cp1.v, O(), w, bundle2, N(), this.p, null, null, 96, null);
                    } else {
                        bundle2 = bundle;
                        ar1Var2 = e;
                    }
                    v7Var2.addFirst(cp1Var3);
                    if (this.f.isEmpty() || ((cp1) this.f.last()).e() != w) {
                        cp1Var2 = cp1Var;
                        list2 = list;
                        v7Var = v7Var2;
                    } else {
                        list2 = list;
                        v7Var = v7Var2;
                        cp1Var2 = cp1Var;
                        t0(this, (cp1) this.f.last(), false, null, 6, null);
                    }
                } else {
                    bundle2 = bundle;
                    v7Var = v7Var2;
                    ar1Var2 = e;
                    list2 = list3;
                    cp1Var2 = cp1Var;
                }
                if (w == null || w == ar1Var) {
                    break;
                }
                list3 = list2;
                ar1Var3 = w;
                v7Var2 = v7Var;
                e = ar1Var2;
            }
        } else {
            bundle2 = bundle;
            v7Var = v7Var2;
            ar1Var2 = e;
            list2 = list3;
            cp1Var2 = cp1Var;
        }
        ar1 e2 = v7Var.isEmpty() ? ar1Var2 : ((cp1) v7Var.first()).e();
        while (e2 != null && C(e2.r(), e2) != e2) {
            hr1 w2 = e2.w();
            if (w2 != null) {
                Bundle bundle3 = (bundle2 == null || !bj2.v(bj2.a(bundle2))) ? bundle2 : null;
                ListIterator listIterator2 = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        obj = listIterator2.previous();
                        if (k61.a(((cp1) obj).e(), w2)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                cp1 cp1Var4 = (cp1) obj;
                if (cp1Var4 == null) {
                    hr1Var = w2;
                    cp1Var4 = cp1.a.b(cp1.v, O(), hr1Var, w2.h(bundle3), N(), this.p, null, null, 96, null);
                } else {
                    hr1Var = w2;
                }
                v7Var.addFirst(cp1Var4);
            } else {
                hr1Var = w2;
            }
            e2 = hr1Var;
        }
        if (!v7Var.isEmpty()) {
            ar1Var2 = ((cp1) v7Var.first()).e();
        }
        while (!this.f.isEmpty() && (((cp1) this.f.last()).e() instanceof hr1)) {
            ar1 e3 = ((cp1) this.f.last()).e();
            k61.c(e3, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((hr1) e3).Q().g(ar1Var2.r()) != null) {
                break;
            } else {
                t0(this, (cp1) this.f.last(), false, null, 6, null);
            }
        }
        cp1 cp1Var5 = (cp1) this.f.n();
        if (cp1Var5 == null) {
            cp1Var5 = (cp1) v7Var.n();
        }
        if (!k61.a(cp1Var5 != null ? cp1Var5.e() : null, this.c)) {
            ListIterator listIterator3 = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object previous = listIterator3.previous();
                ar1 e4 = ((cp1) previous).e();
                hr1 hr1Var2 = this.c;
                k61.b(hr1Var2);
                if (k61.a(e4, hr1Var2)) {
                    obj3 = previous;
                    break;
                }
            }
            cp1 cp1Var6 = (cp1) obj3;
            if (cp1Var6 == null) {
                cp1.a aVar = cp1.v;
                jp1 O = O();
                hr1 hr1Var3 = this.c;
                k61.b(hr1Var3);
                hr1 hr1Var4 = this.c;
                k61.b(hr1Var4);
                cp1Var6 = cp1.a.b(aVar, O, hr1Var3, hr1Var4.h(bundle2), N(), this.p, null, null, 96, null);
            }
            v7Var.addFirst(cp1Var6);
        }
        for (cp1 cp1Var7 : v7Var) {
            Object obj4 = this.u.get(this.t.d(cp1Var7.e().t()));
            if (obj4 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + ar1Var.t() + " should already be created").toString());
            }
            ((qp1.b) obj4).q(cp1Var7);
        }
        this.f.addAll(v7Var);
        this.f.add(cp1Var2);
        for (cp1 cp1Var8 : j20.j0(v7Var, cp1Var2)) {
            hr1 w3 = cp1Var8.e().w();
            if (w3 != null) {
                Y(cp1Var8, J(w3.r()));
            }
        }
    }

    static /* synthetic */ void n(fq1 fq1Var, ar1 ar1Var, Bundle bundle, cp1 cp1Var, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = j20.j();
        }
        fq1Var.m(ar1Var, bundle, cp1Var, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 q(sr1 sr1Var) {
        k61.e(sr1Var, "$this$navOptions");
        sr1Var.g(true);
        return b83.a;
    }

    public static /* synthetic */ boolean r0(fq1 fq1Var, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return fq1Var.o0(i, z, z2);
    }

    public static /* synthetic */ void t0(fq1 fq1Var, cp1 cp1Var, boolean z, v7 v7Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            v7Var = new v7();
        }
        fq1Var.s0(cp1Var, z, v7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 u(ed2 ed2Var, ed2 ed2Var2, fq1 fq1Var, boolean z, v7 v7Var, cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        ed2Var.m = true;
        ed2Var2.m = true;
        fq1Var.s0(cp1Var, z, v7Var);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ar1 v(ar1 ar1Var) {
        k61.e(ar1Var, "destination");
        hr1 w = ar1Var.w();
        if (w == null || w.S() != ar1Var.r()) {
            return null;
        }
        return ar1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(fq1 fq1Var, ar1 ar1Var) {
        k61.e(ar1Var, "destination");
        return !fq1Var.m.containsKey(Integer.valueOf(ar1Var.r()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ar1 x(ar1 ar1Var) {
        k61.e(ar1Var, "destination");
        hr1 w = ar1Var.w();
        if (w == null || w.S() != ar1Var.r()) {
            return null;
        }
        return ar1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(fq1 fq1Var, ar1 ar1Var) {
        k61.e(ar1Var, "destination");
        return !fq1Var.m.containsKey(Integer.valueOf(ar1Var.r()));
    }

    private final boolean z0(int i, Bundle bundle, rr1 rr1Var, rs1.a aVar) {
        if (!this.m.containsKey(Integer.valueOf(i))) {
            return false;
        }
        final String str = (String) this.m.get(Integer.valueOf(i));
        j20.A(this.m.values(), new nv0() { // from class: eq1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean A0;
                A0 = fq1.A0(str, (String) obj);
                return Boolean.valueOf(A0);
            }
        });
        return A(U((v7) j53.c(this.n).remove(str)), bundle, rr1Var, aVar);
    }

    public final Bundle B0() {
        i12[] i12VarArr;
        Bundle bundle;
        i12[] i12VarArr2;
        i12[] i12VarArr3;
        i12[] i12VarArr4;
        i12[] i12VarArr5;
        ArrayList arrayList = new ArrayList();
        Map h = lh1.h();
        if (h.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList2 = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList2.add(f53.a((String) entry.getKey(), entry.getValue()));
            }
            i12VarArr = (i12[]) arrayList2.toArray(new i12[0]);
        }
        Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.a(a2);
        for (Map.Entry entry2 : this.t.e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle m = ((rs1) entry2.getValue()).m();
            if (m != null) {
                arrayList.add(str);
                mj2.n(mj2.a(a2), str, m);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            Map h2 = lh1.h();
            if (h2.isEmpty()) {
                i12VarArr5 = new i12[0];
            } else {
                ArrayList arrayList3 = new ArrayList(h2.size());
                for (Map.Entry entry3 : h2.entrySet()) {
                    arrayList3.add(f53.a((String) entry3.getKey(), entry3.getValue()));
                }
                i12VarArr5 = (i12[]) arrayList3.toArray(new i12[0]);
            }
            bundle = hi.a((i12[]) Arrays.copyOf(i12VarArr5, i12VarArr5.length));
            Bundle a3 = mj2.a(bundle);
            mj2.r(mj2.a(a2), "android-support-nav:controller:navigatorState:names", arrayList);
            mj2.n(a3, "android-support-nav:controller:navigatorState", a2);
        }
        if (!this.f.isEmpty()) {
            if (bundle == null) {
                Map h3 = lh1.h();
                if (h3.isEmpty()) {
                    i12VarArr4 = new i12[0];
                } else {
                    ArrayList arrayList4 = new ArrayList(h3.size());
                    for (Map.Entry entry4 : h3.entrySet()) {
                        arrayList4.add(f53.a((String) entry4.getKey(), entry4.getValue()));
                    }
                    i12VarArr4 = (i12[]) arrayList4.toArray(new i12[0]);
                }
                bundle = hi.a((i12[]) Arrays.copyOf(i12VarArr4, i12VarArr4.length));
                mj2.a(bundle);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<E> it = this.f.iterator();
            while (it.hasNext()) {
                arrayList5.add(new hp1((cp1) it.next()).f());
            }
            mj2.o(mj2.a(bundle), "android-support-nav:controller:backStack", arrayList5);
        }
        if (!this.m.isEmpty()) {
            if (bundle == null) {
                Map h4 = lh1.h();
                if (h4.isEmpty()) {
                    i12VarArr3 = new i12[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(h4.size());
                    for (Map.Entry entry5 : h4.entrySet()) {
                        arrayList6.add(f53.a((String) entry5.getKey(), entry5.getValue()));
                    }
                    i12VarArr3 = (i12[]) arrayList6.toArray(new i12[0]);
                }
                bundle = hi.a((i12[]) Arrays.copyOf(i12VarArr3, i12VarArr3.length));
                mj2.a(bundle);
            }
            int[] iArr = new int[this.m.size()];
            ArrayList arrayList7 = new ArrayList();
            int i = 0;
            for (Map.Entry entry6 : this.m.entrySet()) {
                int intValue = ((Number) entry6.getKey()).intValue();
                String str2 = (String) entry6.getValue();
                int i2 = i + 1;
                iArr[i] = intValue;
                if (str2 == null) {
                    str2 = "";
                }
                arrayList7.add(str2);
                i = i2;
            }
            Bundle a4 = mj2.a(bundle);
            mj2.h(a4, "android-support-nav:controller:backStackDestIds", iArr);
            mj2.r(a4, "android-support-nav:controller:backStackIds", arrayList7);
        }
        if (!this.n.isEmpty()) {
            if (bundle == null) {
                Map h5 = lh1.h();
                if (h5.isEmpty()) {
                    i12VarArr2 = new i12[0];
                } else {
                    ArrayList arrayList8 = new ArrayList(h5.size());
                    for (Map.Entry entry7 : h5.entrySet()) {
                        arrayList8.add(f53.a((String) entry7.getKey(), entry7.getValue()));
                    }
                    i12VarArr2 = (i12[]) arrayList8.toArray(new i12[0]);
                }
                bundle = hi.a((i12[]) Arrays.copyOf(i12VarArr2, i12VarArr2.length));
                mj2.a(bundle);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Map.Entry entry8 : this.n.entrySet()) {
                String str3 = (String) entry8.getKey();
                v7 v7Var = (v7) entry8.getValue();
                arrayList9.add(str3);
                ArrayList arrayList10 = new ArrayList();
                Iterator<E> it2 = v7Var.iterator();
                while (it2.hasNext()) {
                    arrayList10.add(((hp1) it2.next()).f());
                }
                mj2.o(mj2.a(bundle), "android-support-nav:controller:backStackStates:" + str3, arrayList10);
            }
            mj2.r(mj2.a(bundle), "android-support-nav:controller:backStackStates", arrayList9);
        }
        return bundle;
    }

    public final ar1 C(int i, ar1 ar1Var) {
        ar1 ar1Var2;
        hr1 hr1Var = this.c;
        if (hr1Var == null) {
            return null;
        }
        k61.b(hr1Var);
        if (hr1Var.r() == i) {
            if (ar1Var == null) {
                return this.c;
            }
            if (k61.a(this.c, ar1Var) && ar1Var.w() == null) {
                return this.c;
            }
        }
        cp1 cp1Var = (cp1) this.f.p();
        if (cp1Var == null || (ar1Var2 = cp1Var.e()) == null) {
            ar1Var2 = this.c;
            k61.b(ar1Var2);
        }
        return E(ar1Var2, i, false, ar1Var);
    }

    public final void C0(hr1 hr1Var) {
        k61.e(hr1Var, "graph");
        D0(hr1Var, null);
    }

    public final void D0(hr1 hr1Var, Bundle bundle) {
        fq1 fq1Var;
        k61.e(hr1Var, "graph");
        if (!this.f.isEmpty() && N() == i.b.m) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        int i = 0;
        if (!k61.a(this.c, hr1Var)) {
            hr1 hr1Var2 = this.c;
            if (hr1Var2 != null) {
                ArrayList arrayList = new ArrayList(this.m.keySet());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Integer num = (Integer) obj;
                    k61.b(num);
                    r(num.intValue());
                }
                fq1Var = this;
                r0(fq1Var, hr1Var2.r(), true, false, 4, null);
            } else {
                fq1Var = this;
            }
            fq1Var.c = hr1Var;
            f0(bundle);
            return;
        }
        int s = hr1Var.Q().s();
        while (i < s) {
            ar1 ar1Var = (ar1) hr1Var.Q().t(i);
            hr1 hr1Var3 = this.c;
            k61.b(hr1Var3);
            int o = hr1Var3.Q().o(i);
            hr1 hr1Var4 = this.c;
            k61.b(hr1Var4);
            hr1Var4.Q().r(o, ar1Var);
            i++;
        }
        for (cp1 cp1Var : this.f) {
            List<ar1> K = j20.K(xm2.w(ar1.r.e(cp1Var.e())));
            ar1 ar1Var2 = this.c;
            k61.b(ar1Var2);
            for (ar1 ar1Var3 : K) {
                if (!k61.a(ar1Var3, this.c) || !k61.a(ar1Var2, hr1Var)) {
                    if (ar1Var2 instanceof hr1) {
                        ar1Var2 = ((hr1) ar1Var2).M(ar1Var3.r());
                        k61.b(ar1Var2);
                    }
                }
            }
            cp1Var.s(ar1Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [ar1, hr1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [hr1, java.lang.Object] */
    public final ar1 E(ar1 ar1Var, int i, boolean z, ar1 ar1Var2) {
        k61.e(ar1Var, "destination");
        if (ar1Var.r() == i && (ar1Var2 == null || (k61.a(ar1Var, ar1Var2) && k61.a(ar1Var.w(), ar1Var2.w())))) {
            return ar1Var;
        }
        ?? r0 = ar1Var instanceof hr1 ? (hr1) ar1Var : 0;
        if (r0 == 0) {
            r0 = ar1Var.w();
            k61.b(r0);
        }
        return r0.P(i, r0, z, ar1Var2);
    }

    public final void E0(ob1 ob1Var) {
        i G;
        k61.e(ob1Var, "owner");
        if (k61.a(ob1Var, this.o)) {
            return;
        }
        ob1 ob1Var2 = this.o;
        if (ob1Var2 != null && (G = ob1Var2.G()) != null) {
            G.d(this.s);
        }
        this.o = ob1Var;
        ob1Var.G().a(this.s);
    }

    public final void F0(xb3 xb3Var) {
        k61.e(xb3Var, "viewModelStore");
        iq1 iq1Var = this.p;
        iq1.a aVar = iq1.c;
        if (k61.a(iq1Var, aVar.a(xb3Var))) {
            return;
        }
        if (!this.f.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.p = aVar.a(xb3Var);
    }

    public final String G(int[] iArr) {
        hr1 hr1Var;
        k61.e(iArr, "deepLink");
        hr1 hr1Var2 = this.c;
        int length = iArr.length;
        int i = 0;
        while (true) {
            ar1 ar1Var = null;
            if (i >= length) {
                return null;
            }
            int i2 = iArr[i];
            if (i == 0) {
                hr1 hr1Var3 = this.c;
                k61.b(hr1Var3);
                if (hr1Var3.r() == i2) {
                    ar1Var = this.c;
                }
            } else {
                k61.b(hr1Var2);
                ar1Var = hr1Var2.M(i2);
            }
            if (ar1Var == null) {
                return ar1.r.d(O(), i2);
            }
            if (i != iArr.length - 1 && (ar1Var instanceof hr1)) {
                while (true) {
                    hr1Var = (hr1) ar1Var;
                    k61.b(hr1Var);
                    if (!(hr1Var.M(hr1Var.S()) instanceof hr1)) {
                        break;
                    }
                    ar1Var = hr1Var.M(hr1Var.S());
                }
                hr1Var2 = hr1Var;
            }
            i++;
        }
    }

    public final cp1 G0(cp1 cp1Var) {
        k61.e(cp1Var, "child");
        cp1 cp1Var2 = (cp1) this.k.remove(cp1Var);
        if (cp1Var2 == null) {
            return null;
        }
        w8 w8Var = (w8) this.l.get(cp1Var2);
        Integer valueOf = w8Var != null ? Integer.valueOf(w8Var.a()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            qp1.b bVar = (qp1.b) this.u.get(this.t.d(cp1Var2.e().t()));
            if (bVar != null) {
                bVar.f(cp1Var2);
            }
            this.l.remove(cp1Var2);
        }
        return cp1Var2;
    }

    public final String H(Object obj) {
        k61.e(obj, "route");
        ar1 F = F(this, M(), ig2.c(vn2.a(kd2.b(obj.getClass()))), true, null, 8, null);
        if (F == null) {
            throw new IllegalArgumentException(("Destination with route " + kd2.b(obj.getClass()).b() + " cannot be found in navigation graph " + this.c).toString());
        }
        Map n = F.n();
        LinkedHashMap linkedHashMap = new LinkedHashMap(lh1.e(n.size()));
        for (Map.Entry entry : n.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((zo1) entry.getValue()).a());
        }
        return ig2.d(obj, linkedHashMap);
    }

    public final void H0() {
        w8 w8Var;
        lt2 d;
        Set set;
        List<cp1> y0 = j20.y0(this.f);
        if (y0.isEmpty()) {
            return;
        }
        List o = j20.o(((cp1) j20.e0(y0)).e());
        ArrayList arrayList = new ArrayList();
        if (j20.e0(o) instanceof lr0) {
            Iterator it = j20.k0(y0).iterator();
            while (it.hasNext()) {
                ar1 e = ((cp1) it.next()).e();
                arrayList.add(e);
                if (!(e instanceof lr0) && !(e instanceof hr1)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (cp1 cp1Var : j20.k0(y0)) {
            i.b k = cp1Var.k();
            ar1 e2 = cp1Var.e();
            ar1 ar1Var = (ar1) j20.V(o);
            if (ar1Var != null && ar1Var.r() == e2.r()) {
                i.b bVar = i.b.q;
                if (k != bVar) {
                    qp1.b bVar2 = (qp1.b) this.u.get(P().d(cp1Var.e().t()));
                    if (k61.a((bVar2 == null || (d = bVar2.d()) == null || (set = (Set) d.getValue()) == null) ? null : Boolean.valueOf(set.contains(cp1Var)), Boolean.TRUE) || ((w8Var = (w8) this.l.get(cp1Var)) != null && w8Var.b() == 0)) {
                        hashMap.put(cp1Var, i.b.p);
                    } else {
                        hashMap.put(cp1Var, bVar);
                    }
                }
                ar1 ar1Var2 = (ar1) j20.V(arrayList);
                if (ar1Var2 != null && ar1Var2.r() == e2.r()) {
                    j20.C(arrayList);
                }
                j20.C(o);
                hr1 w = e2.w();
                if (w != null) {
                    o.add(w);
                }
            } else if (arrayList.isEmpty() || e2.r() != ((ar1) j20.T(arrayList)).r()) {
                cp1Var.v(i.b.o);
            } else {
                ar1 ar1Var3 = (ar1) j20.C(arrayList);
                if (k == i.b.q) {
                    cp1Var.v(i.b.p);
                } else {
                    i.b bVar3 = i.b.p;
                    if (k != bVar3) {
                        hashMap.put(cp1Var, bVar3);
                    }
                }
                hr1 w2 = ar1Var3.w();
                if (w2 != null && !arrayList.contains(w2)) {
                    arrayList.add(w2);
                }
            }
        }
        for (cp1 cp1Var2 : y0) {
            i.b bVar4 = (i.b) hashMap.get(cp1Var2);
            if (bVar4 != null) {
                cp1Var2.v(bVar4);
            } else {
                cp1Var2.w();
            }
        }
    }

    public final v7 I() {
        return this.f;
    }

    public final cp1 J(int i) {
        Object obj;
        v7 v7Var = this.f;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((cp1) obj).e().r() == i) {
                break;
            }
        }
        cp1 cp1Var = (cp1) obj;
        if (cp1Var != null) {
            return cp1Var;
        }
        throw new IllegalArgumentException(("No destination with ID " + i + " is on the NavController's back stack. The current destination is " + L()).toString());
    }

    public final cp1 K() {
        return (cp1) this.f.p();
    }

    public final ar1 L() {
        cp1 K = K();
        if (K != null) {
            return K.e();
        }
        return null;
    }

    public final hr1 M() {
        hr1 hr1Var = this.c;
        if (hr1Var == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        k61.c(hr1Var, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return hr1Var;
    }

    public final i.b N() {
        return this.o == null ? i.b.o : this.r;
    }

    public final jp1 O() {
        return this.a.y();
    }

    public final ts1 P() {
        return this.t;
    }

    public final hr1 Q() {
        ar1 ar1Var;
        cp1 cp1Var = (cp1) this.f.p();
        if (cp1Var == null || (ar1Var = cp1Var.e()) == null) {
            ar1Var = this.c;
            k61.b(ar1Var);
        }
        hr1 hr1Var = ar1Var instanceof hr1 ? (hr1) ar1Var : null;
        if (hr1Var != null) {
            return hr1Var;
        }
        hr1 w = ar1Var.w();
        k61.b(w);
        return w;
    }

    public final lt2 R() {
        return this.j;
    }

    public final hr1 S() {
        return this.c;
    }

    public final ts1 T() {
        return this.t;
    }

    public final void Y(cp1 cp1Var, cp1 cp1Var2) {
        k61.e(cp1Var, "child");
        k61.e(cp1Var2, "parent");
        this.k.put(cp1Var, cp1Var2);
        if (this.l.get(cp1Var2) == null) {
            this.l.put(cp1Var2, new w8(0));
        }
        Object obj = this.l.get(cp1Var2);
        k61.b(obj);
        ((w8) obj).c();
    }

    public final void Z(qp1.b bVar, cp1 cp1Var, lv0 lv0Var) {
        iq1 iq1Var;
        k61.e(bVar, "state");
        k61.e(cp1Var, "entry");
        k61.e(lv0Var, "superCallback");
        boolean a2 = k61.a(this.x.get(cp1Var), Boolean.TRUE);
        lv0Var.invoke();
        this.x.remove(cp1Var);
        if (this.f.contains(cp1Var)) {
            if (bVar.e()) {
                return;
            }
            H0();
            this.g.g(j20.y0(this.f));
            this.i.g(u0());
            return;
        }
        G0(cp1Var);
        if (cp1Var.G().b().e(i.b.o)) {
            cp1Var.v(i.b.m);
        }
        v7 v7Var = this.f;
        if (!dy1.a(v7Var) || !v7Var.isEmpty()) {
            Iterator<E> it = v7Var.iterator();
            while (it.hasNext()) {
                if (k61.a(((cp1) it.next()).g(), cp1Var.g())) {
                    break;
                }
            }
        }
        if (!a2 && (iq1Var = this.p) != null) {
            iq1Var.g(cp1Var.g());
        }
        H0();
        this.i.g(u0());
    }

    public final void b0(yq1 yq1Var, rr1 rr1Var) {
        k61.e(yq1Var, "request");
        c0(yq1Var, rr1Var, null);
    }

    public final void c0(yq1 yq1Var, rr1 rr1Var, rs1.a aVar) {
        i12[] i12VarArr;
        k61.e(yq1Var, "request");
        if (this.c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + yq1Var + ". Navigation graph has not been set for NavController " + this.a + '.').toString());
        }
        hr1 Q = Q();
        ar1.b V = Q.V(yq1Var, true, true, Q);
        if (V == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + yq1Var + " cannot be found in the navigation graph " + this.c);
        }
        Bundle h = V.e().h(V.f());
        if (h == null) {
            Map h2 = lh1.h();
            if (h2.isEmpty()) {
                i12VarArr = new i12[0];
            } else {
                ArrayList arrayList = new ArrayList(h2.size());
                for (Map.Entry entry : h2.entrySet()) {
                    arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
                }
                i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
            }
            h = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
            mj2.a(h);
        }
        ar1 e = V.e();
        this.a.i0(yq1Var, h);
        d0(e, h, rr1Var, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0126 A[LOOP:1: B:20:0x0120->B:22:0x0126, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0(final defpackage.ar1 r18, android.os.Bundle r19, defpackage.rr1 r20, rs1.a r21) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq1.d0(ar1, android.os.Bundle, rr1, rs1$a):void");
    }

    public final void e0(rs1 rs1Var, List list, rr1 rr1Var, rs1.a aVar, nv0 nv0Var) {
        k61.e(rs1Var, "navigator");
        k61.e(list, "entries");
        k61.e(nv0Var, "handler");
        this.v = nv0Var;
        rs1Var.g(list, rr1Var, aVar);
        this.v = null;
    }

    public final void f0(Bundle bundle) {
        Bundle bundle2 = this.d;
        if (bundle2 != null) {
            Bundle a2 = bj2.a(bundle2);
            if (bj2.b(a2, "android-support-nav:controller:navigatorState:names")) {
                for (String str : bj2.t(a2, "android-support-nav:controller:navigatorState:names")) {
                    rs1 d = this.t.d(str);
                    if (bj2.b(a2, str)) {
                        d.l(bj2.o(a2, str));
                    }
                }
            }
        }
        Bundle[] bundleArr = this.e;
        int i = 0;
        if (bundleArr != null) {
            for (Bundle bundle3 : bundleArr) {
                hp1 hp1Var = new hp1(bundle3);
                ar1 D = D(this, hp1Var.b(), null, 2, null);
                if (D == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + ar1.r.d(O(), hp1Var.b()) + " cannot be found from the current destination " + L());
                }
                cp1 d2 = hp1Var.d(O(), D, N(), this.p);
                rs1 d3 = this.t.d(D.t());
                Map map = this.u;
                Object obj = map.get(d3);
                if (obj == null) {
                    obj = this.a.m(d3);
                    map.put(d3, obj);
                }
                this.f.add(d2);
                ((qp1.b) obj).q(d2);
                hr1 w = d2.e().w();
                if (w != null) {
                    Y(d2, J(w.r()));
                }
            }
            this.b.invoke();
            this.e = null;
        }
        Collection values = this.t.e().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : values) {
            if (!((rs1) obj2).e()) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            rs1 rs1Var = (rs1) obj3;
            Map map2 = this.u;
            Object obj4 = map2.get(rs1Var);
            if (obj4 == null) {
                obj4 = this.a.m(rs1Var);
                map2.put(rs1Var, obj4);
            }
            rs1Var.i((qp1.b) obj4);
        }
        if (this.c == null || !this.f.isEmpty()) {
            t();
        } else {
            if (this.a.j()) {
                return;
            }
            hr1 hr1Var = this.c;
            k61.b(hr1Var);
            d0(hr1Var, bundle, null, null);
        }
    }

    public final void h0(qp1.b bVar, cp1 cp1Var, boolean z, final lv0 lv0Var) {
        k61.e(bVar, "state");
        k61.e(cp1Var, "popUpTo");
        k61.e(lv0Var, "superCallback");
        rs1 d = this.t.d(cp1Var.e().t());
        this.x.put(cp1Var, Boolean.valueOf(z));
        if (!k61.a(d, bVar.r())) {
            Object obj = this.u.get(d);
            k61.b(obj);
            ((qp1.b) obj).i(cp1Var, z);
        } else {
            nv0 nv0Var = this.w;
            if (nv0Var == null) {
                m0(cp1Var, new lv0() { // from class: dq1
                    @Override // defpackage.lv0
                    public final Object invoke() {
                        b83 g0;
                        g0 = fq1.g0(lv0.this);
                        return g0;
                    }
                });
            } else {
                nv0Var.invoke(cp1Var);
                lv0Var.invoke();
            }
        }
    }

    public final boolean i0() {
        if (this.f.isEmpty()) {
            return false;
        }
        ar1 L = L();
        k61.b(L);
        return j0(L.r(), true);
    }

    public final boolean j0(int i, boolean z) {
        return k0(i, z, false);
    }

    public final boolean k0(int i, boolean z, boolean z2) {
        return o0(i, z, z2) && t();
    }

    public final boolean l0(String str, boolean z, boolean z2) {
        k61.e(str, "route");
        return q0(str, z, z2) && t();
    }

    public final void m0(cp1 cp1Var, lv0 lv0Var) {
        k61.e(cp1Var, "popUpTo");
        k61.e(lv0Var, "onComplete");
        int indexOf = this.f.indexOf(cp1Var);
        if (indexOf < 0) {
            vd1.a.a("NavController", "Ignoring pop of " + cp1Var + " as it was not found on the current back stack");
            return;
        }
        int i = indexOf + 1;
        if (i != this.f.size()) {
            o0(((cp1) this.f.get(i)).e().r(), true, false);
        }
        t0(this, cp1Var, false, null, 6, null);
        lv0Var.invoke();
        this.b.invoke();
        t();
    }

    public final void n0(rs1 rs1Var, cp1 cp1Var, boolean z, nv0 nv0Var) {
        k61.e(rs1Var, "navigator");
        k61.e(cp1Var, "popUpTo");
        k61.e(nv0Var, "handler");
        this.w = nv0Var;
        rs1Var.n(cp1Var, z);
        this.w = null;
    }

    public final void o(qp1.c cVar) {
        k61.e(cVar, "listener");
        this.q.add(cVar);
        if (this.f.isEmpty()) {
            return;
        }
        cp1 cp1Var = (cp1) this.f.last();
        cVar.a(this.a, cp1Var.e(), cp1Var.c());
    }

    public final boolean o0(int i, boolean z, boolean z2) {
        ar1 ar1Var;
        if (this.f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = j20.k0(this.f).iterator();
        while (true) {
            if (!it.hasNext()) {
                ar1Var = null;
                break;
            }
            ar1Var = ((cp1) it.next()).e();
            rs1 d = this.t.d(ar1Var.t());
            if (z || ar1Var.r() != i) {
                arrayList.add(d);
            }
            if (ar1Var.r() == i) {
                break;
            }
        }
        if (ar1Var != null) {
            return z(arrayList, ar1Var, z, z2);
        }
        String d2 = ar1.r.d(O(), i);
        vd1.a.a("NavController", "Ignoring popBackStack to destination " + d2 + " as it was not found on the current back stack");
        return false;
    }

    public final boolean p(int i) {
        return r(i) && t();
    }

    public final boolean p0(Object obj, boolean z, boolean z2) {
        k61.e(obj, "route");
        return q0(H(obj), z, z2);
    }

    public final boolean q0(String str, boolean z, boolean z2) {
        Object obj;
        k61.e(str, "route");
        if (this.f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        v7 v7Var = this.f;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            cp1 cp1Var = (cp1) obj;
            boolean y = cp1Var.e().y(str, cp1Var.c());
            if (z || !y) {
                arrayList.add(this.t.d(cp1Var.e().t()));
            }
            if (y) {
                break;
            }
        }
        cp1 cp1Var2 = (cp1) obj;
        ar1 e = cp1Var2 != null ? cp1Var2.e() : null;
        if (e != null) {
            return z(arrayList, e, z, z2);
        }
        vd1.a.a("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    public final boolean r(int i) {
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            ((qp1.b) it.next()).n(true);
        }
        boolean z0 = z0(i, null, tr1.a(new nv0() { // from class: xp1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 q;
                q = fq1.q((sr1) obj);
                return q;
            }
        }), null);
        Iterator it2 = this.u.values().iterator();
        while (it2.hasNext()) {
            ((qp1.b) it2.next()).n(false);
        }
        return z0 && o0(i, true, false);
    }

    public final cp1 s(ar1 ar1Var, Bundle bundle) {
        k61.e(ar1Var, "destination");
        return cp1.a.b(cp1.v, O(), ar1Var, bundle, N(), this.p, null, null, 96, null);
    }

    public final void s0(cp1 cp1Var, boolean z, v7 v7Var) {
        iq1 iq1Var;
        lt2 d;
        Set set;
        k61.e(cp1Var, "popUpTo");
        k61.e(v7Var, "savedState");
        cp1 cp1Var2 = (cp1) this.f.last();
        if (!k61.a(cp1Var2, cp1Var)) {
            throw new IllegalStateException(("Attempted to pop " + cp1Var.e() + ", which is not the top of the back stack (" + cp1Var2.e() + ')').toString());
        }
        j20.D(this.f);
        qp1.b bVar = (qp1.b) this.u.get(P().d(cp1Var2.e().t()));
        boolean z2 = true;
        if ((bVar == null || (d = bVar.d()) == null || (set = (Set) d.getValue()) == null || !set.contains(cp1Var2)) && !this.l.containsKey(cp1Var2)) {
            z2 = false;
        }
        i.b b = cp1Var2.G().b();
        i.b bVar2 = i.b.o;
        if (b.e(bVar2)) {
            if (z) {
                cp1Var2.v(bVar2);
                v7Var.addFirst(new hp1(cp1Var2));
            }
            if (z2) {
                cp1Var2.v(bVar2);
            } else {
                cp1Var2.v(i.b.m);
                G0(cp1Var2);
            }
        }
        if (z || z2 || (iq1Var = this.p) == null) {
            return;
        }
        iq1Var.g(cp1Var2.g());
    }

    public final boolean t() {
        while (!this.f.isEmpty() && (((cp1) this.f.last()).e() instanceof hr1)) {
            t0(this, (cp1) this.f.last(), false, null, 6, null);
        }
        cp1 cp1Var = (cp1) this.f.p();
        if (cp1Var != null) {
            this.z.add(cp1Var);
        }
        this.y++;
        H0();
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            List<cp1> y0 = j20.y0(this.z);
            this.z.clear();
            for (cp1 cp1Var2 : y0) {
                Iterator it = j20.v0(this.q).iterator();
                while (it.hasNext()) {
                    ((qp1.c) it.next()).a(this.a, cp1Var2.e(), cp1Var2.c());
                }
                this.A.g(cp1Var2);
            }
            this.g.g(j20.y0(this.f));
            this.i.g(u0());
        }
        return cp1Var != null;
    }

    public final List u0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((qp1.b) it.next()).d().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                cp1 cp1Var = (cp1) obj;
                if (!arrayList.contains(cp1Var) && !cp1Var.k().e(i.b.p)) {
                    arrayList2.add(obj);
                }
            }
            j20.w(arrayList, arrayList2);
        }
        v7 v7Var = this.f;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : v7Var) {
            cp1 cp1Var2 = (cp1) obj2;
            if (!arrayList.contains(cp1Var2) && cp1Var2.k().e(i.b.p)) {
                arrayList3.add(obj2);
            }
        }
        j20.w(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((cp1) obj3).e() instanceof hr1)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final void v0(cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        if (!this.f.contains(cp1Var)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        cp1Var.v(i.b.p);
    }

    public final void w0(qp1.b bVar, cp1 cp1Var) {
        k61.e(bVar, "state");
        k61.e(cp1Var, "backStackEntry");
        rs1 d = this.t.d(cp1Var.e().t());
        if (!k61.a(d, bVar.r())) {
            Object obj = this.u.get(d);
            if (obj != null) {
                ((qp1.b) obj).l(cp1Var);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + cp1Var.e().t() + " should already be created").toString());
        }
        nv0 nv0Var = this.v;
        if (nv0Var != null) {
            nv0Var.invoke(cp1Var);
            bVar.q(cp1Var);
            return;
        }
        vd1.a.a("NavController", "Ignoring add of destination " + cp1Var.e() + " outside of the call to navigate(). ");
    }

    public final void x0(qp1.c cVar) {
        k61.e(cVar, "listener");
        this.q.remove(cVar);
    }

    public final void y0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle a2 = bj2.a(bundle);
        this.d = bj2.b(a2, "android-support-nav:controller:navigatorState") ? bj2.o(a2, "android-support-nav:controller:navigatorState") : null;
        int i = 0;
        this.e = bj2.b(a2, "android-support-nav:controller:backStack") ? (Bundle[]) bj2.p(a2, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.n.clear();
        if (bj2.b(a2, "android-support-nav:controller:backStackDestIds") && bj2.b(a2, "android-support-nav:controller:backStackIds")) {
            int[] k = bj2.k(a2, "android-support-nav:controller:backStackDestIds");
            List t = bj2.t(a2, "android-support-nav:controller:backStackIds");
            int length = k.length;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                this.m.put(Integer.valueOf(k[i]), !k61.a(t.get(i2), "") ? (String) t.get(i2) : null);
                i++;
                i2 = i3;
            }
        }
        if (bj2.b(a2, "android-support-nav:controller:backStackStates")) {
            for (String str : bj2.t(a2, "android-support-nav:controller:backStackStates")) {
                if (bj2.b(a2, "android-support-nav:controller:backStackStates:" + str)) {
                    List p = bj2.p(a2, "android-support-nav:controller:backStackStates:" + str);
                    Map map = this.n;
                    v7 v7Var = new v7(p.size());
                    Iterator it = p.iterator();
                    while (it.hasNext()) {
                        v7Var.add(new hp1((Bundle) it.next()));
                    }
                    map.put(str, v7Var);
                }
            }
        }
    }

    public final boolean z(List list, ar1 ar1Var, boolean z, boolean z2) {
        final fq1 fq1Var;
        final boolean z3;
        k61.e(list, "popOperations");
        k61.e(ar1Var, "foundDestination");
        final ed2 ed2Var = new ed2();
        final v7 v7Var = new v7();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                fq1Var = this;
                z3 = z2;
                break;
            }
            rs1 rs1Var = (rs1) it.next();
            final ed2 ed2Var2 = new ed2();
            fq1Var = this;
            z3 = z2;
            n0(rs1Var, (cp1) this.f.last(), z3, new nv0() { // from class: yp1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 u;
                    u = fq1.u(ed2.this, ed2Var, fq1Var, z3, v7Var, (cp1) obj);
                    return u;
                }
            });
            if (!ed2Var2.m) {
                break;
            }
            z2 = z3;
        }
        if (z3) {
            if (!z) {
                for (ar1 ar1Var2 : xm2.v(xm2.f(ar1Var, new nv0() { // from class: zp1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        ar1 v;
                        v = fq1.v((ar1) obj);
                        return v;
                    }
                }), new nv0() { // from class: aq1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        boolean w;
                        w = fq1.w(fq1.this, (ar1) obj);
                        return Boolean.valueOf(w);
                    }
                })) {
                    Map map = fq1Var.m;
                    Integer valueOf = Integer.valueOf(ar1Var2.r());
                    hp1 hp1Var = (hp1) v7Var.n();
                    map.put(valueOf, hp1Var != null ? hp1Var.c() : null);
                }
            }
            if (!v7Var.isEmpty()) {
                hp1 hp1Var2 = (hp1) v7Var.first();
                Iterator it2 = xm2.v(xm2.f(D(this, hp1Var2.b(), null, 2, null), new nv0() { // from class: bq1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        ar1 x;
                        x = fq1.x((ar1) obj);
                        return x;
                    }
                }), new nv0() { // from class: cq1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        boolean y;
                        y = fq1.y(fq1.this, (ar1) obj);
                        return Boolean.valueOf(y);
                    }
                }).iterator();
                while (it2.hasNext()) {
                    fq1Var.m.put(Integer.valueOf(((ar1) it2.next()).r()), hp1Var2.c());
                }
                if (fq1Var.m.values().contains(hp1Var2.c())) {
                    fq1Var.n.put(hp1Var2.c(), v7Var);
                }
            }
        }
        fq1Var.b.invoke();
        return ed2Var.m;
    }
}
