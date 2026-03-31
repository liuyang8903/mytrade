package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.autofill.AutofillId;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.a7;
import defpackage.ab3;
import defpackage.c1;
import defpackage.e0;
import defpackage.gb2;
import defpackage.i80;
import defpackage.jd;
import defpackage.jp2;
import defpackage.la2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n92;
import defpackage.nb2;
import defpackage.pi1;
import defpackage.q5;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.s92;
import defpackage.ue0;
import defpackage.ut2;
import defpackage.v03;
import defpackage.vc3;
import defpackage.vt2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.yi1;
import defpackage.z10;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int P0 = lb2.q;
    private static final int[][] Q0 = {new int[]{R.attr.state_pressed}, new int[0]};
    private f A;
    private ColorStateList A0;
    private TextView B;
    private int B0;
    private int C;
    private int C0;
    private int D;
    private int D0;
    private CharSequence E;
    private int E0;
    private boolean F;
    private int F0;
    private TextView G;
    int G0;
    private ColorStateList H;
    private boolean H0;
    private int I;
    final z10 I0;
    private Fade J;
    private boolean J0;
    private Fade K;
    private boolean K0;
    private ColorStateList L;
    private ValueAnimator L0;
    private ColorStateList M;
    private boolean M0;
    private ColorStateList N;
    private boolean N0;
    private ColorStateList O;
    private boolean O0;
    private boolean P;
    private CharSequence Q;
    private boolean R;
    private yi1 S;
    private yi1 T;
    private StateListDrawable U;
    private boolean V;
    private yi1 W;
    private yi1 a0;
    private jp2 b0;
    private boolean c0;
    private final int d0;
    private int e0;
    private int f0;
    private int g0;
    private int h0;
    private int i0;
    private int j0;
    private int k0;
    private final Rect l0;
    private final FrameLayout m;
    private final Rect m0;
    private final y n;
    private final RectF n0;
    private final r o;
    private Typeface o0;
    private final int p;
    private Drawable p0;
    EditText q;
    private int q0;
    private CharSequence r;
    private final LinkedHashSet r0;
    private int s;
    private Drawable s0;
    private int t;
    private int t0;
    private int u;
    private Drawable u0;
    private int v;
    private ColorStateList v0;
    private final u w;
    private ColorStateList w0;
    boolean x;
    private int x0;
    private int y;
    private int y0;
    private boolean z;
    private int z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        CharSequence o;
        boolean p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.o) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.o, parcel, i);
            parcel.writeInt(this.p ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.p = parcel.readInt() == 1;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends e0 {
        b() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.Z0(false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.o.h();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.I0.D0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class e extends e0 {
        private final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            EditText editText = this.d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.d.getHint();
            CharSequence error = this.d.getError();
            CharSequence placeholderText = this.d.getPlaceholderText();
            int counterMaxLength = this.d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.d.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(text);
            boolean isEmpty2 = TextUtils.isEmpty(hint);
            boolean Q = this.d.Q();
            boolean isEmpty3 = TextUtils.isEmpty(error);
            boolean z = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String charSequence = !isEmpty2 ? hint.toString() : "";
            this.d.n.A(c1Var);
            if (!isEmpty) {
                c1Var.X0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                c1Var.X0(charSequence);
                if (!Q && placeholderText != null) {
                    c1Var.X0(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c1Var.X0(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c1Var.F0(charSequence);
                } else {
                    if (!isEmpty) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    c1Var.X0(charSequence);
                }
                c1Var.T0(isEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c1Var.I0(counterMaxLength);
            if (z) {
                if (isEmpty3) {
                    error = counterOverflowDescription;
                }
                c1Var.B0(error);
            }
            View t = this.d.w.t();
            if (t != null) {
                c1Var.G0(t);
            }
            this.d.o.m().o(view, c1Var);
        }

        @Override // defpackage.e0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.d.o.m().p(view, accessibilityEvent);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface f {
        int a(Editable editable);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface g {
        void a(TextInputLayout textInputLayout);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.D0);
    }

    private void A(boolean z) {
        ValueAnimator valueAnimator = this.L0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.L0.cancel();
        }
        if (z && this.K0) {
            m(1.0f);
        } else {
            this.I0.D0(1.0f);
        }
        this.H0 = false;
        if (C()) {
            W();
        }
        z0();
        this.n.l(false);
        this.o.H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(Editable editable) {
        if (this.A.a(editable) != 0 || this.H0) {
            M();
        } else {
            g0();
        }
    }

    private Fade B() {
        Fade fade = new Fade();
        fade.k0(rm1.f(getContext(), m92.a0, 87));
        fade.m0(rm1.g(getContext(), m92.g0, q5.a));
        return fade;
    }

    private void B0(boolean z, boolean z2) {
        int defaultColor = this.A0.getDefaultColor();
        int colorForState = this.A0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.A0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.j0 = colorForState2;
        } else if (z2) {
            this.j0 = colorForState;
        } else {
            this.j0 = defaultColor;
        }
    }

    private boolean C() {
        return this.P && !TextUtils.isEmpty(this.Q) && (this.S instanceof h);
    }

    private void D() {
        Iterator it = this.r0.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this);
        }
    }

    private void E(Canvas canvas) {
        yi1 yi1Var;
        if (this.a0 == null || (yi1Var = this.W) == null) {
            return;
        }
        yi1Var.draw(canvas);
        if (this.q.isFocused()) {
            Rect bounds = this.a0.getBounds();
            Rect bounds2 = this.W.getBounds();
            float H = this.I0.H();
            int centerX = bounds2.centerX();
            bounds.left = q5.c(centerX, bounds2.left, H);
            bounds.right = q5.c(centerX, bounds2.right, H);
            this.a0.draw(canvas);
        }
    }

    private void F(Canvas canvas) {
        if (this.P) {
            this.I0.k(canvas);
        }
    }

    private void G(boolean z) {
        ValueAnimator valueAnimator = this.L0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.L0.cancel();
        }
        if (z && this.K0) {
            m(0.0f);
        } else {
            this.I0.D0(0.0f);
        }
        if (C() && ((h) this.S).F0()) {
            z();
        }
        this.H0 = true;
        M();
        this.n.l(true);
        this.o.H(true);
    }

    private yi1 H(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(y92.U0);
        float f2 = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.q;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(y92.H);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(y92.K0);
        jp2 m = jp2.a().E(f2).I(f2).v(dimensionPixelOffset).z(dimensionPixelOffset).m();
        EditText editText2 = this.q;
        yi1 r = yi1.r(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        r.setShapeAppearanceModel(m);
        r.l0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return r;
    }

    private static Drawable I(yi1 yi1Var, int i, int i2, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{pi1.j(i2, i, 0.1f), i}), yi1Var, yi1Var);
    }

    private int J(int i, boolean z) {
        return i + ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.q.getCompoundPaddingLeft() : this.o.y() : this.n.c());
    }

    private int K(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.q.getCompoundPaddingRight() : this.n.c() : this.o.y());
    }

    private static Drawable L(Context context, yi1 yi1Var, int i, int[][] iArr) {
        int c2 = pi1.c(context, m92.p, "TextInputLayout");
        yi1 yi1Var2 = new yi1(yi1Var.K());
        int j = pi1.j(i, c2, 0.1f);
        yi1Var2.i0(new ColorStateList(iArr, new int[]{j, 0}));
        yi1Var2.setTint(c2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{j, c2});
        yi1 yi1Var3 = new yi1(yi1Var.K());
        yi1Var3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, yi1Var2, yi1Var3), yi1Var});
    }

    private void M() {
        TextView textView = this.G;
        if (textView == null || !this.F) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.w.a(this.m, this.K);
        this.G.setVisibility(4);
    }

    private boolean R() {
        return getHintMaxLines() == 1;
    }

    private boolean S() {
        if (d0()) {
            return true;
        }
        return this.B != null && this.z;
    }

    private boolean U() {
        return this.e0 == 1 && this.q.getMinLines() <= 1;
    }

    private void V() {
        q();
        s0();
        C0();
        h0();
        l();
        if (this.e0 != 0) {
            v0();
        }
        b0();
    }

    private void W() {
        if (C()) {
            RectF rectF = this.n0;
            this.I0.o(rectF, this.q.getWidth(), this.q.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            p(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.g0);
            rectF.top = 0.0f;
            ((h) this.S).I0(rectF);
        }
    }

    private void X() {
        if (!C() || this.H0) {
            return;
        }
        z();
        W();
    }

    private static void Y(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt, z);
            }
        }
    }

    private void a0() {
        TextView textView = this.G;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void b0() {
        EditText editText = this.q;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i = this.e0;
                if (i == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean e0() {
        return (this.o.G() || ((this.o.A() && N()) || this.o.w() != null)) && this.o.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.n.getMeasuredWidth() > 0;
    }

    private void g0() {
        if (this.G == null || !this.F || TextUtils.isEmpty(this.E)) {
            return;
        }
        this.G.setText(this.E);
        androidx.transition.w.a(this.m, this.J);
        this.G.setVisibility(0);
        this.G.bringToFront();
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.q;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.S;
        }
        int d2 = pi1.d(this.q, n92.t);
        int i = this.e0;
        if (i == 2) {
            return L(getContext(), this.S, d2, Q0);
        }
        if (i == 1) {
            return I(this.S, this.k0, d2, Q0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.U == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.U = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.U.addState(new int[0], H(false));
        }
        return this.U;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.T == null) {
            this.T = H(true);
        }
        return this.T;
    }

    private void h0() {
        if (this.e0 == 1) {
            if (xi1.l(getContext())) {
                this.f0 = getResources().getDimensionPixelSize(y92.h0);
            } else if (xi1.k(getContext())) {
                this.f0 = getResources().getDimensionPixelSize(y92.g0);
            }
        }
    }

    private void i0(Rect rect) {
        yi1 yi1Var = this.W;
        if (yi1Var != null) {
            int i = rect.bottom;
            yi1Var.setBounds(rect.left, i - this.h0, rect.right, i);
        }
        yi1 yi1Var2 = this.a0;
        if (yi1Var2 != null) {
            int i2 = rect.bottom;
            yi1Var2.setBounds(rect.left, i2 - this.i0, rect.right, i2);
        }
    }

    private void j0(int i) {
        this.I0.U0(i);
        Rect rect = this.l0;
        ue0.a(this, this.q, rect);
        this.I0.g0(s(rect));
        v0();
        l();
        t0(i);
    }

    private void k() {
        TextView textView = this.G;
        if (textView != null) {
            this.m.addView(textView);
            this.G.setVisibility(0);
        }
    }

    private void k0() {
        if (this.B != null) {
            EditText editText = this.q;
            l0(editText == null ? null : editText.getText());
        }
    }

    private void l() {
        if (this.q == null || this.e0 != 1) {
            return;
        }
        if (!R()) {
            EditText editText = this.q;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.I0.r() + this.p), this.q.getPaddingEnd(), getResources().getDimensionPixelSize(y92.c0));
        } else if (xi1.l(getContext())) {
            EditText editText2 = this.q;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(y92.f0), this.q.getPaddingEnd(), getResources().getDimensionPixelSize(y92.e0));
        } else if (xi1.k(getContext())) {
            EditText editText3 = this.q;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(y92.d0), this.q.getPaddingEnd(), getResources().getDimensionPixelSize(y92.c0));
        }
    }

    private static void m0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? gb2.e : gb2.d, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void n() {
        yi1 yi1Var = this.S;
        if (yi1Var == null) {
            return;
        }
        jp2 K = yi1Var.K();
        jp2 jp2Var = this.b0;
        if (K != jp2Var) {
            this.S.setShapeAppearanceModel(jp2Var);
        }
        if (x()) {
            this.S.s0(this.g0, this.j0);
        }
        int r = r();
        this.k0 = r;
        this.S.i0(ColorStateList.valueOf(r));
        o();
        s0();
    }

    private void n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.B;
        if (textView != null) {
            c0(textView, this.z ? this.C : this.D);
            if (!this.z && (colorStateList2 = this.L) != null) {
                this.B.setTextColor(colorStateList2);
            }
            if (!this.z || (colorStateList = this.M) == null) {
                return;
            }
            this.B.setTextColor(colorStateList);
        }
    }

    private void o() {
        if (this.W == null || this.a0 == null) {
            return;
        }
        if (y()) {
            this.W.i0(this.q.isFocused() ? ColorStateList.valueOf(this.x0) : ColorStateList.valueOf(this.j0));
            this.a0.i0(ColorStateList.valueOf(this.j0));
        }
        invalidate();
    }

    private void o0() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.N;
        if (colorStateList2 == null) {
            colorStateList2 = pi1.g(getContext(), n92.s);
        }
        EditText editText = this.q;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.q.getTextCursorDrawable();
            Drawable mutate = rh0.r(textCursorDrawable2).mutate();
            if (S() && (colorStateList = this.O) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    private void p(RectF rectF) {
        float f2 = rectF.left;
        int i = this.d0;
        rectF.left = f2 - i;
        rectF.right += i;
    }

    private void q() {
        int i = this.e0;
        if (i == 0) {
            this.S = null;
            this.W = null;
            this.a0 = null;
            return;
        }
        if (i == 1) {
            this.S = new yi1(this.b0);
            this.W = new yi1();
            this.a0 = new yi1();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.e0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.P || (this.S instanceof h)) {
                this.S = new yi1(this.b0);
            } else {
                this.S = h.D0(this.b0);
            }
            this.W = null;
            this.a0 = null;
        }
    }

    private int r() {
        return this.e0 == 1 ? pi1.i(pi1.e(this, m92.p, 0), this.k0) : this.k0;
    }

    private void r0() {
        this.q.setBackground(getEditTextBoxBackground());
    }

    private Rect s(Rect rect) {
        if (this.q == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.m0;
        boolean m = vc3.m(this);
        rect2.bottom = rect.bottom;
        int i = this.e0;
        if (i == 1) {
            rect2.left = J(rect.left, m);
            rect2.top = rect.top + this.f0;
            rect2.right = K(rect.right, m);
            return rect2;
        }
        if (i != 2) {
            rect2.left = J(rect.left, m);
            rect2.top = getPaddingTop();
            rect2.right = K(rect.right, m);
            return rect2;
        }
        rect2.left = rect.left + this.q.getPaddingLeft();
        rect2.top = rect.top - w();
        rect2.right = rect.right - this.q.getPaddingRight();
        return rect2;
    }

    private void setEditText(EditText editText) {
        if (this.q != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.q = editText;
        int i = this.s;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.u);
        }
        int i2 = this.t;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.v);
        }
        this.V = false;
        V();
        setTextInputAccessibilityDelegate(new e(this));
        this.I0.R0(this.q.getTypeface());
        this.I0.A0(this.q.getTextSize());
        this.I0.u0(this.q.getLetterSpacing());
        int gravity = this.q.getGravity();
        this.I0.m0((gravity & (-113)) | 48);
        this.I0.z0(gravity);
        this.G0 = editText.getMinimumHeight();
        this.q.addTextChangedListener(new a(editText));
        if (this.v0 == null) {
            this.v0 = this.q.getHintTextColors();
        }
        if (this.P) {
            if (TextUtils.isEmpty(this.Q)) {
                CharSequence hint = this.q.getHint();
                this.r = hint;
                setHint(hint);
                this.q.setHint((CharSequence) null);
            }
            this.R = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            o0();
        }
        if (this.B != null) {
            l0(this.q.getText());
        }
        q0();
        this.w.f();
        this.n.bringToFront();
        this.o.bringToFront();
        D();
        this.o.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.Q)) {
            return;
        }
        this.Q = charSequence;
        this.I0.O0(charSequence);
        if (this.H0) {
            return;
        }
        W();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.F == z) {
            return;
        }
        if (z) {
            k();
        } else {
            a0();
            this.G = null;
        }
        this.F = z;
    }

    private int t(Rect rect, Rect rect2, float f2) {
        return U() ? (int) (rect2.top + f2) : rect.bottom - this.q.getCompoundPaddingBottom();
    }

    private void t0(int i) {
        if (this.q == null) {
            return;
        }
        float D = this.I0.D();
        if (this.E != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.G.getPaint());
            textPaint.setTextSize(this.G.getTextSize());
            textPaint.setTypeface(this.G.getTypeface());
            textPaint.setLetterSpacing(this.G.getLetterSpacing());
            r2 = (this.e0 == 1 ? this.p + this.I0.r() + this.f0 : 0.0f) + ut2.b(this.E, textPaint, i).g(getLayoutDirection() == 1).f(true).h(this.G.getLineSpacingExtra(), this.G.getLineSpacingMultiplier()).j(new vt2() { // from class: p03
                @Override // defpackage.vt2
                public final void a(StaticLayout.Builder builder) {
                    builder.setBreakStrategy(TextInputLayout.this.G.getBreakStrategy());
                }
            }).a().getHeight();
        }
        float max = Math.max(D, r2);
        if (this.q.getMeasuredHeight() < max) {
            this.q.setMinimumHeight(Math.round(max));
        }
    }

    private int u(Rect rect, float f2) {
        if (U()) {
            return (int) (rect.centerY() - (f2 / 2.0f));
        }
        return (rect.top + this.q.getCompoundPaddingTop()) - ((this.e0 != 0 || R()) ? 0 : (int) (this.I0.E() / 2.0f));
    }

    private boolean u0() {
        int max;
        if (this.q == null || this.q.getMeasuredHeight() >= (max = Math.max(this.o.getMeasuredHeight(), this.n.getMeasuredHeight()))) {
            return false;
        }
        this.q.setMinimumHeight(max);
        return true;
    }

    private Rect v(Rect rect) {
        if (this.q == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.m0;
        float E = R() ? this.I0.E() : this.I0.B() * this.I0.z();
        rect2.left = rect.left + this.q.getCompoundPaddingLeft();
        rect2.top = u(rect, E);
        rect2.right = rect.right - this.q.getCompoundPaddingRight();
        rect2.bottom = t(rect, rect2, E);
        return rect2;
    }

    private void v0() {
        if (this.e0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            int w = w();
            if (w != layoutParams.topMargin) {
                layoutParams.topMargin = w;
                this.m.requestLayout();
            }
        }
    }

    private int w() {
        if (!this.P) {
            return 0;
        }
        int i = this.e0;
        if (i == 0) {
            return (int) this.I0.r();
        }
        if (i != 2) {
            return 0;
        }
        return R() ? (int) (this.I0.r() / 2.0f) : Math.max(0, (int) (this.I0.r() - (this.I0.n() / 2.0f)));
    }

    private boolean x() {
        return this.e0 == 2 && y();
    }

    private void x0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.q;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.q;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        ColorStateList colorStateList2 = this.v0;
        if (colorStateList2 != null) {
            this.I0.e0(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.v0;
            this.I0.e0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.F0) : this.F0));
        } else if (d0()) {
            this.I0.e0(this.w.r());
        } else if (this.z && (textView = this.B) != null) {
            this.I0.e0(textView.getTextColors());
        } else if (z3 && (colorStateList = this.w0) != null) {
            this.I0.l0(colorStateList);
        }
        if (z4 || !this.J0 || (isEnabled() && z3)) {
            if (z2 || this.H0) {
                A(z);
                return;
            }
            return;
        }
        if (z2 || !this.H0) {
            G(z);
        }
    }

    private boolean y() {
        return this.g0 > -1 && this.j0 != 0;
    }

    private void y0() {
        EditText editText;
        if (this.G == null || (editText = this.q) == null) {
            return;
        }
        this.G.setGravity(editText.getGravity());
        this.G.setPadding(this.q.getCompoundPaddingLeft(), this.q.getCompoundPaddingTop(), this.q.getCompoundPaddingRight(), this.q.getCompoundPaddingBottom());
    }

    private void z() {
        if (C()) {
            ((h) this.S).G0();
        }
    }

    private void z0() {
        EditText editText = this.q;
        A0(editText == null ? null : editText.getText());
    }

    void C0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.S == null || this.e0 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.q) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.q) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.j0 = this.F0;
        } else if (d0()) {
            if (this.A0 != null) {
                B0(z2, z);
            } else {
                this.j0 = getErrorCurrentTextColors();
            }
        } else if (!this.z || (textView = this.B) == null) {
            if (z2) {
                this.j0 = this.z0;
            } else if (z) {
                this.j0 = this.y0;
            } else {
                this.j0 = this.x0;
            }
        } else if (this.A0 != null) {
            B0(z2, z);
        } else {
            this.j0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            o0();
        }
        this.o.I();
        Z();
        if (this.e0 == 2) {
            int i = this.g0;
            if (z2 && isEnabled()) {
                this.g0 = this.i0;
            } else {
                this.g0 = this.h0;
            }
            if (this.g0 != i) {
                X();
            }
        }
        if (this.e0 == 1) {
            if (!isEnabled()) {
                this.k0 = this.C0;
            } else if (z && !z2) {
                this.k0 = this.E0;
            } else if (z2) {
                this.k0 = this.D0;
            } else {
                this.k0 = this.B0;
            }
        }
        n();
    }

    public boolean N() {
        return this.o.F();
    }

    public boolean O() {
        return this.w.A();
    }

    public boolean P() {
        return this.w.B();
    }

    final boolean Q() {
        return this.H0;
    }

    public boolean T() {
        return this.R;
    }

    public void Z() {
        this.n.m();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.m.addView(view, layoutParams2);
        this.m.setLayoutParams(layoutParams);
        v0();
        setEditText((EditText) view);
    }

    void c0(TextView textView, int i) {
        try {
            v03.o(textView, i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        v03.o(textView, nb2.c);
        textView.setTextColor(i80.c(getContext(), s92.a));
    }

    boolean d0() {
        return this.w.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        AutofillId autofillId;
        EditText editText = this.q;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.r != null) {
            boolean z = this.R;
            this.R = false;
            CharSequence hint = editText.getHint();
            this.q.setHint(this.r);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.q.setHint(hint);
                this.R = z;
            }
        }
        autofillId = getAutofillId();
        viewStructure.setAutofillId(autofillId);
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.m.getChildCount());
        for (int i2 = 0; i2 < this.m.getChildCount(); i2++) {
            View childAt = this.m.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.q) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.N0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.N0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        F(canvas);
        E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        z10 z10Var = this.I0;
        boolean M0 = z10Var != null ? z10Var.M0(drawableState) : false;
        if (this.q != null) {
            w0(isLaidOut() && isEnabled());
        }
        q0();
        C0();
        if (M0) {
            invalidate();
        }
        this.M0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.q;
        return editText != null ? editText.getBaseline() + getPaddingTop() + w() : super.getBaseline();
    }

    yi1 getBoxBackground() {
        int i = this.e0;
        if (i == 1 || i == 2) {
            return this.S;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.k0;
    }

    public int getBoxBackgroundMode() {
        return this.e0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return vc3.m(this) ? this.b0.j().a(this.n0) : this.b0.l().a(this.n0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return vc3.m(this) ? this.b0.l().a(this.n0) : this.b0.j().a(this.n0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return vc3.m(this) ? this.b0.r().a(this.n0) : this.b0.t().a(this.n0);
    }

    public float getBoxCornerRadiusTopStart() {
        return vc3.m(this) ? this.b0.t().a(this.n0) : this.b0.r().a(this.n0);
    }

    public int getBoxStrokeColor() {
        return this.z0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.A0;
    }

    public int getBoxStrokeWidth() {
        return this.h0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.i0;
    }

    public int getCounterMaxLength() {
        return this.y;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.x && this.z && (textView = this.B) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.M;
    }

    public ColorStateList getCounterTextColor() {
        return this.L;
    }

    public ColorStateList getCursorColor() {
        return this.N;
    }

    public ColorStateList getCursorErrorColor() {
        return this.O;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.v0;
    }

    public EditText getEditText() {
        return this.q;
    }

    public CharSequence getEndIconContentDescription() {
        return this.o.l();
    }

    public Drawable getEndIconDrawable() {
        return this.o.n();
    }

    public int getEndIconMinSize() {
        return this.o.o();
    }

    public int getEndIconMode() {
        return this.o.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.o.q();
    }

    CheckableImageButton getEndIconView() {
        return this.o.r();
    }

    public CharSequence getError() {
        if (this.w.A()) {
            return this.w.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.w.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.w.o();
    }

    public int getErrorCurrentTextColors() {
        return this.w.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.o.s();
    }

    public CharSequence getHelperText() {
        if (this.w.B()) {
            return this.w.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.w.u();
    }

    public CharSequence getHint() {
        if (this.P) {
            return this.Q;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.I0.r();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.I0.w();
    }

    public int getHintMaxLines() {
        return this.I0.A();
    }

    public ColorStateList getHintTextColor() {
        return this.w0;
    }

    public f getLengthCounter() {
        return this.A;
    }

    public int getMaxEms() {
        return this.t;
    }

    public int getMaxWidth() {
        return this.v;
    }

    public int getMinEms() {
        return this.s;
    }

    public int getMinWidth() {
        return this.u;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.o.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.o.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.F) {
            return this.E;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.I;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.H;
    }

    public CharSequence getPrefixText() {
        return this.n.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.n.b();
    }

    public TextView getPrefixTextView() {
        return this.n.d();
    }

    public jp2 getShapeAppearanceModel() {
        return this.b0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.n.e();
    }

    public Drawable getStartIconDrawable() {
        return this.n.f();
    }

    public int getStartIconMinSize() {
        return this.n.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.n.h();
    }

    public CharSequence getSuffixText() {
        return this.o.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.o.x();
    }

    public TextView getSuffixTextView() {
        return this.o.z();
    }

    public Typeface getTypeface() {
        return this.o0;
    }

    public void j(g gVar) {
        this.r0.add(gVar);
        if (this.q != null) {
            gVar.a(this);
        }
    }

    void l0(Editable editable) {
        int a2 = this.A.a(editable);
        boolean z = this.z;
        int i = this.y;
        if (i == -1) {
            this.B.setText(String.valueOf(a2));
            this.B.setContentDescription(null);
            this.z = false;
        } else {
            this.z = a2 > i;
            m0(getContext(), this.B, a2, this.y, this.z);
            if (z != this.z) {
                n0();
            }
            this.B.setText(jd.c().j(getContext().getString(gb2.f, Integer.valueOf(a2), Integer.valueOf(this.y))));
        }
        if (this.q == null || z == this.z) {
            return;
        }
        w0(false);
        C0();
        q0();
    }

    void m(float f2) {
        if (this.I0.H() == f2) {
            return;
        }
        if (this.L0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L0 = valueAnimator;
            valueAnimator.setInterpolator(rm1.g(getContext(), m92.f0, q5.b));
            this.L0.setDuration(rm1.f(getContext(), m92.Y, 167));
            this.L0.addUpdateListener(new d());
        }
        this.L0.setFloatValues(this.I0.H(), f2);
        this.L0.start();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.I0.Z(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.o.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.O0 = false;
        boolean u0 = u0();
        boolean p0 = p0();
        if (u0 || p0) {
            this.q.post(new Runnable() { // from class: n03
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputLayout.this.q.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.q;
        if (editText != null) {
            Rect rect = this.l0;
            ue0.a(this, editText, rect);
            i0(rect);
            if (this.P) {
                this.I0.A0(this.q.getTextSize());
                int gravity = this.q.getGravity();
                this.I0.m0((gravity & (-113)) | 48);
                this.I0.z0(gravity);
                this.I0.g0(s(rect));
                this.I0.t0(v(rect));
                this.I0.b0();
                if (!C() || this.H0) {
                    return;
                }
                W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.O0) {
            this.o.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.O0 = true;
        }
        y0();
        this.o.x0();
        if (R()) {
            return;
        }
        j0((this.q.getMeasuredWidth() - this.q.getCompoundPaddingLeft()) - this.q.getCompoundPaddingRight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setError(savedState.o);
        if (savedState.p) {
            post(new c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.c0) {
            float a2 = this.b0.r().a(this.n0);
            float a3 = this.b0.t().a(this.n0);
            jp2 m = jp2.a().D(this.b0.s()).H(this.b0.q()).u(this.b0.k()).y(this.b0.i()).E(a3).I(a2).v(this.b0.l().a(this.n0)).z(this.b0.j().a(this.n0)).m();
            this.c0 = z;
            setShapeAppearanceModel(m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (d0()) {
            savedState.o = getError();
        }
        savedState.p = this.o.E();
        return savedState;
    }

    boolean p0() {
        boolean z;
        if (this.q == null) {
            return false;
        }
        boolean z2 = true;
        if (f0()) {
            int measuredWidth = this.n.getMeasuredWidth() - this.q.getPaddingLeft();
            if (this.p0 == null || this.q0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.p0 = colorDrawable;
                this.q0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.q.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.p0;
            if (drawable != drawable2) {
                this.q.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.p0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.q.getCompoundDrawablesRelative();
                this.q.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.p0 = null;
                z = true;
            }
            z = false;
        }
        if (e0()) {
            int measuredWidth2 = this.o.z().getMeasuredWidth() - this.q.getPaddingRight();
            CheckableImageButton k = this.o.k();
            if (k != null) {
                measuredWidth2 = measuredWidth2 + k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) k.getLayoutParams()).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.q.getCompoundDrawablesRelative();
            Drawable drawable3 = this.s0;
            if (drawable3 != null && this.t0 != measuredWidth2) {
                this.t0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.q.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.s0, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.s0 = colorDrawable2;
                this.t0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.s0;
            if (drawable4 != drawable5) {
                this.u0 = drawable4;
                this.q.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.s0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.q.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.s0) {
                this.q.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.u0, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.s0 = null;
            return z2;
        }
        return z;
    }

    void q0() {
        Drawable background;
        TextView textView;
        EditText editText = this.q;
        if (editText == null || this.e0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.r.a(background)) {
            background = background.mutate();
        }
        if (d0()) {
            background.setColorFilter(androidx.appcompat.widget.g.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.z && (textView = this.B) != null) {
            background.setColorFilter(androidx.appcompat.widget.g.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            rh0.c(background);
            this.q.refreshDrawableState();
        }
    }

    void s0() {
        EditText editText = this.q;
        if (editText == null || this.S == null) {
            return;
        }
        if ((this.V || editText.getBackground() == null) && this.e0 != 0) {
            r0();
            this.V = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.k0 != i) {
            this.k0 = i;
            this.B0 = i;
            this.D0 = i;
            this.E0 = i;
            n();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(i80.c(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.B0 = defaultColor;
        this.k0 = defaultColor;
        this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        n();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.e0) {
            return;
        }
        this.e0 = i;
        if (this.q != null) {
            V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f0 = i;
    }

    public void setBoxCornerFamily(int i) {
        this.b0 = this.b0.w().C(i, this.b0.r()).G(i, this.b0.t()).t(i, this.b0.j()).x(i, this.b0.l()).m();
        n();
    }

    public void setBoxStrokeColor(int i) {
        if (this.z0 != i) {
            this.z0 = i;
            C0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.x0 = colorStateList.getDefaultColor();
            this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.y0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.z0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.z0 != colorStateList.getDefaultColor()) {
            this.z0 = colorStateList.getDefaultColor();
        }
        C0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            C0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.h0 = i;
        C0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.i0 = i;
        C0();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.x != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.B = appCompatTextView;
                appCompatTextView.setId(la2.s0);
                Typeface typeface = this.o0;
                if (typeface != null) {
                    this.B.setTypeface(typeface);
                }
                this.B.setMaxLines(1);
                this.w.e(this.B, 2);
                ((ViewGroup.MarginLayoutParams) this.B.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(y92.h1));
                n0();
                k0();
            } else {
                this.w.C(this.B, 2);
                this.B = null;
            }
            this.x = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.y != i) {
            if (i > 0) {
                this.y = i;
            } else {
                this.y = -1;
            }
            if (this.x) {
                k0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.C != i) {
            this.C = i;
            n0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            n0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.D != i) {
            this.D = i;
            n0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            n0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            o0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (S()) {
                o0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.v0 = colorStateList;
        this.w0 = colorStateList;
        if (this.q != null) {
            w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Y(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.o.N(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.o.O(z);
    }

    public void setEndIconContentDescription(int i) {
        this.o.P(i);
    }

    public void setEndIconDrawable(int i) {
        this.o.R(i);
    }

    public void setEndIconMinSize(int i) {
        this.o.T(i);
    }

    public void setEndIconMode(int i) {
        this.o.U(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.o.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.o.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.o.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.o.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.o.Z(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.o.a0(z);
    }

    public void setError(CharSequence charSequence) {
        if (!this.w.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.w.w();
        } else {
            this.w.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.w.E(i);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.w.F(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.w.G(z);
    }

    public void setErrorIconDrawable(int i) {
        this.o.b0(i);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.o.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.o.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.o.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.o.g0(mode);
    }

    public void setErrorTextAppearance(int i) {
        this.w.H(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.w.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.J0 != z) {
            this.J0 = z;
            w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (P()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!P()) {
                setHelperTextEnabled(true);
            }
            this.w.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.w.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.w.K(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.w.J(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.P) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.K0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.P) {
            this.P = z;
            if (z) {
                CharSequence hint = this.q.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.Q)) {
                        setHint(hint);
                    }
                    this.q.setHint((CharSequence) null);
                }
                this.R = true;
            } else {
                this.R = false;
                if (!TextUtils.isEmpty(this.Q) && TextUtils.isEmpty(this.q.getHint())) {
                    this.q.setHint(this.Q);
                }
                setHintInternal(null);
            }
            if (this.q != null) {
                v0();
            }
        }
    }

    public void setHintMaxLines(int i) {
        this.I0.i0(i);
        this.I0.v0(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        this.I0.j0(i);
        this.w0 = this.I0.p();
        if (this.q != null) {
            w0(false);
            v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.w0 != colorStateList) {
            if (this.v0 == null) {
                this.I0.l0(colorStateList);
            }
            this.w0 = colorStateList;
            if (this.q != null) {
                w0(false);
            }
        }
    }

    public void setLengthCounter(f fVar) {
        this.A = fVar;
    }

    public void setMaxEms(int i) {
        this.t = i;
        EditText editText = this.q;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.v = i;
        EditText editText = this.q;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.s = i;
        EditText editText = this.q;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.u = i;
        EditText editText = this.q;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        this.o.i0(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        this.o.k0(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.o.m0(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.o.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.o.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.G == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.G = appCompatTextView;
            appCompatTextView.setId(la2.v0);
            this.G.setImportantForAccessibility(1);
            this.G.setAccessibilityLiveRegion(1);
            Fade B = B();
            this.J = B;
            B.q0(67L);
            this.K = B();
            setPlaceholderTextAppearance(this.I);
            setPlaceholderTextColor(this.H);
            ab3.j0(this.G, new b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.F) {
                setPlaceholderTextEnabled(true);
            }
            this.E = charSequence;
        }
        z0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.I = i;
        TextView textView = this.G;
        if (textView != null) {
            v03.o(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            TextView textView = this.G;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.n.n(charSequence);
    }

    public void setPrefixTextAppearance(int i) {
        this.n.o(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.n.p(colorStateList);
    }

    public void setShapeAppearanceModel(jp2 jp2Var) {
        yi1 yi1Var = this.S;
        if (yi1Var == null || yi1Var.K() == jp2Var) {
            return;
        }
        this.b0 = jp2Var;
        n();
    }

    public void setStartIconCheckable(boolean z) {
        this.n.q(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        this.n.t(i);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.n.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.n.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.n.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.n.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.n.y(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.n.z(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.o.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i) {
        this.o.q0(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.o.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.q;
        if (editText != null) {
            ab3.j0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.o0) {
            this.o0 = typeface;
            this.I0.R0(typeface);
            this.w.N(typeface);
            TextView textView = this.B;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void w0(boolean z) {
        x0(z, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInputLayout(android.content.Context r20, android.util.AttributeSet r21, int r22) {
        /*
            Method dump skipped, instructions count: 879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.o.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.o.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.o.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.o.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.o.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.n.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.n.s(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements TextWatcher {
        int m;
        final /* synthetic */ EditText n;

        a(EditText editText) {
            this.n = editText;
            this.m = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.w0(!r0.N0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.x) {
                textInputLayout.l0(editable);
            }
            if (TextInputLayout.this.F) {
                TextInputLayout.this.A0(editable);
            }
            int lineCount = this.n.getLineCount();
            int i = this.m;
            if (lineCount != i) {
                if (lineCount < i) {
                    int minimumHeight = this.n.getMinimumHeight();
                    int i2 = TextInputLayout.this.G0;
                    if (minimumHeight != i2) {
                        this.n.setMinimumHeight(i2);
                    }
                }
                this.m = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
