package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.a7;
import defpackage.gb2;
import defpackage.he3;
import defpackage.la2;
import defpackage.rh0;
import defpackage.tb2;
import defpackage.v03;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.y03;
import defpackage.y92;
import defpackage.ya2;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class r extends LinearLayout {
    private View.OnLongClickListener A;
    private CharSequence B;
    private final TextView C;
    private boolean D;
    private EditText E;
    private final AccessibilityManager F;
    private AccessibilityManager.TouchExplorationStateChangeListener G;
    private final TextWatcher H;
    private final TextInputLayout.g I;
    final TextInputLayout m;
    private final FrameLayout n;
    private final CheckableImageButton o;
    private ColorStateList p;
    private PorterDuff.Mode q;
    private View.OnLongClickListener r;
    private final CheckableImageButton s;
    private final d t;
    private int u;
    private final LinkedHashSet v;
    private ColorStateList w;
    private PorterDuff.Mode x;
    private int y;
    private ImageView.ScaleType z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends y03 {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // defpackage.y03, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            r.this.m().b(charSequence, i, i2, i3);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (r.this.E == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.E != null) {
                r.this.E.removeTextChangedListener(r.this.H);
                if (r.this.E.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.E.setOnFocusChangeListener(null);
                }
            }
            r.this.E = textInputLayout.getEditText();
            if (r.this.E != null) {
                r.this.E.addTextChangedListener(r.this.H);
            }
            r.this.m().n(r.this.E);
            r rVar = r.this;
            rVar.h0(rVar.m());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.M();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d {
        private final SparseArray a = new SparseArray();
        private final r b;
        private final int c;
        private final int d;

        d(r rVar, e0 e0Var) {
            this.b = rVar;
            this.c = e0Var.n(tb2.fc, 0);
            this.d = e0Var.n(tb2.Ec, 0);
        }

        private s b(int i) {
            if (i == -1) {
                return new g(this.b);
            }
            if (i == 0) {
                return new v(this.b);
            }
            if (i == 1) {
                return new x(this.b, this.d);
            }
            if (i == 2) {
                return new f(this.b);
            }
            if (i == 3) {
                return new p(this.b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i);
        }

        s c(int i) {
            s sVar = (s) this.a.get(i);
            if (sVar != null) {
                return sVar;
            }
            s b = b(i);
            this.a.append(i, b);
            return b;
        }
    }

    r(TextInputLayout textInputLayout, e0 e0Var) {
        super(textInputLayout.getContext());
        this.u = 0;
        this.v = new LinkedHashSet();
        this.H = new a();
        b bVar = new b();
        this.I = bVar;
        this.F = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.m = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.n = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton i = i(this, from, la2.r0);
        this.o = i;
        CheckableImageButton i2 = i(frameLayout, from, la2.q0);
        this.s = i2;
        this.t = new d(this, e0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.C = appCompatTextView;
        C(e0Var);
        B(e0Var);
        D(e0Var);
        frameLayout.addView(i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(i);
        textInputLayout.j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(e0 e0Var) {
        int i = tb2.Fc;
        if (!e0Var.s(i)) {
            int i2 = tb2.jc;
            if (e0Var.s(i2)) {
                this.w = xi1.b(getContext(), e0Var, i2);
            }
            int i3 = tb2.kc;
            if (e0Var.s(i3)) {
                this.x = vc3.n(e0Var.k(i3, -1), null);
            }
        }
        int i4 = tb2.hc;
        if (e0Var.s(i4)) {
            U(e0Var.k(i4, 0));
            int i5 = tb2.ec;
            if (e0Var.s(i5)) {
                Q(e0Var.p(i5));
            }
            O(e0Var.a(tb2.dc, true));
        } else if (e0Var.s(i)) {
            int i6 = tb2.Gc;
            if (e0Var.s(i6)) {
                this.w = xi1.b(getContext(), e0Var, i6);
            }
            int i7 = tb2.Hc;
            if (e0Var.s(i7)) {
                this.x = vc3.n(e0Var.k(i7, -1), null);
            }
            U(e0Var.a(i, false) ? 1 : 0);
            Q(e0Var.p(tb2.Dc));
        }
        T(e0Var.f(tb2.gc, getResources().getDimensionPixelSize(y92.M0)));
        int i8 = tb2.ic;
        if (e0Var.s(i8)) {
            X(t.b(e0Var.k(i8, -1)));
        }
    }

    private void C(e0 e0Var) {
        int i = tb2.pc;
        if (e0Var.s(i)) {
            this.p = xi1.b(getContext(), e0Var, i);
        }
        int i2 = tb2.qc;
        if (e0Var.s(i2)) {
            this.q = vc3.n(e0Var.k(i2, -1), null);
        }
        int i3 = tb2.oc;
        if (e0Var.s(i3)) {
            c0(e0Var.g(i3));
        }
        this.o.setContentDescription(getResources().getText(gb2.h));
        this.o.setImportantForAccessibility(2);
        this.o.setClickable(false);
        this.o.setPressable(false);
        this.o.setCheckable(false);
        this.o.setFocusable(false);
    }

    private void D(e0 e0Var) {
        this.C.setVisibility(8);
        this.C.setId(la2.x0);
        this.C.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.C.setAccessibilityLiveRegion(1);
        q0(e0Var.n(tb2.Wc, 0));
        int i = tb2.Xc;
        if (e0Var.s(i)) {
            r0(e0Var.c(i));
        }
        p0(e0Var.p(tb2.Vc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.G;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.F) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.G == null || this.F == null || !isAttachedToWindow()) {
            return;
        }
        this.F.addTouchExplorationStateChangeListener(this.G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(s sVar) {
        if (this.E == null) {
            return;
        }
        if (sVar.e() != null) {
            this.E.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.s.setOnFocusChangeListener(sVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(ya2.k, viewGroup, false);
        checkableImageButton.setId(i);
        t.e(checkableImageButton);
        if (xi1.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    private void j(int i) {
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    private void s0(s sVar) {
        sVar.s();
        this.G = sVar.h();
        g();
    }

    private int t(s sVar) {
        int i = this.t.c;
        return i == 0 ? sVar.d() : i;
    }

    private void t0(s sVar) {
        M();
        this.G = null;
        sVar.u();
    }

    private void u0(boolean z) {
        if (!z || n() == null) {
            t.a(this.m, this.s, this.w, this.x);
            return;
        }
        Drawable mutate = rh0.r(n()).mutate();
        mutate.setTint(this.m.getErrorCurrentTextColors());
        this.s.setImageDrawable(mutate);
    }

    private void v0() {
        this.n.setVisibility((this.s.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || !((this.B == null || this.D) ? 8 : false)) ? 0 : 8);
    }

    private void w0() {
        this.o.setVisibility(s() != null && this.m.O() && this.m.d0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.m.p0();
    }

    private void y0() {
        int visibility = this.C.getVisibility();
        int i = (this.B == null || this.D) ? 8 : 0;
        if (visibility != i) {
            m().q(i == 0);
        }
        v0();
        this.C.setVisibility(i);
        this.m.p0();
    }

    boolean A() {
        return this.u != 0;
    }

    boolean E() {
        return A() && this.s.isChecked();
    }

    boolean F() {
        return this.n.getVisibility() == 0 && this.s.getVisibility() == 0;
    }

    boolean G() {
        return this.o.getVisibility() == 0;
    }

    void H(boolean z) {
        this.D = z;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.m.d0());
        }
    }

    void J() {
        t.d(this.m, this.s, this.w);
    }

    void K() {
        t.d(this.m, this.o, this.p);
    }

    void L(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean isChecked;
        s m = m();
        boolean z3 = true;
        if (!m.l() || (isChecked = this.s.isChecked()) == m.m()) {
            z2 = false;
        } else {
            this.s.setChecked(!isChecked);
            z2 = true;
        }
        if (!m.j() || (isActivated = this.s.isActivated()) == m.k()) {
            z3 = z2;
        } else {
            N(!isActivated);
        }
        if (z || z3) {
            J();
        }
    }

    void N(boolean z) {
        this.s.setActivated(z);
    }

    void O(boolean z) {
        this.s.setCheckable(z);
    }

    void P(int i) {
        Q(i != 0 ? getResources().getText(i) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.s.setContentDescription(charSequence);
        }
    }

    void R(int i) {
        S(i != 0 ? a7.b(getContext(), i) : null);
    }

    void S(Drawable drawable) {
        this.s.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.m, this.s, this.w, this.x);
            J();
        }
    }

    void T(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.y) {
            this.y = i;
            t.g(this.s, i);
            t.g(this.o, i);
        }
    }

    void U(int i) {
        if (this.u == i) {
            return;
        }
        t0(m());
        int i2 = this.u;
        this.u = i;
        j(i2);
        a0(i != 0);
        s m = m();
        R(t(m));
        P(m.c());
        O(m.l());
        if (!m.i(this.m.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.m.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        s0(m);
        V(m.f());
        EditText editText = this.E;
        if (editText != null) {
            m.n(editText);
            h0(m);
        }
        t.a(this.m, this.s, this.w, this.x);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        t.h(this.s, onClickListener, this.A);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.A = onLongClickListener;
        t.i(this.s, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.z = scaleType;
        t.j(this.s, scaleType);
        t.j(this.o, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.w != colorStateList) {
            this.w = colorStateList;
            t.a(this.m, this.s, colorStateList, this.x);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.x != mode) {
            this.x = mode;
            t.a(this.m, this.s, this.w, mode);
        }
    }

    void a0(boolean z) {
        if (F() != z) {
            this.s.setVisibility(z ? 0 : 8);
            v0();
            x0();
            this.m.p0();
        }
    }

    void b0(int i) {
        c0(i != 0 ? a7.b(getContext(), i) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.o.setImageDrawable(drawable);
        w0();
        t.a(this.m, this.o, this.p, this.q);
    }

    void d0(View.OnClickListener onClickListener) {
        t.h(this.o, onClickListener, this.r);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.r = onLongClickListener;
        t.i(this.o, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            t.a(this.m, this.o, colorStateList, this.q);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.q != mode) {
            this.q = mode;
            t.a(this.m, this.o, this.p, mode);
        }
    }

    void h() {
        this.s.performClick();
        this.s.jumpDrawablesToCurrentState();
    }

    void i0(int i) {
        j0(i != 0 ? getResources().getText(i) : null);
    }

    void j0(CharSequence charSequence) {
        this.s.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.o;
        }
        if (A() && F()) {
            return this.s;
        }
        return null;
    }

    void k0(int i) {
        l0(i != 0 ? a7.b(getContext(), i) : null);
    }

    CharSequence l() {
        return this.s.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.s.setImageDrawable(drawable);
    }

    s m() {
        return this.t.c(this.u);
    }

    void m0(boolean z) {
        if (z && this.u != 1) {
            U(1);
        } else {
            if (z) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.s.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.w = colorStateList;
        t.a(this.m, this.s, colorStateList, this.x);
    }

    int o() {
        return this.y;
    }

    void o0(PorterDuff.Mode mode) {
        this.x = mode;
        t.a(this.m, this.s, this.w, mode);
    }

    int p() {
        return this.u;
    }

    void p0(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.z;
    }

    void q0(int i) {
        v03.o(this.C, i);
    }

    CheckableImageButton r() {
        return this.s;
    }

    void r0(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.o.getDrawable();
    }

    CharSequence u() {
        return this.s.getContentDescription();
    }

    Drawable v() {
        return this.s.getDrawable();
    }

    CharSequence w() {
        return this.B;
    }

    ColorStateList x() {
        return this.C.getTextColors();
    }

    void x0() {
        if (this.m.q == null) {
            return;
        }
        this.C.setPaddingRelative(getContext().getResources().getDimensionPixelSize(y92.l0), this.m.q.getPaddingTop(), (F() || G()) ? 0 : this.m.q.getPaddingEnd(), this.m.q.getPaddingBottom());
    }

    int y() {
        return getPaddingEnd() + this.C.getPaddingEnd() + ((F() || G()) ? this.s.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.s.getLayoutParams()).getMarginStart() : 0);
    }

    TextView z() {
        return this.C;
    }
}
