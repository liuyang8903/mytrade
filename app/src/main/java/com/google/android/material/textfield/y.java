package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e0;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.az2;
import defpackage.b12;
import defpackage.ix2;
import defpackage.j1;
import defpackage.j22;
import defpackage.jc1;
import defpackage.md1;
import defpackage.o02;
import defpackage.o12;
import defpackage.so2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class y extends LinearLayout {
    private final TextInputLayout m;
    private final TextView n;
    private CharSequence o;
    private final CheckableImageButton p;
    private ColorStateList q;
    private PorterDuff.Mode r;
    private int s;
    private ImageView.ScaleType t;
    private View.OnLongClickListener u;
    private boolean v;

    y(TextInputLayout textInputLayout, e0 e0Var) {
        super(textInputLayout.getContext());
        this.m = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(o12.l, (ViewGroup) this, false);
        this.p = checkableImageButton;
        t.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.n = appCompatTextView;
        j(e0Var);
        i(e0Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void C() {
        int i = (this.o == null || this.v) ? 8 : 0;
        setVisibility((this.p.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.n.setVisibility(i);
        this.m.m0();
    }

    private void i(e0 e0Var) {
        this.n.setVisibility(8);
        this.n.setId(b12.r0);
        this.n.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ix2.s0(this.n, 1);
        o(e0Var.n(j22.Cc, 0));
        int i = j22.Dc;
        if (e0Var.s(i)) {
            p(e0Var.c(i));
        }
        n(e0Var.p(j22.Bc));
    }

    private void j(e0 e0Var) {
        if (md1.j(getContext())) {
            jc1.c((ViewGroup.MarginLayoutParams) this.p.getLayoutParams(), 0);
        }
        u(null);
        v(null);
        int i = j22.Jc;
        if (e0Var.s(i)) {
            this.q = md1.b(getContext(), e0Var, i);
        }
        int i2 = j22.Kc;
        if (e0Var.s(i2)) {
            this.r = az2.p(e0Var.k(i2, -1), null);
        }
        int i3 = j22.Gc;
        if (e0Var.s(i3)) {
            s(e0Var.g(i3));
            int i4 = j22.Fc;
            if (e0Var.s(i4)) {
                r(e0Var.p(i4));
            }
            q(e0Var.a(j22.Ec, true));
        }
        t(e0Var.f(j22.Hc, getResources().getDimensionPixelSize(o02.E0)));
        int i5 = j22.Ic;
        if (e0Var.s(i5)) {
            w(t.b(e0Var.k(i5, -1)));
        }
    }

    void A(j1 j1Var) {
        if (this.n.getVisibility() != 0) {
            j1Var.S0(this.p);
        } else {
            j1Var.A0(this.n);
            j1Var.S0(this.n);
        }
    }

    void B() {
        EditText editText = this.m.p;
        if (editText == null) {
            return;
        }
        ix2.F0(this.n, k() ? 0 : ix2.H(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(o02.d0), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.o;
    }

    ColorStateList b() {
        return this.n.getTextColors();
    }

    int c() {
        return ix2.H(this) + ix2.H(this.n) + (k() ? this.p.getMeasuredWidth() + jc1.a((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()) : 0);
    }

    TextView d() {
        return this.n;
    }

    CharSequence e() {
        return this.p.getContentDescription();
    }

    Drawable f() {
        return this.p.getDrawable();
    }

    int g() {
        return this.s;
    }

    ImageView.ScaleType h() {
        return this.t;
    }

    boolean k() {
        return this.p.getVisibility() == 0;
    }

    void l(boolean z) {
        this.v = z;
        C();
    }

    void m() {
        t.d(this.m, this.p, this.q);
    }

    void n(CharSequence charSequence) {
        this.o = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.n.setText(charSequence);
        C();
    }

    void o(int i) {
        so2.r(this.n, i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        B();
    }

    void p(ColorStateList colorStateList) {
        this.n.setTextColor(colorStateList);
    }

    void q(boolean z) {
        this.p.setCheckable(z);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.p.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.p.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.m, this.p, this.q, this.r);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.s) {
            this.s = i;
            t.g(this.p, i);
        }
    }

    void u(View.OnClickListener onClickListener) {
        t.h(this.p, onClickListener, this.u);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.u = onLongClickListener;
        t.i(this.p, onLongClickListener);
    }

    void w(ImageView.ScaleType scaleType) {
        this.t = scaleType;
        t.j(this.p, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.q != colorStateList) {
            this.q = colorStateList;
            t.a(this.m, this.p, colorStateList, this.r);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.r != mode) {
            this.r = mode;
            t.a(this.m, this.p, this.q, mode);
        }
    }

    void z(boolean z) {
        if (k() != z) {
            this.p.setVisibility(z ? 0 : 8);
            B();
            C();
        }
    }
}
