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
import androidx.navigation.fragment.a;
import defpackage.as0;
import defpackage.cq1;
import defpackage.e22;
import defpackage.fm1;
import defpackage.fy2;
import defpackage.im1;
import defpackage.it1;
import defpackage.j10;
import defpackage.jl1;
import defpackage.jr0;
import defpackage.js0;
import defpackage.lr0;
import defpackage.ms2;
import defpackage.o61;
import defpackage.oq0;
import defpackage.p61;
import defpackage.q01;
import defpackage.qu2;
import defpackage.s32;
import defpackage.sa0;
import defpackage.sk1;
import defpackage.th;
import defpackage.tx2;
import defpackage.ui1;
import defpackage.v11;
import defpackage.wb2;
import defpackage.yp1;
import defpackage.z80;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@fm1.b("fragment")
/* loaded from: classes.dex */
public class a extends fm1 {
    private static final b k = new b(null);
    private final Context d;
    private final FragmentManager e;
    private final int f;
    private final Set g;
    private final List h;
    private final l i;
    private final lr0 j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.navigation.fragment.a$a, reason: collision with other inner class name */
    public static final class C0032a extends tx2 {
        public WeakReference n;

        @Override // defpackage.tx2
        protected void l() {
            super.l();
            jr0 jr0Var = (jr0) m().get();
            if (jr0Var != null) {
                jr0Var.b();
            }
        }

        public final WeakReference m() {
            WeakReference weakReference = this.n;
            if (weakReference != null) {
                return weakReference;
            }
            v11.r("completeTransition");
            return null;
        }

