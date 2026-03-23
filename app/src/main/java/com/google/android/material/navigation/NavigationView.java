package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.e0;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import defpackage.a7;
import defpackage.ak2;
import defpackage.b22;
import defpackage.c02;
import defpackage.c70;
import defpackage.d02;
import defpackage.dj;
import defpackage.gb;
import defpackage.gg0;
import defpackage.he2;
import defpackage.iu0;
import defpackage.ix2;
import defpackage.j22;
import defpackage.k23;
import defpackage.l70;
import defpackage.le2;
import defpackage.md1;
import defpackage.nd1;
import defpackage.od1;
import defpackage.p5;
import defpackage.pd1;
import defpackage.vc1;
import defpackage.wc1;
import defpackage.z03;
import defpackage.zl1;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements vc1 {
    private static final int[] I = {R.attr.state_checked};
    private static final int[] J = {-16842910};
    private static final int K = b22.o;
    private boolean A;
    private int B;
    private final boolean C;
    private final int D;
    private final le2 E;
    private final pd1 F;
    private final wc1 G;
    private final DrawerLayout.e H;
    private final zl1 t;
    private final com.google.android.material.internal.a u;
    private final int v;
    private final int[] w;
    private MenuInflater x;
    private ViewTreeObserver.OnGlobalLayoutListener y;
    private boolean z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends DrawerLayout.f {
        a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final wc1 wc1Var = navigationView.G;
                Objects.requireNonNull(wc1Var);
                view.post(new Runnable() { // from class: cm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        wc1.this.e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.G.f();
                NavigationView.this.s();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.w);
            boolean z = true;
            boolean z2 = NavigationView.this.w[1] == 0;
            NavigationView.this.u.D(z2);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z2 && navigationView2.r());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.w[0] == 0 || NavigationView.this.w[0] + NavigationView.this.getWidth() == 0);
            Activity a = l70.a(NavigationView.this.getContext());
            if (a != null) {
                Rect a2 = k23.a(a);
                boolean z3 = a2.height() - NavigationView.this.getHeight() == NavigationView.this.w[1];
                boolean z4 = Color.alpha(a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z3 && z4 && navigationView3.q());
                if (a2.width() != NavigationView.this.w[0] && a2.width() - NavigationView.this.getWidth() != NavigationView.this.w[0]) {
                    z = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface d {
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.l0);
    }

    private MenuInflater getMenuInflater() {
        if (this.x == null) {
            this.x = new ak2(getContext());
        }
        return this.x;
    }

    private ColorStateList k(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = a7.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(d02.v, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = J;
        return new ColorStateList(new int[][]{iArr, I, FrameLayout.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    private Drawable l(e0 e0Var) {
        return m(e0Var, md1.b(getContext(), e0Var, j22.R7));
    }

    private Drawable m(e0 e0Var, ColorStateList colorStateList) {
        nd1 nd1Var = new nd1(he2.b(getContext(), e0Var.n(j22.P7, 0), e0Var.n(j22.Q7, 0)).m());
        nd1Var.b0(colorStateList);
        return new InsetDrawable((Drawable) nd1Var, e0Var.f(j22.U7, 0), e0Var.f(j22.V7, 0), e0Var.f(j22.T7, 0), e0Var.f(j22.S7, 0));
    }

    private boolean n(e0 e0Var) {
        return e0Var.s(j22.P7) || e0Var.s(j22.Q7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (!this.C || this.B == 0) {
            return;
        }
        this.B = 0;
        t(getWidth(), getHeight());
    }

    private void t(int i, int i2) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.B > 0 || this.C) && (getBackground() instanceof nd1)) {
                boolean z = iu0.b(((DrawerLayout.LayoutParams) getLayoutParams()).a, ix2.C(this)) == 3;
                nd1 nd1Var = (nd1) getBackground();
                he2.b o = nd1Var.E().v().o(this.B);
                if (z) {
                    o.E(0.0f);
                    o.v(0.0f);
                } else {
                    o.I(0.0f);
                    o.z(0.0f);
                }
                he2 m = o.m();
                nd1Var.setShapeAppearanceModel(m);
                this.E.g(this, m);
                this.E.f(this, new RectF(0.0f, 0.0f, i, i2));
                this.E.i(this, true);
            }
        }
    }

    private Pair u() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    private void v() {
        this.y = new c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.y);
    }

    @Override // defpackage.vc1
    public void a() {
        Pair u = u();
        DrawerLayout drawerLayout = (DrawerLayout) u.first;
        gb c2 = this.F.c();
        if (c2 == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.g(this);
            return;
        }
        this.F.h(c2, ((DrawerLayout.LayoutParams) u.second).a, gg0.b(drawerLayout, this), gg0.c(drawerLayout));
    }

    @Override // defpackage.vc1
    public void b(gb gbVar) {
        this.F.l(gbVar, ((DrawerLayout.LayoutParams) u().second).a);
        if (this.C) {
            this.B = p5.c(0, this.D, this.F.a(gbVar.a()));
            t(getWidth(), getHeight());
        }
    }

    @Override // defpackage.vc1
    public void c(gb gbVar) {
        u();
        this.F.j(gbVar);
    }

    @Override // defpackage.vc1
    public void d() {
        u();
        this.F.f();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.E.e(canvas, new dj.a() { // from class: bm1
            @Override // dj.a
            public final void a(Canvas canvas2) {
                super/*android.widget.FrameLayout*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    protected void e(z03 z03Var) {
        this.u.k(z03Var);
    }

    pd1 getBackHelper() {
        return this.F;
    }

    public MenuItem getCheckedItem() {
        return this.u.n();
    }

    public int getDividerInsetEnd() {
        return this.u.o();
    }

    public int getDividerInsetStart() {
        return this.u.p();
    }

    public int getHeaderCount() {
        return this.u.q();
    }

    public Drawable getItemBackground() {
        return this.u.r();
    }

    public int getItemHorizontalPadding() {
        return this.u.s();
    }

    public int getItemIconPadding() {
        return this.u.t();
    }

    public ColorStateList getItemIconTintList() {
        return this.u.w();
    }

    public int getItemMaxLines() {
        return this.u.u();
    }

    public ColorStateList getItemTextColor() {
        return this.u.v();
    }

    public int getItemVerticalPadding() {
        return this.u.x();
    }

    public Menu getMenu() {
        return this.t;
    }

    public int getSubheaderInsetEnd() {
        return this.u.z();
    }

    public int getSubheaderInsetStart() {
        return this.u.A();
    }

    public View o(int i) {
        return this.u.C(i);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        od1.e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.G.b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.O(this.H);
            drawerLayout.b(this.H);
            if (drawerLayout.E(this)) {
                this.G.e();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.y);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).O(this.H);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.v), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.v, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.t.T(savedState.o);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.o = bundle;
        this.t.V(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        t(i, i2);
    }

    public void p(int i) {
        this.u.Y(true);
        getMenuInflater().inflate(i, this.t);
        this.u.Y(false);
        this.u.c(false);
    }

    public boolean q() {
        return this.A;
    }

    public boolean r() {
        return this.z;
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.A = z;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.t.findItem(i);
        if (findItem != null) {
            this.u.E((g) findItem);
        }
    }

    public void setDividerInsetEnd(int i) {
        this.u.F(i);
    }

    public void setDividerInsetStart(int i) {
        this.u.G(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        od1.d(this, f);
    }

    public void setForceCompatClippingEnabled(boolean z) {
        this.E.h(this, z);
    }

    public void setItemBackground(Drawable drawable) {
        this.u.I(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(c70.e(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        this.u.K(i);
    }

    public void setItemHorizontalPaddingResource(int i) {
        this.u.K(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        this.u.L(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.u.L(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        this.u.M(i);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.u.N(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.u.O(i);
    }

    public void setItemTextAppearance(int i) {
        this.u.P(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.u.Q(z);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.u.R(colorStateList);
    }

    public void setItemVerticalPadding(int i) {
        this.u.S(i);
    }

    public void setItemVerticalPaddingResource(int i) {
        this.u.S(getResources().getDimensionPixelSize(i));
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        com.google.android.material.internal.a aVar = this.u;
        if (aVar != null) {
            aVar.T(i);
        }
    }

    public void setSubheaderInsetEnd(int i) {
        this.u.V(i);
    }

    public void setSubheaderInsetStart(int i) {
        this.u.W(i);
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.z = z;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Bundle o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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
            this.o = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.o);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NavigationView(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.t.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.u.E((g) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements e.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(e eVar, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(e eVar) {
        }
    }

    public void setNavigationItemSelectedListener(d dVar) {
    }
}
