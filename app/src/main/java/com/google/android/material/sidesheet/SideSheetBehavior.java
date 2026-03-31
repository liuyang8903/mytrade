package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import defpackage.ab3;
import defpackage.bj1;
import defpackage.c1;
import defpackage.ci1;
import defpackage.f1;
import defpackage.gb2;
import defpackage.gj1;
import defpackage.hb3;
import defpackage.he3;
import defpackage.jp2;
import defpackage.kb;
import defpackage.lb2;
import defpackage.q5;
import defpackage.tb2;
import defpackage.xi1;
import defpackage.yi1;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements ci1 {
    private static final int L = gb2.b0;
    private static final int M = lb2.A;
    private int A;
    private int B;
    private int C;
    private WeakReference D;
    private WeakReference E;
    private int F;
    private VelocityTracker G;
    private bj1 H;
    private int I;
    private final Set J;
    private final hb3.c K;
    private com.google.android.material.sidesheet.c m;
    private float n;
    private yi1 o;
    private ColorStateList p;
    private jp2 q;
    private final c r;
    private float s;
    private boolean t;
    private int u;
    private int v;
    private hb3 w;
    private boolean x;
    private float y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends hb3.c {
        a() {
        }

        @Override // hb3.c
        public int a(View view, int i, int i2) {
            return gj1.b(i, SideSheetBehavior.this.m.g(), SideSheetBehavior.this.m.f());
        }

        @Override // hb3.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // hb3.c
        public int d(View view) {
            return SideSheetBehavior.this.z + SideSheetBehavior.this.k0();
        }

        @Override // hb3.c
        public void j(int i) {
            if (i == 1 && SideSheetBehavior.this.t) {
                SideSheetBehavior.this.G0(1);
            }
        }

        @Override // hb3.c
        public void k(View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View f0 = SideSheetBehavior.this.f0();
            if (f0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) f0.getLayoutParams()) != null) {
                SideSheetBehavior.this.m.p(marginLayoutParams, view.getLeft(), view.getRight());
                f0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.a0(view, i);
        }

        @Override // hb3.c
        public void l(View view, float f, float f2) {
            int W = SideSheetBehavior.this.W(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.L0(view, W, sideSheetBehavior.K0());
        }

        @Override // hb3.c
        public boolean m(View view, int i) {
            return (SideSheetBehavior.this.u == 1 || SideSheetBehavior.this.D == null || SideSheetBehavior.this.D.get() != view) ? false : true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.G0(5);
            if (SideSheetBehavior.this.D == null || SideSheetBehavior.this.D.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.D.get()).requestLayout();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c {
        private int a;
        private boolean b;
        private final Runnable c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(SideSheetBehavior.c.this);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.b = false;
            if (SideSheetBehavior.this.w != null && SideSheetBehavior.this.w.n(true)) {
                cVar.b(cVar.a);
            } else if (SideSheetBehavior.this.u == 2) {
                SideSheetBehavior.this.G0(cVar.a);
            }
        }

        void b(int i) {
            if (SideSheetBehavior.this.D == null || SideSheetBehavior.this.D.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            ((View) SideSheetBehavior.this.D.get()).postOnAnimation(this.c);
            this.b = true;
        }
    }

    public SideSheetBehavior() {
        this.r = new c();
        this.t = true;
        this.u = 5;
        this.v = 5;
        this.y = 0.1f;
        this.F = -1;
        this.J = new LinkedHashSet();
        this.K = new a();
    }

    private void A0(View view, Runnable runnable) {
        if (v0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void D0(int i) {
        com.google.android.material.sidesheet.c cVar = this.m;
        if (cVar == null || cVar.j() != i) {
            if (i == 0) {
                this.m = new com.google.android.material.sidesheet.b(this);
                if (this.q == null || s0()) {
                    return;
                }
                jp2.b w = this.q.w();
                w.I(0.0f).z(0.0f);
                O0(w.m());
                return;
            }
            if (i == 1) {
                this.m = new com.google.android.material.sidesheet.a(this);
                if (this.q == null || r0()) {
                    return;
                }
                jp2.b w2 = this.q.w();
                w2.E(0.0f).v(0.0f);
                O0(w2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + ". Must be 0 or 1.");
        }
    }

    private void E0(View view, int i) {
        D0(Gravity.getAbsoluteGravity(((CoordinatorLayout.e) view.getLayoutParams()).c, i) == 3 ? 1 : 0);
    }

    private boolean H0() {
        if (this.w != null) {
            return this.t || this.u == 1;
        }
        return false;
    }

    public static /* synthetic */ boolean I(SideSheetBehavior sideSheetBehavior, int i, View view, f1.a aVar) {
        sideSheetBehavior.F0(i);
        return true;
    }

    public static /* synthetic */ void J(SideSheetBehavior sideSheetBehavior, int i) {
        View view = (View) sideSheetBehavior.D.get();
        if (view != null) {
            sideSheetBehavior.L0(view, i, false);
        }
    }

    private boolean J0(View view) {
        return (view.isShown() || ab3.o(view) != null) && this.t;
    }

    public static /* synthetic */ void K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.m.o(marginLayoutParams, q5.c(i, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(View view, int i, boolean z) {
        if (!w0(view, i, z)) {
            G0(i);
        } else {
            G0(2);
            this.r.b(i);
        }
    }

    private void M0() {
        View view;
        WeakReference weakReference = this.D;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ab3.d0(view, 262144);
        ab3.d0(view, 1048576);
        if (this.u != 5) {
            y0(view, c1.a.y, 5);
        }
        if (this.u != 3) {
            y0(view, c1.a.w, 3);
        }
    }

    private void N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference weakReference = this.D;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.D.get();
        View f0 = f0();
        if (f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) f0.getLayoutParams()) == null) {
            return;
        }
        this.m.o(marginLayoutParams, (int) ((this.z * view.getScaleX()) + this.C));
        f0.requestLayout();
    }

    private void O0(jp2 jp2Var) {
        yi1 yi1Var = this.o;
        if (yi1Var != null) {
            yi1Var.setShapeAppearanceModel(jp2Var);
        }
    }

    private void P0(View view) {
        int i = this.u == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    private int U(int i, View view) {
        int i2 = this.u;
        if (i2 == 1 || i2 == 2) {
            return i - this.m.h(view);
        }
        if (i2 == 3) {
            return 0;
        }
        if (i2 == 5) {
            return this.m.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.u);
    }

    private float V(float f, float f2) {
        return Math.abs(f - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W(View view, float f, float f2) {
        if (u0(f)) {
            return 3;
        }
        if (I0(view, f)) {
            return (this.m.m(f, f2) || this.m.l(view)) ? 5 : 3;
        }
        if (f != 0.0f && d.a(f, f2)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - g0()) < Math.abs(left - this.m.e()) ? 3 : 5;
    }

    private void X() {
        WeakReference weakReference = this.E;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.E = null;
    }

    private f1 Y(final int i) {
        return new f1() { // from class: rq2
            @Override // defpackage.f1
            public final boolean a(View view, f1.a aVar) {
                return SideSheetBehavior.I(SideSheetBehavior.this, i, view, aVar);
            }
        };
    }

    private void Z(Context context) {
        if (this.q == null) {
            return;
        }
        yi1 yi1Var = new yi1(this.q);
        this.o = yi1Var;
        yi1Var.W(context);
        ColorStateList colorStateList = this.p;
        if (colorStateList != null) {
            this.o.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.o.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(View view, int i) {
        if (this.J.isEmpty()) {
            return;
        }
        this.m.b(i);
        Iterator it = this.J.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    private void b0(View view) {
        if (ab3.o(view) == null) {
            ab3.l0(view, view.getResources().getString(L));
        }
    }

    private int c0(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    private ValueAnimator.AnimatorUpdateListener e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View f0 = f0();
        if (f0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) f0.getLayoutParams()) == null) {
            return null;
        }
        final int c2 = this.m.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: tq2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.K(SideSheetBehavior.this, marginLayoutParams, c2, f0, valueAnimator);
            }
        };
    }

    private int h0() {
        com.google.android.material.sidesheet.c cVar = this.m;
        return (cVar == null || cVar.j() == 0) ? 5 : 3;
    }

    private CoordinatorLayout.e q0() {
        View view;
        WeakReference weakReference = this.D;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.e)) {
            return null;
        }
        return (CoordinatorLayout.e) view.getLayoutParams();
    }

    private boolean r0() {
        CoordinatorLayout.e q0 = q0();
        return q0 != null && ((ViewGroup.MarginLayoutParams) q0).leftMargin > 0;
    }

    private boolean s0() {
        CoordinatorLayout.e q0 = q0();
        return q0 != null && ((ViewGroup.MarginLayoutParams) q0).rightMargin > 0;
    }

    private boolean t0(MotionEvent motionEvent) {
        return H0() && V((float) this.I, motionEvent.getX()) > ((float) this.w.A());
    }

    private boolean u0(float f) {
        return this.m.k(f);
    }

    private boolean v0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    private boolean w0(View view, int i, boolean z) {
        int l0 = l0(i);
        hb3 p0 = p0();
        if (p0 != null) {
            return z ? p0.P(l0, view.getTop()) : p0.R(view, l0, view.getTop());
        }
        return false;
    }

    private void x0(CoordinatorLayout coordinatorLayout) {
        int i;
        View findViewById;
        if (this.E != null || (i = this.F) == -1 || (findViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.E = new WeakReference(findViewById);
    }

    private void y0(View view, c1.a aVar, int i) {
        ab3.f0(view, aVar, null, Y(i));
    }

    private void z0() {
        VelocityTracker velocityTracker = this.G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.G = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void B(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.a() != null) {
            super.B(coordinatorLayout, view, savedState.a());
        }
        int i = savedState.o;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.u = i;
        this.v = i;
    }

    public void B0(int i) {
        this.F = i;
        X();
        WeakReference weakReference = this.D;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i == -1 || !view.isLaidOut()) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable C(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.C(coordinatorLayout, view), this);
    }

    public void C0(boolean z) {
        this.t = z;
    }

    public void F0(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.D;
        if (weakReference == null || weakReference.get() == null) {
            G0(i);
        } else {
            A0((View) this.D.get(), new Runnable() { // from class: sq2
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.J(SideSheetBehavior.this, i);
                }
            });
        }
    }

    void G0(int i) {
        View view;
        if (this.u == i) {
            return;
        }
        this.u = i;
        if (i == 3 || i == 5) {
            this.v = i;
        }
        WeakReference weakReference = this.D;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        P0(view);
        Iterator it = this.J.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
        M0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.u == 1 && actionMasked == 0) {
            return true;
        }
        if (H0()) {
            this.w.G(motionEvent);
        }
        if (actionMasked == 0) {
            z0();
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        if (H0() && actionMasked == 2 && !this.x && t0(motionEvent)) {
            this.w.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.x;
    }

    boolean I0(View view, float f) {
        return this.m.n(view, f);
    }

    public boolean K0() {
        return true;
    }

    @Override // defpackage.ci1
    public void a() {
        bj1 bj1Var = this.H;
        if (bj1Var == null) {
            return;
        }
        kb c2 = bj1Var.c();
        if (c2 == null || Build.VERSION.SDK_INT < 34) {
            F0(5);
        } else {
            this.H.h(c2, h0(), new b(), e0());
        }
    }

    @Override // defpackage.ci1
    public void b(kb kbVar) {
        bj1 bj1Var = this.H;
        if (bj1Var == null) {
            return;
        }
        bj1Var.l(kbVar, h0());
        N0();
    }

    @Override // defpackage.ci1
    public void c(kb kbVar) {
        bj1 bj1Var = this.H;
        if (bj1Var == null) {
            return;
        }
        bj1Var.j(kbVar);
    }

    @Override // defpackage.ci1
    public void d() {
        bj1 bj1Var = this.H;
        if (bj1Var == null) {
            return;
        }
        bj1Var.f();
    }

    int d0() {
        return this.z;
    }

    public View f0() {
        WeakReference weakReference = this.E;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int g0() {
        return this.m.d();
    }

    public float i0() {
        return this.y;
    }

    float j0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void k(CoordinatorLayout.e eVar) {
        super.k(eVar);
        this.D = null;
        this.w = null;
        this.H = null;
    }

    int k0() {
        return this.C;
    }

    int l0(int i) {
        if (i == 3) {
            return g0();
        }
        if (i == 5) {
            return this.m.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    int m0() {
        return this.B;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void n() {
        super.n();
        this.D = null;
        this.w = null;
        this.H = null;
    }

    int n0() {
        return this.A;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        hb3 hb3Var;
        if (!J0(view)) {
            this.x = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z0();
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.I = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.x) {
            this.x = false;
            return false;
        }
        return (this.x || (hb3Var = this.w) == null || !hb3Var.Q(motionEvent)) ? false : true;
    }

    int o0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.D == null) {
            this.D = new WeakReference(view);
            this.H = new bj1(view);
            yi1 yi1Var = this.o;
            if (yi1Var != null) {
                view.setBackground(yi1Var);
                yi1 yi1Var2 = this.o;
                float f = this.s;
                if (f == -1.0f) {
                    f = view.getElevation();
                }
                yi1Var2.h0(f);
            } else {
                ColorStateList colorStateList = this.p;
                if (colorStateList != null) {
                    ab3.n0(view, colorStateList);
                }
            }
            P0(view);
            M0();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            b0(view);
        }
        E0(view, i);
        if (this.w == null) {
            this.w = hb3.p(coordinatorLayout, this.K);
        }
        int h = this.m.h(view);
        coordinatorLayout.M(view, i);
        this.A = coordinatorLayout.getWidth();
        this.B = this.m.i(coordinatorLayout);
        this.z = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.C = marginLayoutParams != null ? this.m.a(marginLayoutParams) : 0;
        ab3.T(view, U(h, view));
        x0(coordinatorLayout);
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            he3.a(it.next());
        }
        return true;
    }

    hb3 p0() {
        return this.w;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean q(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(c0(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), c0(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final int o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.o = sideSheetBehavior.u;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new c();
        this.t = true;
        this.u = 5;
        this.v = 5;
        this.y = 0.1f;
        this.F = -1;
        this.J = new LinkedHashSet();
        this.K = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tb2.J9);
        int i = tb2.L9;
        if (obtainStyledAttributes.hasValue(i)) {
            this.p = xi1.a(context, obtainStyledAttributes, i);
        }
        if (obtainStyledAttributes.hasValue(tb2.O9)) {
            this.q = jp2.e(context, attributeSet, 0, M).m();
        }
        int i2 = tb2.N9;
        if (obtainStyledAttributes.hasValue(i2)) {
            B0(obtainStyledAttributes.getResourceId(i2, -1));
        }
        Z(context);
        this.s = obtainStyledAttributes.getDimension(tb2.K9, -1.0f);
        C0(obtainStyledAttributes.getBoolean(tb2.M9, true));
        obtainStyledAttributes.recycle();
        this.n = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
