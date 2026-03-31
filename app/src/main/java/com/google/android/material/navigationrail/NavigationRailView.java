package com.google.android.material.navigationrail;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.e0;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import androidx.transition.w;
import com.google.android.material.navigation.NavigationBarView;
import defpackage.bf3;
import defpackage.lb2;
import defpackage.ls1;
import defpackage.m92;
import defpackage.n51;
import defpackage.q5;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.y92;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {
    private static final TimeInterpolator K = new PathInterpolator(0.38f, 1.21f, 0.22f, 1.0f);
    private boolean A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private ls1 J;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final boolean u;
    private boolean v;
    private View w;
    private Boolean x;
    private Boolean y;
    private Boolean z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements vc3.d {
        a() {
        }

        @Override // vc3.d
        public bf3 a(View view, bf3 bf3Var, vc3.e eVar) {
            n51 f = bf3Var.f(bf3.p.e());
            n51 f2 = bf3Var.f(bf3.p.a());
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.t(navigationRailView.x)) {
                eVar.b += f.b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.t(navigationRailView2.y)) {
                eVar.d += f.d;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.t(navigationRailView3.z)) {
                if (vc3.m(view)) {
                    eVar.a += Math.max(f.c, f2.c);
                } else {
                    eVar.a += Math.max(f.a, f2.a);
                }
            }
            eVar.a(view);
            return bf3Var;
        }
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.k0);
    }

    private int getMaxChildWidth() {
        int childCount = getNavigationRailMenuView().getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getNavigationRailMenuView().getChildAt(i2);
            if (childAt.getVisibility() != 8 && !(childAt instanceof com.google.android.material.navigation.b)) {
                i = Math.max(i, childAt.getMeasuredWidth());
            }
        }
        return i;
    }

    private d getNavigationRailMenuView() {
        return (d) getMenuView();
    }

    private void l() {
        View view = (View) getMenuView();
        ls1 ls1Var = new ls1(getContext());
        this.J = ls1Var;
        ls1Var.setPaddingTop(this.q);
        this.J.setScrollingEnabled(this.u);
        this.J.setClipChildren(false);
        this.J.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.J.addView(view);
        if (!this.u) {
            addView(this.J);
            return;
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(this.J);
        scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(scrollView);
    }

    private void o() {
        vc3.e(this, new a());
    }

    private int q(int i, int i2) {
        int min = Math.min(this.s, View.MeasureSpec.getSize(i));
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            return i;
        }
        int max = Math.max(i2, min);
        View view = this.w;
        if (view != null) {
            max = Math.max(max, view.getMeasuredWidth());
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(getSuggestedMinimumWidth(), Math.min(max, this.t)), 1073741824);
    }

    private int r(int i) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    private void setExpanded(boolean z) {
        if (this.A == z) {
            return;
        }
        u();
        this.A = z;
        int i = this.D;
        int i2 = this.B;
        int i3 = this.C;
        int i4 = this.E;
        if (z) {
            i = this.G;
            i2 = this.I;
            i3 = this.F;
            i4 = this.H;
        }
        getNavigationRailMenuView().setItemGravity(i4);
        super.setItemIconGravity(i);
        getNavigationRailMenuView().setItemSpacing(i2);
        getNavigationRailMenuView().setItemMinimumHeight(i3);
        getNavigationRailMenuView().setExpanded(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t(Boolean bool) {
        return bool != null ? bool.booleanValue() : getFitsSystemWindows();
    }

    private void u() {
        if (isLaidOut()) {
            Transition m0 = new ChangeBounds().k0(500L).m0(K);
            Transition k0 = new Fade().k0(100L);
            Transition k02 = new Fade().k0(100L);
            b bVar = new b();
            Transition k03 = new Fade().k0(100L);
            int childCount = getNavigationRailMenuView().getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getNavigationRailMenuView().getChildAt(i);
                if (childAt instanceof com.google.android.material.navigation.c) {
                    com.google.android.material.navigation.c cVar = (com.google.android.material.navigation.c) childAt;
                    m0.w(cVar.getLabelGroup(), true);
                    m0.w(cVar.getExpandedLabelGroup(), true);
                    if (this.A) {
                        k02.d(cVar.getExpandedLabelGroup());
                        k0.d(cVar.getLabelGroup());
                    } else {
                        k02.d(cVar.getLabelGroup());
                        k0.d(cVar.getExpandedLabelGroup());
                    }
                    bVar.d(cVar.getExpandedLabelGroup());
                }
                k03.d(childAt);
            }
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.D0(0);
            transitionSet.v0(m0).v0(k0).v0(bVar);
            if (!this.A) {
                transitionSet.v0(k03);
            }
            TransitionSet transitionSet2 = new TransitionSet();
            transitionSet2.D0(0);
            transitionSet2.v0(k02);
            if (this.A) {
                transitionSet2.v0(k03);
            }
            TransitionSet transitionSet3 = new TransitionSet();
            transitionSet3.D0(1);
            transitionSet3.v0(transitionSet2).v0(transitionSet);
            w.a((ViewGroup) getParent(), transitionSet3);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    protected boolean e() {
        return true;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public boolean g() {
        return true;
    }

    public int getCollapsedItemMinimumHeight() {
        return this.C;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getCollapsedMaxItemCount() {
        return 7;
    }

    public int getExpandedItemMinimumHeight() {
        return this.F;
    }

    public View getHeaderView() {
        return this.w;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemGravity() {
        return getNavigationRailMenuView().getItemGravity();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemIconGravity() {
        return getNavigationRailMenuView().getItemIconGravity();
    }

    public int getItemMinimumHeight() {
        return getNavigationRailMenuView().getItemMinimumHeight();
    }

    public int getItemSpacing() {
        return getNavigationRailMenuView().getItemSpacing();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return Integer.MAX_VALUE;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public boolean getSubmenuDividersEnabled() {
        return this.v;
    }

    public void m(int i) {
        n(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    public void n(View view) {
        s();
        this.w = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = this.r;
        this.J.addView(view, 0, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int r = r(i);
        if (this.A) {
            measureChild(getNavigationRailMenuView(), i, i2);
            View view = this.w;
            if (view != null) {
                measureChild(view, i, i2);
            }
            r = q(i, getMaxChildWidth());
            if (getItemActiveIndicatorExpandedWidth() == -1) {
                getNavigationRailMenuView().q(View.MeasureSpec.getSize(r));
            }
        }
        super.onMeasure(r, i2);
        if (this.J.getMeasuredHeight() < getMeasuredHeight()) {
            measureChild(this.J, r, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public d c(Context context) {
        return new d(context);
    }

    public void s() {
        View view = this.w;
        if (view != null) {
            this.J.removeView(view);
            this.w = null;
        }
    }

    public void setCollapsedItemMinimumHeight(int i) {
        this.C = i;
        if (this.A) {
            return;
        }
        ((d) getMenuView()).setItemMinimumHeight(i);
    }

    public void setCollapsedItemSpacing(int i) {
        this.B = i;
        if (this.A) {
            return;
        }
        getNavigationRailMenuView().setItemSpacing(i);
    }

    public void setExpandedItemMinimumHeight(int i) {
        this.F = i;
        if (this.A) {
            ((d) getMenuView()).setItemMinimumHeight(i);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemGravity(int i) {
        this.E = i;
        this.H = i;
        super.setItemGravity(i);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemIconGravity(int i) {
        this.D = i;
        this.G = i;
        super.setItemIconGravity(i);
    }

    public void setItemMinimumHeight(int i) {
        this.C = i;
        this.F = i;
        ((d) getMenuView()).setItemMinimumHeight(i);
    }

    public void setItemSpacing(int i) {
        this.B = i;
        this.I = i;
        getNavigationRailMenuView().setItemSpacing(i);
    }

    public void setMenuGravity(int i) {
        getNavigationRailMenuView().setMenuGravity(i);
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        getNavigationRailMenuView().setSubmenuDividersEnabled(z);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, lb2.Q);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = false;
        this.C = -1;
        this.D = 0;
        this.E = 49;
        Context context2 = getContext();
        this.I = getContext().getResources().getDimensionPixelSize(y92.O);
        this.H = 8388627;
        this.G = 1;
        e0 j = z03.j(context2, attributeSet, tb2.z7, i, i2, new int[0]);
        int i3 = tb2.B7;
        Resources resources = getResources();
        int i4 = y92.Q0;
        this.q = j.f(i3, resources.getDimensionPixelSize(i4));
        this.r = j.f(tb2.H7, getResources().getDimensionPixelSize(i4));
        this.u = j.a(tb2.O7, false);
        setSubmenuDividersEnabled(j.a(tb2.P7, false));
        l();
        int n = j.n(tb2.G7, 0);
        if (n != 0) {
            m(n);
        }
        setMenuGravity(j.k(tb2.K7, 49));
        int i5 = tb2.I7;
        int f = j.f(i5, -1);
        int f2 = j.f(i5, -1);
        int i6 = tb2.A7;
        f = j.s(i6) ? j.f(i6, -1) : f;
        int i7 = tb2.D7;
        f2 = j.s(i7) ? j.f(i7, -1) : f2;
        setCollapsedItemMinimumHeight(f);
        setExpandedItemMinimumHeight(f2);
        this.s = j.f(tb2.F7, context2.getResources().getDimensionPixelSize(y92.S));
        this.t = j.f(tb2.E7, context2.getResources().getDimensionPixelSize(y92.R));
        int i8 = tb2.N7;
        if (j.s(i8)) {
            this.x = Boolean.valueOf(j.a(i8, false));
        }
        int i9 = tb2.L7;
        if (j.s(i9)) {
            this.y = Boolean.valueOf(j.a(i9, false));
        }
        int i10 = tb2.M7;
        if (j.s(i10)) {
            this.z = Boolean.valueOf(j.a(i10, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(y92.Q);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(y92.P);
        float b = q5.b(0.0f, 1.0f, 0.3f, 1.0f, xi1.f(context2) - 1.0f);
        float c = q5.c(getItemPaddingTop(), dimensionPixelOffset, b);
        float c2 = q5.c(getItemPaddingBottom(), dimensionPixelOffset2, b);
        setItemPaddingTop(Math.round(c));
        setItemPaddingBottom(Math.round(c2));
        setCollapsedItemSpacing(j.f(tb2.J7, 0));
        setExpanded(j.a(tb2.C7, false));
        j.x();
        o();
    }
}
