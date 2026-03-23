package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.e0;
import com.google.android.material.navigation.NavigationBarView;
import defpackage.az2;
import defpackage.b22;
import defpackage.c02;
import defpackage.c11;
import defpackage.ix2;
import defpackage.j22;
import defpackage.md1;
import defpackage.o02;
import defpackage.p5;
import defpackage.xo2;
import defpackage.z03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {
    private final int q;
    private View r;
    private Boolean s;
    private Boolean t;
    private Boolean u;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements az2.d {
        a() {
        }

        @Override // az2.d
        public z03 a(View view, z03 z03Var, az2.e eVar) {
            c11 f = z03Var.f(z03.m.d());
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.p(navigationRailView.s)) {
                eVar.b += f.b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.p(navigationRailView2.t)) {
                eVar.d += f.d;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.p(navigationRailView3.u)) {
                eVar.a += az2.o(view) ? f.c : f.a;
            }
            eVar.a(view);
            return z03Var;
        }
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.k0);
    }

    private b getNavigationRailMenuView() {
        return (b) getMenuView();
    }

    private void k() {
        az2.e(this, new a());
    }

    private boolean m() {
        View view = this.r;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    private int n(int i) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p(Boolean bool) {
        return bool != null ? bool.booleanValue() : ix2.z(this);
    }

    public View getHeaderView() {
        return this.r;
    }

    public int getItemMinimumHeight() {
        return ((b) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public void i(int i) {
        j(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    public void j(View view) {
        o();
        this.r = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.q;
        addView(view, 0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public b c(Context context) {
        return new b(context);
    }

    public void o() {
        View view = this.r;
        if (view != null) {
            removeView(view);
            this.r = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b navigationRailMenuView = getNavigationRailMenuView();
        int i5 = 0;
        if (m()) {
            int bottom = this.r.getBottom() + this.q;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i5 = bottom - top;
            }
        } else if (navigationRailMenuView.n()) {
            i5 = this.q;
        }
        if (i5 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i5, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int n = n(i);
        super.onMeasure(n, i2);
        if (m()) {
            measureChild(getNavigationRailMenuView(), n, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.r.getMeasuredHeight()) - this.q, Integer.MIN_VALUE));
        }
    }

    public void setItemMinimumHeight(int i) {
        ((b) getMenuView()).setItemMinimumHeight(i);
    }

    public void setMenuGravity(int i) {
        getNavigationRailMenuView().setMenuGravity(i);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, b22.N);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.s = null;
        this.t = null;
        this.u = null;
        this.q = getResources().getDimensionPixelSize(o02.I0);
        Context context2 = getContext();
        e0 j = xo2.j(context2, attributeSet, j22.r7, i, i2, new int[0]);
        int n = j.n(j22.s7, 0);
        if (n != 0) {
            i(n);
        }
        setMenuGravity(j.k(j22.u7, 49));
        int i3 = j22.t7;
        if (j.s(i3)) {
            setItemMinimumHeight(j.f(i3, -1));
        }
        int i4 = j22.x7;
        if (j.s(i4)) {
            this.s = Boolean.valueOf(j.a(i4, false));
        }
        int i5 = j22.v7;
        if (j.s(i5)) {
            this.t = Boolean.valueOf(j.a(i5, false));
        }
        int i6 = j22.w7;
        if (j.s(i6)) {
            this.u = Boolean.valueOf(j.a(i6, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(o02.K);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(o02.J);
        float b = p5.b(0.0f, 1.0f, 0.3f, 1.0f, md1.f(context2) - 1.0f);
        float c = p5.c(getItemPaddingTop(), dimensionPixelOffset, b);
        float c2 = p5.c(getItemPaddingBottom(), dimensionPixelOffset2, b);
        setItemPaddingTop(Math.round(c));
        setItemPaddingBottom(Math.round(c2));
        j.x();
        k();
    }
}
