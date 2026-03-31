package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import defpackage.he3;
import defpackage.i80;
import defpackage.m92;
import defpackage.q5;
import defpackage.rm1;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private final LinkedHashSet m;
    private int n;
    private int o;
    private TimeInterpolator p;
    private TimeInterpolator q;
    private int r;
    private AccessibilityManager s;
    private AccessibilityManager.TouchExplorationStateChangeListener t;
    private boolean u;
    private int v;
    private int w;
    private ViewPropertyAnimator x;
    private static final int y = m92.V;
    private static final int z = m92.Y;
    private static final int A = m92.f0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.x = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.m = new LinkedHashSet();
        this.r = 0;
        this.u = true;
        this.v = 2;
        this.w = 0;
    }

    public static /* synthetic */ void I(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z2) {
        if (!z2) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.P()) {
            hideBottomViewOnScrollBehavior.U(view);
        }
    }

    private void N(View view, int i, long j, TimeInterpolator timeInterpolator) {
        this.x = view.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new b());
    }

    private void O(final View view) {
        if (this.s == null) {
            this.s = (AccessibilityManager) i80.j(view.getContext(), AccessibilityManager.class);
        }
        if (this.s == null || this.t != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: c01
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                HideBottomViewOnScrollBehavior.I(HideBottomViewOnScrollBehavior.this, view, z2);
            }
        };
        this.t = touchExplorationStateChangeListener;
        this.s.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new a());
    }

    private void W(View view, int i) {
        this.v = i;
        Iterator it = this.m.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return i == 2;
    }

    public boolean P() {
        return this.v == 1;
    }

    public boolean Q() {
        return this.v == 2;
    }

    public void R(View view, int i) {
        this.w = i;
        if (this.v == 1) {
            view.setTranslationY(this.r + i);
        }
    }

    public void S(View view) {
        T(view, true);
    }

    public void T(View view, boolean z2) {
        AccessibilityManager accessibilityManager;
        if (P()) {
            return;
        }
        if (this.u && (accessibilityManager = this.s) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        W(view, 1);
        int i = this.r + this.w;
        if (z2) {
            N(view, i, this.o, this.q);
        } else {
            view.setTranslationY(i);
        }
    }

    public void U(View view) {
        V(view, true);
    }

    public void V(View view, boolean z2) {
        if (Q()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        W(view, 2);
        if (z2) {
            N(view, 0, this.n, this.p);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.r = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.n = rm1.f(view.getContext(), y, 225);
        this.o = rm1.f(view.getContext(), z, 175);
        Context context = view.getContext();
        int i2 = A;
        this.p = rm1.g(context, i2, q5.d);
        this.q = rm1.g(view.getContext(), i2, q5.c);
        O(view);
        return super.p(coordinatorLayout, view, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void x(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            S(view);
        } else if (i2 < 0) {
            U(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new LinkedHashSet();
        this.r = 0;
        this.u = true;
        this.v = 2;
        this.w = 0;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideBottomViewOnScrollBehavior.this.t == null || HideBottomViewOnScrollBehavior.this.s == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.s.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.t);
            HideBottomViewOnScrollBehavior.this.t = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
