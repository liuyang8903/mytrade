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
import defpackage.a10;
import defpackage.a7;
import defpackage.az2;
import defpackage.b0;
import defpackage.b12;
import defpackage.b22;
import defpackage.bd;
import defpackage.c02;
import defpackage.c70;
import defpackage.gd1;
import defpackage.he2;
import defpackage.i02;
import defpackage.ix2;
import defpackage.j1;
import defpackage.jc1;
import defpackage.lf0;
import defpackage.md1;
import defpackage.nd1;
import defpackage.o02;
import defpackage.p5;
import defpackage.qg1;
import defpackage.so2;
import defpackage.uc0;
import defpackage.w12;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int O0 = b22.s;
    private static final int[][] P0 = {new int[]{R.attr.state_pressed}, new int[0]};
    private TextView A;
    private int A0;
    private int B;
    private int B0;
    private int C;
    private int C0;
    private CharSequence D;
    private int D0;
    private boolean E;
    private int E0;
    private TextView F;
    int F0;
    private ColorStateList G;
    private boolean G0;
    private int H;
    final a10 H0;
    private Fade I;
    private boolean I0;
    private Fade J;
    private boolean J0;
    private ColorStateList K;
    private ValueAnimator K0;
    private ColorStateList L;
    private boolean L0;
    private ColorStateList M;
    private boolean M0;
    private ColorStateList N;
    private boolean N0;
    private boolean O;
    private CharSequence P;
    private boolean Q;
    private nd1 R;
    private nd1 S;
    private StateListDrawable T;
    private boolean U;
    private nd1 V;
    private nd1 W;
    private he2 a0;
    private boolean b0;
    private final int c0;
    private int d0;
    private int e0;
    private int f0;
    private int g0;
    private int h0;
    private int i0;
    private int j0;
    private final Rect k0;
    private final Rect l0;
    private final FrameLayout m;
    private final RectF m0;
    private final y n;
    private Typeface n0;
    private final r o;
    private Drawable o0;
    EditText p;
    private int p0;
    private CharSequence q;
    private final LinkedHashSet q0;
    private int r;
    private Drawable r0;
    private int s;
    private int s0;
    private int t;
    private Drawable t0;
    private int u;
    private ColorStateList u0;
    private final u v;
    private ColorStateList v0;
    boolean w;
    private int w0;
    private int x;
    private int x0;
    private boolean y;
    private int y0;
    private e z;
    private ColorStateList z0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        CharSequence o;
        boolean p;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.o.h();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.H0.y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class d extends b0 {
        private final TextInputLayout d;

        public d(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            EditText editText = this.d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.d.getHint();
            CharSequence error = this.d.getError();
            CharSequence placeholderText = this.d.getPlaceholderText();
            int counterMaxLength = this.d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.d.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(text);
            boolean isEmpty2 = TextUtils.isEmpty(hint);
            boolean P = this.d.P();
            boolean isEmpty3 = TextUtils.isEmpty(error);
            boolean z = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String charSequence = !isEmpty2 ? hint.toString() : "";
            this.d.n.A(j1Var);
            if (!isEmpty) {
                j1Var.R0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                j1Var.R0(charSequence);
                if (!P && placeholderText != null) {
                    j1Var.R0(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                j1Var.R0(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    j1Var.z0(charSequence);
                } else {
                    if (!isEmpty) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    j1Var.R0(charSequence);
                }
                j1Var.N0(isEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            j1Var.C0(counterMaxLength);
            if (z) {
                if (isEmpty3) {
                    error = counterOverflowDescription;
                }
                j1Var.v0(error);
            }
            View t = this.d.v.t();
            if (t != null) {
                j1Var.A0(t);
            }
            this.d.o.m().o(view, j1Var);
        }

        @Override // defpackage.b0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.d.o.m().p(view, accessibilityEvent);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface e {
        int a(Editable editable);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.D0);
    }

    private Fade A() {
        Fade fade = new Fade();
        fade.f0(qg1.f(getContext(), c02.a0, 87));
        fade.h0(qg1.g(getContext(), c02.g0, p5.a));
        return fade;
    }

    private boolean B() {
        return this.O && !TextUtils.isEmpty(this.P) && (this.R instanceof h);
    }

    private void C() {
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void D(Canvas canvas) {
        nd1 nd1Var;
        if (this.W == null || (nd1Var = this.V) == null) {
            return;
        }
        nd1Var.draw(canvas);
        if (this.p.isFocused()) {
            Rect bounds = this.W.getBounds();
            Rect bounds2 = this.V.getBounds();
            float F = this.H0.F();
            int centerX = bounds2.centerX();
            bounds.left = p5.c(centerX, bounds2.left, F);
            bounds.right = p5.c(centerX, bounds2.right, F);
            this.W.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.O) {
            this.H0.l(canvas);
        }
    }

    private void F(boolean z) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z && this.J0) {
            l(0.0f);
        } else {
            this.H0.y0(0.0f);
        }
        if (B() && ((h) this.R).t0()) {
            y();
        }
        this.G0 = true;
        L();
        this.n.l(true);
        this.o.H(true);
    }

    private nd1 G(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(o02.M0);
        float f2 = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.p;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(o02.G);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(o02.C0);
        he2 m = he2.a().E(f2).I(f2).v(dimensionPixelOffset).z(dimensionPixelOffset).m();
        EditText editText2 = this.p;
        nd1 m2 = nd1.m(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        m2.setShapeAppearanceModel(m);
        m2.d0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return m2;
    }

    private static Drawable H(nd1 nd1Var, int i, int i2, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{gd1.k(i2, i, 0.1f), i}), nd1Var, nd1Var);
    }

    private int I(int i, boolean z) {
        return i + ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.p.getCompoundPaddingLeft() : this.o.y() : this.n.c());
    }

    private int J(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.p.getCompoundPaddingRight() : this.n.c() : this.o.y());
    }

    private static Drawable K(Context context, nd1 nd1Var, int i, int[][] iArr) {
        int c2 = gd1.c(context, c02.w, "TextInputLayout");
        nd1 nd1Var2 = new nd1(nd1Var.E());
        int k = gd1.k(i, c2, 0.1f);
        nd1Var2.b0(new ColorStateList(iArr, new int[]{k, 0}));
        nd1Var2.setTint(c2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{k, c2});
        nd1 nd1Var3 = new nd1(nd1Var.E());
        nd1Var3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, nd1Var2, nd1Var3), nd1Var});
    }

    private void L() {
        TextView textView = this.F;
        if (textView == null || !this.E) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.w.a(this.m, this.J);
        this.F.setVisibility(4);
    }

    private boolean Q() {
        if (b0()) {
            return true;
        }
        return this.A != null && this.y;
    }

    private boolean S() {
        return this.d0 == 1 && this.p.getMinLines() <= 1;
    }

    private void T() {
        p();
        p0();
        y0();
        f0();
        k();
        if (this.d0 != 0) {
            r0();
        }
        Z();
    }

    private void U() {
        if (B()) {
            RectF rectF = this.m0;
            this.H0.o(rectF, this.p.getWidth(), this.p.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f0);
            ((h) this.R).w0(rectF);
        }
    }

    private void V() {
        if (!B() || this.G0) {
            return;
        }
        y();
        U();
    }

    private static void W(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                W((ViewGroup) childAt, z);
            }
        }
    }

    private void Y() {
        TextView textView = this.F;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        EditText editText = this.p;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i = this.d0;
                if (i == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean c0() {
        return (this.o.G() || ((this.o.A() && M()) || this.o.w() != null)) && this.o.getMeasuredWidth() > 0;
    }

    private boolean d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.n.getMeasuredWidth() > 0;
    }

    private void e0() {
        if (this.F == null || !this.E || TextUtils.isEmpty(this.D)) {
            return;
        }
        this.F.setText(this.D);
        androidx.transition.w.a(this.m, this.I);
        this.F.setVisibility(0);
        this.F.bringToFront();
        announceForAccessibility(this.D);
    }

    private void f0() {
        if (this.d0 == 1) {
            if (md1.k(getContext())) {
                this.e0 = getResources().getDimensionPixelSize(o02.Z);
            } else if (md1.j(getContext())) {
                this.e0 = getResources().getDimensionPixelSize(o02.Y);
            }
        }
    }

    private void g0(Rect rect) {
        nd1 nd1Var = this.V;
        if (nd1Var != null) {
            int i = rect.bottom;
            nd1Var.setBounds(rect.left, i - this.g0, rect.right, i);
        }
        nd1 nd1Var2 = this.W;
        if (nd1Var2 != null) {
            int i2 = rect.bottom;
            nd1Var2.setBounds(rect.left, i2 - this.h0, rect.right, i2);
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.p;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.R;
        }
        int d2 = gd1.d(this.p, c02.p);
        int i = this.d0;
        if (i == 2) {
            return K(getContext(), this.R, d2, P0);
        }
        if (i == 1) {
            return H(this.R, this.j0, d2, P0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.T == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.T = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.T.addState(new int[0], G(false));
        }
        return this.T;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.S == null) {
            this.S = G(true);
        }
        return this.S;
    }

    private void h0() {
        if (this.A != null) {
            EditText editText = this.p;
            i0(editText == null ? null : editText.getText());
        }
    }

    private void j() {
        TextView textView = this.F;
        if (textView != null) {
            this.m.addView(textView);
            this.F.setVisibility(0);
        }
    }

    private static void j0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? w12.f : w12.e, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void k() {
        if (this.p == null || this.d0 != 1) {
            return;
        }
        if (md1.k(getContext())) {
            EditText editText = this.p;
            ix2.F0(editText, ix2.H(editText), getResources().getDimensionPixelSize(o02.X), ix2.G(this.p), getResources().getDimensionPixelSize(o02.W));
        } else if (md1.j(getContext())) {
            EditText editText2 = this.p;
            ix2.F0(editText2, ix2.H(editText2), getResources().getDimensionPixelSize(o02.V), ix2.G(this.p), getResources().getDimensionPixelSize(o02.U));
        }
    }

    private void k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.A;
        if (textView != null) {
            a0(textView, this.y ? this.B : this.C);
            if (!this.y && (colorStateList2 = this.K) != null) {
                this.A.setTextColor(colorStateList2);
            }
            if (!this.y || (colorStateList = this.L) == null) {
                return;
            }
            this.A.setTextColor(colorStateList);
        }
    }

    private void l0() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.M;
        if (colorStateList2 == null) {
            colorStateList2 = gd1.h(getContext(), c02.o);
        }
        EditText editText = this.p;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.p.getTextCursorDrawable();
            Drawable mutate = lf0.r(textCursorDrawable2).mutate();
            if (Q() && (colorStateList = this.N) != null) {
                colorStateList2 = colorStateList;
            }
            lf0.o(mutate, colorStateList2);
        }
    }

    private void m() {
        nd1 nd1Var = this.R;
        if (nd1Var == null) {
            return;
        }
        he2 E = nd1Var.E();
        he2 he2Var = this.a0;
        if (E != he2Var) {
            this.R.setShapeAppearanceModel(he2Var);
        }
        if (w()) {
            this.R.j0(this.f0, this.i0);
        }
        int q = q();
        this.j0 = q;
        this.R.b0(ColorStateList.valueOf(q));
        n();
        p0();
    }

    private void n() {
        if (this.V == null || this.W == null) {
            return;
        }
        if (x()) {
            this.V.b0(this.p.isFocused() ? ColorStateList.valueOf(this.w0) : ColorStateList.valueOf(this.i0));
            this.W.b0(ColorStateList.valueOf(this.i0));
        }
        invalidate();
    }

    private void o(RectF rectF) {
        float f2 = rectF.left;
        int i = this.c0;
        rectF.left = f2 - i;
        rectF.right += i;
    }

    private void o0() {
        ix2.u0(this.p, getEditTextBoxBackground());
    }

    private void p() {
        int i = this.d0;
        if (i == 0) {
            this.R = null;
            this.V = null;
            this.W = null;
            return;
        }
        if (i == 1) {
            this.R = new nd1(this.a0);
            this.V = new nd1();
            this.W = new nd1();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.d0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.O || (this.R instanceof h)) {
                this.R = new nd1(this.a0);
            } else {
                this.R = h.r0(this.a0);
            }
            this.V = null;
            this.W = null;
        }
    }

    private int q() {
        return this.d0 == 1 ? gd1.j(gd1.e(this, c02.w, 0), this.j0) : this.j0;
    }

    private boolean q0() {
        int max;
        if (this.p == null || this.p.getMeasuredHeight() >= (max = Math.max(this.o.getMeasuredHeight(), this.n.getMeasuredHeight()))) {
            return false;
        }
        this.p.setMinimumHeight(max);
        return true;
    }

    private Rect r(Rect rect) {
        if (this.p == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.l0;
        boolean o = az2.o(this);
        rect2.bottom = rect.bottom;
        int i = this.d0;
        if (i == 1) {
            rect2.left = I(rect.left, o);
            rect2.top = rect.top + this.e0;
            rect2.right = J(rect.right, o);
            return rect2;
        }
        if (i != 2) {
            rect2.left = I(rect.left, o);
            rect2.top = getPaddingTop();
            rect2.right = J(rect.right, o);
            return rect2;
        }
        rect2.left = rect.left + this.p.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.p.getPaddingRight();
        return rect2;
    }

    private void r0() {
        if (this.d0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            int v = v();
            if (v != layoutParams.topMargin) {
                layoutParams.topMargin = v;
                this.m.requestLayout();
            }
        }
    }

    private int s(Rect rect, Rect rect2, float f2) {
        return S() ? (int) (rect2.top + f2) : rect.bottom - this.p.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.p != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.p = editText;
        int i = this.r;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.t);
        }
        int i2 = this.s;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.u);
        }
        this.U = false;
        T();
        setTextInputAccessibilityDelegate(new d(this));
        this.H0.N0(this.p.getTypeface());
        this.H0.v0(this.p.getTextSize());
        int i3 = Build.VERSION.SDK_INT;
        this.H0.q0(this.p.getLetterSpacing());
        int gravity = this.p.getGravity();
        this.H0.j0((gravity & (-113)) | 48);
        this.H0.u0(gravity);
        this.F0 = ix2.D(editText);
        this.p.addTextChangedListener(new a(editText));
        if (this.u0 == null) {
            this.u0 = this.p.getHintTextColors();
        }
        if (this.O) {
            if (TextUtils.isEmpty(this.P)) {
                CharSequence hint = this.p.getHint();
                this.q = hint;
                setHint(hint);
                this.p.setHint((CharSequence) null);
            }
            this.Q = true;
        }
        if (i3 >= 29) {
            l0();
        }
        if (this.A != null) {
            i0(this.p.getText());
        }
        n0();
        this.v.f();
        this.n.bringToFront();
        this.o.bringToFront();
        C();
        this.o.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.P)) {
            return;
        }
        this.P = charSequence;
        this.H0.K0(charSequence);
        if (this.G0) {
            return;
        }
        U();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.E == z) {
            return;
        }
        if (z) {
            j();
        } else {
            Y();
            this.F = null;
        }
        this.E = z;
    }

    private int t(Rect rect, float f2) {
        return S() ? (int) (rect.centerY() - (f2 / 2.0f)) : rect.top + this.p.getCompoundPaddingTop();
    }

    private void t0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.p;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.p;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        ColorStateList colorStateList2 = this.u0;
        if (colorStateList2 != null) {
            this.H0.d0(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.u0;
            this.H0.d0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.E0) : this.E0));
        } else if (b0()) {
            this.H0.d0(this.v.r());
        } else if (this.y && (textView = this.A) != null) {
            this.H0.d0(textView.getTextColors());
        } else if (z3 && (colorStateList = this.v0) != null) {
            this.H0.i0(colorStateList);
        }
        if (z4 || !this.I0 || (isEnabled() && z3)) {
            if (z2 || this.G0) {
                z(z);
                return;
            }
            return;
        }
        if (z2 || !this.G0) {
            F(z);
        }
    }

    private Rect u(Rect rect) {
        if (this.p == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.l0;
        float C = this.H0.C();
        rect2.left = rect.left + this.p.getCompoundPaddingLeft();
        rect2.top = t(rect, C);
        rect2.right = rect.right - this.p.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, C);
        return rect2;
    }

    private void u0() {
        EditText editText;
        if (this.F == null || (editText = this.p) == null) {
            return;
        }
        this.F.setGravity(editText.getGravity());
        this.F.setPadding(this.p.getCompoundPaddingLeft(), this.p.getCompoundPaddingTop(), this.p.getCompoundPaddingRight(), this.p.getCompoundPaddingBottom());
    }

    private int v() {
        float r;
        if (!this.O) {
            return 0;
        }
        int i = this.d0;
        if (i == 0) {
            r = this.H0.r();
        } else {
            if (i != 2) {
                return 0;
            }
            r = this.H0.r() / 2.0f;
        }
        return (int) r;
    }

    private void v0() {
        EditText editText = this.p;
        w0(editText == null ? null : editText.getText());
    }

    private boolean w() {
        return this.d0 == 2 && x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(Editable editable) {
        if (this.z.a(editable) != 0 || this.G0) {
            L();
        } else {
            e0();
        }
    }

    private boolean x() {
        return this.f0 > -1 && this.i0 != 0;
    }

    private void x0(boolean z, boolean z2) {
        int defaultColor = this.z0.getDefaultColor();
        int colorForState = this.z0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.z0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.i0 = colorForState2;
        } else if (z2) {
            this.i0 = colorForState;
        } else {
            this.i0 = defaultColor;
        }
    }

    private void y() {
        if (B()) {
            ((h) this.R).u0();
        }
    }

    private void z(boolean z) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z && this.J0) {
            l(1.0f);
        } else {
            this.H0.y0(1.0f);
        }
        this.G0 = false;
        if (B()) {
            U();
        }
        v0();
        this.n.l(false);
        this.o.H(false);
    }

    public boolean M() {
        return this.o.F();
    }

    public boolean N() {
        return this.v.A();
    }

    public boolean O() {
        return this.v.B();
    }

    final boolean P() {
        return this.G0;
    }

    public boolean R() {
        return this.Q;
    }

    public void X() {
        this.n.m();
    }

    void a0(TextView textView, int i) {
        try {
            so2.r(textView, i);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
            so2.r(textView, b22.d);
            textView.setTextColor(c70.c(getContext(), i02.b));
        }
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
        r0();
        setEditText((EditText) view);
    }

    boolean b0() {
        return this.v.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        AutofillId autofillId;
        ViewStructure newChild;
        EditText editText = this.p;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.q != null) {
            boolean z = this.Q;
            this.Q = false;
            CharSequence hint = editText.getHint();
            this.p.setHint(this.q);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.p.setHint(hint);
                this.Q = z;
            }
        }
        autofillId = getAutofillId();
        viewStructure.setAutofillId(autofillId);
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.m.getChildCount());
        for (int i2 = 0; i2 < this.m.getChildCount(); i2++) {
            View childAt = this.m.getChildAt(i2);
            newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.p) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.M0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.L0) {
            return;
        }
        this.L0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        a10 a10Var = this.H0;
        boolean I0 = a10Var != null ? a10Var.I0(drawableState) : false;
        if (this.p != null) {
            s0(ix2.V(this) && isEnabled());
        }
        n0();
        y0();
        if (I0) {
            invalidate();
        }
        this.L0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.p;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    nd1 getBoxBackground() {
        int i = this.d0;
        if (i == 1 || i == 2) {
            return this.R;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.j0;
    }

    public int getBoxBackgroundMode() {
        return this.d0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.e0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return az2.o(this) ? this.a0.j().a(this.m0) : this.a0.l().a(this.m0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return az2.o(this) ? this.a0.l().a(this.m0) : this.a0.j().a(this.m0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return az2.o(this) ? this.a0.r().a(this.m0) : this.a0.t().a(this.m0);
    }

    public float getBoxCornerRadiusTopStart() {
        return az2.o(this) ? this.a0.t().a(this.m0) : this.a0.r().a(this.m0);
    }

    public int getBoxStrokeColor() {
        return this.y0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.z0;
    }

    public int getBoxStrokeWidth() {
        return this.g0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.h0;
    }

    public int getCounterMaxLength() {
        return this.x;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.w && this.y && (textView = this.A) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.L;
    }

    public ColorStateList getCounterTextColor() {
        return this.K;
    }

    public ColorStateList getCursorColor() {
        return this.M;
    }

    public ColorStateList getCursorErrorColor() {
        return this.N;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.u0;
    }

    public EditText getEditText() {
        return this.p;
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
        if (this.v.A()) {
            return this.v.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.v.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.v.o();
    }

    public int getErrorCurrentTextColors() {
        return this.v.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.o.s();
    }

    public CharSequence getHelperText() {
        if (this.v.B()) {
            return this.v.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.v.u();
    }

    public CharSequence getHint() {
        if (this.O) {
            return this.P;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.H0.r();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.H0.w();
    }

    public ColorStateList getHintTextColor() {
        return this.v0;
    }

    public e getLengthCounter() {
        return this.z;
    }

    public int getMaxEms() {
        return this.s;
    }

    public int getMaxWidth() {
        return this.u;
    }

    public int getMinEms() {
        return this.r;
    }

    public int getMinWidth() {
        return this.t;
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
        if (this.E) {
            return this.D;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.H;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.G;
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

    public he2 getShapeAppearanceModel() {
        return this.a0;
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
        return this.n0;
    }

    public void i(f fVar) {
        this.q0.add(fVar);
        if (this.p != null) {
            fVar.a(this);
        }
    }

    void i0(Editable editable) {
        int a2 = this.z.a(editable);
        boolean z = this.y;
        int i = this.x;
        if (i == -1) {
            this.A.setText(String.valueOf(a2));
            this.A.setContentDescription(null);
            this.y = false;
        } else {
            this.y = a2 > i;
            j0(getContext(), this.A, a2, this.x, this.y);
            if (z != this.y) {
                k0();
            }
            this.A.setText(bd.c().j(getContext().getString(w12.g, Integer.valueOf(a2), Integer.valueOf(this.x))));
        }
        if (this.p == null || z == this.y) {
            return;
        }
        s0(false);
        y0();
        n0();
    }

    void l(float f2) {
        if (this.H0.F() == f2) {
            return;
        }
        if (this.K0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.K0 = valueAnimator;
            valueAnimator.setInterpolator(qg1.g(getContext(), c02.f0, p5.b));
            this.K0.setDuration(qg1.f(getContext(), c02.Y, 167));
            this.K0.addUpdateListener(new c());
        }
        this.K0.setFloatValues(this.H0.F(), f2);
        this.K0.start();
    }

    boolean m0() {
        boolean z;
        if (this.p == null) {
            return false;
        }
        boolean z2 = true;
        if (d0()) {
            int measuredWidth = this.n.getMeasuredWidth() - this.p.getPaddingLeft();
            if (this.o0 == null || this.p0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.o0 = colorDrawable;
                this.p0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a2 = so2.a(this.p);
            Drawable drawable = a2[0];
            Drawable drawable2 = this.o0;
            if (drawable != drawable2) {
                so2.l(this.p, drawable2, a2[1], a2[2], a2[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.o0 != null) {
                Drawable[] a3 = so2.a(this.p);
                so2.l(this.p, null, a3[1], a3[2], a3[3]);
                this.o0 = null;
                z = true;
            }
            z = false;
        }
        if (c0()) {
            int measuredWidth2 = this.o.z().getMeasuredWidth() - this.p.getPaddingRight();
            CheckableImageButton k = this.o.k();
            if (k != null) {
                measuredWidth2 = measuredWidth2 + k.getMeasuredWidth() + jc1.b((ViewGroup.MarginLayoutParams) k.getLayoutParams());
            }
            Drawable[] a4 = so2.a(this.p);
            Drawable drawable3 = this.r0;
            if (drawable3 != null && this.s0 != measuredWidth2) {
                this.s0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                so2.l(this.p, a4[0], a4[1], this.r0, a4[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.r0 = colorDrawable2;
                this.s0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = a4[2];
            Drawable drawable5 = this.r0;
            if (drawable4 != drawable5) {
                this.t0 = drawable4;
                so2.l(this.p, a4[0], a4[1], drawable5, a4[3]);
                return true;
            }
        } else if (this.r0 != null) {
            Drawable[] a5 = so2.a(this.p);
            if (a5[2] == this.r0) {
                so2.l(this.p, a5[0], a5[1], this.t0, a5[3]);
            } else {
                z2 = z;
            }
            this.r0 = null;
            return z2;
        }
        return z;
    }

    void n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.p;
        if (editText == null || this.d0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.r.a(background)) {
            background = background.mutate();
        }
        if (b0()) {
            background.setColorFilter(androidx.appcompat.widget.g.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.y && (textView = this.A) != null) {
            background.setColorFilter(androidx.appcompat.widget.g.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            lf0.c(background);
            this.p.refreshDrawableState();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.H0.Y(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.o.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.N0 = false;
        boolean q0 = q0();
        boolean m0 = m0();
        if (q0 || m0) {
            this.p.post(new Runnable() { // from class: lo2
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputLayout.this.p.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.p;
        if (editText != null) {
            Rect rect = this.k0;
            uc0.a(this, editText, rect);
            g0(rect);
            if (this.O) {
                this.H0.v0(this.p.getTextSize());
                int gravity = this.p.getGravity();
                this.H0.j0((gravity & (-113)) | 48);
                this.H0.u0(gravity);
                this.H0.f0(r(rect));
                this.H0.p0(u(rect));
                this.H0.a0();
                if (!B() || this.G0) {
                    return;
                }
                U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.N0) {
            this.o.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.N0 = true;
        }
        u0();
        this.o.x0();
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
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.b0) {
            float a2 = this.a0.r().a(this.m0);
            float a3 = this.a0.t().a(this.m0);
            he2 m = he2.a().D(this.a0.s()).H(this.a0.q()).u(this.a0.k()).y(this.a0.i()).E(a3).I(a2).v(this.a0.l().a(this.m0)).z(this.a0.j().a(this.m0)).m();
            this.b0 = z;
            setShapeAppearanceModel(m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (b0()) {
            savedState.o = getError();
        }
        savedState.p = this.o.E();
        return savedState;
    }

    void p0() {
        EditText editText = this.p;
        if (editText == null || this.R == null) {
            return;
        }
        if ((this.U || editText.getBackground() == null) && this.d0 != 0) {
            o0();
            this.U = true;
        }
    }

    void s0(boolean z) {
        t0(z, false);
    }

    public void setBoxBackgroundColor(int i) {
        if (this.j0 != i) {
            this.j0 = i;
            this.A0 = i;
            this.C0 = i;
            this.D0 = i;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(c70.c(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.A0 = defaultColor;
        this.j0 = defaultColor;
        this.B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.C0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.d0) {
            return;
        }
        this.d0 = i;
        if (this.p != null) {
            T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.e0 = i;
    }

    public void setBoxCornerFamily(int i) {
        this.a0 = this.a0.v().C(i, this.a0.r()).G(i, this.a0.t()).t(i, this.a0.j()).x(i, this.a0.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i) {
        if (this.y0 != i) {
            this.y0 = i;
            y0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.w0 = colorStateList.getDefaultColor();
            this.E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.x0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.y0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.y0 != colorStateList.getDefaultColor()) {
            this.y0 = colorStateList.getDefaultColor();
        }
        y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.z0 != colorStateList) {
            this.z0 = colorStateList;
            y0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.g0 = i;
        y0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.h0 = i;
        y0();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.w != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.A = appCompatTextView;
                appCompatTextView.setId(b12.n0);
                Typeface typeface = this.n0;
                if (typeface != null) {
                    this.A.setTypeface(typeface);
                }
                this.A.setMaxLines(1);
                this.v.e(this.A, 2);
                jc1.d((ViewGroup.MarginLayoutParams) this.A.getLayoutParams(), getResources().getDimensionPixelOffset(o02.Z0));
                k0();
                h0();
            } else {
                this.v.C(this.A, 2);
                this.A = null;
            }
            this.w = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.x != i) {
            if (i > 0) {
                this.x = i;
            } else {
                this.x = -1;
            }
            if (this.w) {
                h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.B != i) {
            this.B = i;
            k0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            k0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.C != i) {
            this.C = i;
            k0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            k0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            l0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (Q()) {
                l0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.u0 = colorStateList;
        this.v0 = colorStateList;
        if (this.p != null) {
            s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        W(this, z);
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
        if (!this.v.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.v.w();
        } else {
            this.v.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.v.E(i);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.v.F(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.v.G(z);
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
        this.v.H(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.v.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.I0 != z) {
            this.I0 = z;
            s0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!O()) {
                setHelperTextEnabled(true);
            }
            this.v.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.v.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.v.K(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.v.J(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.O) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.J0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.O) {
            this.O = z;
            if (z) {
                CharSequence hint = this.p.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.P)) {
                        setHint(hint);
                    }
                    this.p.setHint((CharSequence) null);
                }
                this.Q = true;
            } else {
                this.Q = false;
                if (!TextUtils.isEmpty(this.P) && TextUtils.isEmpty(this.p.getHint())) {
                    this.p.setHint(this.P);
                }
                setHintInternal(null);
            }
            if (this.p != null) {
                r0();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.H0.g0(i);
        this.v0 = this.H0.p();
        if (this.p != null) {
            s0(false);
            r0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.v0 != colorStateList) {
            if (this.u0 == null) {
                this.H0.i0(colorStateList);
            }
            this.v0 = colorStateList;
            if (this.p != null) {
                s0(false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.z = eVar;
    }

    public void setMaxEms(int i) {
        this.s = i;
        EditText editText = this.p;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.u = i;
        EditText editText = this.p;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.r = i;
        EditText editText = this.p;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.t = i;
        EditText editText = this.p;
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
        if (this.F == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.F = appCompatTextView;
            appCompatTextView.setId(b12.q0);
            ix2.A0(this.F, 2);
            Fade A = A();
            this.I = A;
            A.l0(67L);
            this.J = A();
            setPlaceholderTextAppearance(this.H);
            setPlaceholderTextColor(this.G);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.E) {
                setPlaceholderTextEnabled(true);
            }
            this.D = charSequence;
        }
        v0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.H = i;
        TextView textView = this.F;
        if (textView != null) {
            so2.r(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            TextView textView = this.F;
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

    public void setShapeAppearanceModel(he2 he2Var) {
        nd1 nd1Var = this.R;
        if (nd1Var == null || nd1Var.E() == he2Var) {
            return;
        }
        this.a0 = he2Var;
        m();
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

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.p;
        if (editText != null) {
            ix2.q0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.n0) {
            this.n0 = typeface;
            this.H0.N0(typeface);
            this.v.N(typeface);
            TextView textView = this.A;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.R == null || this.d0 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.p) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.p) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.i0 = this.E0;
        } else if (b0()) {
            if (this.z0 != null) {
                x0(z2, z);
            } else {
                this.i0 = getErrorCurrentTextColors();
            }
        } else if (!this.y || (textView = this.A) == null) {
            if (z2) {
                this.i0 = this.y0;
            } else if (z) {
                this.i0 = this.x0;
            } else {
                this.i0 = this.w0;
            }
        } else if (this.z0 != null) {
            x0(z2, z);
        } else {
            this.i0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            l0();
        }
        this.o.I();
        X();
        if (this.d0 == 2) {
            int i = this.f0;
            if (z2 && isEnabled()) {
                this.f0 = this.h0;
            } else {
                this.f0 = this.g0;
            }
            if (this.f0 != i) {
                V();
            }
        }
        if (this.d0 == 1) {
            if (!isEnabled()) {
                this.j0 = this.B0;
            } else if (z && !z2) {
                this.j0 = this.D0;
            } else if (z2) {
                this.j0 = this.C0;
            } else {
                this.j0 = this.A0;
            }
        }
        m();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInputLayout(android.content.Context r20, android.util.AttributeSet r21, int r22) {
        /*
            Method dump skipped, instructions count: 858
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements TextWatcher {
        int m;
        final /* synthetic */ EditText n;

        a(EditText editText) {
            this.n = editText;
            this.m = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.s0(!r0.M0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.w) {
                textInputLayout.i0(editable);
            }
            if (TextInputLayout.this.E) {
                TextInputLayout.this.w0(editable);
            }
            int lineCount = this.n.getLineCount();
            int i = this.m;
            if (lineCount != i) {
                if (lineCount < i) {
                    int D = ix2.D(this.n);
                    int i2 = TextInputLayout.this.F0;
                    if (D != i2) {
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
