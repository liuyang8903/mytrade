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
import defpackage.e22;
import defpackage.el1;
import defpackage.fm1;
import defpackage.fy2;
import defpackage.hm1;
import defpackage.id0;
import defpackage.ij1;
import defpackage.jr0;
import defpackage.ms2;
import defpackage.p82;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.t22;
import defpackage.t51;
import defpackage.th;
import defpackage.ul1;
import defpackage.v11;
import defpackage.w51;
import defpackage.x02;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NavHostFragment extends Fragment {
    public static final a t0 = new a(null);
    private final t51 p0 = w51.a(new jr0() { // from class: fl1
        @Override // defpackage.jr0
        public final Object b() {
            el1 s2;
            s2 = NavHostFragment.s2(NavHostFragment.this);
            return s2;
        }
    });
    private View q0;
    private int r0;
    private boolean s0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final ij1 a(Fragment fragment) {
            Dialog q2;
            Window window;
            v11.e(fragment, "fragment");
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
                return ul1.c(s0);
            }
            View view = null;
            f fVar = fragment instanceof f ? (f) fragment : null;
            if (fVar != null && (q2 = fVar.q2()) != null && (window = q2.getWindow()) != null) {
                view = window.getDecorView();
            }
            if (view != null) {
                return ul1.c(view);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }

        private a() {
        }
    }

    public static final ij1 o2(Fragment fragment) {
        return t0.a(fragment);
    }

    private final int p2() {
        int W = W();
        return (W == 0 || W == -1) ? x02.a : W;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final el1 s2(final NavHostFragment navHostFragment) {
        Context N = navHostFragment.N();
        if (N == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        final el1 el1Var = new el1(N);
        el1Var.d0(navHostFragment);
        fy2 r = navHostFragment.r();
        v11.d(r, "<get-viewModelStore>(...)");
        el1Var.e0(r);
        navHostFragment.w2(el1Var);
        Bundle a2 = navHostFragment.u().a("android-support-nav:fragment:navControllerState");
        if (a2 != null) {
            el1Var.X(a2);
        }
        navHostFragment.u().c("android-support-nav:fragment:navControllerState", new p82.b() { // from class: gl1
            @Override // p82.b
            public final Bundle a() {
                Bundle t2;
                t2 = NavHostFragment.t2(el1.this);
                return t2;
            }
        });
        Bundle a3 = navHostFragment.u().a("android-support-nav:fragment:graphId");
        if (a3 != null) {
            navHostFragment.r0 = a3.getInt("android-support-nav:fragment:graphId");
        }
        navHostFragment.u().c("android-support-nav:fragment:graphId", new p82.b() { // from class: hl1
            @Override // p82.b
            public final Bundle a() {
                Bundle u2;
                u2 = NavHostFragment.u2(NavHostFragment.this);
                return u2;
            }
        });
        int i = navHostFragment.r0;
        if (i != 0) {
            el1Var.Z(i);
            return el1Var;
        }
        Bundle L = navHostFragment.L();
        int i2 = L != null ? L.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle = L != null ? L.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i2 != 0) {
            el1Var.a0(i2, bundle);
        }
        return el1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle t2(el1 el1Var) {
        Bundle Y = el1Var.Y();
        if (Y != null) {
            return Y;
        }
        Bundle bundle = Bundle.EMPTY;
        v11.d(bundle, "EMPTY");
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle u2(NavHostFragment navHostFragment) {
        int i = navHostFragment.r0;
        if (i != 0) {
            return th.a(ms2.a("android-support-nav:fragment:graphId", Integer.valueOf(i)));
        }
        Bundle bundle = Bundle.EMPTY;
        v11.b(bundle);
        return bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Context context) {
        v11.e(context, "context");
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
        v11.e(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        v11.d(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(p2());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        View view = this.q0;
        if (view != null && ul1.c(view) == r2()) {
            ul1.h(view, null);
        }
        this.q0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void a1(Context context, AttributeSet attributeSet, Bundle bundle) {
        v11.e(context, "context");
        v11.e(attributeSet, "attrs");
        super.a1(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t22.g);
        v11.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = obtainStyledAttributes.getResourceId(t22.h, 0);
        if (resourceId != 0) {
            this.r0 = resourceId;
        }
        qu2 qu2Var = qu2.a;
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, e22.e);
        v11.d(obtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (obtainStyledAttributes2.getBoolean(e22.f, false)) {
            this.s0 = true;
        }
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        v11.e(bundle, "outState");
        super.k1(bundle);
        if (this.s0) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        ul1.h(view, r2());
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            v11.c(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.q0 = view2;
            v11.b(view2);
            if (view2.getId() == W()) {
                View view3 = this.q0;
                v11.b(view3);
                ul1.h(view3, r2());
            }
        }
    }

    protected fm1 n2() {
        Context R1 = R1();
        v11.d(R1, "requireContext(...)");
        FragmentManager M = M();
        v11.d(M, "getChildFragmentManager(...)");
        return new androidx.navigation.fragment.a(R1, M, p2());
    }

    public final ij1 q2() {
        return r2();
    }

    public final el1 r2() {
        return (el1) this.p0.getValue();
    }

    protected void v2(ij1 ij1Var) {
        v11.e(ij1Var, "navController");
        hm1 A = ij1Var.A();
        Context R1 = R1();
        v11.d(R1, "requireContext(...)");
        FragmentManager M = M();
        v11.d(M, "getChildFragmentManager(...)");
        A.b(new id0(R1, M));
        ij1Var.A().b(n2());
    }

    protected void w2(el1 el1Var) {
        v11.e(el1Var, "navHostController");
        v2(el1Var);
    }
}
