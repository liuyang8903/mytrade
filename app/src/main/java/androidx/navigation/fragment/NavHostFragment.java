package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.b83;
import defpackage.cs1;
import defpackage.dc2;
import defpackage.f53;
import defpackage.fj2;
import defpackage.ha2;
import defpackage.hi;
import defpackage.k61;
import defpackage.kf0;
import defpackage.lv0;
import defpackage.mr1;
import defpackage.ob2;
import defpackage.qc0;
import defpackage.qp1;
import defpackage.ra1;
import defpackage.rs1;
import defpackage.ts1;
import defpackage.va1;
import defpackage.xb3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NavHostFragment extends Fragment {
    public static final a t0 = new a(null);
    private final ra1 p0 = va1.a(new lv0() { // from class: nr1
        @Override // defpackage.lv0
        public final Object invoke() {
            mr1 s2;
            s2 = NavHostFragment.s2(NavHostFragment.this);
            return s2;
        }
    });
    private View q0;
    private int r0;
    private boolean s0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final qp1 a(Fragment fragment) {
            Dialog q2;
            Window window;
            k61.e(fragment, "fragment");
            for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.b0()) {
                if (fragment2 instanceof NavHostFragment) {
                    return ((NavHostFragment) fragment2).r2();
                }
                Fragment A0 = fragment2.c0().A0();
                if (A0 instanceof NavHostFragment) {
                    return ((NavHostFragment) A0).r2();
                }
            }
            View s0 = fragment.s0();
            if (s0 != null) {
                return cs1.c(s0);
            }
            View view = null;
            f fVar = fragment instanceof f ? (f) fragment : null;
            if (fVar != null && (q2 = fVar.q2()) != null && (window = q2.getWindow()) != null) {
                view = window.getDecorView();
            }
            if (view != null) {
                return cs1.c(view);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }

        private a() {
        }
    }

    public static final qp1 o2(Fragment fragment) {
        return t0.a(fragment);
    }

    private final int p2() {
        int W = W();
        return (W == 0 || W == -1) ? ha2.a : W;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mr1 s2(final NavHostFragment navHostFragment) {
        Context N = navHostFragment.N();
        if (N == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        final mr1 mr1Var = new mr1(N);
        mr1Var.d0(navHostFragment);
        xb3 r = navHostFragment.r();
        k61.d(r, "<get-viewModelStore>(...)");
        mr1Var.e0(r);
        navHostFragment.w2(mr1Var);
        Bundle a2 = navHostFragment.u().a("android-support-nav:fragment:navControllerState");
        if (a2 != null) {
            mr1Var.X(a2);
        }
        navHostFragment.u().c("android-support-nav:fragment:navControllerState", new fj2.b() { // from class: or1
            @Override // fj2.b
            public final Bundle a() {
                Bundle t2;
                t2 = NavHostFragment.t2(mr1.this);
                return t2;
            }
        });
        Bundle a3 = navHostFragment.u().a("android-support-nav:fragment:graphId");
        if (a3 != null) {
            navHostFragment.r0 = a3.getInt("android-support-nav:fragment:graphId");
        }
        navHostFragment.u().c("android-support-nav:fragment:graphId", new fj2.b() { // from class: pr1
            @Override // fj2.b
            public final Bundle a() {
                Bundle u2;
                u2 = NavHostFragment.u2(NavHostFragment.this);
                return u2;
            }
        });
        int i = navHostFragment.r0;
        if (i != 0) {
            mr1Var.Z(i);
            return mr1Var;
        }
        Bundle L = navHostFragment.L();
        int i2 = L != null ? L.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle = L != null ? L.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i2 != 0) {
            mr1Var.a0(i2, bundle);
        }
        return mr1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle t2(mr1 mr1Var) {
        Bundle Y = mr1Var.Y();
        if (Y != null) {
            return Y;
        }
        Bundle bundle = Bundle.EMPTY;
        k61.d(bundle, "EMPTY");
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle u2(NavHostFragment navHostFragment) {
        int i = navHostFragment.r0;
        if (i != 0) {
            return hi.a(f53.a("android-support-nav:fragment:graphId", Integer.valueOf(i)));
        }
        Bundle bundle = Bundle.EMPTY;
        k61.b(bundle);
        return bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Context context) {
        k61.e(context, "context");
        super.L0(context);
        if (this.s0) {
            c0().n().q(this).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        r2();
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.s0 = true;
            c0().n().q(this).g();
        }
        super.O0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        k61.d(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(p2());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        View view = this.q0;
        if (view != null && cs1.c(view) == r2()) {
            cs1.h(view, null);
        }
        this.q0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void a1(Context context, AttributeSet attributeSet, Bundle bundle) {
        k61.e(context, "context");
        k61.e(attributeSet, "attrs");
        super.a1(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dc2.g);
        k61.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = obtainStyledAttributes.getResourceId(dc2.h, 0);
        if (resourceId != 0) {
            this.r0 = resourceId;
        }
        b83 b83Var = b83.a;
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ob2.e);
        k61.d(obtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (obtainStyledAttributes2.getBoolean(ob2.f, false)) {
            this.s0 = true;
        }
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        k61.e(bundle, "outState");
        super.k1(bundle);
        if (this.s0) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        cs1.h(view, r2());
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            k61.c(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.q0 = view2;
            k61.b(view2);
            if (view2.getId() == W()) {
                View view3 = this.q0;
                k61.b(view3);
                cs1.h(view3, r2());
            }
        }
    }

    protected rs1 n2() {
        Context R1 = R1();
        k61.d(R1, "requireContext(...)");
        FragmentManager M = M();
        k61.d(M, "getChildFragmentManager(...)");
        return new b(R1, M, p2());
    }

    public final qp1 q2() {
        return r2();
    }

    public final mr1 r2() {
        return (mr1) this.p0.getValue();
    }

    protected void v2(qp1 qp1Var) {
        k61.e(qp1Var, "navController");
        ts1 A = qp1Var.A();
        Context R1 = R1();
        k61.d(R1, "requireContext(...)");
        FragmentManager M = M();
        k61.d(M, "getChildFragmentManager(...)");
        A.b(new kf0(R1, M));
        qp1Var.A().b(n2());
    }

    protected void w2(mr1 mr1Var) {
        k61.e(mr1Var, "navHostController");
        v2(mr1Var);
    }
}
