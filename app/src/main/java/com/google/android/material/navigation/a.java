package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import defpackage.b12;
import defpackage.c02;
import defpackage.c70;
import defpackage.ix2;
import defpackage.j1;
import defpackage.lf0;
import defpackage.md1;
import defpackage.n12;
import defpackage.nq2;
import defpackage.o02;
import defpackage.p5;
import defpackage.qg1;
import defpackage.r52;
import defpackage.so2;
import defpackage.t02;
import defpackage.vu1;
import defpackage.w12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a extends FrameLayout implements k.a {
    private static final int[] S = {R.attr.state_checked};
    private static final d T;
    private static final d U;
    private final ViewGroup A;
    private final TextView B;
    private final TextView C;
    private int D;
    private int E;
    private g F;
    private ColorStateList G;
    private Drawable H;
    private Drawable I;
    private ValueAnimator J;
    private d K;
    private float L;
    private boolean M;
    private int N;
    private int O;
    private boolean P;
    private int Q;
    private com.google.android.material.badge.a R;
    private boolean m;
    private ColorStateList n;
    Drawable o;
    private int p;
    private int q;
    private int r;
    private float s;
    private float t;
    private float u;
    private int v;
    private boolean w;
    private final FrameLayout x;
    private final View y;
    private final ImageView z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.material.navigation.a$a, reason: collision with other inner class name */
    class ViewOnLayoutChangeListenerC0082a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0082a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (a.this.z.getVisibility() == 0) {
                a aVar = a.this;
                aVar.w(aVar.z);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        final /* synthetic */ int m;

        b(int i) {
            this.m = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.x(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float a;

        c(float f) {
            this.a = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d {
        private d() {
        }

        protected float a(float f, float f2) {
            return p5.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f);
        }

        protected float b(float f, float f2) {
            return p5.a(0.4f, 1.0f, f);
        }

        protected float c(float f, float f2) {
            return 1.0f;
        }

        public void d(float f, float f2, View view) {
            view.setScaleX(b(f, f2));
            view.setScaleY(c(f, f2));
            view.setAlpha(a(f, f2));
        }

        /* synthetic */ d(ViewOnLayoutChangeListenerC0082a viewOnLayoutChangeListenerC0082a) {
            this();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e extends d {
        private e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.a.d
        protected float c(float f, float f2) {
            return b(f, f2);
        }

        /* synthetic */ e(ViewOnLayoutChangeListenerC0082a viewOnLayoutChangeListenerC0082a) {
            this();
        }
    }

    static {
        ViewOnLayoutChangeListenerC0082a viewOnLayoutChangeListenerC0082a = null;
        T = new d(viewOnLayoutChangeListenerC0082a);
        U = new e(viewOnLayoutChangeListenerC0082a);
    }

    public a(Context context) {
        super(context);
        this.m = false;
        this.D = -1;
        this.E = 0;
        this.K = T;
        this.L = 0.0f;
        this.M = false;
        this.N = 0;
        this.O = 0;
        this.P = false;
        this.Q = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.x = (FrameLayout) findViewById(b12.O);
        this.y = findViewById(b12.N);
        ImageView imageView = (ImageView) findViewById(b12.P);
        this.z = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(b12.Q);
        this.A = viewGroup;
        TextView textView = (TextView) findViewById(b12.S);
        this.B = textView;
        TextView textView2 = (TextView) findViewById(b12.R);
        this.C = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.p = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.q = viewGroup.getPaddingBottom();
        this.r = getResources().getDimensionPixelSize(o02.I);
        ix2.A0(textView, 2);
        ix2.A0(textView2, 2);
        setFocusable(true);
        g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0082a());
        }
    }

    private void g(float f, float f2) {
        this.s = f - f2;
        this.t = (f2 * 1.0f) / f;
        this.u = (f * 1.0f) / f2;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.x;
        return frameLayout != null ? frameLayout : this.z;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof a) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        com.google.android.material.badge.a aVar = this.R;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.R.l();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.z.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static Drawable i(ColorStateList colorStateList) {
        return new RippleDrawable(r52.a(colorStateList), null, null);
    }

    private FrameLayout j(View view) {
        ImageView imageView = this.z;
        if (view == imageView && com.google.android.material.badge.b.a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    private boolean k() {
        return this.R != null;
    }

    private boolean l() {
        return this.P && this.v == 2;
    }

    private void m(float f) {
        if (!this.M || !this.m || !ix2.U(this)) {
            q(f, f);
            return;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new c(f));
        this.J.setInterpolator(qg1.g(getContext(), c02.f0, p5.b));
        this.J.setDuration(qg1.f(getContext(), c02.V, getResources().getInteger(n12.b)));
        this.J.start();
    }

    private void n() {
        g gVar = this.F;
        if (gVar != null) {
            setChecked(gVar.isChecked());
        }
    }

    private void o() {
        Drawable drawable = this.o;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.n != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.M && getActiveIndicatorDrawable() != null && this.x != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(r52.e(this.n), null, activeIndicatorDrawable);
                z = false;
            } else if (drawable == null) {
                drawable = i(this.n);
            }
        }
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.x.setForeground(rippleDrawable);
        }
        ix2.u0(this, drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(float f, float f2) {
        View view = this.y;
        if (view != null) {
            this.K.d(f, f2, view);
        }
        this.L = f;
    }

    private static void r(TextView textView, int i) {
        so2.r(textView, i);
        int i2 = md1.i(textView.getContext(), i, 0);
        if (i2 != 0) {
            textView.setTextSize(0, i2);
        }
    }

    private static void s(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    private static void t(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    private void u(View view) {
        if (k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.b.a(this.R, view, j(view));
        }
    }

    private void v(View view) {
        if (k()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.b.d(this.R, view);
            }
            this.R = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(View view) {
        if (k()) {
            com.google.android.material.badge.b.e(this.R, view, j(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i) {
        if (this.y == null || i <= 0) {
            return;
        }
        int min = Math.min(this.N, i - (this.Q * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        layoutParams.height = l() ? min : this.O;
        layoutParams.width = min;
        this.y.setLayoutParams(layoutParams);
    }

    private void y() {
        if (l()) {
            this.K = U;
        } else {
            this.K = T;
        }
    }

    private static void z(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i) {
        this.F = gVar;
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setIcon(gVar.getIcon());
        setTitle(gVar.getTitle());
        setId(gVar.getItemId());
        if (!TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(gVar.getContentDescription());
        }
        CharSequence tooltipText = !TextUtils.isEmpty(gVar.getTooltipText()) ? gVar.getTooltipText() : gVar.getTitle();
        if (Build.VERSION.SDK_INT > 23) {
            nq2.a(this, tooltipText);
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        this.m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.x;
        if (frameLayout != null && this.M) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.y;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public com.google.android.material.badge.a getBadge() {
        return this.R;
    }

    protected int getItemBackgroundResId() {
        return t02.m;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.F;
    }

    protected int getItemDefaultMarginResId() {
        return o02.G0;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.D;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A.getLayoutParams();
        return getSuggestedIconHeight() + (this.A.getVisibility() == 0 ? this.r : 0) + layoutParams.topMargin + this.A.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.A.getMeasuredWidth() + layoutParams.rightMargin);
    }

    void h() {
        p();
        this.F = null;
        this.L = 0.0f;
        this.m = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        g gVar = this.F;
        if (gVar != null && gVar.isCheckable() && this.F.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, S);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.R;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.F.getTitle();
            if (!TextUtils.isEmpty(this.F.getContentDescription())) {
                title = this.F.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.R.i()));
        }
        j1 V0 = j1.V0(accessibilityNodeInfo);
        V0.r0(j1.f.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            V0.p0(false);
            V0.f0(j1.a.i);
        }
        V0.J0(getResources().getString(w12.k));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new b(i));
    }

    void p() {
        v(this.z);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.y;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        o();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.M = z;
        o();
        View view = this.y;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.O = i;
        x(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.r != i) {
            this.r = i;
            n();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.Q = i;
        x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.P = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.N = i;
        x(getWidth());
    }

    void setBadge(com.google.android.material.badge.a aVar) {
        if (this.R == aVar) {
            return;
        }
        if (k() && this.z != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            v(this.z);
        }
        this.R = aVar;
        ImageView imageView = this.z;
        if (imageView != null) {
            u(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        this.C.setPivotX(r0.getWidth() / 2);
        this.C.setPivotY(r0.getBaseline());
        this.B.setPivotX(r0.getWidth() / 2);
        this.B.setPivotY(r0.getBaseline());
        m(z ? 1.0f : 0.0f);
        int i = this.v;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    t(getIconOrContainer(), this.p, 49);
                    z(this.A, this.q);
                    this.C.setVisibility(0);
                } else {
                    t(getIconOrContainer(), this.p, 17);
                    z(this.A, 0);
                    this.C.setVisibility(4);
                }
                this.B.setVisibility(4);
            } else if (i == 1) {
                z(this.A, this.q);
                if (z) {
                    t(getIconOrContainer(), (int) (this.p + this.s), 49);
                    s(this.C, 1.0f, 1.0f, 0);
                    TextView textView = this.B;
                    float f = this.t;
                    s(textView, f, f, 4);
                } else {
                    t(getIconOrContainer(), this.p, 49);
                    TextView textView2 = this.C;
                    float f2 = this.u;
                    s(textView2, f2, f2, 4);
                    s(this.B, 1.0f, 1.0f, 0);
                }
            } else if (i == 2) {
                t(getIconOrContainer(), this.p, 17);
                this.C.setVisibility(8);
                this.B.setVisibility(8);
            }
        } else if (this.w) {
            if (z) {
                t(getIconOrContainer(), this.p, 49);
                z(this.A, this.q);
                this.C.setVisibility(0);
            } else {
                t(getIconOrContainer(), this.p, 17);
                z(this.A, 0);
                this.C.setVisibility(4);
            }
            this.B.setVisibility(4);
        } else {
            z(this.A, this.q);
            if (z) {
                t(getIconOrContainer(), (int) (this.p + this.s), 49);
                s(this.C, 1.0f, 1.0f, 0);
                TextView textView3 = this.B;
                float f3 = this.t;
                s(textView3, f3, f3, 4);
            } else {
                t(getIconOrContainer(), this.p, 49);
                TextView textView4 = this.C;
                float f4 = this.u;
                s(textView4, f4, f4, 4);
                s(this.B, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.B.setEnabled(z);
        this.C.setEnabled(z);
        this.z.setEnabled(z);
        if (z) {
            ix2.G0(this, vu1.b(getContext(), 1002));
        } else {
            ix2.G0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.H) {
            return;
        }
        this.H = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = lf0.r(drawable).mutate();
            this.I = drawable;
            ColorStateList colorStateList = this.G;
            if (colorStateList != null) {
                lf0.o(drawable, colorStateList);
            }
        }
        this.z.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.z.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.z.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.G = colorStateList;
        if (this.F == null || (drawable = this.I) == null) {
            return;
        }
        lf0.o(drawable, colorStateList);
        this.I.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : c70.e(getContext(), i));
    }

    public void setItemPaddingBottom(int i) {
        if (this.q != i) {
            this.q = i;
            n();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.p != i) {
            this.p = i;
            n();
        }
    }

    public void setItemPosition(int i) {
        this.D = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.n = colorStateList;
        o();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.v != i) {
            this.v = i;
            y();
            x(getWidth());
            n();
        }
    }

    public void setShifting(boolean z) {
        if (this.w != z) {
            this.w = z;
            n();
        }
    }

    public void setTextAppearanceActive(int i) {
        this.E = i;
        r(this.C, i);
        g(this.B.getTextSize(), this.C.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        setTextAppearanceActive(this.E);
        TextView textView = this.C;
        textView.setTypeface(textView.getTypeface(), z ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        r(this.B, i);
        g(this.B.getTextSize(), this.C.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.B.setTextColor(colorStateList);
            this.C.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.B.setText(charSequence);
        this.C.setText(charSequence);
        g gVar = this.F;
        if (gVar == null || TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        g gVar2 = this.F;
        if (gVar2 != null && !TextUtils.isEmpty(gVar2.getTooltipText())) {
            charSequence = this.F.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            nq2.a(this, charSequence);
        }
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.o = drawable;
        o();
    }
}
