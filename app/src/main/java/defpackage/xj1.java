package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.ak1;
import defpackage.fm1;
import defpackage.ij1;
import defpackage.sk1;
import defpackage.ui1;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xj1 {
    public static final a B = new a(null);
    private final ii1 A;
    private final ij1 a;
    private jr0 b;
    private zk1 c;
    private Bundle d;
    private Bundle[] e;
    private final y7 f;
    private final ji1 g;
    private final oh2 h;
    private final ji1 i;
    private final oh2 j;
    private final Map k;
    private final Map l;
    private final Map m;
    private final Map n;
    private p61 o;
    private ak1 p;
    private final List q;
    private i.b r;
    private final o61 s;
    private hm1 t;
    private final Map u;
    private lr0 v;
    private lr0 w;
    private final Map x;
    private int y;
    private final List z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public xj1(ij1 ij1Var, jr0 jr0Var) {
        v11.e(ij1Var, "navController");
        v11.e(jr0Var, "updateOnBackPressedCallbackEnabledCallback");
        this.a = ij1Var;
        this.b = jr0Var;
        this.f = new y7();
        ji1 a2 = qh2.a(j10.h());
        this.g = a2;
        this.h = bo0.b(a2);
        ji1 a3 = qh2.a(j10.h());
        this.i = a3;
        this.j = bo0.b(a3);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new ArrayList();
        this.r = i.b.n;
        this.s = new l() { // from class: oj1
            @Override // androidx.lifecycle.l
            public final void b(p61 p61Var, i.a aVar) {
                xj1.X(xj1.this, p61Var, aVar);
            }
        };
        this.t = new hm1();
        this.u = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.z = new ArrayList();
        this.A = te2.b(1, 0, jh.DROP_OLDEST, 2, null);
    }

    private final boolean A(final List list, final Bundle bundle, jl1 jl1Var, fm1.a aVar) {
        ui1 ui1Var;
        sk1 e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!(((ui1) obj).e() instanceof zk1)) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ui1 ui1Var2 = (ui1) obj2;
            List list2 = (List) j10.Z(arrayList);
            if (v11.a((list2 == null || (ui1Var = (ui1) j10.Y(list2)) == null || (e = ui1Var.e()) == null) ? null : e.u(), ui1Var2.e().u())) {
                list2.add(ui1Var2);
            } else {
                arrayList.add(j10.m(ui1Var2));
            }
        }
        final n32 n32Var = new n32();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            List list3 = (List) obj3;
            fm1 d = this.t.d(((ui1) j10.O(list3)).e().u());
            final o32 o32Var = new o32();
            e0(d, list3, jl1Var, aVar, new lr0() { // from class: nj1
                @Override // defpackage.lr0
                public final Object g(Object obj4) {
                    qu2 B2;
                    B2 = xj1.B(n32.this, list, o32Var, this, bundle, (ui1) obj4);
                    return B2;
                }
            });
        }
        return n32Var.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(String str, String str2) {
        return v11.a(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 B(n32 n32Var, List list, o32 o32Var, xj1 xj1Var, Bundle bundle, ui1 ui1Var) {
        List h;
        v11.e(ui1Var, "entry");
        n32Var.m = true;
        int indexOf = list.indexOf(ui1Var);
        if (indexOf != -1) {
            int i = indexOf + 1;
            h = list.subList(o32Var.m, i);
            o32Var.m = i;
        } else {
            h = j10.h();
        }
        xj1Var.m(ui1Var.e(), bundle, ui1Var, h);
        return qu2.a;
    }

    public static /* synthetic */ sk1 D(xj1 xj1Var, int i, sk1 sk1Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            sk1Var = null;
        }
        return xj1Var.C(i, sk1Var);
    }

    public static /* synthetic */ sk1 F(xj1 xj1Var, sk1 sk1Var, int i, boolean z, sk1 sk1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            sk1Var2 = null;
        }
        return xj1Var.E(sk1Var, i, z, sk1Var2);
    }

    private final List U(y7 y7Var) {
        sk1 M;
        ArrayList arrayList = new ArrayList();
        ui1 ui1Var = (ui1) this.f.r();
        if (ui1Var == null || (M = ui1Var.e()) == null) {
            M = M();
        }
        if (y7Var != null) {
            Iterator<E> it = y7Var.iterator();
            sk1 sk1Var = M;
            while (it.hasNext()) {
                zi1 zi1Var = (zi1) it.next();
                sk1 F = F(this, sk1Var, zi1Var.b(), true, null, 8, null);
                if (F == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + sk1.r.d(O(), zi1Var.b()) + " cannot be found from the current destination " + sk1Var).toString());
                }
                arrayList.add(zi1Var.d(O(), F, N(), this.p));
                sk1Var = F;
            }
        }
        return arrayList;
    }

    private final boolean V(sk1 sk1Var, Bundle bundle) {
        int i;
        sk1 e;
        ui1 K = K();
        y7 y7Var = this.f;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                i = -1;
                break;
            }
            if (((ui1) listIterator.previous()).e() == sk1Var) {
                i = listIterator.nextIndex();
                break;
            }
        }
        if (i == -1) {
            return false;
        }
        if (sk1Var instanceof zk1) {
            List r = wb2.r(wb2.o(zk1.u.b((zk1) sk1Var), new lr0() { // from class: mj1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    int W;
                    W = xj1.W((sk1) obj);
                    return Integer.valueOf(W);
                }
            }));
            if (this.f.size() - i != r.size()) {
                return false;
            }
            y7 y7Var2 = this.f;
            List subList = y7Var2.subList(i, y7Var2.size());
            ArrayList arrayList = new ArrayList(j10.q(subList, 10));
            Iterator it = subList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ui1) it.next()).e().s()));
            }
            if (!v11.a(arrayList, r)) {
                return false;
            }
        } else if (K == null || (e = K.e()) == null || sk1Var.s() != e.s()) {
            return false;
        }
        y7<ui1> y7Var3 = new y7();
        while (j10.j(this.f) >= i) {
            ui1 ui1Var = (ui1) j10.A(this.f);
            G0(ui1Var);
            y7Var3.addFirst(new ui1(ui1Var, ui1Var.e().i(bundle)));
        }
        for (ui1 ui1Var2 : y7Var3) {
            zk1 v = ui1Var2.e().v();
            if (v != null) {
                Y(ui1Var2, J(v.s()));
            }
            this.f.add(ui1Var2);
        }
        for (ui1 ui1Var3 : y7Var3) {
            this.t.d(ui1Var3.e().u()).j(ui1Var3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int W(sk1 sk1Var) {
        v11.e(sk1Var, "it");
        return sk1Var.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(xj1 xj1Var, p61 p61Var, i.a aVar) {
        v11.e(p61Var, "<unused var>");
        v11.e(aVar, "event");
        xj1Var.r = aVar.b();
        if (xj1Var.c != null) {
            Iterator it = j10.r0(xj1Var.f).iterator();
            while (it.hasNext()) {
                ((ui1) it.next()).o(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 a0(n32 n32Var, xj1 xj1Var, sk1 sk1Var, Bundle bundle, ui1 ui1Var) {
        v11.e(ui1Var, "it");
        n32Var.m = true;
        n(xj1Var, sk1Var, bundle, ui1Var, null, 8, null);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 g0(jr0 jr0Var) {
        jr0Var.b();
        return qu2.a;
    }

    private final void m(sk1 sk1Var, Bundle bundle, ui1 ui1Var, List list) {
        Bundle bundle2;
        y7<ui1> y7Var;
        sk1 sk1Var2;
        List list2;
        ui1 ui1Var2;
        zk1 zk1Var;
        Object obj;
        Object obj2;
        List list3 = list;
        sk1 e = ui1Var.e();
        if (!(e instanceof tn0)) {
            while (!this.f.isEmpty() && (((ui1) this.f.last()).e() instanceof tn0) && r0(this, ((ui1) this.f.last()).e().s(), true, false, 4, null)) {
            }
        }
        y7 y7Var2 = new y7();
        Object obj3 = null;
        if (sk1Var instanceof zk1) {
            sk1 sk1Var3 = e;
            while (true) {
                v11.b(sk1Var3);
                zk1 v = sk1Var3.v();
                if (v != null) {
                    ListIterator listIterator = list3.listIterator(list3.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj2 = listIterator.previous();
                            if (v11.a(((ui1) obj2).e(), v)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    ui1 ui1Var3 = (ui1) obj2;
                    if (ui1Var3 == null) {
                        bundle2 = bundle;
                        sk1Var2 = e;
                        ui1Var3 = ui1.a.b(ui1.v, O(), v, bundle2, N(), this.p, null, null, 96, null);
                    } else {
                        bundle2 = bundle;
                        sk1Var2 = e;
                    }
                    y7Var2.addFirst(ui1Var3);
                    if (this.f.isEmpty() || ((ui1) this.f.last()).e() != v) {
                        ui1Var2 = ui1Var;
                        list2 = list;
                        y7Var = y7Var2;
                    } else {
                        list2 = list;
                        y7Var = y7Var2;
                        ui1Var2 = ui1Var;
                        t0(this, (ui1) this.f.last(), false, null, 6, null);
                    }
                } else {
                    bundle2 = bundle;
                    y7Var = y7Var2;
                    sk1Var2 = e;
                    list2 = list3;
                    ui1Var2 = ui1Var;
                }
                if (v == null || v == sk1Var) {
                    break;
                }
                list3 = list2;
                sk1Var3 = v;
                y7Var2 = y7Var;
                e = sk1Var2;
            }
        } else {
            bundle2 = bundle;
            y7Var = y7Var2;
            sk1Var2 = e;
            list2 = list3;
            ui1Var2 = ui1Var;
        }
        sk1 e2 = y7Var.isEmpty() ? sk1Var2 : ((ui1) y7Var.first()).e();
        while (e2 != null && C(e2.s(), e2) != e2) {
            zk1 v2 = e2.v();
            if (v2 != null) {
                Bundle bundle3 = (bundle2 == null || !l82.v(l82.a(bundle2))) ? bundle2 : null;
                ListIterator listIterator2 = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        obj = listIterator2.previous();
                        if (v11.a(((ui1) obj).e(), v2)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                ui1 ui1Var4 = (ui1) obj;
                if (ui1Var4 == null) {
                    zk1Var = v2;
                    ui1Var4 = ui1.a.b(ui1.v, O(), zk1Var, v2.i(bundle3), N(), this.p, null, null, 96, null);
                } else {
                    zk1Var = v2;
                }
                y7Var.addFirst(ui1Var4);
            } else {
                zk1Var = v2;
            }
            e2 = zk1Var;
        }
        if (!y7Var.isEmpty()) {
            sk1Var2 = ((ui1) y7Var.first()).e();
        }
        while (!this.f.isEmpty() && (((ui1) this.f.last()).e() instanceof zk1)) {
            sk1 e3 = ((ui1) this.f.last()).e();
            v11.c(e3, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((zk1) e3).P().g(sk1Var2.s()) != null) {
                break;
            } else {
                t0(this, (ui1) this.f.last(), false, null, 6, null);
            }
        }
        ui1 ui1Var5 = (ui1) this.f.o();
        if (ui1Var5 == null) {
            ui1Var5 = (ui1) y7Var.o();
        }
        if (!v11.a(ui1Var5 != null ? ui1Var5.e() : null, this.c)) {
            ListIterator listIterator3 = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object previous = listIterator3.previous();
                sk1 e4 = ((ui1) previous).e();
                zk1 zk1Var2 = this.c;
                v11.b(zk1Var2);
                if (v11.a(e4, zk1Var2)) {
                    obj3 = previous;
                    break;
                }
            }
            ui1 ui1Var6 = (ui1) obj3;
            if (ui1Var6 == null) {
                ui1.a aVar = ui1.v;
                bj1 O = O();
                zk1 zk1Var3 = this.c;
                v11.b(zk1Var3);
                zk1 zk1Var4 = this.c;
                v11.b(zk1Var4);
                ui1Var6 = ui1.a.b(aVar, O, zk1Var3, zk1Var4.i(bundle2), N(), this.p, null, null, 96, null);
            }
            y7Var.addFirst(ui1Var6);
        }
        for (ui1 ui1Var7 : y7Var) {
            Object obj4 = this.u.get(this.t.d(ui1Var7.e().u()));
            if (obj4 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + sk1Var.u() + " should already be created").toString());
            }
            ((ij1.b) obj4).q(ui1Var7);
        }
        this.f.addAll(y7Var);
        this.f.add(ui1Var2);
        for (ui1 ui1Var8 : j10.d0(y7Var, ui1Var2)) {
            zk1 v3 = ui1Var8.e().v();
            if (v3 != null) {
                Y(ui1Var8, J(v3.s()));
            }
        }
    }

    static /* synthetic */ void n(xj1 xj1Var, sk1 sk1Var, Bundle bundle, ui1 ui1Var, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = j10.h();
        }
        xj1Var.m(sk1Var, bundle, ui1Var, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 q(kl1 kl1Var) {
        v11.e(kl1Var, "$this$navOptions");
        kl1Var.g(true);
        return qu2.a;
    }

    public static /* synthetic */ boolean r0(xj1 xj1Var, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return xj1Var.o0(i, z, z2);
    }

    public static /* synthetic */ void t0(xj1 xj1Var, ui1 ui1Var, boolean z, y7 y7Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            y7Var = new y7();
        }
        xj1Var.s0(ui1Var, z, y7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 u(n32 n32Var, n32 n32Var2, xj1 xj1Var, boolean z, y7 y7Var, ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        n32Var.m = true;
        n32Var2.m = true;
        xj1Var.s0(ui1Var, z, y7Var);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sk1 v(sk1 sk1Var) {
        v11.e(sk1Var, "destination");
        zk1 v = sk1Var.v();
        if (v == null || v.R() != sk1Var.s()) {
            return null;
        }
        return sk1Var.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(xj1 xj1Var, sk1 sk1Var) {
        v11.e(sk1Var, "destination");
        return !xj1Var.m.containsKey(Integer.valueOf(sk1Var.s()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sk1 x(sk1 sk1Var) {
        v11.e(sk1Var, "destination");
        zk1 v = sk1Var.v();
        if (v == null || v.R() != sk1Var.s()) {
            return null;
        }
        return sk1Var.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(xj1 xj1Var, sk1 sk1Var) {
        v11.e(sk1Var, "destination");
        return !xj1Var.m.containsKey(Integer.valueOf(sk1Var.s()));
    }

    private final boolean z0(int i, Bundle bundle, jl1 jl1Var, fm1.a aVar) {
        if (!this.m.containsKey(Integer.valueOf(i))) {
            return false;
        }
        final String str = (String) this.m.get(Integer.valueOf(i));
        j10.x(this.m.values(), new lr0() { // from class: wj1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                boolean A0;
                A0 = xj1.A0(str, (String) obj);
                return Boolean.valueOf(A0);
            }
        });
        return A(U((y7) qs2.c(this.n).remove(str)), bundle, jl1Var, aVar);
    }

    public final Bundle B0() {
        it1[] it1VarArr;
        Bundle bundle;
        it1[] it1VarArr2;
        it1[] it1VarArr3;
        it1[] it1VarArr4;
        it1[] it1VarArr5;
        ArrayList arrayList = new ArrayList();
        Map h = dc1.h();
        if (h.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList2 = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList2.add(ms2.a((String) entry.getKey(), entry.getValue()));
            }
            it1VarArr = (it1[]) arrayList2.toArray(new it1[0]);
        }
        Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.a(a2);
        for (Map.Entry entry2 : this.t.e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle m = ((fm1) entry2.getValue()).m();
            if (m != null) {
                arrayList.add(str);
                w82.n(w82.a(a2), str, m);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            Map h2 = dc1.h();
            if (h2.isEmpty()) {
                it1VarArr5 = new it1[0];
            } else {
                ArrayList arrayList3 = new ArrayList(h2.size());
                for (Map.Entry entry3 : h2.entrySet()) {
                    arrayList3.add(ms2.a((String) entry3.getKey(), entry3.getValue()));
                }
                it1VarArr5 = (it1[]) arrayList3.toArray(new it1[0]);
            }
            bundle = th.a((it1[]) Arrays.copyOf(it1VarArr5, it1VarArr5.length));
            Bundle a3 = w82.a(bundle);
            w82.r(w82.a(a2), "android-support-nav:controller:navigatorState:names", arrayList);
            w82.n(a3, "android-support-nav:controller:navigatorState", a2);
        }
        if (!this.f.isEmpty()) {
            if (bundle == null) {
                Map h3 = dc1.h();
                if (h3.isEmpty()) {
                    it1VarArr4 = new it1[0];
                } else {
                    ArrayList arrayList4 = new ArrayList(h3.size());
                    for (Map.Entry entry4 : h3.entrySet()) {
                        arrayList4.add(ms2.a((String) entry4.getKey(), entry4.getValue()));
                    }
                    it1VarArr4 = (it1[]) arrayList4.toArray(new it1[0]);
                }
                bundle = th.a((it1[]) Arrays.copyOf(it1VarArr4, it1VarArr4.length));
                w82.a(bundle);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<E> it = this.f.iterator();
            while (it.hasNext()) {
                arrayList5.add(new zi1((ui1) it.next()).f());
            }
            w82.o(w82.a(bundle), "android-support-nav:controller:backStack", arrayList5);
        }
        if (!this.m.isEmpty()) {
            if (bundle == null) {
                Map h4 = dc1.h();
                if (h4.isEmpty()) {
                    it1VarArr3 = new it1[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(h4.size());
                    for (Map.Entry entry5 : h4.entrySet()) {
                        arrayList6.add(ms2.a((String) entry5.getKey(), entry5.getValue()));
                    }
                    it1VarArr3 = (it1[]) arrayList6.toArray(new it1[0]);
                }
                bundle = th.a((it1[]) Arrays.copyOf(it1VarArr3, it1VarArr3.length));
                w82.a(bundle);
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
            Bundle a4 = w82.a(bundle);
            w82.h(a4, "android-support-nav:controller:backStackDestIds", iArr);
            w82.r(a4, "android-support-nav:controller:backStackIds", arrayList7);
        }
        if (!this.n.isEmpty()) {
            if (bundle == null) {
                Map h5 = dc1.h();
                if (h5.isEmpty()) {
                    it1VarArr2 = new it1[0];
                } else {
                    ArrayList arrayList8 = new ArrayList(h5.size());
                    for (Map.Entry entry7 : h5.entrySet()) {
                        arrayList8.add(ms2.a((String) entry7.getKey(), entry7.getValue()));
                    }
                    it1VarArr2 = (it1[]) arrayList8.toArray(new it1[0]);
                }
                bundle = th.a((it1[]) Arrays.copyOf(it1VarArr2, it1VarArr2.length));
                w82.a(bundle);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Map.Entry entry8 : this.n.entrySet()) {
                String str3 = (String) entry8.getKey();
                y7 y7Var = (y7) entry8.getValue();
                arrayList9.add(str3);
                ArrayList arrayList10 = new ArrayList();
                Iterator<E> it2 = y7Var.iterator();
                while (it2.hasNext()) {
                    arrayList10.add(((zi1) it2.next()).f());
                }
                w82.o(w82.a(bundle), "android-support-nav:controller:backStackStates:" + str3, arrayList10);
            }
            w82.r(w82.a(bundle), "android-support-nav:controller:backStackStates", arrayList9);
        }
        return bundle;
    }

    public final sk1 C(int i, sk1 sk1Var) {
        sk1 sk1Var2;
        zk1 zk1Var = this.c;
        if (zk1Var == null) {
            return null;
        }
        v11.b(zk1Var);
        if (zk1Var.s() == i) {
            if (sk1Var == null) {
                return this.c;
            }
            if (v11.a(this.c, sk1Var) && sk1Var.v() == null) {
                return this.c;
            }
        }
        ui1 ui1Var = (ui1) this.f.r();
        if (ui1Var == null || (sk1Var2 = ui1Var.e()) == null) {
            sk1Var2 = this.c;
            v11.b(sk1Var2);
        }
        return E(sk1Var2, i, false, sk1Var);
    }

    public final void C0(zk1 zk1Var) {
        v11.e(zk1Var, "graph");
        D0(zk1Var, null);
    }

    public final void D0(zk1 zk1Var, Bundle bundle) {
        xj1 xj1Var;
        v11.e(zk1Var, "graph");
        if (!this.f.isEmpty() && N() == i.b.m) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        int i = 0;
        if (!v11.a(this.c, zk1Var)) {
            zk1 zk1Var2 = this.c;
            if (zk1Var2 != null) {
                ArrayList arrayList = new ArrayList(this.m.keySet());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Integer num = (Integer) obj;
                    v11.b(num);
                    r(num.intValue());
                }
                xj1Var = this;
                r0(xj1Var, zk1Var2.s(), true, false, 4, null);
            } else {
                xj1Var = this;
            }
            xj1Var.c = zk1Var;
            f0(bundle);
            return;
        }
        int r = zk1Var.P().r();
        while (i < r) {
            sk1 sk1Var = (sk1) zk1Var.P().s(i);
            zk1 zk1Var3 = this.c;
            v11.b(zk1Var3);
            int n = zk1Var3.P().n(i);
            zk1 zk1Var4 = this.c;
            v11.b(zk1Var4);
            zk1Var4.P().q(n, sk1Var);
            i++;
        }
        for (ui1 ui1Var : this.f) {
            List<sk1> G = j10.G(wb2.r(sk1.r.e(ui1Var.e())));
            sk1 sk1Var2 = this.c;
            v11.b(sk1Var2);
            for (sk1 sk1Var3 : G) {
                if (!v11.a(sk1Var3, this.c) || !v11.a(sk1Var2, zk1Var)) {
                    if (sk1Var2 instanceof zk1) {
                        sk1Var2 = ((zk1) sk1Var2).K(sk1Var3.s());
                        v11.b(sk1Var2);
                    }
                }
            }
            ui1Var.s(sk1Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [sk1, zk1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, zk1] */
    public final sk1 E(sk1 sk1Var, int i, boolean z, sk1 sk1Var2) {
        v11.e(sk1Var, "destination");
        if (sk1Var.s() == i && (sk1Var2 == null || (v11.a(sk1Var, sk1Var2) && v11.a(sk1Var.v(), sk1Var2.v())))) {
            return sk1Var;
        }
        ?? r0 = sk1Var instanceof zk1 ? (zk1) sk1Var : 0;
        if (r0 == 0) {
            r0 = sk1Var.v();
            v11.b(r0);
        }
        return r0.O(i, r0, z, sk1Var2);
    }

    public final void E0(p61 p61Var) {
        i E;
        v11.e(p61Var, "owner");
        if (v11.a(p61Var, this.o)) {
            return;
        }
        p61 p61Var2 = this.o;
        if (p61Var2 != null && (E = p61Var2.E()) != null) {
            E.d(this.s);
        }
        this.o = p61Var;
        p61Var.E().a(this.s);
    }

    public final void F0(fy2 fy2Var) {
        v11.e(fy2Var, "viewModelStore");
        ak1 ak1Var = this.p;
        ak1.a aVar = ak1.o;
        if (v11.a(ak1Var, aVar.a(fy2Var))) {
            return;
        }
        if (!this.f.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.p = aVar.a(fy2Var);
    }

    public final String G(int[] iArr) {
        zk1 zk1Var;
        v11.e(iArr, "deepLink");
        zk1 zk1Var2 = this.c;
        int length = iArr.length;
        int i = 0;
        while (true) {
            sk1 sk1Var = null;
            if (i >= length) {
                return null;
            }
            int i2 = iArr[i];
            if (i == 0) {
                zk1 zk1Var3 = this.c;
                v11.b(zk1Var3);
                if (zk1Var3.s() == i2) {
                    sk1Var = this.c;
                }
            } else {
                v11.b(zk1Var2);
                sk1Var = zk1Var2.K(i2);
            }
            if (sk1Var == null) {
                return sk1.r.d(O(), i2);
            }
            if (i != iArr.length - 1 && (sk1Var instanceof zk1)) {
                while (true) {
                    zk1Var = (zk1) sk1Var;
                    v11.b(zk1Var);
                    if (!(zk1Var.K(zk1Var.R()) instanceof zk1)) {
                        break;
                    }
                    sk1Var = zk1Var.K(zk1Var.R());
                }
                zk1Var2 = zk1Var;
            }
            i++;
        }
    }

    public final ui1 G0(ui1 ui1Var) {
        v11.e(ui1Var, "child");
        ui1 ui1Var2 = (ui1) this.k.remove(ui1Var);
        if (ui1Var2 == null) {
            return null;
        }
        y8 y8Var = (y8) this.l.get(ui1Var2);
        Integer valueOf = y8Var != null ? Integer.valueOf(y8Var.a()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            ij1.b bVar = (ij1.b) this.u.get(this.t.d(ui1Var2.e().u()));
            if (bVar != null) {
                bVar.f(ui1Var2);
            }
            this.l.remove(ui1Var2);
        }
        return ui1Var2;
    }

    public final String H(Object obj) {
        v11.e(obj, "route");
        sk1 F = F(this, M(), d62.c(tc2.a(s32.b(obj.getClass()))), true, null, 8, null);
        if (F == null) {
            throw new IllegalArgumentException(("Destination with route " + s32.b(obj.getClass()).b() + " cannot be found in navigation graph " + this.c).toString());
        }
        Map o = F.o();
        LinkedHashMap linkedHashMap = new LinkedHashMap(dc1.e(o.size()));
        for (Map.Entry entry : o.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((ri1) entry.getValue()).a());
        }
        return d62.d(obj, linkedHashMap);
    }

    public final void H0() {
        y8 y8Var;
        oh2 d;
        Set set;
        List<ui1> r0 = j10.r0(this.f);
        if (r0.isEmpty()) {
            return;
        }
        List m = j10.m(((ui1) j10.Y(r0)).e());
        ArrayList arrayList = new ArrayList();
        if (j10.Y(m) instanceof tn0) {
            Iterator it = j10.e0(r0).iterator();
            while (it.hasNext()) {
                sk1 e = ((ui1) it.next()).e();
                arrayList.add(e);
                if (!(e instanceof tn0) && !(e instanceof zk1)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (ui1 ui1Var : j10.e0(r0)) {
            i.b k = ui1Var.k();
            sk1 e2 = ui1Var.e();
            sk1 sk1Var = (sk1) j10.Q(m);
            if (sk1Var != null && sk1Var.s() == e2.s()) {
                i.b bVar = i.b.q;
                if (k != bVar) {
                    ij1.b bVar2 = (ij1.b) this.u.get(P().d(ui1Var.e().u()));
                    if (v11.a((bVar2 == null || (d = bVar2.d()) == null || (set = (Set) d.getValue()) == null) ? null : Boolean.valueOf(set.contains(ui1Var)), Boolean.TRUE) || ((y8Var = (y8) this.l.get(ui1Var)) != null && y8Var.b() == 0)) {
                        hashMap.put(ui1Var, i.b.p);
                    } else {
                        hashMap.put(ui1Var, bVar);
                    }
                }
                sk1 sk1Var2 = (sk1) j10.Q(arrayList);
                if (sk1Var2 != null && sk1Var2.s() == e2.s()) {
                    j10.z(arrayList);
                }
                j10.z(m);
                zk1 v = e2.v();
                if (v != null) {
                    m.add(v);
                }
            } else if (arrayList.isEmpty() || e2.s() != ((sk1) j10.O(arrayList)).s()) {
                ui1Var.v(i.b.o);
            } else {
                sk1 sk1Var3 = (sk1) j10.z(arrayList);
                if (k == i.b.q) {
                    ui1Var.v(i.b.p);
                } else {
                    i.b bVar3 = i.b.p;
                    if (k != bVar3) {
                        hashMap.put(ui1Var, bVar3);
                    }
                }
                zk1 v2 = sk1Var3.v();
                if (v2 != null && !arrayList.contains(v2)) {
                    arrayList.add(v2);
                }
            }
        }
        for (ui1 ui1Var2 : r0) {
            i.b bVar4 = (i.b) hashMap.get(ui1Var2);
            if (bVar4 != null) {
                ui1Var2.v(bVar4);
            } else {
                ui1Var2.w();
            }
        }
    }

    public final y7 I() {
        return this.f;
    }

    public final ui1 J(int i) {
        Object obj;
        y7 y7Var = this.f;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((ui1) obj).e().s() == i) {
                break;
            }
        }
        ui1 ui1Var = (ui1) obj;
        if (ui1Var != null) {
            return ui1Var;
        }
        throw new IllegalArgumentException(("No destination with ID " + i + " is on the NavController's back stack. The current destination is " + L()).toString());
    }

    public final ui1 K() {
        return (ui1) this.f.r();
    }

    public final sk1 L() {
        ui1 K = K();
        if (K != null) {
            return K.e();
        }
        return null;
    }

    public final zk1 M() {
        zk1 zk1Var = this.c;
        if (zk1Var == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        v11.c(zk1Var, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return zk1Var;
    }

    public final i.b N() {
        return this.o == null ? i.b.o : this.r;
    }

    public final bj1 O() {
        return this.a.y();
    }

    public final hm1 P() {
        return this.t;
    }

    public final zk1 Q() {
        sk1 sk1Var;
        ui1 ui1Var = (ui1) this.f.r();
        if (ui1Var == null || (sk1Var = ui1Var.e()) == null) {
            sk1Var = this.c;
            v11.b(sk1Var);
        }
        zk1 zk1Var = sk1Var instanceof zk1 ? (zk1) sk1Var : null;
        if (zk1Var != null) {
            return zk1Var;
        }
        zk1 v = sk1Var.v();
        v11.b(v);
        return v;
    }

    public final oh2 R() {
        return this.j;
    }

    public final zk1 S() {
        return this.c;
    }

    public final hm1 T() {
        return this.t;
    }

    public final void Y(ui1 ui1Var, ui1 ui1Var2) {
        v11.e(ui1Var, "child");
        v11.e(ui1Var2, "parent");
        this.k.put(ui1Var, ui1Var2);
        if (this.l.get(ui1Var2) == null) {
            this.l.put(ui1Var2, new y8(0));
        }
        Object obj = this.l.get(ui1Var2);
        v11.b(obj);
        ((y8) obj).c();
    }

    public final void Z(ij1.b bVar, ui1 ui1Var, jr0 jr0Var) {
        ak1 ak1Var;
        v11.e(bVar, "state");
        v11.e(ui1Var, "entry");
        v11.e(jr0Var, "superCallback");
        boolean a2 = v11.a(this.x.get(ui1Var), Boolean.TRUE);
        jr0Var.b();
        this.x.remove(ui1Var);
        if (this.f.contains(ui1Var)) {
            if (bVar.e()) {
                return;
            }
            H0();
            this.g.l(j10.r0(this.f));
            this.i.l(u0());
            return;
        }
        G0(ui1Var);
        if (ui1Var.E().b().b(i.b.o)) {
            ui1Var.v(i.b.m);
        }
        y7 y7Var = this.f;
        if (!cq1.a(y7Var) || !y7Var.isEmpty()) {
            Iterator<E> it = y7Var.iterator();
            while (it.hasNext()) {
                if (v11.a(((ui1) it.next()).g(), ui1Var.g())) {
                    break;
                }
            }
        }
        if (!a2 && (ak1Var = this.p) != null) {
            ak1Var.m(ui1Var.g());
        }
        H0();
        this.i.l(u0());
    }

    public final void b0(qk1 qk1Var, jl1 jl1Var) {
        v11.e(qk1Var, "request");
        c0(qk1Var, jl1Var, null);
    }

    public final void c0(qk1 qk1Var, jl1 jl1Var, fm1.a aVar) {
        it1[] it1VarArr;
        v11.e(qk1Var, "request");
        if (this.c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + qk1Var + ". Navigation graph has not been set for NavController " + this.a + '.').toString());
        }
        zk1 Q = Q();
        sk1.b U = Q.U(qk1Var, true, true, Q);
        if (U == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + qk1Var + " cannot be found in the navigation graph " + this.c);
        }
        Bundle i = U.b().i(U.c());
        if (i == null) {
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
            i = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
            w82.a(i);
        }
        sk1 b = U.b();
        this.a.i0(qk1Var, i);
        d0(b, i, jl1Var, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0126 A[LOOP:1: B:20:0x0120->B:22:0x0126, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0(final defpackage.sk1 r18, android.os.Bundle r19, defpackage.jl1 r20, fm1.a r21) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj1.d0(sk1, android.os.Bundle, jl1, fm1$a):void");
    }

    public final void e0(fm1 fm1Var, List list, jl1 jl1Var, fm1.a aVar, lr0 lr0Var) {
        v11.e(fm1Var, "navigator");
        v11.e(list, "entries");
        v11.e(lr0Var, "handler");
        this.v = lr0Var;
        fm1Var.g(list, jl1Var, aVar);
        this.v = null;
    }

    public final void f0(Bundle bundle) {
        Bundle bundle2 = this.d;
        if (bundle2 != null) {
            Bundle a2 = l82.a(bundle2);
            if (l82.b(a2, "android-support-nav:controller:navigatorState:names")) {
                for (String str : l82.t(a2, "android-support-nav:controller:navigatorState:names")) {
                    fm1 d = this.t.d(str);
                    if (l82.b(a2, str)) {
                        d.l(l82.o(a2, str));
                    }
                }
            }
        }
        Bundle[] bundleArr = this.e;
        int i = 0;
        if (bundleArr != null) {
            for (Bundle bundle3 : bundleArr) {
                zi1 zi1Var = new zi1(bundle3);
                sk1 D = D(this, zi1Var.b(), null, 2, null);
                if (D == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + sk1.r.d(O(), zi1Var.b()) + " cannot be found from the current destination " + L());
                }
                ui1 d2 = zi1Var.d(O(), D, N(), this.p);
                fm1 d3 = this.t.d(D.u());
                Map map = this.u;
                Object obj = map.get(d3);
                if (obj == null) {
                    obj = this.a.m(d3);
                    map.put(d3, obj);
                }
                this.f.add(d2);
                ((ij1.b) obj).q(d2);
                zk1 v = d2.e().v();
                if (v != null) {
                    Y(d2, J(v.s()));
                }
            }
            this.b.b();
            this.e = null;
        }
        Collection values = this.t.e().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : values) {
            if (!((fm1) obj2).e()) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            fm1 fm1Var = (fm1) obj3;
            Map map2 = this.u;
            Object obj4 = map2.get(fm1Var);
            if (obj4 == null) {
                obj4 = this.a.m(fm1Var);
                map2.put(fm1Var, obj4);
            }
            fm1Var.i((ij1.b) obj4);
        }
        if (this.c == null || !this.f.isEmpty()) {
            t();
        } else {
            if (this.a.j()) {
                return;
            }
            zk1 zk1Var = this.c;
            v11.b(zk1Var);
            d0(zk1Var, bundle, null, null);
        }
    }

    public final void h0(ij1.b bVar, ui1 ui1Var, boolean z, final jr0 jr0Var) {
        v11.e(bVar, "state");
        v11.e(ui1Var, "popUpTo");
        v11.e(jr0Var, "superCallback");
        fm1 d = this.t.d(ui1Var.e().u());
        this.x.put(ui1Var, Boolean.valueOf(z));
        if (!v11.a(d, bVar.r())) {
            Object obj = this.u.get(d);
            v11.b(obj);
            ((ij1.b) obj).i(ui1Var, z);
        } else {
            lr0 lr0Var = this.w;
            if (lr0Var == null) {
                m0(ui1Var, new jr0() { // from class: vj1
                    @Override // defpackage.jr0
                    public final Object b() {
                        qu2 g0;
                        g0 = xj1.g0(jr0.this);
                        return g0;
                    }
                });
            } else {
                lr0Var.g(ui1Var);
                jr0Var.b();
            }
        }
    }

    public final boolean i0() {
        if (this.f.isEmpty()) {
            return false;
        }
        sk1 L = L();
        v11.b(L);
        return j0(L.s(), true);
    }

    public final boolean j0(int i, boolean z) {
        return k0(i, z, false);
    }

    public final boolean k0(int i, boolean z, boolean z2) {
        return o0(i, z, z2) && t();
    }

    public final boolean l0(String str, boolean z, boolean z2) {
        v11.e(str, "route");
        return q0(str, z, z2) && t();
    }

    public final void m0(ui1 ui1Var, jr0 jr0Var) {
        v11.e(ui1Var, "popUpTo");
        v11.e(jr0Var, "onComplete");
        int indexOf = this.f.indexOf(ui1Var);
        if (indexOf < 0) {
            t81.a.a("NavController", "Ignoring pop of " + ui1Var + " as it was not found on the current back stack");
            return;
        }
        int i = indexOf + 1;
        if (i != this.f.size()) {
            o0(((ui1) this.f.get(i)).e().s(), true, false);
        }
        t0(this, ui1Var, false, null, 6, null);
        jr0Var.b();
        this.b.b();
        t();
    }

    public final void n0(fm1 fm1Var, ui1 ui1Var, boolean z, lr0 lr0Var) {
        v11.e(fm1Var, "navigator");
        v11.e(ui1Var, "popUpTo");
        v11.e(lr0Var, "handler");
        this.w = lr0Var;
        fm1Var.n(ui1Var, z);
        this.w = null;
    }

    public final void o(ij1.c cVar) {
        v11.e(cVar, "listener");
        this.q.add(cVar);
        if (this.f.isEmpty()) {
            return;
        }
        ui1 ui1Var = (ui1) this.f.last();
        cVar.a(this.a, ui1Var.e(), ui1Var.c());
    }

    public final boolean o0(int i, boolean z, boolean z2) {
        sk1 sk1Var;
        if (this.f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = j10.e0(this.f).iterator();
        while (true) {
            if (!it.hasNext()) {
                sk1Var = null;
                break;
            }
            sk1Var = ((ui1) it.next()).e();
            fm1 d = this.t.d(sk1Var.u());
            if (z || sk1Var.s() != i) {
                arrayList.add(d);
            }
            if (sk1Var.s() == i) {
                break;
            }
        }
        if (sk1Var != null) {
            return z(arrayList, sk1Var, z, z2);
        }
        String d2 = sk1.r.d(O(), i);
        t81.a.a("NavController", "Ignoring popBackStack to destination " + d2 + " as it was not found on the current back stack");
        return false;
    }

    public final boolean p(int i) {
        return r(i) && t();
    }

    public final boolean p0(Object obj, boolean z, boolean z2) {
        v11.e(obj, "route");
        return q0(H(obj), z, z2);
    }

    public final boolean q0(String str, boolean z, boolean z2) {
        Object obj;
        v11.e(str, "route");
        if (this.f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        y7 y7Var = this.f;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            ui1 ui1Var = (ui1) obj;
            boolean y = ui1Var.e().y(str, ui1Var.c());
            if (z || !y) {
                arrayList.add(this.t.d(ui1Var.e().u()));
            }
            if (y) {
                break;
            }
        }
        ui1 ui1Var2 = (ui1) obj;
        sk1 e = ui1Var2 != null ? ui1Var2.e() : null;
        if (e != null) {
            return z(arrayList, e, z, z2);
        }
        t81.a.a("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    public final boolean r(int i) {
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            ((ij1.b) it.next()).n(true);
        }
        boolean z0 = z0(i, null, ll1.a(new lr0() { // from class: pj1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 q;
                q = xj1.q((kl1) obj);
                return q;
            }
        }), null);
        Iterator it2 = this.u.values().iterator();
        while (it2.hasNext()) {
            ((ij1.b) it2.next()).n(false);
        }
        return z0 && o0(i, true, false);
    }

    public final ui1 s(sk1 sk1Var, Bundle bundle) {
        v11.e(sk1Var, "destination");
        return ui1.a.b(ui1.v, O(), sk1Var, bundle, N(), this.p, null, null, 96, null);
    }

    public final void s0(ui1 ui1Var, boolean z, y7 y7Var) {
        ak1 ak1Var;
        oh2 d;
        Set set;
        v11.e(ui1Var, "popUpTo");
        v11.e(y7Var, "savedState");
        ui1 ui1Var2 = (ui1) this.f.last();
        if (!v11.a(ui1Var2, ui1Var)) {
            throw new IllegalStateException(("Attempted to pop " + ui1Var.e() + ", which is not the top of the back stack (" + ui1Var2.e() + ')').toString());
        }
        j10.A(this.f);
        ij1.b bVar = (ij1.b) this.u.get(P().d(ui1Var2.e().u()));
        boolean z2 = true;
        if ((bVar == null || (d = bVar.d()) == null || (set = (Set) d.getValue()) == null || !set.contains(ui1Var2)) && !this.l.containsKey(ui1Var2)) {
            z2 = false;
        }
        i.b b = ui1Var2.E().b();
        i.b bVar2 = i.b.o;
        if (b.b(bVar2)) {
            if (z) {
                ui1Var2.v(bVar2);
                y7Var.addFirst(new zi1(ui1Var2));
            }
            if (z2) {
                ui1Var2.v(bVar2);
            } else {
                ui1Var2.v(i.b.m);
                G0(ui1Var2);
            }
        }
        if (z || z2 || (ak1Var = this.p) == null) {
            return;
        }
        ak1Var.m(ui1Var2.g());
    }

    public final boolean t() {
        while (!this.f.isEmpty() && (((ui1) this.f.last()).e() instanceof zk1)) {
            t0(this, (ui1) this.f.last(), false, null, 6, null);
        }
        ui1 ui1Var = (ui1) this.f.r();
        if (ui1Var != null) {
            this.z.add(ui1Var);
        }
        this.y++;
        H0();
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            List<ui1> r0 = j10.r0(this.z);
            this.z.clear();
            for (ui1 ui1Var2 : r0) {
                Iterator it = j10.o0(this.q).iterator();
                while (it.hasNext()) {
                    ((ij1.c) it.next()).a(this.a, ui1Var2.e(), ui1Var2.c());
                }
                this.A.l(ui1Var2);
            }
            this.g.l(j10.r0(this.f));
            this.i.l(u0());
        }
        return ui1Var != null;
    }

    public final List u0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((ij1.b) it.next()).d().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                ui1 ui1Var = (ui1) obj;
                if (!arrayList.contains(ui1Var) && !ui1Var.k().b(i.b.p)) {
                    arrayList2.add(obj);
                }
            }
            j10.t(arrayList, arrayList2);
        }
        y7 y7Var = this.f;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : y7Var) {
            ui1 ui1Var2 = (ui1) obj2;
            if (!arrayList.contains(ui1Var2) && ui1Var2.k().b(i.b.p)) {
                arrayList3.add(obj2);
            }
        }
        j10.t(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((ui1) obj3).e() instanceof zk1)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final void v0(ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        if (!this.f.contains(ui1Var)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        ui1Var.v(i.b.p);
    }

    public final void w0(ij1.b bVar, ui1 ui1Var) {
        v11.e(bVar, "state");
        v11.e(ui1Var, "backStackEntry");
        fm1 d = this.t.d(ui1Var.e().u());
        if (!v11.a(d, bVar.r())) {
            Object obj = this.u.get(d);
            if (obj != null) {
                ((ij1.b) obj).l(ui1Var);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + ui1Var.e().u() + " should already be created").toString());
        }
        lr0 lr0Var = this.v;
        if (lr0Var != null) {
            lr0Var.g(ui1Var);
            bVar.q(ui1Var);
            return;
        }
        t81.a.a("NavController", "Ignoring add of destination " + ui1Var.e() + " outside of the call to navigate(). ");
    }

    public final void x0(ij1.c cVar) {
        v11.e(cVar, "listener");
        this.q.remove(cVar);
    }

    public final void y0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle a2 = l82.a(bundle);
        this.d = l82.b(a2, "android-support-nav:controller:navigatorState") ? l82.o(a2, "android-support-nav:controller:navigatorState") : null;
        int i = 0;
        this.e = l82.b(a2, "android-support-nav:controller:backStack") ? (Bundle[]) l82.p(a2, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.n.clear();
        if (l82.b(a2, "android-support-nav:controller:backStackDestIds") && l82.b(a2, "android-support-nav:controller:backStackIds")) {
            int[] k = l82.k(a2, "android-support-nav:controller:backStackDestIds");
            List t = l82.t(a2, "android-support-nav:controller:backStackIds");
            int length = k.length;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                this.m.put(Integer.valueOf(k[i]), !v11.a(t.get(i2), "") ? (String) t.get(i2) : null);
                i++;
                i2 = i3;
            }
        }
        if (l82.b(a2, "android-support-nav:controller:backStackStates")) {
            for (String str : l82.t(a2, "android-support-nav:controller:backStackStates")) {
                if (l82.b(a2, "android-support-nav:controller:backStackStates:" + str)) {
                    List p = l82.p(a2, "android-support-nav:controller:backStackStates:" + str);
                    Map map = this.n;
                    y7 y7Var = new y7(p.size());
                    Iterator it = p.iterator();
                    while (it.hasNext()) {
                        y7Var.add(new zi1((Bundle) it.next()));
                    }
                    map.put(str, y7Var);
                }
            }
        }
    }

    public final boolean z(List list, sk1 sk1Var, boolean z, boolean z2) {
        final xj1 xj1Var;
        final boolean z3;
        v11.e(list, "popOperations");
        v11.e(sk1Var, "foundDestination");
        final n32 n32Var = new n32();
        final y7 y7Var = new y7();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                xj1Var = this;
                z3 = z2;
                break;
            }
            fm1 fm1Var = (fm1) it.next();
            final n32 n32Var2 = new n32();
            xj1Var = this;
            z3 = z2;
            n0(fm1Var, (ui1) this.f.last(), z3, new lr0() { // from class: qj1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    qu2 u;
                    u = xj1.u(n32.this, n32Var, xj1Var, z3, y7Var, (ui1) obj);
                    return u;
                }
            });
            if (!n32Var2.m) {
                break;
            }
            z2 = z3;
        }
        if (z3) {
            if (!z) {
                for (sk1 sk1Var2 : wb2.q(wb2.d(sk1Var, new lr0() { // from class: rj1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        sk1 v;
                        v = xj1.v((sk1) obj);
                        return v;
                    }
                }), new lr0() { // from class: sj1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        boolean w;
                        w = xj1.w(xj1.this, (sk1) obj);
                        return Boolean.valueOf(w);
                    }
                })) {
                    Map map = xj1Var.m;
                    Integer valueOf = Integer.valueOf(sk1Var2.s());
                    zi1 zi1Var = (zi1) y7Var.o();
                    map.put(valueOf, zi1Var != null ? zi1Var.c() : null);
                }
            }
            if (!y7Var.isEmpty()) {
                zi1 zi1Var2 = (zi1) y7Var.first();
                Iterator it2 = wb2.q(wb2.d(D(this, zi1Var2.b(), null, 2, null), new lr0() { // from class: tj1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        sk1 x;
                        x = xj1.x((sk1) obj);
                        return x;
                    }
                }), new lr0() { // from class: uj1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        boolean y;
                        y = xj1.y(xj1.this, (sk1) obj);
                        return Boolean.valueOf(y);
                    }
                }).iterator();
                while (it2.hasNext()) {
                    xj1Var.m.put(Integer.valueOf(((sk1) it2.next()).s()), zi1Var2.c());
                }
                if (xj1Var.m.values().contains(zi1Var2.c())) {
                    xj1Var.n.put(zi1Var2.c(), y7Var);
                }
            }
        }
        xj1Var.b.b();
        return n32Var.m;
    }
}
