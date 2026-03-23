package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import defpackage.az2;
import defpackage.c02;
import defpackage.gd1;
import defpackage.he2;
import defpackage.ix2;
import defpackage.j22;
import defpackage.ke2;
import defpackage.lf0;
import defpackage.md1;
import defpackage.nd1;
import defpackage.p52;
import defpackage.r52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class a {
    private static final boolean u;
    private static final boolean v;
    private final MaterialButton a;
    private he2 b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private PorterDuff.Mode i;
    private ColorStateList j;
    private ColorStateList k;
    private ColorStateList l;
    private Drawable m;
    private boolean q;
    private LayerDrawable s;
    private int t;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private boolean r = true;

    static {
        int i = Build.VERSION.SDK_INT;
        u = true;
        v = i <= 22;
    }

    a(MaterialButton materialButton, he2 he2Var) {
        this.a = materialButton;
        this.b = he2Var;
    }

    private void G(int i, int i2) {
        int H = ix2.H(this.a);
        int paddingTop = this.a.getPaddingTop();
        int G = ix2.G(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            H();
        }
        ix2.F0(this.a, H, (paddingTop + i) - i3, G, (paddingBottom + i2) - i4);
    }

    private void H() {
        this.a.setInternalBackground(a());
        nd1 f = f();
        if (f != null) {
            f.a0(this.t);
            f.setState(this.a.getDrawableState());
        }
    }

    private void I(he2 he2Var) {
        if (v && !this.o) {
            int H = ix2.H(this.a);
            int paddingTop = this.a.getPaddingTop();
            int G = ix2.G(this.a);
            int paddingBottom = this.a.getPaddingBottom();
            H();
            ix2.F0(this.a, H, paddingTop, G, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(he2Var);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(he2Var);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(he2Var);
        }
    }

    private void K() {
        nd1 f = f();
        nd1 n = n();
        if (f != null) {
            f.k0(this.h, this.k);
            if (n != null) {
                n.j0(this.h, this.n ? gd1.d(this.a, c02.w) : 0);
            }
        }
    }

    private InsetDrawable L(Drawable drawable) {
        return new InsetDrawable(drawable, this.c, this.e, this.d, this.f);
    }

    private Drawable a() {
        nd1 nd1Var = new nd1(this.b);
        nd1Var.Q(this.a.getContext());
        lf0.o(nd1Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            lf0.p(nd1Var, mode);
        }
        nd1Var.k0(this.h, this.k);
        nd1 nd1Var2 = new nd1(this.b);
        nd1Var2.setTint(0);
        nd1Var2.j0(this.h, this.n ? gd1.d(this.a, c02.w) : 0);
        if (u) {
            nd1 nd1Var3 = new nd1(this.b);
            this.m = nd1Var3;
            lf0.n(nd1Var3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(r52.e(this.l), L(new LayerDrawable(new Drawable[]{nd1Var2, nd1Var})), this.m);
            this.s = rippleDrawable;
            return rippleDrawable;
        }
        p52 p52Var = new p52(this.b);
        this.m = p52Var;
        lf0.o(p52Var, r52.e(this.l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{nd1Var2, nd1Var, this.m});
        this.s = layerDrawable;
        return L(layerDrawable);
    }

    private nd1 g(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return u ? (nd1) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (nd1) this.s.getDrawable(!z ? 1 : 0);
    }

    private nd1 n() {
        return g(true);
    }

    void A(boolean z) {
        this.n = z;
        K();
    }

    void B(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            K();
        }
    }

    void C(int i) {
        if (this.h != i) {
            this.h = i;
            K();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            if (f() != null) {
                lf0.o(f(), this.j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.i != mode) {
            this.i = mode;
            if (f() == null || this.i == null) {
                return;
            }
            lf0.p(f(), this.i);
        }
    }

    void F(boolean z) {
        this.r = z;
    }

    void J(int i, int i2) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setBounds(this.c, this.e, i2 - this.d, i - this.f);
        }
    }

    int b() {
        return this.g;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public ke2 e() {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (ke2) this.s.getDrawable(2) : (ke2) this.s.getDrawable(1);
    }

    nd1 f() {
        return g(false);
    }

    ColorStateList h() {
        return this.l;
    }

    he2 i() {
        return this.b;
    }

    ColorStateList j() {
        return this.k;
    }

    int k() {
        return this.h;
    }

    ColorStateList l() {
        return this.j;
    }

    PorterDuff.Mode m() {
        return this.i;
    }

    boolean o() {
        return this.o;
    }

    boolean p() {
        return this.q;
    }

    boolean q() {
        return this.r;
    }

    void r(TypedArray typedArray) {
        this.c = typedArray.getDimensionPixelOffset(j22.M4, 0);
        this.d = typedArray.getDimensionPixelOffset(j22.N4, 0);
        this.e = typedArray.getDimensionPixelOffset(j22.O4, 0);
        this.f = typedArray.getDimensionPixelOffset(j22.P4, 0);
        int i = j22.T4;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.g = dimensionPixelSize;
            z(this.b.w(dimensionPixelSize));
            this.p = true;
        }
        this.h = typedArray.getDimensionPixelSize(j22.d5, 0);
        this.i = az2.p(typedArray.getInt(j22.S4, -1), PorterDuff.Mode.SRC_IN);
        this.j = md1.a(this.a.getContext(), typedArray, j22.R4);
        this.k = md1.a(this.a.getContext(), typedArray, j22.c5);
        this.l = md1.a(this.a.getContext(), typedArray, j22.b5);
        this.q = typedArray.getBoolean(j22.Q4, false);
        this.t = typedArray.getDimensionPixelSize(j22.U4, 0);
        this.r = typedArray.getBoolean(j22.e5, true);
        int H = ix2.H(this.a);
        int paddingTop = this.a.getPaddingTop();
        int G = ix2.G(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        if (typedArray.hasValue(j22.L4)) {
            t();
        } else {
            H();
        }
        ix2.F0(this.a, H + this.c, paddingTop + this.e, G + this.d, paddingBottom + this.f);
    }

    void s(int i) {
        if (f() != null) {
            f().setTint(i);
        }
    }

    void t() {
        this.o = true;
        this.a.setSupportBackgroundTintList(this.j);
        this.a.setSupportBackgroundTintMode(this.i);
    }

    void u(boolean z) {
        this.q = z;
    }

    void v(int i) {
        if (this.p && this.g == i) {
            return;
        }
        this.g = i;
        this.p = true;
        z(this.b.w(i));
    }

    public void w(int i) {
        G(this.e, i);
    }

    public void x(int i) {
        G(i, this.f);
    }

    void y(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = u;
            if (z && (this.a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.a.getBackground()).setColor(r52.e(colorStateList));
            } else {
                if (z || !(this.a.getBackground() instanceof p52)) {
                    return;
                }
                ((p52) this.a.getBackground()).setTintList(r52.e(colorStateList));
            }
        }
    }

    void z(he2 he2Var) {
        this.b = he2Var;
        I(he2Var);
    }
}
