package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import defpackage.jp2;
import defpackage.ks2;
import defpackage.lf2;
import defpackage.m92;
import defpackage.mp2;
import defpackage.pi1;
import defpackage.rt2;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class a {
    private final MaterialButton a;
    private jp2 b;
    private rt2 c;
    private ks2 d;
    private yi1.d e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private PorterDuff.Mode l;
    private ColorStateList m;
    private ColorStateList n;
    private ColorStateList o;
    private Drawable p;
    private boolean t;
    private LayerDrawable v;
    private int w;
    private boolean q = false;
    private boolean r = false;
    private boolean s = false;
    private boolean u = true;

    a(MaterialButton materialButton, jp2 jp2Var) {
        this.a = materialButton;
        this.b = jp2Var;
    }

    private void L(int i, int i2) {
        int paddingStart = this.a.getPaddingStart();
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = this.a.getPaddingEnd();
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.h;
        int i4 = this.i;
        this.i = i2;
        this.h = i;
        if (!this.r) {
            M();
        }
        this.a.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    private void M() {
        this.a.setInternalBackground(a());
        yi1 g = g();
        if (g != null) {
            g.h0(this.w);
            g.setState(this.a.getDrawableState());
        }
    }

    private void N() {
        yi1 g = g();
        if (g != null) {
            rt2 rt2Var = this.c;
            if (rt2Var != null) {
                g.r0(rt2Var);
            } else {
                g.setShapeAppearanceModel(this.b);
            }
            ks2 ks2Var = this.d;
            if (ks2Var != null) {
                g.g0(ks2Var);
            }
        }
        yi1 p = p();
        if (p != null) {
            rt2 rt2Var2 = this.c;
            if (rt2Var2 != null) {
                p.r0(rt2Var2);
            } else {
                p.setShapeAppearanceModel(this.b);
            }
            ks2 ks2Var2 = this.d;
            if (ks2Var2 != null) {
                p.g0(ks2Var2);
            }
        }
        mp2 f = f();
        if (f != null) {
            f.setShapeAppearanceModel(this.b);
            if (f instanceof yi1) {
                yi1 yi1Var = (yi1) f;
                rt2 rt2Var3 = this.c;
                if (rt2Var3 != null) {
                    yi1Var.r0(rt2Var3);
                }
                ks2 ks2Var3 = this.d;
                if (ks2Var3 != null) {
                    yi1Var.g0(ks2Var3);
                }
            }
        }
    }

    private void O() {
        yi1 g = g();
        yi1 p = p();
        if (g != null) {
            g.t0(this.k, this.n);
            if (p != null) {
                p.s0(this.k, this.q ? pi1.d(this.a, m92.p) : 0);
            }
        }
    }

    private InsetDrawable P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f, this.h, this.g, this.i);
    }

    private Drawable a() {
        yi1 yi1Var = new yi1(this.b);
        rt2 rt2Var = this.c;
        if (rt2Var != null) {
            yi1Var.r0(rt2Var);
        }
        ks2 ks2Var = this.d;
        if (ks2Var != null) {
            yi1Var.g0(ks2Var);
        }
        yi1.d dVar = this.e;
        if (dVar != null) {
            yi1Var.k0(dVar);
        }
        yi1Var.W(this.a.getContext());
        yi1Var.setTintList(this.m);
        PorterDuff.Mode mode = this.l;
        if (mode != null) {
            yi1Var.setTintMode(mode);
        }
        yi1Var.t0(this.k, this.n);
        yi1 yi1Var2 = new yi1(this.b);
        rt2 rt2Var2 = this.c;
        if (rt2Var2 != null) {
            yi1Var2.r0(rt2Var2);
        }
        ks2 ks2Var2 = this.d;
        if (ks2Var2 != null) {
            yi1Var2.g0(ks2Var2);
        }
        yi1Var2.setTint(0);
        yi1Var2.s0(this.k, this.q ? pi1.d(this.a, m92.p) : 0);
        yi1 yi1Var3 = new yi1(this.b);
        this.p = yi1Var3;
        rt2 rt2Var3 = this.c;
        if (rt2Var3 != null) {
            yi1Var3.r0(rt2Var3);
        }
        ks2 ks2Var3 = this.d;
        if (ks2Var3 != null) {
            ((yi1) this.p).g0(ks2Var3);
        }
        this.p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(lf2.d(this.o), P(new LayerDrawable(new Drawable[]{yi1Var2, yi1Var})), this.p);
        this.v = rippleDrawable;
        return rippleDrawable;
    }

    private yi1 h(boolean z) {
        LayerDrawable layerDrawable = this.v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (yi1) ((LayerDrawable) ((InsetDrawable) this.v.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    private yi1 p() {
        return h(true);
    }

    public void A(int i) {
        L(this.h, i);
    }

    public void B(int i) {
        L(i, this.i);
    }

    void C(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            if (this.a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.a.getBackground()).setColor(lf2.d(colorStateList));
            }
        }
    }

    void D(jp2 jp2Var) {
        this.b = jp2Var;
        this.c = null;
        N();
    }

    void E(boolean z) {
        this.q = z;
        O();
    }

    void F(rt2 rt2Var) {
        this.c = rt2Var;
        N();
    }

    void G(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            O();
        }
    }

    void H(int i) {
        if (this.k != i) {
            this.k = i;
            O();
        }
    }

    void I(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            if (g() != null) {
                g().setTintList(this.m);
            }
        }
    }

    void J(PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            if (g() == null || this.l == null) {
                return;
            }
            g().setTintMode(this.l);
        }
    }

    void K(boolean z) {
        this.u = z;
    }

    int b() {
        return this.j;
    }

    ks2 c() {
        return this.d;
    }

    public int d() {
        return this.i;
    }

    public int e() {
        return this.h;
    }

    public mp2 f() {
        LayerDrawable layerDrawable = this.v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.v.getNumberOfLayers() > 2 ? (mp2) this.v.getDrawable(2) : (mp2) this.v.getDrawable(1);
    }

    yi1 g() {
        return h(false);
    }

    ColorStateList i() {
        return this.o;
    }

    jp2 j() {
        return this.b;
    }

    rt2 k() {
        return this.c;
    }

    ColorStateList l() {
        return this.n;
    }

    int m() {
        return this.k;
    }

    ColorStateList n() {
        return this.m;
    }

    PorterDuff.Mode o() {
        return this.l;
    }

    boolean q() {
        return this.r;
    }

    boolean r() {
        return this.t;
    }

    boolean s() {
        return this.u;
    }

    void t(TypedArray typedArray) {
        this.f = typedArray.getDimensionPixelOffset(tb2.A4, 0);
        this.g = typedArray.getDimensionPixelOffset(tb2.B4, 0);
        this.h = typedArray.getDimensionPixelOffset(tb2.C4, 0);
        this.i = typedArray.getDimensionPixelOffset(tb2.D4, 0);
        int i = tb2.H4;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.j = dimensionPixelSize;
            D(this.b.x(dimensionPixelSize));
            this.s = true;
        }
        this.k = typedArray.getDimensionPixelSize(tb2.T4, 0);
        this.l = vc3.n(typedArray.getInt(tb2.G4, -1), PorterDuff.Mode.SRC_IN);
        this.m = xi1.a(this.a.getContext(), typedArray, tb2.F4);
        this.n = xi1.a(this.a.getContext(), typedArray, tb2.S4);
        this.o = xi1.a(this.a.getContext(), typedArray, tb2.Q4);
        this.t = typedArray.getBoolean(tb2.E4, false);
        this.w = typedArray.getDimensionPixelSize(tb2.I4, 0);
        this.u = typedArray.getBoolean(tb2.U4, true);
        int paddingStart = this.a.getPaddingStart();
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = this.a.getPaddingEnd();
        int paddingBottom = this.a.getPaddingBottom();
        if (typedArray.hasValue(tb2.y4)) {
            v();
        } else {
            M();
        }
        this.a.setPaddingRelative(paddingStart + this.f, paddingTop + this.h, paddingEnd + this.g, paddingBottom + this.i);
    }

    void u(int i) {
        if (g() != null) {
            g().setTint(i);
        }
    }

    void v() {
        this.r = true;
        this.a.setSupportBackgroundTintList(this.m);
        this.a.setSupportBackgroundTintMode(this.l);
    }

    void w(boolean z) {
        this.t = z;
    }

    void x(int i) {
        if (this.s && this.j == i) {
            return;
        }
        this.j = i;
        this.s = true;
        D(this.b.x(i));
    }

    void y(yi1.d dVar) {
        this.e = dVar;
        yi1 g = g();
        if (g != null) {
            g.k0(dVar);
        }
    }

    void z(ks2 ks2Var) {
        this.d = ks2Var;
        if (this.c != null) {
            N();
        }
    }
}
