package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.kn0;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    private int m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View m;
        final /* synthetic */ int n;
        final /* synthetic */ kn0 o;

        a(View view, int i, kn0 kn0Var) {
            this.m = view;
            this.n = i;
            this.o = kn0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.m.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.m == this.n) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                kn0 kn0Var = this.o;
                expandableBehavior.L((View) kn0Var, this.m, kn0Var.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.m = 0;
    }

    private boolean J(boolean z) {
        if (!z) {
            return this.m == 1;
        }
        int i = this.m;
        return i == 0 || i == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected kn0 K(CoordinatorLayout coordinatorLayout, View view) {
        List v = coordinatorLayout.v(view);
        int size = v.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) v.get(i);
            if (i(coordinatorLayout, view, view2)) {
                return (kn0) view2;
            }
        }
        return null;
    }

    protected abstract boolean L(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean i(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        kn0 kn0Var = (kn0) view2;
        if (!J(kn0Var.a())) {
            return false;
        }
        this.m = kn0Var.a() ? 1 : 2;
        return L((View) kn0Var, view, kn0Var.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        kn0 K;
        if (view.isLaidOut() || (K = K(coordinatorLayout, view)) == null || !J(K.a())) {
            return false;
        }
        int i2 = K.a() ? 1 : 2;
        this.m = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i2, K));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = 0;
    }
}
