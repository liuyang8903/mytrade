package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import defpackage.bb0;
import defpackage.cg2;
import defpackage.d90;
import defpackage.jb2;
import defpackage.jp2;
import defpackage.la2;
import defpackage.m92;
import defpackage.n92;
import defpackage.pi1;
import defpackage.q5;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.tb2;
import defpackage.xb2;
import defpackage.xi1;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class b {
    private static final double y = Math.cos(Math.toRadians(45.0d));
    private static final Drawable z;
    private final MaterialCardView a;
    private final yi1 c;
    private final yi1 d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Drawable i;
    private Drawable j;
    private ColorStateList k;
    private ColorStateList l;
    private jp2 m;
    private ColorStateList n;
    private Drawable o;
    private LayerDrawable p;
    private yi1 q;
    private boolean s;
    private ValueAnimator t;
    private final TimeInterpolator u;
    private final int v;
    private final int w;
    private final Rect b = new Rect();
    private boolean r = false;
    private float x = 0.0f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends InsetDrawable {
        a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.a = materialCardView;
        yi1 yi1Var = new yi1(materialCardView.getContext(), attributeSet, i, i2);
        this.c = yi1Var;
        yi1Var.W(materialCardView.getContext());
        yi1Var.p0(-12303292);
        jp2.b w = yi1Var.K().w();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, xb2.a, i, jb2.a);
        int i3 = xb2.e;
        if (obtainStyledAttributes.hasValue(i3)) {
            w.o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.d = new yi1();
        W(w.m());
        this.u = rm1.g(materialCardView.getContext(), m92.g0, q5.a);
        this.v = rm1.f(materialCardView.getContext(), m92.a0, 300);
        this.w = rm1.f(materialCardView.getContext(), m92.Z, 300);
        obtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int i;
        int i2;
        if (this.a.getUseCompatPadding()) {
            i2 = (int) Math.ceil(f());
            i = (int) Math.ceil(e());
        } else {
            i = 0;
            i2 = 0;
        }
        return new a(drawable, i, i2, i, i2);
    }

    private boolean E() {
        return (this.g & 80) == 80;
    }

    private boolean F() {
        return (this.g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.j.setAlpha((int) (255.0f * floatValue));
        bVar.x = floatValue;
    }

    private boolean a0() {
        return this.a.getPreventCornerOverlap() && !g();
    }

    private boolean b0() {
        return this.a.getPreventCornerOverlap() && g() && this.a.getUseCompatPadding();
    }

    private float c() {
        return Math.max(Math.max(d(this.m.q(), this.c.P()), d(this.m.s(), this.c.Q())), Math.max(d(this.m.k(), this.c.y()), d(this.m.i(), this.c.x())));
    }

    private boolean c0() {
        if (this.a.isClickable()) {
            return true;
        }
        View view = this.a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float d(d90 d90Var, float f) {
        if (d90Var instanceof cg2) {
            return (float) ((1.0d - y) * f);
        }
        if (d90Var instanceof bb0) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    private float e() {
        return this.a.getMaxCardElevation() + (b0() ? c() : 0.0f);
    }

    private float f() {
        return (this.a.getMaxCardElevation() * 1.5f) + (b0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.c.Z();
    }

    private void g0(Drawable drawable) {
        if (this.a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.a.getForeground()).setDrawable(drawable);
        } else {
            this.a.setForeground(B(drawable));
        }
    }

    private Drawable h() {
        this.q = new yi1(this.m);
        return new RippleDrawable(this.k, null, this.q);
    }

    private void i0() {
        Drawable drawable = this.o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.k);
        }
    }

    private Drawable r() {
        if (this.o == null) {
            this.o = h();
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, la2.D);
        }
        return this.p;
    }

    private float t() {
        if (this.a.getPreventCornerOverlap() && this.a.getUseCompatPadding()) {
            return (float) ((1.0d - y) * this.a.getCardViewRadius());
        }
        return 0.0f;
    }

    Rect A() {
        return this.b;
    }

    boolean C() {
        return this.r;
    }

    boolean D() {
        return this.s;
    }

    void G(TypedArray typedArray) {
        ColorStateList a2 = xi1.a(this.a.getContext(), typedArray, tb2.L5);
        this.n = a2;
        if (a2 == null) {
            this.n = ColorStateList.valueOf(-1);
        }
        this.h = typedArray.getDimensionPixelSize(tb2.M5, 0);
        boolean z2 = typedArray.getBoolean(tb2.D5, false);
        this.s = z2;
        this.a.setLongClickable(z2);
        this.l = xi1.a(this.a.getContext(), typedArray, tb2.J5);
        O(xi1.e(this.a.getContext(), typedArray, tb2.F5));
        R(typedArray.getDimensionPixelSize(tb2.I5, 0));
        Q(typedArray.getDimensionPixelSize(tb2.H5, 0));
        this.g = typedArray.getInteger(tb2.G5, 8388661);
        ColorStateList a3 = xi1.a(this.a.getContext(), typedArray, tb2.K5);
        this.k = a3;
        if (a3 == null) {
            this.k = ColorStateList.valueOf(pi1.d(this.a, n92.t));
        }
        K(xi1.a(this.a.getContext(), typedArray, tb2.E5));
        i0();
        f0();
        j0();
        this.a.setBackgroundInternal(B(this.c));
        Drawable r = c0() ? r() : this.d;
        this.i = r;
        this.a.setForeground(B(r));
    }

    void H(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.p != null) {
            if (this.a.getUseCompatPadding()) {
                i3 = (int) Math.ceil(f() * 2.0f);
                i4 = (int) Math.ceil(e() * 2.0f);
            } else {
                i3 = 0;
                i4 = 0;
            }
            int i7 = F() ? ((i - this.e) - this.f) - i4 : this.e;
            int i8 = E() ? this.e : ((i2 - this.e) - this.f) - i3;
            int i9 = F() ? this.e : ((i - this.e) - this.f) - i4;
            int i10 = E() ? ((i2 - this.e) - this.f) - i3 : this.e;
            if (this.a.getLayoutDirection() == 1) {
                i6 = i9;
                i5 = i7;
            } else {
                i5 = i9;
                i6 = i7;
            }
            this.p.setLayerInset(2, i6, i10, i5, i8);
        }
    }

    void I(boolean z2) {
        this.r = z2;
    }

    void J(ColorStateList colorStateList) {
        this.c.i0(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        yi1 yi1Var = this.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        yi1Var.i0(colorStateList);
    }

    void L(boolean z2) {
        this.s = z2;
    }

    public void M(boolean z2) {
        N(z2, false);
    }

    public void N(boolean z2, boolean z3) {
        Drawable drawable = this.j;
        if (drawable != null) {
            if (z3) {
                b(z2);
            } else {
                drawable.setAlpha(z2 ? 255 : 0);
                this.x = z2 ? 1.0f : 0.0f;
            }
        }
    }

    void O(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = rh0.r(drawable).mutate();
            this.j = mutate;
            mutate.setTintList(this.l);
            M(this.a.isChecked());
        } else {
            this.j = z;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(la2.D, this.j);
        }
    }

    void P(int i) {
        this.g = i;
        H(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }

    void Q(int i) {
        this.e = i;
    }

    void R(int i) {
        this.f = i;
    }

    void S(ColorStateList colorStateList) {
        this.l = colorStateList;
        Drawable drawable = this.j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void T(float f) {
        W(this.m.x(f));
        this.i.invalidateSelf();
        if (b0() || a0()) {
            e0();
        }
        if (b0()) {
            h0();
        }
    }

    void U(float f) {
        this.c.j0(f);
        yi1 yi1Var = this.d;
        if (yi1Var != null) {
            yi1Var.j0(f);
        }
        yi1 yi1Var2 = this.q;
        if (yi1Var2 != null) {
            yi1Var2.j0(f);
        }
    }

    void V(ColorStateList colorStateList) {
        this.k = colorStateList;
        i0();
    }

    void W(jp2 jp2Var) {
        this.m = jp2Var;
        this.c.setShapeAppearanceModel(jp2Var);
        this.c.o0(!r0.Z());
        yi1 yi1Var = this.d;
        if (yi1Var != null) {
            yi1Var.setShapeAppearanceModel(jp2Var);
        }
        yi1 yi1Var2 = this.q;
        if (yi1Var2 != null) {
            yi1Var2.setShapeAppearanceModel(jp2Var);
        }
    }

    void X(ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        j0();
    }

    void Y(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        j0();
    }

    void Z(int i, int i2, int i3, int i4) {
        this.b.set(i, i2, i3, i4);
        e0();
    }

    public void b(boolean z2) {
        float f = z2 ? 1.0f : 0.0f;
        float f2 = z2 ? 1.0f - this.x : this.x;
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.t = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, f);
        this.t = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(b.this, valueAnimator2);
            }
        });
        this.t.setInterpolator(this.u);
        this.t.setDuration((long) ((z2 ? this.v : this.w) * f2));
        this.t.start();
    }

    void d0() {
        Drawable drawable = this.i;
        Drawable r = c0() ? r() : this.d;
        this.i = r;
        if (drawable != r) {
            g0(r);
        }
    }

    void e0() {
        int c = (int) (((a0() || b0()) ? c() : 0.0f) - t());
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.k(rect.left + c, rect.top + c, rect.right + c, rect.bottom + c);
    }

    void f0() {
        this.c.h0(this.a.getCardElevation());
    }

    void h0() {
        if (!C()) {
            this.a.setBackgroundInternal(B(this.c));
        }
        this.a.setForeground(B(this.i));
    }

    void i() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    yi1 j() {
        return this.c;
    }

    void j0() {
        this.d.t0(this.h, this.n);
    }

    ColorStateList k() {
        return this.c.D();
    }

    ColorStateList l() {
        return this.d.D();
    }

    Drawable m() {
        return this.j;
    }

    int n() {
        return this.g;
    }

    int o() {
        return this.e;
    }

    int p() {
        return this.f;
    }

    ColorStateList q() {
        return this.l;
    }

    float s() {
        return this.c.P();
    }

    float u() {
        return this.c.E();
    }

    ColorStateList v() {
        return this.k;
    }

    jp2 w() {
        return this.m;
    }

    int x() {
        ColorStateList colorStateList = this.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.n;
    }

    int z() {
        return this.h;
    }
}
