package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.da2;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n92;
import defpackage.pi1;
import defpackage.rh0;
import defpackage.v03;
import defpackage.y23;
import defpackage.y92;
import defpackage.yi1;
import defpackage.zi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SearchBar extends Toolbar {
    private static final int F0 = lb2.y;
    private boolean A0;
    private int B0;
    private ActionMenuView C0;
    private ImageButton D0;
    private final AppBarLayout.e E0;
    private final TextView i0;
    private final TextView j0;
    private final FrameLayout k0;
    private final int l0;
    private boolean m0;
    private final ColorStateList n0;
    private final boolean o0;
    private final boolean p0;
    private final com.google.android.material.search.a q0;
    private final Drawable r0;
    private final boolean s0;
    private final boolean t0;
    private View u0;
    private Integer v0;
    private Drawable w0;
    private int x0;
    private boolean y0;
    private yi1 z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.o);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AppBarLayout.e {
        a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.e
        public void a(float f, int i, float f2) {
            if (SearchBar.this.n0 != null) {
                SearchBar.this.z0.i0(ColorStateList.valueOf(pi1.j(SearchBar.this.l0, SearchBar.this.n0.getDefaultColor(), f2)));
            }
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.O);
    }

    private void W() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists == null || this.n0 == null) {
            return;
        }
        appBarLayoutParentIfExists.c(this.E0);
    }

    private int X(int i, int i2) {
        return i == 0 ? i2 : i;
    }

    private ActionMenuView Y() {
        if (this.C0 == null) {
            this.C0 = y23.a(this);
        }
        return this.C0;
    }

    private ImageButton Z() {
        if (this.D0 == null) {
            this.D0 = y23.d(this);
        }
        return this.D0;
    }

    private void a0(jp2 jp2Var, int i, float f, float f2, int i2) {
        yi1 yi1Var = new yi1(jp2Var);
        this.z0 = yi1Var;
        yi1Var.W(getContext());
        this.z0.h0(f);
        if (f2 >= 0.0f) {
            this.z0.s0(f2, i2);
        }
        int d = pi1.d(this, n92.t);
        this.z0.i0(ColorStateList.valueOf(i));
        ColorStateList valueOf = ColorStateList.valueOf(d);
        yi1 yi1Var2 = this.z0;
        setBackground(new RippleDrawable(valueOf, yi1Var2, yi1Var2));
    }

    private void b0() {
        setNavigationIcon(getNavigationIcon() == null ? this.r0 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    private void c0(int i, String str, String str2) {
        if (i != -1) {
            v03.o(this.i0, i);
            v03.o(this.j0, i);
        }
        setText(str);
        setHint(str2);
        setTextCentered(this.A0);
    }

    private void d0(View view, int i, int i2, int i3, int i4) {
        if (getLayoutDirection() == 1) {
            view.layout(getMeasuredWidth() - i3, i2, getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    private void e0() {
        int measuredWidth = (getMeasuredWidth() / 2) - (this.k0.getMeasuredWidth() / 2);
        int measuredWidth2 = this.k0.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (getMeasuredHeight() / 2) - (this.k0.getMeasuredHeight() / 2);
        int measuredHeight2 = this.k0.getMeasuredHeight() + measuredHeight;
        boolean z = getLayoutDirection() == 1;
        ActionMenuView Y = Y();
        ImageButton Z = Z();
        int measuredWidth3 = (this.k0.getMeasuredWidth() / 2) - (this.i0.getMeasuredWidth() / 2);
        int measuredWidth4 = this.i0.getMeasuredWidth() + measuredWidth3;
        int i = measuredWidth3 + measuredWidth;
        int i2 = measuredWidth4 + measuredWidth;
        ActionMenuView actionMenuView = z ? Y : Z;
        if (z) {
            Y = Z;
        }
        int max = actionMenuView != null ? Math.max(actionMenuView.getRight() - i, 0) : 0;
        int i3 = i + max;
        int i4 = i2 + max;
        int max2 = Y != null ? Math.max(i4 - Y.getLeft(), 0) : 0;
        int i5 = i3 - max2;
        int i6 = i4 - max2;
        int max3 = ((max - max2) + Math.max(Math.max(getPaddingLeft() - i5, getContentInsetLeft() - i5), 0)) - Math.max(Math.max(i6 - (getMeasuredWidth() - getPaddingRight()), i6 - (getMeasuredWidth() - getContentInsetRight())), 0);
        this.k0.layout(measuredWidth + max3, measuredHeight, measuredWidth2 + max3, measuredHeight2);
    }

    private void f0(View view) {
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i = measuredWidth2 + measuredWidth;
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        d0(view, measuredWidth2, measuredHeight2, i, measuredHeight2 + measuredHeight);
    }

    private Drawable g0(Drawable drawable) {
        int d;
        if (!this.s0 || drawable == null) {
            return drawable;
        }
        Integer num = this.v0;
        if (num != null) {
            d = num.intValue();
        } else {
            d = pi1.d(this, drawable == this.r0 ? m92.n : m92.m);
        }
        Drawable r = rh0.r(drawable.mutate());
        r.setTint(d);
        return r;
    }

    private AppBarLayout getAppBarLayoutParentIfExists() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    private void h0(int i, int i2) {
        View view = this.u0;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    private void i0() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.y(this.E0);
        }
    }

    private void j0() {
        if (this.p0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(y92.T);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = X(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = X(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = X(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = X(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    private void k0() {
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        boolean z = getLayoutDirection() == 1;
        ImageButton d = y23.d(this);
        int width = (d == null || !d.isClickable()) ? 0 : z ? getWidth() - d.getLeft() : d.getRight();
        ActionMenuView a2 = y23.a(this);
        int right = a2 != null ? z ? a2.getRight() : getWidth() - a2.getLeft() : 0;
        float f = -(z ? right : width);
        if (!z) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, 0.0f, -width, 0.0f);
    }

    private void l0() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.y0) {
                if (layoutParams.c() == 0) {
                    layoutParams.g(53);
                }
            } else if (layoutParams.c() == 53) {
                layoutParams.g(0);
            }
        }
    }

    private void n0(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton d = y23.d(this);
        if (d == null) {
            return;
        }
        d.setClickable(!z);
        d.setFocusable(!z);
        Drawable background = d.getBackground();
        if (background != null) {
            this.w0 = background;
        }
        d.setBackgroundDrawable(z ? null : this.w0);
        k0();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.o0 && this.u0 == null && !(view instanceof ActionMenuView)) {
            this.u0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i, layoutParams);
    }

    public View getCenterView() {
        return this.u0;
    }

    float getCompatElevation() {
        yi1 yi1Var = this.z0;
        return yi1Var != null ? yi1Var.C() : getElevation();
    }

    public float getCornerSize() {
        return this.z0.P();
    }

    protected int getDefaultMarginVerticalResource() {
        return y92.U;
    }

    protected int getDefaultNavigationIconResource() {
        return da2.d;
    }

    public CharSequence getHint() {
        return this.i0.getHint();
    }

    public int getMaxWidth() {
        return this.B0;
    }

    int getMenuResId() {
        return this.x0;
    }

    TextView getPlaceholderTextView() {
        return this.j0;
    }

    public int getStrokeColor() {
        return this.z0.L().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.z0.N();
    }

    public CharSequence getText() {
        return this.i0.getText();
    }

    public boolean getTextCentered() {
        return this.A0;
    }

    public TextView getTextView() {
        return this.i0;
    }

    public void m0() {
        this.q0.b(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zi1.f(this, this.z0);
        j0();
        l0();
        if (this.m0) {
            W();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (isEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.u0;
        if (view != null) {
            f0(view);
        }
        k0();
        if (this.i0 == null || !this.A0) {
            return;
        }
        e0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.B0;
        if (i3 >= 0 && i3 < View.MeasureSpec.getSize(i)) {
            i = View.MeasureSpec.makeMeasureSpec(this.B0, View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        h0(i, i2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setText(savedState.o);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.o = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.u0;
        if (view2 != null) {
            removeView(view2);
            this.u0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.y0 = z;
        l0();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        yi1 yi1Var = this.z0;
        if (yi1Var != null) {
            yi1Var.h0(f);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.i0.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z) {
        this.m0 = z;
        if (z) {
            W();
        } else {
            i0();
        }
    }

    public void setMaxWidth(int i) {
        if (this.B0 != i) {
            this.B0 = i;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(g0(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.t0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.q0.a(z);
    }

    void setPlaceholderText(String str) {
        this.j0.setText(str);
    }

    public void setStrokeColor(int i) {
        if (getStrokeColor() != i) {
            this.z0.u0(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.z0.v0(f);
        }
    }

    public void setText(CharSequence charSequence) {
        this.i0.setText(charSequence);
        this.j0.setText(charSequence);
    }

    public void setTextCentered(boolean z) {
        this.A0 = z;
        TextView textView = this.i0;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.gravity = 1;
            this.i0.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            this.i0.setGravity(0);
        }
        this.i0.setLayoutParams(layoutParams);
        this.j0.setLayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i) {
        super.z(i);
        this.x0 = i;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        private boolean t;

        public ScrollingViewBehavior() {
            this.t = false;
        }

        private void Y(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        protected boolean T() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean l = super.l(coordinatorLayout, view, view2);
            if (!this.t && (view2 instanceof AppBarLayout)) {
                this.t = true;
                Y((AppBarLayout) view2);
            }
            return l;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.t = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SearchBar(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setHint(int i) {
        this.i0.setHint(i);
    }

    public void setText(int i) {
        this.i0.setText(i);
        this.j0.setText(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
