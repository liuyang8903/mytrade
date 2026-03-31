package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import com.google.android.material.internal.BaselineLayout;
import com.google.android.material.navigation.c;
import defpackage.c1;
import defpackage.da2;
import defpackage.gb2;
import defpackage.gs1;
import defpackage.la2;
import defpackage.lf2;
import defpackage.m92;
import defpackage.q5;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.v03;
import defpackage.xa2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.z23;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c extends FrameLayout implements gs1 {
    private static final int[] v0 = {R.attr.state_checked};
    private static final C0077c w0;
    private static final C0077c x0;
    private boolean A;
    private final LinearLayout B;
    private final LinearLayout C;
    private final View D;
    private final FrameLayout E;
    private final ImageView F;
    private final BaselineLayout G;
    private final TextView H;
    private final TextView I;
    private BaselineLayout J;
    private TextView K;
    private TextView L;
    private BaselineLayout M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private ColorStateList S;
    private boolean T;
    private g U;
    private ColorStateList V;
    private Drawable W;
    private Drawable a0;
    private ValueAnimator b0;
    private C0077c c0;
    private float d0;
    private boolean e0;
    private int f0;
    private int g0;
    private int h0;
    private int i0;
    private boolean j0;
    private int k0;
    private int l0;
    private boolean m;
    private com.google.android.material.badge.a m0;
    private ColorStateList n;
    private int n0;
    Drawable o;
    private int o0;
    private int p;
    private int p0;
    private int q;
    private boolean q0;
    private int r;
    private boolean r0;
    private int s;
    private boolean s0;
    private float t;
    private boolean t0;
    private float u;
    private Rect u0;
    private float v;
    private float w;
    private float x;
    private float y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ int m;

        a(int i) {
            this.m = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.A(this.m);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float a;

        b(float f) {
            this.a = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            c.this.p(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.navigation.c$c, reason: collision with other inner class name */
    private static class C0077c {
        private C0077c() {
        }

        protected float a(float f, float f2) {
            return q5.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f);
        }

        protected float b(float f) {
            return q5.a(0.4f, 1.0f, f);
        }

        protected float c(float f) {
            return 1.0f;
        }

        public void d(float f, float f2, View view) {
            view.setScaleX(b(f));
            view.setScaleY(c(f));
            view.setAlpha(a(f, f2));
        }

        /* synthetic */ C0077c(a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d extends C0077c {
        private d() {
            super(null);
        }

        @Override // com.google.android.material.navigation.c.C0077c
        protected float c(float f) {
            return b(f);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        w0 = new C0077c(aVar);
        x0 = new d(aVar);
    }

    public c(Context context) {
        super(context);
        this.m = false;
        this.N = -1;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.T = false;
        this.c0 = w0;
        this.d0 = 0.0f;
        this.e0 = false;
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = -2;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = 0;
        this.l0 = 0;
        this.o0 = 0;
        this.p0 = 49;
        this.q0 = false;
        this.r0 = false;
        this.s0 = false;
        this.t0 = false;
        this.u0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.B = (LinearLayout) findViewById(la2.N);
        LinearLayout linearLayout = (LinearLayout) findViewById(la2.Q);
        this.C = linearLayout;
        this.D = findViewById(la2.M);
        this.E = (FrameLayout) findViewById(la2.O);
        this.F = (ImageView) findViewById(la2.P);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(la2.R);
        this.G = baselineLayout;
        TextView textView = (TextView) findViewById(la2.T);
        this.H = textView;
        TextView textView2 = (TextView) findViewById(la2.S);
        this.I = textView2;
        j();
        this.M = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.p = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.q = baselineLayout.getPaddingBottom();
        this.r = 0;
        this.s = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.K.setImportantForAccessibility(2);
        this.L.setImportantForAccessibility(2);
        setFocusable(true);
        f();
        this.i0 = getResources().getDimensionPixelSize(y92.M);
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: es1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                c.a(c.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    private void B() {
        if (k()) {
            this.c0 = x0;
        } else {
            this.c0 = w0;
        }
    }

    private void C() {
        TextView textView = this.I;
        textView.setTypeface(textView.getTypeface(), this.T ? 1 : 0);
        TextView textView2 = this.L;
        textView2.setTypeface(textView2.getTypeface(), this.T ? 1 : 0);
    }

    private void D(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        t(textView, i);
        f();
        textView.setMinimumHeight(xi1.i(textView.getContext(), i, 0));
        ColorStateList colorStateList = this.S;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        C();
    }

    private void E(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        t(textView, i);
        f();
        textView.setMinimumHeight(xi1.i(textView.getContext(), i, 0));
        ColorStateList colorStateList = this.S;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void F() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.o0 = 0;
        this.M = this.G;
        int i7 = 8;
        if (this.n0 == 1) {
            if (this.J.getParent() == null) {
                e();
            }
            Rect rect = this.u0;
            int i8 = rect.left;
            int i9 = rect.right;
            int i10 = rect.top;
            i = rect.bottom;
            this.o0 = 1;
            int i11 = this.l0;
            this.M = this.J;
            i5 = i10;
            i4 = i9;
            i3 = i8;
            i2 = i11;
            i6 = 0;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 8;
            i7 = 0;
        }
        this.G.setVisibility(i7);
        this.J.setVisibility(i6);
        ((FrameLayout.LayoutParams) this.B.getLayoutParams()).gravity = this.p0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i4;
        layoutParams.topMargin = i5;
        layoutParams.bottomMargin = i;
        setPadding(i2, 0, i2, 0);
        A(getWidth());
    }

    private static void G(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    private void H() {
        g gVar = this.U;
        if (gVar != null) {
            setVisibility((!gVar.isVisible() || (!this.q0 && this.r0)) ? 8 : 0);
        }
    }

    public static /* synthetic */ void a(c cVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        if (cVar.F.getVisibility() == 0) {
            cVar.z(cVar.F);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cVar.C.getLayoutParams();
        int i9 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
        int i10 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
        boolean z2 = true;
        if (cVar.n0 == 1 && cVar.h0 == -2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) cVar.D.getLayoutParams();
            if (cVar.h0 != -2 || cVar.D.getMeasuredWidth() == i9) {
                z = false;
            } else {
                layoutParams2.width = Math.max(i9, Math.min(cVar.f0, cVar.getMeasuredWidth() - (cVar.k0 * 2)));
                z = true;
            }
            if (cVar.D.getMeasuredHeight() < i10) {
                layoutParams2.height = i10;
            } else {
                z2 = z;
            }
            if (z2) {
                cVar.D.setLayoutParams(layoutParams2);
            }
        }
    }

    private void e() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.C.addView(this.J, layoutParams);
        q();
    }

    private void f() {
        float textSize = this.H.getTextSize();
        float textSize2 = this.I.getTextSize();
        this.t = textSize - textSize2;
        this.u = (textSize2 * 1.0f) / textSize;
        this.v = (textSize * 1.0f) / textSize2;
        float textSize3 = this.K.getTextSize();
        float textSize4 = this.L.getTextSize();
        this.w = textSize3 - textSize4;
        this.x = (textSize4 * 1.0f) / textSize3;
        this.y = (textSize3 * 1.0f) / textSize4;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof c) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        com.google.android.material.badge.a aVar = this.m0;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.m0.m();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.E.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.F.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static Drawable h(ColorStateList colorStateList) {
        return new RippleDrawable(lf2.a(colorStateList), null, null);
    }

    private boolean i() {
        return this.m0 != null;
    }

    private void j() {
        float dimension = getResources().getDimension(y92.b);
        float dimension2 = getResources().getDimension(y92.a);
        BaselineLayout baselineLayout = new BaselineLayout(getContext());
        this.J = baselineLayout;
        baselineLayout.setVisibility(8);
        this.J.setDuplicateParentStateEnabled(true);
        this.J.setMeasurePaddingFromBaseline(this.s0);
        TextView textView = new TextView(getContext());
        this.K = textView;
        textView.setMaxLines(1);
        TextView textView2 = this.K;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.K.setDuplicateParentStateEnabled(true);
        this.K.setIncludeFontPadding(false);
        this.K.setGravity(16);
        this.K.setTextSize(dimension);
        TextView textView3 = new TextView(getContext());
        this.L = textView3;
        textView3.setMaxLines(1);
        this.L.setEllipsize(truncateAt);
        this.L.setDuplicateParentStateEnabled(true);
        this.L.setVisibility(4);
        this.L.setIncludeFontPadding(false);
        this.L.setGravity(16);
        this.L.setTextSize(dimension2);
        this.J.addView(this.K);
        this.J.addView(this.L);
    }

    private boolean k() {
        return this.j0 && this.z == 2;
    }

    private void l(float f) {
        if (!this.e0 || !this.m || !isAttachedToWindow()) {
            p(f, f);
            return;
        }
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new b(f));
        this.b0.setInterpolator(rm1.g(getContext(), m92.f0, q5.b));
        this.b0.setDuration(rm1.f(getContext(), m92.V, getResources().getInteger(xa2.b)));
        this.b0.start();
    }

    private void m() {
        g gVar = this.U;
        if (gVar != null) {
            setChecked(gVar.isChecked());
        }
    }

    private void n() {
        Drawable drawable = this.o;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.n != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.e0 && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(lf2.d(this.n), null, activeIndicatorDrawable);
                z = false;
            } else if (drawable == null) {
                drawable = h(this.n);
            }
        }
        this.E.setPadding(0, 0, 0, 0);
        this.E.setForeground(rippleDrawable);
        setBackground(drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(float f, float f2) {
        this.c0.d(f, f2, this.D);
        this.d0 = f;
    }

    private void q() {
        int i = this.F.getLayoutParams().width > 0 ? this.s : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.J.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    private void r(View view, View view2, float f, float f2) {
        v(this.B, this.n0 == 0 ? (int) (this.p + f2) : 0, 0, this.p0);
        LinearLayout linearLayout = this.C;
        int i = this.n0;
        v(linearLayout, i == 0 ? 0 : this.u0.top, i == 0 ? 0 : this.u0.bottom, i == 0 ? 17 : 8388627);
        G(this.G, this.q);
        this.M.setVisibility(0);
        w(view, 1.0f, 1.0f, 0);
        w(view2, f, f, 4);
    }

    private void s() {
        LinearLayout linearLayout = this.B;
        int i = this.p;
        v(linearLayout, i, i, this.n0 == 0 ? 17 : this.p0);
        v(this.C, 0, 0, 17);
        G(this.G, 0);
        this.M.setVisibility(8);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    private void t(TextView textView, int i) {
        if (this.t0) {
            v03.o(textView, i);
        } else {
            u(textView, i);
        }
    }

    private static void u(TextView textView, int i) {
        v03.o(textView, i);
        int j = xi1.j(textView.getContext(), i, 0);
        if (j != 0) {
            textView.setTextSize(0, j);
        }
    }

    private static void v(View view, int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private static void w(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    private void x(View view) {
        if (i() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.b.a(this.m0, view);
        }
    }

    private void y(View view) {
        if (i()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.b.e(this.m0, view);
            }
            this.m0 = null;
        }
    }

    private void z(View view) {
        if (i()) {
            com.google.android.material.badge.b.f(this.m0, view, null);
        }
    }

    public void A(int i) {
        if (i > 0 || getVisibility() != 0) {
            int min = Math.min(this.f0, i - (this.k0 * 2));
            int i2 = this.g0;
            if (this.n0 == 1) {
                int i3 = i - (this.l0 * 2);
                int i4 = this.h0;
                if (i4 != -1) {
                    i3 = i4 == -2 ? this.B.getMeasuredWidth() : Math.min(i4, i3);
                }
                min = i3;
                i2 = Math.max(this.i0, this.C.getMeasuredHeight());
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D.getLayoutParams();
            if (k()) {
                i2 = min;
            }
            layoutParams.height = i2;
            layoutParams.width = Math.max(0, min);
            this.D.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i) {
        this.U = gVar;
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
            z23.a(this, tooltipText);
        }
        H();
        this.m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.e0) {
            this.E.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    void g() {
        o();
        this.U = null;
        this.d0 = 0.0f;
        this.m = false;
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.D.getBackground();
    }

    public com.google.android.material.badge.a getBadge() {
        return this.m0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.J;
    }

    protected int getItemBackgroundResId() {
        return da2.l;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.U;
    }

    protected int getItemDefaultMarginResId() {
        return y92.O0;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.N;
    }

    public BaselineLayout getLabelGroup() {
        return this.G;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.B.getLayoutParams();
        return this.B.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        if (this.n0 == 1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
            return this.C.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.G.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams2.leftMargin + this.G.getMeasuredWidth() + layoutParams2.rightMargin);
    }

    void o() {
        y(this.F);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        g gVar = this.U;
        if (gVar != null && gVar.isCheckable() && this.U.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, v0);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.m0;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.U.getTitle();
            if (!TextUtils.isEmpty(this.U.getContentDescription())) {
                title = this.U.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.m0.j()));
        }
        c1 b1 = c1.b1(accessibilityNodeInfo);
        b1.x0(c1.g.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            b1.v0(false);
            b1.l0(c1.a.i);
        }
        b1.P0(getResources().getString(gb2.j));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new a(i));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.D.setBackground(drawable);
        n();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.e0 = z;
        n();
        this.D.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.i0 = i;
        A(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.l0 = i;
        if (this.n0 == 1) {
            setPadding(i, 0, i, 0);
        }
        A(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.u0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.h0 = i;
        A(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.g0 = i;
        A(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.r != i) {
            this.r = i;
            ((LinearLayout.LayoutParams) this.G.getLayoutParams()).topMargin = i;
            if (this.J.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.J.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.k0 = i;
        A(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.j0 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.f0 = i;
        A(getWidth());
    }

    void setBadge(com.google.android.material.badge.a aVar) {
        if (this.m0 == aVar) {
            return;
        }
        if (i() && this.F != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            y(this.F);
        }
        this.m0 = aVar;
        aVar.O(this.o0);
        ImageView imageView = this.F;
        if (imageView != null) {
            x(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        setLabelPivots(this.I);
        setLabelPivots(this.H);
        setLabelPivots(this.L);
        setLabelPivots(this.K);
        l(z ? 1.0f : 0.0f);
        TextView textView = this.I;
        TextView textView2 = this.H;
        float f = this.t;
        float f2 = this.u;
        float f3 = this.v;
        if (this.n0 == 1) {
            textView = this.L;
            textView2 = this.K;
            f = this.w;
            f2 = this.x;
            f3 = this.y;
        }
        int i = this.z;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        s();
                    }
                } else if (z) {
                    r(textView, textView2, f2, f);
                } else {
                    r(textView2, textView, f3, 0.0f);
                }
            } else if (z) {
                r(textView, textView2, f2, 0.0f);
            } else {
                s();
            }
        } else if (this.A) {
            if (z) {
                r(textView, textView2, f2, 0.0f);
            } else {
                s();
            }
        } else if (z) {
            r(textView, textView2, f2, f);
        } else {
            r(textView2, textView, f3, 0.0f);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.H.setEnabled(z);
        this.I.setEnabled(z);
        this.K.setEnabled(z);
        this.L.setEnabled(z);
        this.F.setEnabled(z);
    }

    @Override // defpackage.gs1
    public void setExpanded(boolean z) {
        this.q0 = z;
        H();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.Q = i;
        TextView textView = this.L;
        if (i == 0) {
            i = this.O;
        }
        D(textView, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.R = i;
        TextView textView = this.K;
        if (i == 0) {
            i = this.P;
        }
        E(textView, i);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.W) {
            return;
        }
        this.W = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = rh0.r(drawable).mutate();
            this.a0 = drawable;
            ColorStateList colorStateList = this.V;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.F.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.s != i) {
            this.s = i;
            q();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.F.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.F.setLayoutParams(layoutParams);
        q();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.V = colorStateList;
        if (this.U == null || (drawable = this.a0) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.a0.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }

    public void setItemGravity(int i) {
        this.p0 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            F();
            n();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.q != i) {
            this.q = i;
            m();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.p != i) {
            this.p = i;
            m();
        }
    }

    public void setItemPosition(int i) {
        this.N = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.n = colorStateList;
        n();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.t0 = z;
        setTextAppearanceActive(this.O);
        setTextAppearanceInactive(this.P);
        setHorizontalTextAppearanceActive(this.Q);
        setHorizontalTextAppearanceInactive(this.R);
    }

    public void setLabelMaxLines(int i) {
        this.H.setMaxLines(i);
        this.I.setMaxLines(i);
        this.K.setMaxLines(i);
        this.L.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            this.H.setGravity(17);
            this.I.setGravity(17);
        } else if (i > 1) {
            this.H.setEllipsize(null);
            this.I.setEllipsize(null);
            this.H.setGravity(17);
            this.I.setGravity(17);
        } else {
            this.H.setGravity(16);
            this.I.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.z != i) {
            this.z = i;
            B();
            A(getWidth());
            m();
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.s0 = z;
        this.G.setMeasurePaddingFromBaseline(z);
        this.H.setIncludeFontPadding(z);
        this.I.setIncludeFontPadding(z);
        this.J.setMeasurePaddingFromBaseline(z);
        this.K.setIncludeFontPadding(z);
        this.L.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // defpackage.gs1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.r0 = z;
        H();
    }

    public void setShifting(boolean z) {
        if (this.A != z) {
            this.A = z;
            m();
        }
    }

    public void setTextAppearanceActive(int i) {
        this.O = i;
        D(this.I, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.T = z;
        setTextAppearanceActive(this.O);
        setHorizontalTextAppearanceActive(this.Q);
        C();
    }

    public void setTextAppearanceInactive(int i) {
        this.P = i;
        E(this.H, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.S = colorStateList;
        if (colorStateList != null) {
            this.H.setTextColor(colorStateList);
            this.I.setTextColor(colorStateList);
            this.K.setTextColor(colorStateList);
            this.L.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.H.setText(charSequence);
        this.I.setText(charSequence);
        this.K.setText(charSequence);
        this.L.setText(charSequence);
        g gVar = this.U;
        if (gVar == null || TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        g gVar2 = this.U;
        if (gVar2 != null && !TextUtils.isEmpty(gVar2.getTooltipText())) {
            charSequence = this.U.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            z23.a(this, charSequence);
        }
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.o = drawable;
        n();
    }
}
