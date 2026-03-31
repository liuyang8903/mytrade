package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.y;
import androidx.lifecycle.i;
import defpackage.ab3;
import defpackage.ru0;
import defpackage.ta2;
import defpackage.yb3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class o {
    private final l a;
    private final p b;
    private final Fragment c;
    private boolean d = false;
    private int e = -1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.b.values().length];
            a = iArr;
            try {
                iArr[i.b.q.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i.b.p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[i.b.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[i.b.n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    o(l lVar, p pVar, Fragment fragment) {
        this.a = lVar;
        this.b = pVar;
        this.c = fragment;
    }

    private boolean l(View view) {
        if (view == this.c.U) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.c.U) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.c);
        }
        Bundle bundle = this.c.n;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.c.p1(bundle2);
        this.a.a(this.c, bundle2, false);
    }

    void b() {
        Fragment k0 = FragmentManager.k0(this.c.T);
        Fragment b0 = this.c.b0();
        if (k0 != null && !k0.equals(b0)) {
            Fragment fragment = this.c;
            ru0.j(fragment, k0, fragment.K);
        }
        int j = this.b.j(this.c);
        Fragment fragment2 = this.c;
        fragment2.T.addView(fragment2.U, j);
    }

    void c() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.c);
        }
        Fragment fragment = this.c;
        Fragment fragment2 = fragment.t;
        o oVar = null;
        if (fragment2 != null) {
            o n = this.b.n(fragment2.r);
            if (n == null) {
                throw new IllegalStateException("Fragment " + this.c + " declared target fragment " + this.c.t + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.c;
            fragment3.u = fragment3.t.r;
            fragment3.t = null;
            oVar = n;
        } else {
            String str = fragment.u;
            if (str != null && (oVar = this.b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.c + " declared target fragment " + this.c.u + " that does not belong to this FragmentManager!");
            }
        }
        if (oVar != null) {
            oVar.m();
        }
        Fragment fragment4 = this.c;
        fragment4.G = fragment4.F.w0();
        Fragment fragment5 = this.c;
        fragment5.I = fragment5.F.z0();
        this.a.g(this.c, false);
        this.c.q1();
        this.a.b(this.c, false);
    }

    int d() {
        Fragment fragment = this.c;
        if (fragment.F == null) {
            return fragment.m;
        }
        int i = this.e;
        int i2 = b.a[fragment.e0.ordinal()];
        if (i2 != 1) {
            i = i2 != 2 ? i2 != 3 ? i2 != 4 ? Math.min(i, -1) : Math.min(i, 0) : Math.min(i, 1) : Math.min(i, 5);
        }
        Fragment fragment2 = this.c;
        if (fragment2.A) {
            if (fragment2.B) {
                i = Math.max(this.e, 2);
                View view = this.c.U;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.e < 4 ? Math.min(i, fragment2.m) : Math.min(i, 1);
            }
        }
        if (!this.c.x) {
            i = Math.min(i, 1);
        }
        Fragment fragment3 = this.c;
        ViewGroup viewGroup = fragment3.T;
        y.c.a p = viewGroup != null ? y.r(viewGroup, fragment3.c0()).p(this) : null;
        if (p == y.c.a.ADDING) {
            i = Math.min(i, 6);
        } else if (p == y.c.a.REMOVING) {
            i = Math.max(i, 3);
        } else {
            Fragment fragment4 = this.c;
            if (fragment4.y) {
                i = fragment4.B0() ? Math.min(i, 1) : Math.min(i, -1);
            }
        }
        Fragment fragment5 = this.c;
        if (fragment5.V && fragment5.m < 5) {
            i = Math.min(i, 4);
        }
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + this.c);
        }
        return i;
    }

    void e() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.c);
        }
        Bundle bundle = this.c.n;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.c;
        if (fragment.c0) {
            fragment.m = 1;
            fragment.T1();
        } else {
            this.a.h(fragment, bundle2, false);
            this.c.t1(bundle2);
            this.a.c(this.c, bundle2, false);
        }
    }

    void f() {
        String str;
        if (this.c.A) {
            return;
        }
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.c);
        }
        Bundle bundle = this.c.n;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater z1 = this.c.z1(bundle2);
        Fragment fragment = this.c;
        ViewGroup viewGroup2 = fragment.T;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment.K;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.F.r0().d(this.c.K);
                if (viewGroup == null) {
                    Fragment fragment2 = this.c;
                    if (!fragment2.C) {
                        try {
                            str = fragment2.i0().getResourceName(this.c.K);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.c.K) + " (" + str + ") for fragment " + this.c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    ru0.i(this.c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.c;
        fragment3.T = viewGroup;
        fragment3.v1(z1, viewGroup, bundle2);
        if (this.c.U != null) {
            if (FragmentManager.J0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.c);
            }
            this.c.U.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.c;
            fragment4.U.setTag(ta2.a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.c;
            if (fragment5.M) {
                fragment5.U.setVisibility(8);
            }
            if (ab3.O(this.c.U)) {
                ab3.g0(this.c.U);
            } else {
                View view = this.c.U;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.c.M1();
            l lVar = this.a;
            Fragment fragment6 = this.c;
            lVar.m(fragment6, fragment6.U, bundle2, false);
            int visibility = this.c.U.getVisibility();
            this.c.c2(this.c.U.getAlpha());
            Fragment fragment7 = this.c;
            if (fragment7.T != null && visibility == 0) {
                View findFocus = fragment7.U.findFocus();
                if (findFocus != null) {
                    this.c.Y1(findFocus);
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.c);
                    }
                }
                this.c.U.setAlpha(0.0f);
            }
        }
        this.c.m = 2;
    }

    void g() {
        Fragment f;
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.c);
        }
        Fragment fragment = this.c;
        boolean z = true;
        boolean z2 = fragment.y && !fragment.B0();
        if (z2) {
            Fragment fragment2 = this.c;
            if (!fragment2.z) {
                this.b.B(fragment2.r, null);
            }
        }
        if (!z2 && !this.b.p().s(this.c)) {
            String str = this.c.u;
            if (str != null && (f = this.b.f(str)) != null && f.O) {
                this.c.t = f;
            }
            this.c.m = 0;
            return;
        }
        j jVar = this.c.G;
        if (jVar instanceof yb3) {
            z = this.b.p().p();
        } else if (jVar.h() instanceof Activity) {
            z = true ^ ((Activity) jVar.h()).isChangingConfigurations();
        }
        if ((z2 && !this.c.z) || z) {
            this.b.p().h(this.c, false);
        }
        this.c.w1();
        this.a.d(this.c, false);
        for (o oVar : this.b.k()) {
            if (oVar != null) {
                Fragment k = oVar.k();
                if (this.c.r.equals(k.u)) {
                    k.t = this.c;
                    k.u = null;
                }
            }
        }
        Fragment fragment3 = this.c;
        String str2 = fragment3.u;
        if (str2 != null) {
            fragment3.t = this.b.f(str2);
        }
        this.b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.c);
        }
        Fragment fragment = this.c;
        ViewGroup viewGroup = fragment.T;
        if (viewGroup != null && (view = fragment.U) != null) {
            viewGroup.removeView(view);
        }
        this.c.x1();
        this.a.n(this.c, false);
        Fragment fragment2 = this.c;
        fragment2.T = null;
        fragment2.U = null;
        fragment2.g0 = null;
        fragment2.h0.q(null);
        this.c.B = false;
    }

    void i() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.c);
        }
        this.c.y1();
        this.a.e(this.c, false);
        Fragment fragment = this.c;
        fragment.m = -1;
        fragment.G = null;
        fragment.I = null;
        fragment.F = null;
        if ((!fragment.y || fragment.B0()) && !this.b.p().s(this.c)) {
            return;
        }
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.c);
        }
        this.c.w0();
    }

    void j() {
        Fragment fragment = this.c;
        if (fragment.A && fragment.B && !fragment.D) {
            if (FragmentManager.J0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.c);
            }
            Bundle bundle = this.c.n;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.c;
            fragment2.v1(fragment2.z1(bundle2), null, bundle2);
            View view = this.c.U;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.c;
                fragment3.U.setTag(ta2.a, fragment3);
                Fragment fragment4 = this.c;
                if (fragment4.M) {
                    fragment4.U.setVisibility(8);
                }
                this.c.M1();
                l lVar = this.a;
                Fragment fragment5 = this.c;
                lVar.m(fragment5, fragment5.U, bundle2, false);
                this.c.m = 2;
            }
        }
    }

    Fragment k() {
        return this.c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.d) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z = false;
            while (true) {
                int d = d();
                Fragment fragment = this.c;
                int i = fragment.m;
                if (d == i) {
                    if (!z && i == -1 && fragment.y && !fragment.B0() && !this.c.z) {
                        if (FragmentManager.J0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.c);
                        }
                        this.b.p().h(this.c, true);
                        this.b.s(this);
                        if (FragmentManager.J0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.c);
                        }
                        this.c.w0();
                    }
                    Fragment fragment2 = this.c;
                    if (fragment2.a0) {
                        if (fragment2.U != null && (viewGroup = fragment2.T) != null) {
                            y r = y.r(viewGroup, fragment2.c0());
                            if (this.c.M) {
                                r.g(this);
                            } else {
                                r.i(this);
                            }
                        }
                        Fragment fragment3 = this.c;
                        FragmentManager fragmentManager = fragment3.F;
                        if (fragmentManager != null) {
                            fragmentManager.H0(fragment3);
                        }
                        Fragment fragment4 = this.c;
                        fragment4.a0 = false;
                        fragment4.Y0(fragment4.M);
                        this.c.H.H();
                    }
                    this.d = false;
                    return;
                }
                if (d <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.z && this.b.q(fragment.r) == null) {
                                this.b.B(this.c.r, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.c.m = 1;
                            break;
                        case 2:
                            fragment.B = false;
                            fragment.m = 2;
                            break;
                        case 3:
                            if (FragmentManager.J0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.c);
                            }
                            Fragment fragment5 = this.c;
                            if (fragment5.z) {
                                this.b.B(fragment5.r, q());
                            } else if (fragment5.U != null && fragment5.o == null) {
                                r();
                            }
                            Fragment fragment6 = this.c;
                            if (fragment6.U != null && (viewGroup2 = fragment6.T) != null) {
                                y.r(viewGroup2, fragment6.c0()).h(this);
                            }
                            this.c.m = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.m = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.U != null && (viewGroup3 = fragment.T) != null) {
                                y.r(viewGroup3, fragment.c0()).f(y.c.b.f(this.c.U.getVisibility()), this);
                            }
                            this.c.m = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            fragment.m = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    void n() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.c);
        }
        this.c.E1();
        this.a.f(this.c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.c.n;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.c.n.getBundle("savedInstanceState") == null) {
            this.c.n.putBundle("savedInstanceState", new Bundle());
        }
        Fragment fragment = this.c;
        fragment.o = fragment.n.getSparseParcelableArray("viewState");
        Fragment fragment2 = this.c;
        fragment2.p = fragment2.n.getBundle("viewRegistryState");
        FragmentState fragmentState = (FragmentState) this.c.n.getParcelable("state");
        if (fragmentState != null) {
            Fragment fragment3 = this.c;
            fragment3.u = fragmentState.x;
            fragment3.v = fragmentState.y;
            Boolean bool = fragment3.q;
            if (bool != null) {
                fragment3.W = bool.booleanValue();
                this.c.q = null;
            } else {
                fragment3.W = fragmentState.z;
            }
        }
        Fragment fragment4 = this.c;
        if (fragment4.W) {
            return;
        }
        fragment4.V = true;
    }

    void p() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.c);
        }
        View U = this.c.U();
        if (U != null && l(U)) {
            boolean requestFocus = U.requestFocus();
            if (FragmentManager.J0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(U);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.c);
                sb.append(" resulting in focused view ");
                sb.append(this.c.U.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.c.Y1(null);
        this.c.I1();
        this.a.i(this.c, false);
        this.b.B(this.c.r, null);
        Fragment fragment = this.c;
        fragment.n = null;
        fragment.o = null;
        fragment.p = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.c;
        if (fragment.m == -1 && (bundle = fragment.n) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.c));
        if (this.c.m > -1) {
            Bundle bundle3 = new Bundle();
            this.c.J1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.j(this.c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.c.j0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle j1 = this.c.H.j1();
            if (!j1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", j1);
            }
            if (this.c.U != null) {
                r();
            }
            SparseArray<? extends Parcelable> sparseArray = this.c.o;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.c.p;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.c.s;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.c.U == null) {
            return;
        }
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.c + " with view " + this.c.U);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.c.U.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.c.o = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.c.g0.f(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.c.p = bundle;
    }

    void s(int i) {
        this.e = i;
    }

    void t() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.c);
        }
        this.c.K1();
        this.a.k(this.c, false);
    }

    void u() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.c);
        }
        this.c.L1();
        this.a.l(this.c, false);
    }

    o(l lVar, p pVar, ClassLoader classLoader, i iVar, Bundle bundle) {
        this.a = lVar;
        this.b = pVar;
        Fragment a2 = ((FragmentState) bundle.getParcelable("state")).a(iVar, classLoader);
        this.c = a2;
        a2.n = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a2.X1(bundle2);
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View m;

        a(View view) {
            this.m = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.m.removeOnAttachStateChangeListener(this);
            ab3.g0(this.m);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    o(l lVar, p pVar, Fragment fragment, Bundle bundle) {
        this.a = lVar;
        this.b = pVar;
        this.c = fragment;
        fragment.o = null;
        fragment.p = null;
        fragment.E = 0;
        fragment.B = false;
        fragment.x = false;
        Fragment fragment2 = fragment.t;
        fragment.u = fragment2 != null ? fragment2.r : null;
        fragment.t = null;
        fragment.n = bundle;
        fragment.s = bundle.getBundle("arguments");
    }
}
