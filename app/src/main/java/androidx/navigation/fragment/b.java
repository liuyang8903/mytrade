package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import androidx.navigation.fragment.b;
import defpackage.ar1;
import defpackage.b51;
import defpackage.b83;
import defpackage.cp1;
import defpackage.cw0;
import defpackage.dy1;
import defpackage.f53;
import defpackage.hi;
import defpackage.i12;
import defpackage.j20;
import defpackage.k61;
import defpackage.kd2;
import defpackage.la0;
import defpackage.lb3;
import defpackage.lv0;
import defpackage.lw0;
import defpackage.mu0;
import defpackage.nb1;
import defpackage.nv0;
import defpackage.ob1;
import defpackage.ob2;
import defpackage.qc0;
import defpackage.rr1;
import defpackage.rs1;
import defpackage.us1;
import defpackage.xb3;
import defpackage.xm2;
import defpackage.zx1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@rs1.b("fragment")
/* loaded from: classes.dex */
public class b extends rs1 {
    private static final C0031b k = new C0031b(null);
    private final Context d;
    private final FragmentManager e;
    private final int f;
    private final Set g;
    private final List h;
    private final l i;
    private final nv0 j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends lb3 {
        public WeakReference b;

        @Override // defpackage.lb3
        protected void f() {
            super.f();
            lv0 lv0Var = (lv0) g().get();
            if (lv0Var != null) {
                lv0Var.invoke();
            }
        }

        public final WeakReference g() {
            WeakReference weakReference = this.b;
            if (weakReference != null) {
                return weakReference;
            }
            k61.r("completeTransition");
            return null;
        }

        public final void h(WeakReference weakReference) {
            k61.e(weakReference, "<set-?>");
            this.b = weakReference;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.navigation.fragment.b$b, reason: collision with other inner class name */
    private static final class C0031b {
        public /* synthetic */ C0031b(qc0 qc0Var) {
            this();
        }

        private C0031b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends ar1 {
        private String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(rs1 rs1Var) {
            super(rs1Var);
            k61.e(rs1Var, "fragmentNavigator");
        }

        @Override // defpackage.ar1
        public void C(Context context, AttributeSet attributeSet) {
            k61.e(context, "context");
            k61.e(attributeSet, "attrs");
            super.C(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, ob2.c);
            k61.d(obtainAttributes, "obtainAttributes(...)");
            String string = obtainAttributes.getString(ob2.d);
            if (string != null) {
                L(string);
            }
            b83 b83Var = b83.a;
            obtainAttributes.recycle();
        }

        public final String K() {
            String str = this.t;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            k61.c(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final c L(String str) {
            k61.e(str, "className");
            this.t = str;
            return this;
        }

        @Override // defpackage.ar1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof c) && super.equals(obj) && k61.a(this.t, ((c) obj).t);
        }

        @Override // defpackage.ar1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.t;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // defpackage.ar1
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.t;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            String sb2 = sb.toString();
            k61.d(sb2, "toString(...)");
            return sb2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e implements zx1, lw0 {
        private final /* synthetic */ nv0 m;

        e(nv0 nv0Var) {
            k61.e(nv0Var, "function");
            this.m = nv0Var;
        }

        @Override // defpackage.lw0
        public final cw0 b() {
            return this.m;
        }

        @Override // defpackage.zx1
        public final /* synthetic */ void d(Object obj) {
            this.m.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof zx1) && (obj instanceof lw0)) {
                return k61.a(b(), ((lw0) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public b(Context context, FragmentManager fragmentManager, int i) {
        k61.e(context, "context");
        k61.e(fragmentManager, "fragmentManager");
        this.d = context;
        this.e = fragmentManager;
        this.f = i;
        this.g = new LinkedHashSet();
        this.h = new ArrayList();
        this.i = new l() { // from class: du0
            @Override // androidx.lifecycle.l
            public final void b(ob1 ob1Var, i.a aVar) {
                b.J(b.this, ob1Var, aVar);
            }
        };
        this.j = new nv0() { // from class: eu0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                l K;
                K = b.K(b.this, (cp1) obj);
                return K;
            }
        };
    }

    static /* synthetic */ void A(b bVar, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        bVar.z(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(String str, i12 i12Var) {
        k61.e(i12Var, "it");
        return k61.a(i12Var.c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 C(cp1 cp1Var, us1 us1Var, b bVar, Fragment fragment) {
        for (cp1 cp1Var2 : (Iterable) us1Var.d().getValue()) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + cp1Var2 + " due to fragment " + fragment + " viewmodel being cleared");
            }
            us1Var.f(cp1Var2);
        }
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a D(la0 la0Var) {
        k61.e(la0Var, "$this$initializer");
        return new a();
    }

    private final void F(final cp1 cp1Var, final Fragment fragment) {
        fragment.u0().j(fragment, new e(new nv0() { // from class: hu0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 G;
                G = b.G(b.this, fragment, cp1Var, (ob1) obj);
                return G;
            }
        }));
        fragment.G().a(this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 G(b bVar, Fragment fragment, cp1 cp1Var, ob1 ob1Var) {
        List list = bVar.h;
        boolean z = false;
        if (!dy1.a(list) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (k61.a(((i12) it.next()).c(), fragment.q0())) {
                    z = true;
                    break;
                }
            }
        }
        if (ob1Var != null && !z) {
            i G = fragment.t0().G();
            if (G.b().e(i.b.o)) {
                G.a((nb1) bVar.j.invoke(cp1Var));
            }
        }
        return b83.a;
    }

    private final q I(cp1 cp1Var, rr1 rr1Var) {
        ar1 e2 = cp1Var.e();
        k61.c(e2, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle c2 = cp1Var.c();
        String K = ((c) e2).K();
        if (K.charAt(0) == '.') {
            K = this.d.getPackageName() + K;
        }
        Fragment a2 = this.e.t0().a(this.d.getClassLoader(), K);
        k61.d(a2, "instantiate(...)");
        a2.X1(c2);
        q n = this.e.n();
        k61.d(n, "beginTransaction(...)");
        int a3 = rr1Var != null ? rr1Var.a() : -1;
        int b = rr1Var != null ? rr1Var.b() : -1;
        int c3 = rr1Var != null ? rr1Var.c() : -1;
        int d2 = rr1Var != null ? rr1Var.d() : -1;
        if (a3 != -1 || b != -1 || c3 != -1 || d2 != -1) {
            if (a3 == -1) {
                a3 = 0;
            }
            if (b == -1) {
                b = 0;
            }
            if (c3 == -1) {
                c3 = 0;
            }
            n.p(a3, b, c3, d2 != -1 ? d2 : 0);
        }
        n.o(this.f, a2, cp1Var.g());
        n.q(a2);
        n.r(true);
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(b bVar, ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        if (aVar == i.a.ON_DESTROY) {
            Fragment fragment = (Fragment) ob1Var;
            Object obj = null;
            for (Object obj2 : (Iterable) bVar.d().d().getValue()) {
                if (k61.a(((cp1) obj2).g(), fragment.q0())) {
                    obj = obj2;
                }
            }
            cp1 cp1Var = (cp1) obj;
            if (cp1Var != null) {
                if (bVar.N(2)) {
                    Log.v("FragmentNavigator", "Marking transition complete for entry " + cp1Var + " due to fragment " + ob1Var + " lifecycle reaching DESTROYED");
                }
                bVar.d().f(cp1Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l K(final b bVar, final cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        return new l() { // from class: fu0
            @Override // androidx.lifecycle.l
            public final void b(ob1 ob1Var, i.a aVar) {
                b.L(b.this, cp1Var, ob1Var, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(b bVar, cp1 cp1Var, ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "owner");
        k61.e(aVar, "event");
        if (aVar == i.a.ON_RESUME && ((List) bVar.d().c().getValue()).contains(cp1Var)) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + cp1Var + " due to fragment " + ob1Var + " view lifecycle reaching RESUMED");
            }
            bVar.d().f(cp1Var);
        }
        if (aVar == i.a.ON_DESTROY) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + cp1Var + " due to fragment " + ob1Var + " view lifecycle reaching DESTROYED");
            }
            bVar.d().f(cp1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N(int i) {
        return Log.isLoggable("FragmentManager", i) || Log.isLoggable("FragmentNavigator", i);
    }

    private final void O(cp1 cp1Var, rr1 rr1Var, rs1.a aVar) {
        boolean isEmpty = ((List) d().c().getValue()).isEmpty();
        if (rr1Var != null && !isEmpty && rr1Var.l() && this.g.remove(cp1Var.g())) {
            this.e.f1(cp1Var.g());
            d().m(cp1Var);
            return;
        }
        q I = I(cp1Var, rr1Var);
        if (!isEmpty) {
            cp1 cp1Var2 = (cp1) j20.f0((List) d().c().getValue());
            if (cp1Var2 != null) {
                A(this, cp1Var2.g(), false, false, 6, null);
            }
            A(this, cp1Var.g(), false, false, 6, null);
            I.f(cp1Var.g());
        }
        I.g();
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + cp1Var);
        }
        d().m(cp1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(us1 us1Var, b bVar, FragmentManager fragmentManager, Fragment fragment) {
        Object obj;
        k61.e(fragmentManager, "<unused var>");
        k61.e(fragment, "fragment");
        List list = (List) us1Var.c().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (k61.a(((cp1) obj).g(), fragment.q0())) {
                    break;
                }
            }
        }
        cp1 cp1Var = (cp1) obj;
        if (bVar.N(2)) {
            Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + cp1Var + " to FragmentManager " + bVar.e);
        }
        if (cp1Var != null) {
            bVar.F(cp1Var, fragment);
            bVar.E(fragment, cp1Var, us1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(i12 i12Var) {
        k61.e(i12Var, "it");
        return (String) i12Var.c();
    }

    private final void z(final String str, boolean z, boolean z2) {
        if (z2) {
            j20.B(this.h, new nv0() { // from class: ju0
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    boolean B;
                    B = b.B(str, (i12) obj);
                    return Boolean.valueOf(B);
                }
            });
        }
        this.h.add(f53.a(str, Boolean.valueOf(z)));
    }

    public final void E(final Fragment fragment, final cp1 cp1Var, final us1 us1Var) {
        k61.e(fragment, "fragment");
        k61.e(cp1Var, "entry");
        k61.e(us1Var, "state");
        xb3 r = fragment.r();
        k61.d(r, "<get-viewModelStore>(...)");
        b51 b51Var = new b51();
        b51Var.a(kd2.b(a.class), new nv0() { // from class: ku0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b.a D;
                D = b.D((la0) obj);
                return D;
            }
        });
        ((a) new f0(r, b51Var.b(), la0.b.c).b(a.class)).h(new WeakReference(new lv0() { // from class: lu0
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 C;
                C = b.C(cp1.this, us1Var, this, fragment);
                return C;
            }
        }));
    }

    @Override // defpackage.rs1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this);
    }

    public final List M() {
        return this.h;
    }

    @Override // defpackage.rs1
    public void g(List list, rr1 rr1Var, rs1.a aVar) {
        k61.e(list, "entries");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O((cp1) it.next(), rr1Var, aVar);
        }
    }

    @Override // defpackage.rs1
    public void i(final us1 us1Var) {
        k61.e(us1Var, "state");
        super.i(us1Var);
        if (N(2)) {
            Log.v("FragmentNavigator", "onAttach");
        }
        this.e.i(new mu0() { // from class: gu0
            @Override // defpackage.mu0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                b.P(us1.this, this, fragmentManager, fragment);
            }
        });
        this.e.j(new d(us1Var, this));
    }

    @Override // defpackage.rs1
    public void j(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        q I = I(cp1Var, null);
        List list = (List) d().c().getValue();
        if (list.size() > 1) {
            cp1 cp1Var2 = (cp1) j20.W(list, j20.l(list) - 1);
            if (cp1Var2 != null) {
                A(this, cp1Var2.g(), false, false, 6, null);
            }
            A(this, cp1Var.g(), true, false, 4, null);
            this.e.X0(cp1Var.g(), 1);
            A(this, cp1Var.g(), false, false, 2, null);
            I.f(cp1Var.g());
        }
        I.g();
        d().g(cp1Var);
    }

    @Override // defpackage.rs1
    public void l(Bundle bundle) {
        k61.e(bundle, "savedState");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.g.clear();
            j20.w(this.g, stringArrayList);
        }
    }

    @Override // defpackage.rs1
    public Bundle m() {
        if (this.g.isEmpty()) {
            return null;
        }
        return hi.a(f53.a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.g)));
    }

    @Override // defpackage.rs1
    public void n(cp1 cp1Var, boolean z) {
        k61.e(cp1Var, "popUpTo");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) d().c().getValue();
        int indexOf = list.indexOf(cp1Var);
        List subList = list.subList(indexOf, list.size());
        cp1 cp1Var2 = (cp1) j20.T(list);
        cp1 cp1Var3 = (cp1) j20.W(list, indexOf - 1);
        if (cp1Var3 != null) {
            A(this, cp1Var3.g(), false, false, 6, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : subList) {
            cp1 cp1Var4 = (cp1) obj;
            if (xm2.j(xm2.t(j20.P(this.h), new nv0() { // from class: iu0
                @Override // defpackage.nv0
                public final Object invoke(Object obj2) {
                    String Q;
                    Q = b.Q((i12) obj2);
                    return Q;
                }
            }), cp1Var4.g()) || !k61.a(cp1Var4.g(), cp1Var2.g())) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            A(this, ((cp1) arrayList.get(i)).g(), true, false, 4, null);
        }
        if (z) {
            for (cp1 cp1Var5 : j20.k0(subList)) {
                if (k61.a(cp1Var5, cp1Var2)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + cp1Var5);
                } else {
                    this.e.k1(cp1Var5.g());
                    this.g.add(cp1Var5.g());
                }
            }
        } else {
            this.e.X0(cp1Var.g(), 1);
        }
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + cp1Var + " with savedState " + z);
        }
        d().j(cp1Var, z);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements FragmentManager.k {
        final /* synthetic */ us1 a;
        final /* synthetic */ b b;

        d(us1 us1Var, b bVar) {
            this.a = us1Var;
            this.b = bVar;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void a(Fragment fragment, boolean z) {
            Object obj;
            Object obj2;
            k61.e(fragment, "fragment");
            List i0 = j20.i0((Collection) this.a.c().getValue(), (Iterable) this.a.d().getValue());
            ListIterator listIterator = i0.listIterator(i0.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = listIterator.previous();
                    if (k61.a(((cp1) obj2).g(), fragment.q0())) {
                        break;
                    }
                }
            }
            cp1 cp1Var = (cp1) obj2;
            boolean z2 = z && this.b.M().isEmpty() && fragment.E0();
            Iterator it = this.b.M().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (k61.a(((i12) next).c(), fragment.q0())) {
                    obj = next;
                    break;
                }
            }
            i12 i12Var = (i12) obj;
            if (i12Var != null) {
                this.b.M().remove(i12Var);
            }
            if (!z2 && this.b.N(2)) {
                Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + cp1Var);
            }
            boolean z3 = i12Var != null && ((Boolean) i12Var.d()).booleanValue();
            if (!z && !z3 && cp1Var == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (cp1Var != null) {
                this.b.E(fragment, cp1Var, this.a);
                if (z2) {
                    if (this.b.N(2)) {
                        Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + cp1Var + " via system back");
                    }
                    this.a.j(cp1Var, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void b(Fragment fragment, boolean z) {
            Object obj;
            k61.e(fragment, "fragment");
            if (z) {
                List list = (List) this.a.c().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    } else {
                        obj = listIterator.previous();
                        if (k61.a(((cp1) obj).g(), fragment.q0())) {
                            break;
                        }
                    }
                }
                cp1 cp1Var = (cp1) obj;
                if (this.b.N(2)) {
                    Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + cp1Var);
                }
                if (cp1Var != null) {
                    this.a.k(cp1Var);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void onBackStackChanged() {
        }
    }
}
