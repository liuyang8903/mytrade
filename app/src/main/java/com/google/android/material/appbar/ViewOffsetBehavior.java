package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private a m;
    private int n;
    private int o;

    public ViewOffsetBehavior() {
        this.n = 0;
        this.o = 0;
    }

    public int I() {
        a aVar = this.m;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    protected void J(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.M(view, i);
    }

    public boolean K(int i) {
        a aVar = this.m;
        if (aVar != null) {
            return aVar.f(i);
        }
        this.n = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        J(coordinatorLayout, view, i);
        if (this.m == null) {
            this.m = new a(view);
        }
        this.m.d();
        this.m.a();
        int i2 = this.n;
        if (i2 != 0) {
            this.m.f(i2);
            this.n = 0;
        }
        int i3 = this.o;
        if (i3 == 0) {
            return true;
        }
        this.m.e(i3);
        this.o = 0;
        return true;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 0;
        this.o = 0;
    }
}
