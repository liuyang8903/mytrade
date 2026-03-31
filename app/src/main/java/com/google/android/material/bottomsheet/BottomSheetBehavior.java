package com.google.android.material.bottomsheet;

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
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import defpackage.ab3;
import defpackage.c1;
import defpackage.ci1;
import defpackage.f1;
import defpackage.gb2;
import defpackage.gi1;
import defpackage.gj1;
import defpackage.hb3;
import defpackage.jp2;
import defpackage.kb;
import defpackage.lb2;
import defpackage.m92;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.y92;
import defpackage.yi1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements ci1 {
    private static final int x0 = lb2.j;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private int I;
    private int J;
    private boolean K;
    private jp2 L;
    private boolean M;
    private final h N;
    private ValueAnimator O;
    int P;
    int Q;
    int R;
    float S;
    int T;
    float U;
    boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    int a0;
    int b0;
    hb3 c0;
    private boolean d0;
    private int e0;
    private boolean f0;
    private float g0;
    private int h0;
    int i0;
    int j0;
    WeakReference k0;
    WeakReference l0;
    private int m;
    WeakReference m0;
    private boolean n;
    WeakReference n0;
    private boolean o;
    private final ArrayList o0;
    private float p;
    private VelocityTracker p0;
    private int q;
    gi1 q0;
    private int r;
    int r0;
    private boolean s;
    private int s0;
    private int t;
    boolean t0;
    private int u;
    private Map u0;
    private yi1 v;
    final SparseIntArray v0;
    private ColorStateList w;
    private final hb3.c w0;
    private int x;
    private int y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ View m;
        final /* synthetic */ int n;

        a(View view, int i) {
            this.m = view;
            this.n = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.k1(this.m, this.n, false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.d1(5);
            WeakReference weakReference = BottomSheetBehavior.this.k0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((View) BottomSheetBehavior.this.k0.get()).requestLayout();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.v != null) {
                BottomSheetBehavior.this.v.j0(floatValue);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements vc3.d {
        final /* synthetic */ boolean a;

        d(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
        @Override // vc3.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public defpackage.bf3 a(android.view.View r11, defpackage.bf3 r12, vc3.e r13) {
            /*
                r10 = this;
                int r0 = bf3.p.e()
                n51 r0 = r12.f(r0)
                int r1 = bf3.p.d()
                n51 r1 = r12.f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.b
                com.google.android.material.bottomsheet.BottomSheetBehavior.T(r2, r3)
                boolean r2 = defpackage.vc3.m(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.U(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.j()
                com.google.android.material.bottomsheet.BottomSheetBehavior.W(r3, r6)
                int r3 = r13.d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.V(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.X(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.c
                goto L50
            L4e:
                int r4 = r13.a
            L50:
                int r6 = r0.a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.Y(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.a
                goto L62
            L60:
                int r13 = r13.c
            L62:
                int r2 = r0.c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.Z(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = r7
                goto L81
            L80:
                r2 = r6
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.a0(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = r7
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.J(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.d
                com.google.android.material.bottomsheet.BottomSheetBehavior.K(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.U(r11)
                if (r11 != 0) goto Lc9
                boolean r11 = r10.a
                if (r11 == 0) goto Lc8
                goto Lc9
            Lc8:
                return r12
            Lc9:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.L(r11, r6)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.a(android.view.View, bf3, vc3$e):bf3");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends hb3.c {
        private long a;

        e() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.j0 + bottomSheetBehavior.s0()) / 2;
        }

        @Override // hb3.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // hb3.c
        public int b(View view, int i, int i2) {
            return gj1.b(i, BottomSheetBehavior.this.s0(), e(view));
        }

        @Override // hb3.c
        public int e(View view) {
            return BottomSheetBehavior.this.j0() ? BottomSheetBehavior.this.j0 : BottomSheetBehavior.this.T;
        }

        @Override // hb3.c
        public void j(int i) {
            if (i == 1 && BottomSheetBehavior.this.X) {
                BottomSheetBehavior.this.d1(1);
            }
        }

        @Override // hb3.c
        public void k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.o0(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        
            if (r7.b.f1(r0, (r9 * 100.0f) / r10.j0) != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        
            if (r9 > r7.b.R) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.b.s0()) < java.lang.Math.abs(r8.getTop() - r7.b.R)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cf, code lost:
        
            if (r7.b.i1() == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
        
            if (java.lang.Math.abs(r9 - r7.b.Q) < java.lang.Math.abs(r9 - r7.b.T)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
        
            if (r7.b.i1() != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0127, code lost:
        
            if (r7.b.i1() == false) goto L63;
         */
        @Override // hb3.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void l(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.e.l(android.view.View, float, float):void");
        }

        @Override // hb3.c
        public boolean m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.a0;
            if (i2 == 1 || bottomSheetBehavior.t0) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.r0 == i) {
                WeakReference weakReference = bottomSheetBehavior.n0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.a = SystemClock.uptimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.k0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f implements f1 {
        final /* synthetic */ int a;

        f(int i) {
            this.a = i;
        }

        @Override // defpackage.f1
        public boolean a(View view, f1.a aVar) {
            BottomSheetBehavior.this.c1(this.a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.m = 0;
        this.n = true;
        this.o = false;
        this.x = -1;
        this.y = -1;
        this.N = new h(this, null);
        this.S = 0.5f;
        this.U = -1.0f;
        this.X = true;
        this.Y = true;
        this.a0 = 4;
        this.b0 = 4;
        this.g0 = 0.1f;
        this.o0 = new ArrayList();
        this.s0 = -1;
        this.v0 = new SparseIntArray();
        this.w0 = new e();
    }

    private boolean D0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    private boolean F0(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference weakReference = this.m0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.F(view, i, i2);
    }

    private boolean G0(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference weakReference = this.n0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.F(view, i, i2);
    }

    private void I0(View view, c1.a aVar, int i) {
        ab3.f0(view, aVar, null, l0(i));
    }

    private void J0() {
        this.r0 = -1;
        this.s0 = -1;
        VelocityTracker velocityTracker = this.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.p0 = null;
        }
    }

    private void K0(SavedState savedState) {
        int i = this.m;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.r = savedState.p;
        }
        if (i == -1 || (i & 2) == 2) {
            this.n = savedState.q;
        }
        if (i == -1 || (i & 4) == 4) {
            this.V = savedState.r;
        }
        if (i == -1 || (i & 8) == 8) {
            this.W = savedState.s;
        }
    }

    private void L0(View view, Runnable runnable) {
        if (D0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int b0(View view, int i, int i2) {
        return ab3.c(view, view.getResources().getString(i), l0(i2));
    }

    private void d0() {
        int h0 = h0();
        if (this.n) {
            this.T = Math.max(this.j0 - h0, this.Q);
        } else {
            this.T = this.j0 - h0;
        }
    }

    private float e0(float f2, RoundedCorner roundedCorner) {
        int radius;
        if (roundedCorner != null) {
            radius = roundedCorner.getRadius();
            float f3 = radius;
            if (f3 > 0.0f && f2 > 0.0f) {
                return f3 / f2;
            }
        }
        return 0.0f;
    }

    private void e1(View view) {
        boolean z = (Build.VERSION.SDK_INT < 29 || A0() || this.s) ? false : true;
        if (this.B || this.C || this.D || this.F || this.G || this.H || z) {
            vc3.e(view, new d(z));
        }
    }

    private void f0() {
        this.R = (int) (this.j0 * (1.0f - this.S));
    }

    private float g0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        if (this.v == null || (weakReference = this.k0) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.k0.get();
        if (!x0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        float P = this.v.P();
        roundedCorner = rootWindowInsets.getRoundedCorner(0);
        float e0 = e0(P, roundedCorner);
        float Q = this.v.Q();
        roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
        return Math.max(e0, e0(Q, roundedCorner2));
    }

    private boolean g1() {
        if (this.c0 != null) {
            return this.X || this.a0 == 1;
        }
        return false;
    }

    private int h0() {
        int i;
        return this.s ? Math.min(Math.max(this.t, this.j0 - ((this.i0 * 9) / 16)), this.h0) + this.I : (this.A || this.B || (i = this.z) <= 0) ? this.r + this.I : Math.max(this.r, i + this.u);
    }

    private float i0(int i) {
        float f2;
        float f3;
        int i2 = this.T;
        if (i > i2 || i2 == s0()) {
            int i3 = this.T;
            f2 = i3 - i;
            f3 = this.j0 - i3;
        } else {
            int i4 = this.T;
            f2 = i4 - i;
            f3 = i4 - s0();
        }
        return f2 / f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0() {
        return B0() && C0();
    }

    private void k0(View view, int i) {
        if (view == null) {
            return;
        }
        ab3.d0(view, 524288);
        ab3.d0(view, 262144);
        ab3.d0(view, 1048576);
        int i2 = this.v0.get(i, -1);
        if (i2 != -1) {
            ab3.d0(view, i2);
            this.v0.delete(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1(View view, int i, boolean z) {
        int v0 = v0(i);
        hb3 hb3Var = this.c0;
        if (hb3Var == null || (!z ? hb3Var.R(view, view.getLeft(), v0) : hb3Var.P(view.getLeft(), v0))) {
            d1(i);
            return;
        }
        d1(2);
        n1(i, true);
        this.N.c(i);
    }

    private f1 l0(int i) {
        return new f(i);
    }

    private void l1() {
        WeakReference weakReference = this.k0;
        if (weakReference != null) {
            m1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.l0;
        if (weakReference2 != null) {
            m1((View) weakReference2.get(), 1);
        }
    }

    private void m0(Context context) {
        if (this.L == null) {
            return;
        }
        yi1 yi1Var = new yi1(this.L);
        this.v = yi1Var;
        yi1Var.W(context);
        ColorStateList colorStateList = this.w;
        if (colorStateList != null) {
            this.v.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.v.setTint(typedValue.data);
    }

    private void m1(View view, int i) {
        if (view == null) {
            return;
        }
        k0(view, i);
        if (!this.n && this.a0 != 6) {
            this.v0.put(i, b0(view, gb2.c, 6));
        }
        if (this.V && C0() && this.a0 != 5) {
            I0(view, c1.a.y, 5);
        }
        int i2 = this.a0;
        if (i2 == 3) {
            I0(view, c1.a.x, this.n ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            I0(view, c1.a.w, this.n ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            I0(view, c1.a.x, 4);
            I0(view, c1.a.w, 3);
        }
    }

    private void n0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(g0(), 1.0f);
        this.O = ofFloat;
        ofFloat.setDuration(500L);
        this.O.addUpdateListener(new c());
    }

    private void n1(int i, boolean z) {
        boolean y0;
        ValueAnimator valueAnimator;
        if (i == 2 || this.M == (y0 = y0()) || this.v == null) {
            return;
        }
        this.M = y0;
        if (!z || (valueAnimator = this.O) == null) {
            ValueAnimator valueAnimator2 = this.O;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.O.cancel();
            }
            this.v.j0(this.M ? g0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.O.reverse();
        } else {
            this.O.setFloatValues(this.v.E(), y0 ? g0() : 1.0f);
            this.O.start();
        }
    }

    private void o1(boolean z) {
        Map map;
        WeakReference weakReference = this.k0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.u0 != null) {
                    return;
                } else {
                    this.u0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.k0.get()) {
                    if (z) {
                        this.u0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.o) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.o && (map = this.u0) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.u0.get(childAt)).intValue());
                    }
                }
            }
            if (!z) {
                this.u0 = null;
            } else if (this.o) {
                ((View) this.k0.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p1(boolean z) {
        View view;
        if (this.k0 != null) {
            d0();
            if (this.a0 != 4 || (view = (View) this.k0.get()) == null) {
                return;
            }
            if (z) {
                c1(4);
            } else {
                view.requestLayout();
            }
        }
    }

    public static BottomSheetBehavior q0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior f2 = ((CoordinatorLayout.e) layoutParams).f();
        if (f2 instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) f2;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int r0(int i, int i2, int i3, int i4) {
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

    private int v0(int i) {
        if (i == 3) {
            return s0();
        }
        if (i == 4) {
            return this.T;
        }
        if (i == 5) {
            return this.j0;
        }
        if (i == 6) {
            return this.R;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i);
    }

    private float w0() {
        VelocityTracker velocityTracker = this.p0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.p);
        return this.p0.getYVelocity(this.r0);
    }

    private boolean x0() {
        WeakReference weakReference = this.k0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.k0.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean y0() {
        if (this.a0 == 3) {
            return this.K || x0();
        }
        return false;
    }

    public boolean A0() {
        return this.A;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void B(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.B(coordinatorLayout, view, savedState.a());
        K0(savedState);
        int i = savedState.o;
        if (i == 1 || i == 2) {
            this.a0 = 4;
            this.b0 = 4;
        } else {
            this.a0 = i;
            this.b0 = i;
        }
    }

    public boolean B0() {
        return this.V;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable C(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.C(coordinatorLayout, view), this);
    }

    public boolean C0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.e0 = 0;
        this.f0 = false;
        return (i & 2) != 0;
    }

    public boolean E0() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        if (r4.getTop() <= r2.R) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        r0 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        if (java.lang.Math.abs(r3 - r2.Q) < java.lang.Math.abs(r3 - r2.T)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        if (i1() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.T)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
    
        if (java.lang.Math.abs(r3 - r2.R) < java.lang.Math.abs(r3 - r2.T)) goto L51;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.s0()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.d1(r0)
            return
        Lf:
            boolean r3 = r2.E0()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference r3 = r2.n0
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f0
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.e0
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.n
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.R
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.V
            if (r3 == 0) goto L49
            float r3 = r2.w0()
            boolean r3 = r2.h1(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.e0
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.n
            if (r1 == 0) goto L68
            int r5 = r2.Q
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.T
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.R
            if (r3 >= r1) goto L7e
            int r1 = r2.T
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.i1()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.T
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.n
            if (r3 == 0) goto L94
        L92:
            r0 = r6
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.R
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.T
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = r5
        Laa:
            r3 = 0
            r2.k1(r4, r0, r3)
            r2.f0 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.G(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.a0 == 1 && actionMasked == 0) {
            return true;
        }
        if (g1()) {
            this.c0.G(motionEvent);
        }
        if (actionMasked == 0) {
            J0();
        }
        if (this.p0 == null) {
            this.p0 = VelocityTracker.obtain();
        }
        this.p0.addMovement(motionEvent);
        if (g1() && actionMasked == 2 && !this.d0 && Math.abs(this.s0 - motionEvent.getY()) > this.c0.A()) {
            this.c0.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.d0;
    }

    public void H0(g gVar) {
        this.o0.remove(gVar);
    }

    void M0(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.l0) == null) {
            this.l0 = new WeakReference(view);
            m1(view, 1);
        } else {
            k0((View) weakReference.get(), 1);
            this.l0 = null;
        }
    }

    void N0(BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.m0 = bottomSheetDragHandleView != null ? new WeakReference(bottomSheetDragHandleView) : null;
    }

    public void O0(boolean z) {
        this.X = z;
    }

    public void P0(boolean z) {
        this.Y = z;
    }

    public void Q0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.P = i;
        n1(this.a0, true);
    }

    public void R0(boolean z) {
        if (this.n == z) {
            return;
        }
        this.n = z;
        if (this.k0 != null) {
            d0();
        }
        d1((this.n && this.a0 == 6) ? 3 : this.a0);
        n1(this.a0, true);
        l1();
    }

    public void S0(boolean z) {
        this.A = z;
    }

    public void T0(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.S = f2;
        if (this.k0 != null) {
            f0();
        }
    }

    public void U0(boolean z) {
        if (this.V != z) {
            this.V = z;
            if (!z && this.a0 == 5) {
                c1(4);
            }
            l1();
        }
    }

    public void V0(int i) {
        this.y = i;
    }

    public void W0(int i) {
        this.x = i;
    }

    public void X0(int i) {
        Y0(i, false);
    }

    public final void Y0(int i, boolean z) {
        if (i == -1) {
            if (this.s) {
                return;
            } else {
                this.s = true;
            }
        } else {
            if (!this.s && this.r == i) {
                return;
            }
            this.s = false;
            this.r = Math.max(0, i);
        }
        p1(z);
    }

    public void Z0(int i) {
        this.m = i;
    }

    @Override // defpackage.ci1
    public void a() {
        gi1 gi1Var = this.q0;
        if (gi1Var == null) {
            return;
        }
        kb c2 = gi1Var.c();
        if (c2 == null || Build.VERSION.SDK_INT < 34) {
            c1(this.V ? 5 : 4);
        } else if (this.V) {
            this.q0.h(c2, new b());
        } else {
            this.q0.i(c2, null);
            c1(4);
        }
    }

    public void a1(int i) {
        this.q = i;
    }

    @Override // defpackage.ci1
    public void b(kb kbVar) {
        gi1 gi1Var = this.q0;
        if (gi1Var == null) {
            return;
        }
        gi1Var.l(kbVar);
    }

    public void b1(boolean z) {
        this.W = z;
    }

    @Override // defpackage.ci1
    public void c(kb kbVar) {
        gi1 gi1Var = this.q0;
        if (gi1Var == null) {
            return;
        }
        gi1Var.j(kbVar);
    }

    public void c0(g gVar) {
        if (this.o0.contains(gVar)) {
            return;
        }
        this.o0.add(gVar);
    }

    public void c1(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.V && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.n && v0(i) <= this.Q) ? 3 : i;
        WeakReference weakReference = this.k0;
        if (weakReference == null || weakReference.get() == null) {
            d1(i);
        } else {
            View view = (View) this.k0.get();
            L0(view, new a(view, i2));
        }
    }

    @Override // defpackage.ci1
    public void d() {
        gi1 gi1Var = this.q0;
        if (gi1Var == null) {
            return;
        }
        gi1Var.f();
    }

    void d1(int i) {
        View view;
        if (this.a0 == i) {
            return;
        }
        this.a0 = i;
        if (i == 4 || i == 3 || i == 6 || (this.V && i == 5)) {
            this.b0 = i;
        }
        WeakReference weakReference = this.k0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            o1(true);
        } else if (i == 6 || i == 5 || i == 4) {
            o1(false);
        }
        n1(i, true);
        for (int i2 = 0; i2 < this.o0.size(); i2++) {
            ((g) this.o0.get(i2)).c(view, i);
        }
        l1();
    }

    public boolean f1(long j, float f2) {
        return false;
    }

    boolean h1(View view, float f2) {
        if (this.W) {
            return true;
        }
        if (C0() && view.getTop() >= this.T) {
            return Math.abs((((float) view.getTop()) + (f2 * this.g0)) - ((float) this.T)) / ((float) h0()) > 0.5f;
        }
        return false;
    }

    public boolean i1() {
        return false;
    }

    public boolean j1() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void k(CoordinatorLayout.e eVar) {
        super.k(eVar);
        this.k0 = null;
        this.c0 = null;
        this.q0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void n() {
        super.n();
        this.k0 = null;
        this.c0 = null;
        this.q0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        hb3 hb3Var;
        if (!view.isShown() || !this.X) {
            this.d0 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            J0();
        }
        if (this.p0 == null) {
            this.p0 = VelocityTracker.obtain();
        }
        this.p0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.s0 = y;
            if (this.a0 != 2 && G0(coordinatorLayout, x, y)) {
                this.r0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!F0(coordinatorLayout, x, this.s0)) {
                    this.t0 = true;
                }
            }
            this.d0 = this.r0 == -1 && !coordinatorLayout.F(view, x, this.s0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.t0 = false;
            this.r0 = -1;
            if (this.d0) {
                this.d0 = false;
                return false;
            }
        }
        if (!this.d0 && (hb3Var = this.c0) != null && hb3Var.Q(motionEvent)) {
            return true;
        }
        WeakReference weakReference = this.n0;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        return (actionMasked != 2 || view2 == null || this.d0 || this.a0 == 1 || coordinatorLayout.F(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.c0 == null || (i = this.s0) == -1 || Math.abs(((float) i) - motionEvent.getY()) <= ((float) this.c0.A())) ? false : true;
    }

    void o0(int i) {
        View view = (View) this.k0.get();
        if (view == null || this.o0.isEmpty()) {
            return;
        }
        float i0 = i0(i);
        for (int i2 = 0; i2 < this.o0.size(); i2++) {
            ((g) this.o0.get(i2)).b(view, i0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.k0 == null) {
            this.t = coordinatorLayout.getResources().getDimensionPixelSize(y92.i);
            e1(view);
            ab3.A0(view, new com.google.android.material.bottomsheet.c(view));
            this.k0 = new WeakReference(view);
            this.q0 = new gi1(view);
            yi1 yi1Var = this.v;
            if (yi1Var != null) {
                view.setBackground(yi1Var);
                yi1 yi1Var2 = this.v;
                float f2 = this.U;
                if (f2 == -1.0f) {
                    f2 = view.getElevation();
                }
                yi1Var2.h0(f2);
            } else {
                ColorStateList colorStateList = this.w;
                if (colorStateList != null) {
                    ab3.n0(view, colorStateList);
                }
            }
            l1();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.c0 == null) {
            this.c0 = hb3.p(coordinatorLayout, this.w0);
        }
        int top = view.getTop();
        coordinatorLayout.M(view, i);
        this.i0 = coordinatorLayout.getWidth();
        this.j0 = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.h0 = height;
        int i2 = this.j0;
        int i3 = i2 - height;
        int i4 = this.J;
        if (i3 < i4) {
            if (this.E) {
                int i5 = this.y;
                if (i5 != -1) {
                    i2 = Math.min(i2, i5);
                }
                this.h0 = i2;
            } else {
                int i6 = i2 - i4;
                int i7 = this.y;
                if (i7 != -1) {
                    i6 = Math.min(i6, i7);
                }
                this.h0 = i6;
            }
        }
        this.Q = Math.max(0, this.j0 - this.h0);
        f0();
        d0();
        int i8 = this.a0;
        if (i8 == 3) {
            ab3.U(view, s0());
        } else if (i8 == 6) {
            ab3.U(view, this.R);
        } else if (this.V && i8 == 5) {
            ab3.U(view, this.j0);
        } else if (i8 == 4) {
            ab3.U(view, this.T);
        } else if (i8 == 1 || i8 == 2) {
            ab3.U(view, top - view.getTop());
        }
        n1(this.a0, false);
        this.n0 = new WeakReference(p0(view));
        for (int i9 = 0; i9 < this.o0.size(); i9++) {
            ((g) this.o0.get(i9)).a(view);
        }
        return true;
    }

    View p0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View p0 = p0(viewGroup.getChildAt(i));
                if (p0 != null) {
                    return p0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean q(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(r0(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.x, marginLayoutParams.width), r0(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, this.y, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, float f2, float f3) {
        WeakReference weakReference;
        return E0() && (weakReference = this.n0) != null && view2 == weakReference.get() && (!(this.a0 == 3 || this.Z) || super.s(coordinatorLayout, view, view2, f2, f3));
    }

    public int s0() {
        if (this.n) {
            return this.Q;
        }
        return Math.max(this.P, this.E ? 0 : this.J);
    }

    yi1 t0() {
        return this.v;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.n0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!E0() || view2 == view3) {
            int top = view.getTop();
            int i4 = top - i2;
            if (i2 > 0) {
                if (!this.f0 && !this.Y && view2 == view3 && view2.canScrollVertically(1)) {
                    this.Z = true;
                    return;
                }
                if (i4 < s0()) {
                    int s0 = top - s0();
                    iArr[1] = s0;
                    ab3.U(view, -s0);
                    d1(3);
                } else {
                    if (!this.X) {
                        return;
                    }
                    iArr[1] = i2;
                    ab3.U(view, -i2);
                    d1(1);
                }
            } else if (i2 < 0) {
                boolean canScrollVertically = view2.canScrollVertically(-1);
                if (!this.f0 && !this.Y && view2 == view3 && canScrollVertically) {
                    this.Z = true;
                    return;
                }
                if (!canScrollVertically) {
                    if (i4 > this.T && !j0()) {
                        int i5 = top - this.T;
                        iArr[1] = i5;
                        ab3.U(view, -i5);
                        d1(4);
                    } else {
                        if (!this.X) {
                            return;
                        }
                        iArr[1] = i2;
                        ab3.U(view, -i2);
                        d1(1);
                    }
                }
            }
            o0(view.getTop());
            this.e0 = i2;
            this.f0 = true;
            this.Z = false;
        }
    }

    public int u0() {
        return this.a0;
    }

    public boolean z0() {
        return this.n;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class h {
        private int a;
        private boolean b;
        private final Runnable c;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.b = false;
                hb3 hb3Var = BottomSheetBehavior.this.c0;
                if (hb3Var != null && hb3Var.n(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.a0 == 2) {
                    bottomSheetBehavior.d1(hVar2.a);
                }
            }
        }

        private h() {
            this.c = new a();
        }

        void c(int i) {
            WeakReference weakReference = BottomSheetBehavior.this.k0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            ((View) BottomSheetBehavior.this.k0.get()).postOnAnimation(this.c);
            this.b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final int o;
        int p;
        boolean q;
        boolean r;
        boolean s;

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
            this.p = parcel.readInt();
            this.q = parcel.readInt() == 1;
            this.r = parcel.readInt() == 1;
            this.s = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o);
            parcel.writeInt(this.p);
            parcel.writeInt(this.q ? 1 : 0);
            parcel.writeInt(this.r ? 1 : 0);
            parcel.writeInt(this.s ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.o = bottomSheetBehavior.a0;
            this.p = bottomSheetBehavior.r;
            this.q = bottomSheetBehavior.n;
            this.r = bottomSheetBehavior.V;
            this.s = bottomSheetBehavior.W;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class g {
        public abstract void b(View view, float f);

        public abstract void c(View view, int i);

        void a(View view) {
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.m = 0;
        this.n = true;
        this.o = false;
        this.x = -1;
        this.y = -1;
        this.N = new h(this, null);
        this.S = 0.5f;
        this.U = -1.0f;
        this.X = true;
        this.Y = true;
        this.a0 = 4;
        this.b0 = 4;
        this.g0 = 0.1f;
        this.o0 = new ArrayList();
        this.s0 = -1;
        this.v0 = new SparseIntArray();
        this.w0 = new e();
        this.u = context.getResources().getDimensionPixelSize(y92.M0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tb2.D0);
        int i2 = tb2.H0;
        if (obtainStyledAttributes.hasValue(i2)) {
            this.w = xi1.a(context, obtainStyledAttributes, i2);
        }
        if (obtainStyledAttributes.hasValue(tb2.a1)) {
            this.L = jp2.e(context, attributeSet, m92.g, x0).m();
        }
        m0(context);
        n0();
        this.U = obtainStyledAttributes.getDimension(tb2.G0, -1.0f);
        int i3 = tb2.E0;
        if (obtainStyledAttributes.hasValue(i3)) {
            W0(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        }
        int i4 = tb2.F0;
        if (obtainStyledAttributes.hasValue(i4)) {
            V0(obtainStyledAttributes.getDimensionPixelSize(i4, -1));
        }
        int i5 = tb2.O0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i5);
        if (peekValue != null && (i = peekValue.data) == -1) {
            X0(i);
        } else {
            X0(obtainStyledAttributes.getDimensionPixelSize(i5, -1));
        }
        U0(obtainStyledAttributes.getBoolean(tb2.N0, false));
        S0(obtainStyledAttributes.getBoolean(tb2.S0, false));
        R0(obtainStyledAttributes.getBoolean(tb2.L0, true));
        b1(obtainStyledAttributes.getBoolean(tb2.R0, false));
        O0(obtainStyledAttributes.getBoolean(tb2.I0, true));
        P0(obtainStyledAttributes.getBoolean(tb2.J0, true));
        Z0(obtainStyledAttributes.getInt(tb2.P0, 0));
        T0(obtainStyledAttributes.getFloat(tb2.M0, 0.5f));
        int i6 = tb2.K0;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i6);
        if (peekValue2 != null && peekValue2.type == 16) {
            Q0(peekValue2.data);
        } else {
            Q0(obtainStyledAttributes.getDimensionPixelOffset(i6, 0));
        }
        a1(obtainStyledAttributes.getInt(tb2.Q0, 500));
        this.B = obtainStyledAttributes.getBoolean(tb2.W0, false);
        this.C = obtainStyledAttributes.getBoolean(tb2.X0, false);
        this.D = obtainStyledAttributes.getBoolean(tb2.Y0, false);
        this.E = obtainStyledAttributes.getBoolean(tb2.Z0, true);
        this.F = obtainStyledAttributes.getBoolean(tb2.T0, false);
        this.G = obtainStyledAttributes.getBoolean(tb2.U0, false);
        this.H = obtainStyledAttributes.getBoolean(tb2.V0, false);
        this.K = obtainStyledAttributes.getBoolean(tb2.b1, true);
        obtainStyledAttributes.recycle();
        this.p = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void x(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }
}
