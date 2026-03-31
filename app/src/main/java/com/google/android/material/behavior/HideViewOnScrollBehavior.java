package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import defpackage.he3;
import defpackage.i80;
import defpackage.m92;
import defpackage.q5;
import defpackage.rm1;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private static final int A = m92.V;
    private static final int B = m92.Y;
    private static final int C = m92.f0;
    private d m;
    private AccessibilityManager n;
    private AccessibilityManager.TouchExplorationStateChangeListener o;
    private boolean p;
    private final LinkedHashSet q;
    private int r;
    private int s;
    private TimeInterpolator t;
    private TimeInterpolator u;
    private int v;
    private int w;
    private int x;
    private ViewPropertyAnimator y;
    private boolean z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.y = null;
        }
    }

    public HideViewOnScrollBehavior() {
        this.p = true;
        this.q = new LinkedHashSet();
        this.v = 0;
        this.w = 2;
        this.x = 0;
        this.z = false;
    }

    public static /* synthetic */ void I(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z) {
        if (hideViewOnScrollBehavior.p && z && hideViewOnScrollBehavior.S()) {
            hideViewOnScrollBehavior.V(view);
        }
    }

    private void N(View view, int i, long j, TimeInterpolator timeInterpolator) {
        this.y = this.m.d(view, i).setInterpolator(timeInterpolator).setDuration(j).setListener(new b());
    }

    private void O(final View view) {
        if (this.n == null) {
            this.n = (AccessibilityManager) i80.j(view.getContext(), AccessibilityManager.class);
        }
        if (this.n == null || this.o != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: d01
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                HideViewOnScrollBehavior.I(HideViewOnScrollBehavior.this, view, z);
            }
        };
        this.o = touchExplorationStateChangeListener;
        this.n.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new a());
    }

    private boolean P(int i) {
        return i == 80 || i == 81;
    }

    private boolean Q(int i) {
        return i == 3 || i == 19;
    }

    private void T(View view, int i) {
        if (this.z) {
            return;
        }
        int i2 = ((CoordinatorLayout.e) view.getLayoutParams()).c;
        if (P(i2)) {
            U(1);
        } else {
            U(Q(Gravity.getAbsoluteGravity(i2, i)) ? 2 : 0);
        }
    }

    private void U(int i) {
        d dVar = this.m;
        if (dVar == null || dVar.c() != i) {
            if (i == 0) {
                this.m = new c();
                return;
            }
            if (i == 1) {
                this.m = new com.google.android.material.behavior.a();
                return;
            }
            if (i == 2) {
                this.m = new com.google.android.material.behavior.b();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i + ". Must be 0, 1 or 2.");
        }
    }

    private void Z(View view, int i) {
        this.w = i;
        Iterator it = this.q.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return i == 2;
    }

    public boolean R() {
        return this.w == 2;
    }

    public boolean S() {
        return this.w == 1;
    }

    public void V(View view) {
        W(view, true);
    }

    public void W(View view, boolean z) {
        if (R()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        Z(view, 2);
        int b2 = this.m.b();
        if (z) {
            N(view, b2, this.r, this.t);
        } else {
            this.m.e(view, b2);
        }
    }

    public void X(View view) {
        Y(view, true);
    }

    public void Y(View view, boolean z) {
        AccessibilityManager accessibilityManager;
        if (S()) {
            return;
        }
        if (this.p && (accessibilityManager = this.n) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        Z(view, 1);
        int i = this.v + this.x;
        if (z) {
            N(view, i, this.s, this.u);
        } else {
            this.m.e(view, i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        O(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        T(view, i);
        this.v = this.m.a(view, marginLayoutParams);
        this.r = rm1.f(view.getContext(), A, 225);
        this.s = rm1.f(view.getContext(), B, 175);
        Context context = view.getContext();
        int i2 = C;
        this.t = rm1.g(context, i2, q5.d);
        this.u = rm1.g(view.getContext(), i2, q5.c);
        return super.p(coordinatorLayout, view, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void x(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            X(view);
        } else if (i2 < 0) {
            V(view);
        }
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = true;
        this.q = new LinkedHashSet();
        this.v = 0;
        this.w = 2;
        this.x = 0;
        this.z = false;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideViewOnScrollBehavior.this.o == null || HideViewOnScrollBehavior.this.n == null) {
                return;
            }
            HideViewOnScrollBehavior.this.n.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.o);
            HideViewOnScrollBehavior.this.o = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
