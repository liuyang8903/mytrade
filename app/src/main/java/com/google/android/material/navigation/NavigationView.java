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
import android.view.Gravity;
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
import defpackage.bf3;
import defpackage.bj1;
import defpackage.ci1;
import defpackage.di1;
import defpackage.ji0;
import defpackage.jp2;
import defpackage.kb;
import defpackage.ks1;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n92;
import defpackage.np2;
import defpackage.og3;
import defpackage.q5;
import defpackage.q80;
import defpackage.tb2;
import defpackage.uj;
import defpackage.xi1;
import defpackage.yi1;
import defpackage.zi1;
import defpackage.zv2;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements ci1 {
    private static final int[] K = {R.attr.state_checked};
    private static final int[] L = {-16842910};
    private static final int M = lb2.m;
    private boolean A;
    private boolean B;
    private boolean C;
    private int D;
    private final boolean E;
    private final int F;
    private final np2 G;
    private final bj1 H;
    private final di1 I;
    private final DrawerLayout.e J;
    private final ks1 t;
    private final com.google.android.material.internal.a u;
    private final int v;
    private final int[] w;
    private MenuInflater x;
    private ViewTreeObserver.OnGlobalLayoutListener y;
    private boolean z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends DrawerLayout.f {
        a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final di1 di1Var = navigationView.I;
                Objects.requireNonNull(di1Var);
                view.post(new Runnable() { // from class: os1
                    @Override // java.lang.Runnable
                    public final void run() {
                        di1.this.e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.I.f();
                NavigationView.this.u();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            navigationView2.setDrawTopInsetForeground(z2 && navigationView2.t());
            boolean z3 = NavigationView.this.getLayoutDirection() == 1;
            boolean z4 = NavigationView.this.w[0] == 0 || NavigationView.this.w[0] + NavigationView.this.getWidth() == 0;
            NavigationView navigationView3 = NavigationView.this;
            navigationView3.setDrawLeftInsetForeground(z4 && (!z3 ? !navigationView3.s() : !navigationView3.r()));
            Activity a = q80.a(NavigationView.this.getContext());
            if (a != null) {
                Rect a2 = og3.a(a);
                boolean z5 = a2.height() - NavigationView.this.getHeight() == NavigationView.this.w[1];
                boolean z6 = Color.alpha(a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView4 = NavigationView.this;
                navigationView4.setDrawBottomInsetForeground(z5 && z6 && navigationView4.q());
                boolean z7 = a2.width() == NavigationView.this.w[0] || a2.width() - NavigationView.this.getWidth() == NavigationView.this.w[0];
                NavigationView navigationView5 = NavigationView.this;
                if (!z7 || (!z3 ? !navigationView5.r() : !navigationView5.s())) {
                    z = false;
                }
                navigationView5.setDrawRightInsetForeground(z);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface d {
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.l0);
    }

    private MenuInflater getMenuInflater() {
        if (this.x == null) {
            this.x = new zv2(getContext());
        }
        return this.x;
    }

    private ColorStateList k(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = a7.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(n92.w, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = L;
        return new ColorStateList(new int[][]{iArr, K, FrameLayout.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    private Drawable l(e0 e0Var) {
        return m(e0Var, xi1.b(getContext(), e0Var, tb2.k8));
    }

    private Drawable m(e0 e0Var, ColorStateList colorStateList) {
        yi1 yi1Var = new yi1(jp2.b(getContext(), e0Var.n(tb2.i8, 0), e0Var.n(tb2.j8, 0)).m());
        yi1Var.i0(colorStateList);
        return new InsetDrawable((Drawable) yi1Var, e0Var.f(tb2.n8, 0), e0Var.f(tb2.o8, 0), e0Var.f(tb2.m8, 0), e0Var.f(tb2.l8, 0));
    }

    private boolean n(e0 e0Var) {
        return e0Var.s(tb2.i8) || e0Var.s(tb2.j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (!this.E || this.D == 0) {
            return;
        }
        this.D = 0;
        v(getWidth(), getHeight());
    }

    private void v(int i, int i2) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.D > 0 || this.E) && (getBackground() instanceof yi1)) {
                boolean z = Gravity.getAbsoluteGravity(((DrawerLayout.LayoutParams) getLayoutParams()).a, getLayoutDirection()) == 3;
                yi1 yi1Var = (yi1) getBackground();
                jp2.b o = yi1Var.K().w().o(this.D);
                if (z) {
                    o.E(0.0f);
                    o.v(0.0f);
                } else {
                    o.I(0.0f);
                    o.z(0.0f);
                }
                jp2 m = o.m();
                yi1Var.setShapeAppearanceModel(m);
                this.G.g(this, m);
                this.G.f(this, new RectF(0.0f, 0.0f, i, i2));
                this.G.i(this, true);
            }
        }
    }

    private Pair w() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    private void x() {
        this.y = new c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.y);
    }

    @Override // defpackage.ci1
    public void a() {
        Pair w = w();
        DrawerLayout drawerLayout = (DrawerLayout) w.first;
        kb c2 = this.H.c();
        if (c2 == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.g(this);
            return;
        }
        this.H.h(c2, ((DrawerLayout.LayoutParams) w.second).a, ji0.b(drawerLayout, this), ji0.c(drawerLayout));
    }

    @Override // defpackage.ci1
    public void b(kb kbVar) {
        this.H.l(kbVar, ((DrawerLayout.LayoutParams) w().second).a);
        if (this.E) {
            this.D = q5.c(0, this.F, this.H.a(kbVar.a()));
            v(getWidth(), getHeight());
        }
    }

    @Override // defpackage.ci1
    public void c(kb kbVar) {
        w();
        this.H.j(kbVar);
    }

    @Override // defpackage.ci1
    public void d() {
        w();
        this.H.f();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.G.e(canvas, new uj.a() { // from class: ns1
            @Override // uj.a
            public final void a(Canvas canvas2) {
                super/*android.widget.FrameLayout*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    protected void e(bf3 bf3Var) {
        this.u.k(bf3Var);
    }

    bj1 getBackHelper() {
        return this.H;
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
        zi1.e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.I.b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.O(this.J);
            drawerLayout.b(this.J);
            if (drawerLayout.E(this)) {
                this.I.e();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.y);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).O(this.J);
        }
        this.I.f();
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
        v(i, i2);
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
        return this.C;
    }

    public boolean s() {
        return this.B;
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
        zi1.d(this, f);
    }

    public void setEndInsetScrimEnabled(boolean z) {
        this.C = z;
    }

    public void setForceCompatClippingEnabled(boolean z) {
        this.G.h(this, z);
    }

    public void setItemBackground(Drawable drawable) {
        this.u.I(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(getContext().getDrawable(i));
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

    public void setStartInsetScrimEnabled(boolean z) {
        this.B = z;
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

    public boolean t() {
        return this.z;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Bundle o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            Method dump skipped, instructions count: 586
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements e.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
        }
    }

    public void setNavigationItemSelectedListener(d dVar) {
    }
}