        public final void o(WeakReference weakReference) {
            v11.e(weakReference, "<set-?>");
            this.n = weakReference;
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
    public static class c extends sk1 {
        private String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(fm1 fm1Var) {
            super(fm1Var);
            v11.e(fm1Var, "fragmentNavigator");
        }

        @Override // defpackage.sk1
        public void B(Context context, AttributeSet attributeSet) {
            v11.e(context, "context");
            v11.e(attributeSet, "attrs");
            super.B(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, e22.c);
            v11.d(obtainAttributes, "obtainAttributes(...)");
            String string = obtainAttributes.getString(e22.d);
            if (string != null) {
                J(string);
            }
            qu2 qu2Var = qu2.a;
            obtainAttributes.recycle();
        }

        public final String I() {
            String str = this.t;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            v11.c(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final c J(String str) {
            v11.e(str, "className");
            this.t = str;
            return this;
        }

        @Override // defpackage.sk1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof c) && super.equals(obj) && v11.a(this.t, ((c) obj).t);
        }

        @Override // defpackage.sk1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.t;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // defpackage.sk1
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
            v11.d(sb2, "toString(...)");
            return sb2;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e implements yp1, js0 {
        private final /* synthetic */ lr0 m;

        e(lr0 lr0Var) {
            v11.e(lr0Var, "function");
            this.m = lr0Var;
        }

        @Override // defpackage.js0
        public final as0 b() {
            return this.m;
        }

        @Override // defpackage.yp1
        public final /* synthetic */ void d(Object obj) {
            this.m.g(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof yp1) && (obj instanceof js0)) {
                return v11.a(b(), ((js0) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public a(Context context, FragmentManager fragmentManager, int i) {
        v11.e(context, "context");
        v11.e(fragmentManager, "fragmentManager");
        this.d = context;
        this.e = fragmentManager;
        this.f = i;
        this.g = new LinkedHashSet();
        this.h = new ArrayList();
        this.i = new l() { // from class: fq0
            @Override // androidx.lifecycle.l
            public final void b(p61 p61Var, i.a aVar) {
                a.J(a.this, p61Var, aVar);
            }
        };
        this.j = new lr0() { // from class: gq0
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                l K;
                K = a.K(a.this, (ui1) obj);
                return K;
            }
        };
    }

    static /* synthetic */ void A(a aVar, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        aVar.z(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(String str, it1 it1Var) {
        v11.e(it1Var, "it");
        return v11.a(it1Var.c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 C(ui1 ui1Var, im1 im1Var, a aVar, Fragment fragment) {
        for (ui1 ui1Var2 : (Iterable) im1Var.d().getValue()) {
            if (aVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + ui1Var2 + " due to fragment " + fragment + " viewmodel being cleared");
            }
            im1Var.f(ui1Var2);
        }
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0032a D(z80 z80Var) {
        v11.e(z80Var, "$this$initializer");
        return new C0032a();
    }

    private final void F(final ui1 ui1Var, final Fragment fragment) {
        fragment.u0().j(fragment, new e(new lr0() { // from class: jq0
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 G;
                G = a.G(a.this, fragment, ui1Var, (p61) obj);
                return G;
            }
        }));
        fragment.E().a(this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 G(a aVar, Fragment fragment, ui1 ui1Var, p61 p61Var) {
        List list = aVar.h;
        boolean z = false;
        if (!cq1.a(list) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (v11.a(((it1) it.next()).c(), fragment.q0())) {
                    z = true;
                    break;
                }
            }
        }
        if (p61Var != null && !z) {
            i E = fragment.t0().E();
            if (E.b().b(i.b.o)) {
                E.a((o61) aVar.j.g(ui1Var));
            }
        }
        return qu2.a;
    }

    private final q I(ui1 ui1Var, jl1 jl1Var) {
        sk1 e2 = ui1Var.e();
        v11.c(e2, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle c2 = ui1Var.c();
        String I = ((c) e2).I();
        if (I.charAt(0) == '.') {
            I = this.d.getPackageName() + I;
        }
        Fragment a = this.e.t0().a(this.d.getClassLoader(), I);
        v11.d(a, "instantiate(...)");
        a.X1(c2);
        q n = this.e.n();
        v11.d(n, "beginTransaction(...)");
        int a2 = jl1Var != null ? jl1Var.a() : -1;
        int b2 = jl1Var != null ? jl1Var.b() : -1;
        int c3 = jl1Var != null ? jl1Var.c() : -1;
        int d2 = jl1Var != null ? jl1Var.d() : -1;
        if (a2 != -1 || b2 != -1 || c3 != -1 || d2 != -1) {
            if (a2 == -1) {
                a2 = 0;
            }
            if (b2 == -1) {
                b2 = 0;
            }
            if (c3 == -1) {
                c3 = 0;
            }
            n.p(a2, b2, c3, d2 != -1 ? d2 : 0);
        }
        n.o(this.f, a, ui1Var.g());
        n.q(a);
        n.r(true);
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(a aVar, p61 p61Var, i.a aVar2) {
        v11.e(p61Var, "source");
        v11.e(aVar2, "event");
        if (aVar2 == i.a.ON_DESTROY) {
            Fragment fragment = (Fragment) p61Var;
            Object obj = null;
            for (Object obj2 : (Iterable) aVar.d().d().getValue()) {
                if (v11.a(((ui1) obj2).g(), fragment.q0())) {
                    obj = obj2;
                }
            }
            ui1 ui1Var = (ui1) obj;
            if (ui1Var != null) {
                if (aVar.N(2)) {
                    Log.v("FragmentNavigator", "Marking transition complete for entry " + ui1Var + " due to fragment " + p61Var + " lifecycle reaching DESTROYED");
                }
                aVar.d().f(ui1Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l K(final a aVar, final ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        return new l() { // from class: hq0
            @Override // androidx.lifecycle.l
            public final void b(p61 p61Var, i.a aVar2) {
                a.L(a.this, ui1Var, p61Var, aVar2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(a aVar, ui1 ui1Var, p61 p61Var, i.a aVar2) {
        v11.e(p61Var, "owner");
        v11.e(aVar2, "event");
        if (aVar2 == i.a.ON_RESUME && ((List) aVar.d().c().getValue()).contains(ui1Var)) {
            if (aVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + ui1Var + " due to fragment " + p61Var + " view lifecycle reaching RESUMED");
            }
            aVar.d().f(ui1Var);
        }
        if (aVar2 == i.a.ON_DESTROY) {
            if (aVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + ui1Var + " due to fragment " + p61Var + " view lifecycle reaching DESTROYED");
            }
            aVar.d().f(ui1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N(int i) {
        return Log.isLoggable("FragmentManager", i) || Log.isLoggable("FragmentNavigator", i);
    }

    private final void O(ui1 ui1Var, jl1 jl1Var, fm1.a aVar) {
        boolean isEmpty = ((List) d().c().getValue()).isEmpty();
        if (jl1Var != null && !isEmpty && jl1Var.l() && this.g.remove(ui1Var.g())) {
            this.e.f1(ui1Var.g());
            d().m(ui1Var);
            return;
        }
        q I = I(ui1Var, jl1Var);
        if (!isEmpty) {
            ui1 ui1Var2 = (ui1) j10.Z((List) d().c().getValue());
            if (ui1Var2 != null) {
                A(this, ui1Var2.g(), false, false, 6, null);
            }
            A(this, ui1Var.g(), false, false, 6, null);
            I.f(ui1Var.g());
        }
        I.g();
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + ui1Var);
        }
        d().m(ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(im1 im1Var, a aVar, FragmentManager fragmentManager, Fragment fragment) {
        Object obj;
        v11.e(fragmentManager, "<unused var>");
        v11.e(fragment, "fragment");
        List list = (List) im1Var.c().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (v11.a(((ui1) obj).g(), fragment.q0())) {
                    break;
                }
            }
        }
        ui1 ui1Var = (ui1) obj;
        if (aVar.N(2)) {
            Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + ui1Var + " to FragmentManager " + aVar.e);
        }
        if (ui1Var != null) {
            aVar.F(ui1Var, fragment);
            aVar.E(fragment, ui1Var, im1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(it1 it1Var) {
        v11.e(it1Var, "it");
        return (String) it1Var.c();
    }

    private final void z(final String str, boolean z, boolean z2) {
        if (z2) {
            j10.y(this.h, new lr0() { // from class: lq0
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    boolean B;
                    B = a.B(str, (it1) obj);
                    return Boolean.valueOf(B);
                }
            });
        }
        this.h.add(ms2.a(str, Boolean.valueOf(z)));
    }

    public final void E(final Fragment fragment, final ui1 ui1Var, final im1 im1Var) {
        v11.e(fragment, "fragment");
        v11.e(ui1Var, "entry");
        v11.e(im1Var, "state");
        fy2 r = fragment.r();
        v11.d(r, "<get-viewModelStore>(...)");
        q01 q01Var = new q01();
        q01Var.a(s32.b(C0032a.class), new lr0() { // from class: mq0
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                a.C0032a D;
                D = a.D((z80) obj);
                return D;
            }
        });
        ((C0032a) new f0(r, q01Var.b(), z80.b.c).b(C0032a.class)).o(new WeakReference(new jr0() { // from class: nq0
            @Override // defpackage.jr0
            public final Object b() {
                qu2 C;
                C = a.C(ui1.this, im1Var, this, fragment);
                return C;
            }
        }));
    }

    @Override // defpackage.fm1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this);
    }

    public final List M() {
        return this.h;
    }

    @Override // defpackage.fm1
    public void g(List list, jl1 jl1Var, fm1.a aVar) {
        v11.e(list, "entries");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O((ui1) it.next(), jl1Var, aVar);
        }
    }

    @Override // defpackage.fm1
    public void i(final im1 im1Var) {
        v11.e(im1Var, "state");
        super.i(im1Var);
        if (N(2)) {
            Log.v("FragmentNavigator", "onAttach");
        }
        this.e.i(new oq0() { // from class: iq0
            @Override // defpackage.oq0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                a.P(im1.this, this, fragmentManager, fragment);
            }
        });
        this.e.j(new d(im1Var, this));
    }

    @Override // defpackage.fm1
    public void j(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        q I = I(ui1Var, null);
        List list = (List) d().c().getValue();
        if (list.size() > 1) {
            ui1 ui1Var2 = (ui1) j10.R(list, j10.j(list) - 1);
            if (ui1Var2 != null) {
                A(this, ui1Var2.g(), false, false, 6, null);
            }
            A(this, ui1Var.g(), true, false, 4, null);
            this.e.X0(ui1Var.g(), 1);
            A(this, ui1Var.g(), false, false, 2, null);
            I.f(ui1Var.g());
        }
        I.g();
        d().g(ui1Var);
    }

    @Override // defpackage.fm1
    public void l(Bundle bundle) {
        v11.e(bundle, "savedState");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.g.clear();
            j10.t(this.g, stringArrayList);
        }
    }

    @Override // defpackage.fm1
    public Bundle m() {
        if (this.g.isEmpty()) {
            return null;
        }
        return th.a(ms2.a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.g)));
    }

    @Override // defpackage.fm1
    public void n(ui1 ui1Var, boolean z) {
        v11.e(ui1Var, "popUpTo");
        if (this.e.Q0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) d().c().getValue();
        int indexOf = list.indexOf(ui1Var);
        List subList = list.subList(indexOf, list.size());
        ui1 ui1Var2 = (ui1) j10.O(list);
        ui1 ui1Var3 = (ui1) j10.R(list, indexOf - 1);
        if (ui1Var3 != null) {
            A(this, ui1Var3.g(), false, false, 6, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : subList) {
            ui1 ui1Var4 = (ui1) obj;
            if (wb2.h(wb2.o(j10.L(this.h), new lr0() { // from class: kq0
                @Override // defpackage.lr0
                public final Object g(Object obj2) {
                    String Q;
                    Q = a.Q((it1) obj2);
                    return Q;
                }
            }), ui1Var4.g()) || !v11.a(ui1Var4.g(), ui1Var2.g())) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            A(this, ((ui1) arrayList.get(i)).g(), true, false, 4, null);
        }
        if (z) {
            for (ui1 ui1Var5 : j10.e0(subList)) {
                if (v11.a(ui1Var5, ui1Var2)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + ui1Var5);
                } else {
                    this.e.k1(ui1Var5.g());
                    this.g.add(ui1Var5.g());
                }
            }
        } else {
            this.e.X0(ui1Var.g(), 1);
        }
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + ui1Var + " with savedState " + z);
        }
        d().j(ui1Var, z);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements FragmentManager.k {
        final /* synthetic */ im1 a;
        final /* synthetic */ a b;

        d(im1 im1Var, a aVar) {
            this.a = im1Var;
            this.b = aVar;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void a(Fragment fragment, boolean z) {
            Object obj;
            Object obj2;
            v11.e(fragment, "fragment");
            List c0 = j10.c0((Collection) this.a.c().getValue(), (Iterable) this.a.d().getValue());
            ListIterator listIterator = c0.listIterator(c0.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = listIterator.previous();
                    if (v11.a(((ui1) obj2).g(), fragment.q0())) {
                        break;
                    }
                }
            }
            ui1 ui1Var = (ui1) obj2;
            boolean z2 = z && this.b.M().isEmpty() && fragment.E0();
            Iterator it = this.b.M().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (v11.a(((it1) next).c(), fragment.q0())) {
                    obj = next;
                    break;
                }
            }
            it1 it1Var = (it1) obj;
            if (it1Var != null) {
                this.b.M().remove(it1Var);
            }
            if (!z2 && this.b.N(2)) {
                Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + ui1Var);
            }
            boolean z3 = it1Var != null && ((Boolean) it1Var.d()).booleanValue();
            if (!z && !z3 && ui1Var == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (ui1Var != null) {
                this.b.E(fragment, ui1Var, this.a);
                if (z2) {
                    if (this.b.N(2)) {
                        Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + ui1Var + " via system back");
                    }
                    this.a.j(ui1Var, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void b(Fragment fragment, boolean z) {
            Object obj;
            v11.e(fragment, "fragment");
            if (z) {
                List list = (List) this.a.c().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    } else {
                        obj = listIterator.previous();
                        if (v11.a(((ui1) obj).g(), fragment.q0())) {
                            break;
                        }
                    }
                }
                ui1 ui1Var = (ui1) obj;
                if (this.b.N(2)) {
                    Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + ui1Var);
                }
                if (ui1Var != null) {
                    this.a.k(ui1Var);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void onBackStackChanged() {
        }
    }
}
