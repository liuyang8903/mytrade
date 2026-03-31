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
import defpackage.c1;
import defpackage.la2;
import defpackage.tb2;
import defpackage.v03;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.y92;
import defpackage.ya2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(ya2.l, (ViewGroup) this, false);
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
        this.m.p0();
    }

    private void i(e0 e0Var) {
        this.n.setVisibility(8);
        this.n.setId(la2.w0);
        this.n.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.n.setAccessibilityLiveRegion(1);
        o(e0Var.n(tb2.Mc, 0));
        int i = tb2.Nc;
        if (e0Var.s(i)) {
            p(e0Var.c(i));
        }
        n(e0Var.p(tb2.Lc));
    }

    private void j(e0 e0Var) {
        if (xi1.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).setMarginEnd(0);
        }
        u(null);
        v(null);
        int i = tb2.Tc;
        if (e0Var.s(i)) {
            this.q = xi1.b(getContext(), e0Var, i);
        }
        int i2 = tb2.Uc;
        if (e0Var.s(i2)) {
            this.r = vc3.n(e0Var.k(i2, -1), null);
        }
        int i3 = tb2.Qc;
        if (e0Var.s(i3)) {
            s(e0Var.g(i3));
            int i4 = tb2.Pc;
            if (e0Var.s(i4)) {
                r(e0Var.p(i4));
            }
            q(e0Var.a(tb2.Oc, true));
        }
        t(e0Var.f(tb2.Rc, getResources().getDimensionPixelSize(y92.M0)));
        int i5 = tb2.Sc;
        if (e0Var.s(i5)) {
            w(t.b(e0Var.k(i5, -1)));
        }
    }

    void A(c1 c1Var) {
        if (this.n.getVisibility() != 0) {
            c1Var.Y0(this.p);
        } else {
            c1Var.G0(this.n);
            c1Var.Y0(this.n);
        }
    }

    void B() {
        EditText editText = this.m.q;
        if (editText == null) {
            return;
        }
        this.n.setPaddingRelative(k() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(y92.l0), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.o;
    }

    ColorStateList b() {
        return this.n.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.n.getPaddingStart() + (k() ? this.p.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).getMarginEnd() : 0);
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
        v03.o(this.n, i);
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
