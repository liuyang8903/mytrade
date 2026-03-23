package com.google.android.material.card;

import android.R;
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
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import defpackage.b12;
import defpackage.b22;
import defpackage.c02;
import defpackage.gd1;
import defpackage.he2;
import defpackage.ix2;
import defpackage.j22;
import defpackage.lf0;
import defpackage.md1;
import defpackage.nd1;
import defpackage.o90;
import defpackage.p5;
import defpackage.qg1;
import defpackage.r52;
import defpackage.x70;
import defpackage.z52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class b {
    private static final Drawable A;
    private static final double z = Math.cos(Math.toRadians(45.0d));
    private final MaterialCardView a;
    private final nd1 c;
    private final nd1 d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Drawable i;
    private Drawable j;
    private ColorStateList k;
    private ColorStateList l;
    private he2 m;
    private ColorStateList n;
    private Drawable o;
    private LayerDrawable p;
    private nd1 q;
    private nd1 r;
    private boolean t;
    private ValueAnimator u;
    private final TimeInterpolator v;
    private final int w;
    private final int x;
    private final Rect b = new Rect();
    private boolean s = false;
    private float y = 0.0f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.a = materialCardView;
        nd1 nd1Var = new nd1(materialCardView.getContext(), attributeSet, i, i2);
        this.c = nd1Var;
        nd1Var.Q(materialCardView.getContext());
        nd1Var.h0(-12303292);
        he2.b v = nd1Var.E().v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, j22.n1, i, b22.a);
        int i3 = j22.o1;
        if (obtainStyledAttributes.hasValue(i3)) {
            v.o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.d = new nd1();
        Y(v.m());
        this.v = qg1.g(materialCardView.getContext(), c02.g0, p5.a);
        this.w = qg1.f(materialCardView.getContext(), c02.a0, 300);
        this.x = qg1.f(materialCardView.getContext(), c02.Z, 300);
        obtainStyledAttributes.recycle();
    }

    private Drawable D(Drawable drawable) {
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

    private boolean G() {
        return (this.g & 80) == 80;
    }

    private boolean H() {
        return (this.g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.j.setAlpha((int) (255.0f * floatValue));
        bVar.y = floatValue;
    }

    private float c() {
        return Math.max(Math.max(d(this.m.q(), this.c.J()), d(this.m.s(), this.c.K())), Math.max(d(this.m.k(), this.c.t()), d(this.m.i(), this.c.s())));
    }

    private boolean c0() {
        return this.a.getPreventCornerOverlap() && !g();
    }

    private float d(x70 x70Var, float f) {
        if (x70Var instanceof z52) {
            return (float) ((1.0d - z) * f);
        }
        if (x70Var instanceof o90) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    private boolean d0() {
        return this.a.getPreventCornerOverlap() && g() && this.a.getUseCompatPadding();
    }

    private float e() {
        return this.a.getMaxCardElevation() + (d0() ? c() : 0.0f);
    }

    private boolean e0() {
        if (this.a.isClickable()) {
            return true;
        }
        View view = this.a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float f() {
        return (this.a.getMaxCardElevation() * 1.5f) + (d0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.c.T();
    }

    private Drawable h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        nd1 j = j();
        this.q = j;
        j.b0(this.k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.q);
        return stateListDrawable;
    }

    private Drawable i() {
        if (!r52.a) {
            return h();
        }
        this.r = j();
        return new RippleDrawable(this.k, null, this.r);
    }

    private void i0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.a.getForeground() instanceof InsetDrawable)) {
            this.a.setForeground(D(drawable));
        } else {
            ((InsetDrawable) this.a.getForeground()).setDrawable(drawable);
        }
    }

    private nd1 j() {
        return new nd1(this.m);
    }

    private void k0() {
        Drawable drawable;
        if (r52.a && (drawable = this.o) != null) {
            ((RippleDrawable) drawable).setColor(this.k);
            return;
        }
        nd1 nd1Var = this.q;
        if (nd1Var != null) {
            nd1Var.b0(this.k);
        }
    }

    private Drawable t() {
        if (this.o == null) {
            this.o = i();
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, b12.E);
        }
        return this.p;
    }

    private float v() {
        if (this.a.getPreventCornerOverlap() && this.a.getUseCompatPadding()) {
            return (float) ((1.0d - z) * this.a.getCardViewRadius());
        }
        return 0.0f;
    }

    ColorStateList A() {
        return this.n;
    }

    int B() {
        return this.h;
    }

    Rect C() {
        return this.b;
    }

    boolean E() {
        return this.s;
    }

    boolean F() {
        return this.t;
    }

    void I(TypedArray typedArray) {
        ColorStateList a2 = md1.a(this.a.getContext(), typedArray, j22.O5);
        this.n = a2;
        if (a2 == null) {
            this.n = ColorStateList.valueOf(-1);
        }
        this.h = typedArray.getDimensionPixelSize(j22.P5, 0);
        boolean z2 = typedArray.getBoolean(j22.G5, false);
        this.t = z2;
        this.a.setLongClickable(z2);
        this.l = md1.a(this.a.getContext(), typedArray, j22.M5);
        Q(md1.e(this.a.getContext(), typedArray, j22.I5));
        T(typedArray.getDimensionPixelSize(j22.L5, 0));
        S(typedArray.getDimensionPixelSize(j22.K5, 0));
        this.g = typedArray.getInteger(j22.J5, 8388661);
        ColorStateList a3 = md1.a(this.a.getContext(), typedArray, j22.N5);
        this.k = a3;
        if (a3 == null) {
            this.k = ColorStateList.valueOf(gd1.d(this.a, c02.p));
        }
        M(md1.a(this.a.getContext(), typedArray, j22.H5));
        k0();
        h0();
        l0();
        this.a.setBackgroundInternal(D(this.c));
        Drawable t = e0() ? t() : this.d;
        this.i = t;
        this.a.setForeground(D(t));
    }

    void J(int i, int i2) {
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
            int i7 = H() ? ((i - this.e) - this.f) - i4 : this.e;
            int i8 = G() ? this.e : ((i2 - this.e) - this.f) - i3;
            int i9 = H() ? this.e : ((i - this.e) - this.f) - i4;
            int i10 = G() ? ((i2 - this.e) - this.f) - i3 : this.e;
            if (ix2.C(this.a) == 1) {
                i6 = i9;
                i5 = i7;
            } else {
                i5 = i9;
                i6 = i7;
            }
            this.p.setLayerInset(2, i6, i10, i5, i8);
        }
    }

    void K(boolean z2) {
        this.s = z2;
    }

    void L(ColorStateList colorStateList) {
        this.c.b0(colorStateList);
    }

    void M(ColorStateList colorStateList) {
        nd1 nd1Var = this.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        nd1Var.b0(colorStateList);
    }

    void N(boolean z2) {
        this.t = z2;
    }

    public void O(boolean z2) {
        P(z2, false);
    }

    public void P(boolean z2, boolean z3) {
        Drawable drawable = this.j;
        if (drawable != null) {
            if (z3) {
                b(z2);
            } else {
                drawable.setAlpha(z2 ? 255 : 0);
                this.y = z2 ? 1.0f : 0.0f;
            }
        }
    }

    void Q(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = lf0.r(drawable).mutate();
            this.j = mutate;
            lf0.o(mutate, this.l);
            O(this.a.isChecked());
        } else {
            this.j = A;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(b12.E, this.j);
        }
    }

    void R(int i) {
        this.g = i;
        J(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }

    void S(int i) {
        this.e = i;
    }

    void T(int i) {
        this.f = i;
    }

    void U(ColorStateList colorStateList) {
        this.l = colorStateList;
        Drawable drawable = this.j;
        if (drawable != null) {
            lf0.o(drawable, colorStateList);
        }
    }

    void V(float f) {
        Y(this.m.w(f));
        this.i.invalidateSelf();
        if (d0() || c0()) {
            g0();
        }
        if (d0()) {
            j0();
        }
    }

    void W(float f) {
        this.c.c0(f);
        nd1 nd1Var = this.d;
        if (nd1Var != null) {
            nd1Var.c0(f);
        }
        nd1 nd1Var2 = this.r;
        if (nd1Var2 != null) {
            nd1Var2.c0(f);
        }
    }

    void X(ColorStateList colorStateList) {
        this.k = colorStateList;
        k0();
    }

    void Y(he2 he2Var) {
        this.m = he2Var;
        this.c.setShapeAppearanceModel(he2Var);
        this.c.g0(!r0.T());
        nd1 nd1Var = this.d;
        if (nd1Var != null) {
            nd1Var.setShapeAppearanceModel(he2Var);
        }
        nd1 nd1Var2 = this.r;
        if (nd1Var2 != null) {
            nd1Var2.setShapeAppearanceModel(he2Var);
        }
        nd1 nd1Var3 = this.q;
        if (nd1Var3 != null) {
            nd1Var3.setShapeAppearanceModel(he2Var);
        }
    }

    void Z(ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        l0();
    }

    void a0(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        l0();
    }

    public void b(boolean z2) {
        float f = z2 ? 1.0f : 0.0f;
        float f2 = z2 ? 1.0f - this.y : this.y;
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, f);
        this.u = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(b.this, valueAnimator2);
            }
        });
        this.u.setInterpolator(this.v);
        this.u.setDuration((long) ((z2 ? this.w : this.x) * f2));
        this.u.start();
    }

    void b0(int i, int i2, int i3, int i4) {
        this.b.set(i, i2, i3, i4);
        g0();
    }

    void f0() {
        Drawable drawable = this.i;
        Drawable t = e0() ? t() : this.d;
        this.i = t;
        if (drawable != t) {
            i0(t);
        }
    }

    void g0() {
        int c = (int) (((c0() || d0()) ? c() : 0.0f) - v());
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.k(rect.left + c, rect.top + c, rect.right + c, rect.bottom + c);
    }

    void h0() {
        this.c.a0(this.a.getCardElevation());
    }

    void j0() {
        if (!E()) {
            this.a.setBackgroundInternal(D(this.c));
        }
        this.a.setForeground(D(this.i));
    }

    void k() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    nd1 l() {
        return this.c;
    }

    void l0() {
        this.d.k0(this.h, this.n);
    }

    ColorStateList m() {
        return this.c.x();
    }

    ColorStateList n() {
        return this.d.x();
    }

    Drawable o() {
        return this.j;
    }

    int p() {
        return this.g;
    }

    int q() {
        return this.e;
    }

    int r() {
        return this.f;
    }

    ColorStateList s() {
        return this.l;
    }

    float u() {
        return this.c.J();
    }

    float w() {
        return this.c.y();
    }

    ColorStateList x() {
        return this.k;
    }

    he2 y() {
        return this.m;
    }

    int z() {
        ColorStateList colorStateList = this.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
