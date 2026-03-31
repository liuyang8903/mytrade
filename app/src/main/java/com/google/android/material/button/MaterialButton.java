package com.google.android.material.button;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.button.MaterialButton;
import defpackage.a7;
import defpackage.hr0;
import defpackage.jp2;
import defpackage.js2;
import defpackage.ks2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.mp2;
import defpackage.rh0;
import defpackage.rm1;
import defpackage.rt2;
import defpackage.st2;
import defpackage.yi1;
import defpackage.zi1;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, mp2 {
    private static final int[] R = {R.attr.state_checkable};
    private static final int[] S = {R.attr.state_checked};
    private static final int T = lb2.D;
    private static final int U = m92.Q;
    private static final hr0 V = new a("widthIncrease");
    private boolean A;
    private boolean B;
    private int C;
    private int D;
    private float E;
    private int F;
    private int G;
    private LinearLayout.LayoutParams H;
    private boolean I;
    private int J;
    private boolean K;
    int L;
    st2 M;
    int N;
    private float O;
    private float P;
    private js2 Q;
    private final com.google.android.material.button.a p;
    private final LinkedHashSet q;
    private c r;
    private PorterDuff.Mode s;
    private ColorStateList t;
    private Drawable u;
    private String v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean o;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.o = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends hr0 {
        a(String str) {
            super(str);
        }

        @Override // defpackage.hr0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }

        @Override // defpackage.hr0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(MaterialButton materialButton, float f) {
            materialButton.setDisplayedWidthIncrease(f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a(MaterialButton materialButton, boolean z);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface c {
        void a(MaterialButton materialButton, boolean z);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.G);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.J = materialButton.getOpticalCenterShift();
        materialButton.t();
        materialButton.invalidate();
    }

    public static /* synthetic */ void b(MaterialButton materialButton, float f) {
        int i = (int) (f * 0.11f);
        if (materialButton.J != i) {
            materialButton.J = i;
            materialButton.t();
            materialButton.invalidate();
        }
    }

    private ks2 f() {
        return rm1.h(getContext(), m92.j0, lb2.b);
    }

    private void g() {
        js2 js2Var = new js2(this, V);
        this.Q = js2Var;
        js2Var.s(f());
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.O;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        yi1 g;
        if (this.I && this.K && (g = this.p.g()) != null) {
            return (int) (g.B() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f);
    }

    private boolean i() {
        int i = this.C;
        return i == 3 || i == 4;
    }

    private boolean j() {
        int i = this.C;
        return i == 1 || i == 2;
    }

    private boolean k() {
        int i = this.C;
        return i == 16 || i == 32;
    }

    private boolean l() {
        return (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getOrientation() == 0;
    }

    private boolean m() {
        return getLayoutDirection() == 1;
    }

    private boolean n() {
        com.google.android.material.button.a aVar = this.p;
        return (aVar == null || aVar.q()) ? false : true;
    }

    private void o(boolean z) {
        if (this.M == null) {
            return;
        }
        if (this.Q == null) {
            g();
        }
        if (this.K) {
            this.Q.o(Math.min(this.N, this.M.e(getDrawableState()).a.a(getWidth())));
            if (z) {
                this.Q.t();
            }
        }
    }

    private void q() {
        if (j()) {
            setCompoundDrawablesRelative(this.u, null, null, null);
        } else if (i()) {
            setCompoundDrawablesRelative(null, null, this.u, null);
        } else if (k()) {
            setCompoundDrawablesRelative(null, this.u, null, null);
        }
    }

    private void r(boolean z) {
        Drawable drawable = this.u;
        if (drawable != null) {
            Drawable mutate = rh0.r(drawable).mutate();
            this.u = mutate;
            mutate.setTintList(this.t);
            PorterDuff.Mode mode = this.s;
            if (mode != null) {
                this.u.setTintMode(mode);
            }
            int i = this.w;
            if (i == 0) {
                i = this.u.getIntrinsicWidth();
            }
            int i2 = this.w;
            if (i2 == 0) {
                i2 = this.u.getIntrinsicHeight();
            }
            Drawable drawable2 = this.u;
            int i3 = this.x;
            int i4 = this.y;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.u.setVisible(true, z);
        }
        if (z) {
            q();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!j() || drawable3 == this.u) && ((!i() || drawable5 == this.u) && (!k() || drawable4 == this.u))) {
            return;
        }
        q();
    }

    private void s(int i, int i2) {
        if (this.u == null || getLayout() == null) {
            return;
        }
        if (!j() && !i()) {
            if (k()) {
                this.x = 0;
                if (this.C == 16) {
                    this.y = 0;
                    r(false);
                    return;
                }
                int i3 = this.w;
                if (i3 == 0) {
                    i3 = this.u.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - i3) - this.z) - getPaddingBottom()) / 2);
                if (this.y != max) {
                    this.y = max;
                    r(false);
                    return;
                }
                return;
            }
            return;
        }
        this.y = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.C;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.x = 0;
            r(false);
            return;
        }
        int i5 = this.w;
        if (i5 == 0) {
            i5 = this.u.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - getPaddingEnd()) - i5) - this.z) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m() != (this.C == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.x != textLayoutWidth) {
            this.x = textLayoutWidth;
            r(false);
        }
    }

    private void setCheckedInternal(boolean z) {
        if (!h() || this.A == z) {
            return;
        }
        this.A = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).w(this, this.A);
        }
        if (this.B) {
            return;
        }
        this.B = true;
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(this, this.A);
        }
        this.B = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        if (this.O != f) {
            this.O = f;
            t();
            invalidate();
            if (getParent() instanceof MaterialButtonGroup) {
                ((MaterialButtonGroup) getParent()).k(this, (int) this.O);
            }
        }
    }

    private void t() {
        int i = (int) (this.O - this.P);
        int i2 = (i / 2) + this.J;
        getLayoutParams().width = (int) (this.E + i);
        setPaddingRelative(this.F + i2, getPaddingTop(), (this.G + i) - i2, getPaddingBottom());
    }

    public void e(b bVar) {
        this.q.add(bVar);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.v)) {
            return (h() ? CompoundButton.class : Button.class).getName();
        }
        return this.v;
    }

    int getAllowedWidthDecrease() {
        return this.L;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (n()) {
            return this.p.b();
        }
        return 0;
    }

    public ks2 getCornerSpringForce() {
        return this.p.c();
    }

    public Drawable getIcon() {
        return this.u;
    }

    public int getIconGravity() {
        return this.C;
    }

    public int getIconPadding() {
        return this.z;
    }

    public int getIconSize() {
        return this.w;
    }

    public ColorStateList getIconTint() {
        return this.t;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.s;
    }

    public int getInsetBottom() {
        return this.p.d();
    }

    public int getInsetTop() {
        return this.p.e();
    }

    public ColorStateList getRippleColor() {
        if (n()) {
            return this.p.i();
        }
        return null;
    }

    public jp2 getShapeAppearanceModel() {
        if (n()) {
            return this.p.j();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public rt2 getStateListShapeAppearanceModel() {
        if (n()) {
            return this.p.k();
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (n()) {
            return this.p.l();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (n()) {
            return this.p.m();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return n() ? this.p.n() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return n() ? this.p.o() : super.getSupportBackgroundTintMode();
    }

    public boolean h() {
        com.google.android.material.button.a aVar = this.p;
        return aVar != null && aVar.r();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.A;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (n()) {
            zi1.f(this, this.p.g());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (h()) {
            View.mergeDrawableStates(onCreateDrawableState, R);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, S);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(h());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        s(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.D != i6) {
            this.D = i6;
            this.E = -1.0f;
        }
        if (this.E == -1.0f) {
            this.E = getMeasuredWidth();
            if (this.H == null && (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getButtonSizeChange() != null) {
                this.H = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.H);
                layoutParams.width = (int) this.E;
                setLayoutParams(layoutParams);
            }
        }
        if (this.L == -1) {
            if (this.u == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int i7 = this.w;
                if (i7 == 0) {
                    i7 = this.u.getIntrinsicWidth();
                }
                i5 = iconPadding + i7;
            }
            this.L = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.F == -1) {
            this.F = getPaddingStart();
        }
        if (this.G == -1) {
            this.G = getPaddingEnd();
        }
        this.K = l();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setChecked(savedState.o);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o = this.A;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        s(getMeasuredWidth(), getMeasuredHeight());
    }

    void p() {
        LinearLayout.LayoutParams layoutParams = this.H;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.H = null;
            this.E = -1.0f;
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled() && this.p.s()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.u != null) {
            if (this.u.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.v = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (n()) {
            this.p.u(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!n()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.p.v();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? a7.b(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (n()) {
            this.p.w(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    public void setCornerRadius(int i) {
        if (n()) {
            this.p.x(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (n()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(ks2 ks2Var) {
        this.p.z(ks2Var);
    }

    void setDisplayedWidthDecrease(int i) {
        this.P = Math.min(i, this.L);
        t();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (n()) {
            this.p.g().h0(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.u != drawable) {
            this.u = drawable;
            r(true);
            s(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.C != i) {
            this.C = i;
            s(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.z != i) {
            this.z = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? a7.b(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.w != i) {
            this.w = i;
            r(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            r(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.s != mode) {
            this.s = mode;
            r(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(a7.a(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.p.A(i);
    }

    public void setInsetTop(int i) {
        this.p.B(i);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(c cVar) {
        this.r = cVar;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.I != z) {
            this.I = z;
            if (z) {
                this.p.y(new yi1.d() { // from class: hi1
                    @Override // yi1.d
                    public final void a(float f) {
                        MaterialButton.b(MaterialButton.this, f);
                    }
                });
            } else {
                this.p.y(null);
            }
            post(new Runnable() { // from class: ii1
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.a(MaterialButton.this);
                }
            });
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        c cVar = this.r;
        if (cVar != null) {
            cVar.a(this, z);
        }
        super.setPressed(z);
        o(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (n()) {
            this.p.C(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (n()) {
            setRippleColor(a7.a(getContext(), i));
        }
    }

    @Override // defpackage.mp2
    public void setShapeAppearanceModel(jp2 jp2Var) {
        if (!n()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.p.D(jp2Var);
    }

    void setShouldDrawSurfaceColorStroke(boolean z) {
        if (n()) {
            this.p.E(z);
        }
    }

    void setSizeChange(st2 st2Var) {
        if (this.M != st2Var) {
            this.M = st2Var;
            o(true);
        }
    }

    public void setStateListShapeAppearanceModel(rt2 rt2Var) {
        if (!n()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        if (this.p.c() == null && rt2Var.f()) {
            this.p.z(f());
        }
        this.p.F(rt2Var);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (n()) {
            this.p.G(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (n()) {
            setStrokeColor(a7.a(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (n()) {
            this.p.H(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (n()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (n()) {
            this.p.I(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (n()) {
            this.p.J(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        s(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.p.K(z);
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.E = -1.0f;
        super.setWidth(i);
    }

    void setWidthChangeMax(int i) {
        if (this.N != i) {
            this.N = i;
            o(true);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.A);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButton(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.button.MaterialButton.T
            int r0 = com.google.android.material.button.MaterialButton.U
            int[] r0 = new int[]{r0}
            android.content.Context r8 = defpackage.ej1.e(r8, r9, r10, r4, r0)
            r7.<init>(r8, r9, r10)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.q = r8
            r8 = 0
            r7.A = r8
            r7.B = r8
            r6 = -1
            r7.D = r6
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7.E = r0
            r7.F = r6
            r7.G = r6
            r7.L = r6
            android.content.Context r0 = r7.getContext()
            int[] r2 = defpackage.tb2.x4
            int[] r5 = new int[r8]
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = defpackage.z03.i(r0, r1, r2, r3, r4, r5)
            int r10 = defpackage.tb2.L4
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r7.z = r10
            int r10 = defpackage.tb2.O4
            int r10 = r9.getInt(r10, r6)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r10 = defpackage.vc3.n(r10, r2)
            r7.s = r10
            android.content.Context r10 = r7.getContext()
            int r2 = defpackage.tb2.N4
            android.content.res.ColorStateList r10 = defpackage.xi1.a(r10, r9, r2)
            r7.t = r10
            android.content.Context r10 = r7.getContext()
            int r2 = defpackage.tb2.J4
            android.graphics.drawable.Drawable r10 = defpackage.xi1.e(r10, r9, r2)
            r7.u = r10
            int r10 = defpackage.tb2.K4
            r2 = 1
            int r10 = r9.getInteger(r10, r2)
            r7.C = r10
            int r10 = defpackage.tb2.M4
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r7.w = r10
            int r10 = defpackage.tb2.R4
            rt2 r10 = defpackage.rt2.b(r0, r9, r10)
            if (r10 == 0) goto L82
            jp2 r0 = r10.c(r2)
            goto L8a
        L82:
            jp2$b r0 = defpackage.jp2.e(r0, r1, r3, r4)
            jp2 r0 = r0.m()
        L8a:
            int r1 = defpackage.tb2.P4
            boolean r1 = r9.getBoolean(r1, r8)
            com.google.android.material.button.a r3 = new com.google.android.material.button.a
            r3.<init>(r7, r0)
            r7.p = r3
            r3.t(r9)
            int r0 = defpackage.tb2.z4
            boolean r0 = r9.getBoolean(r0, r8)
            r7.setCheckedInternal(r0)
            if (r10 == 0) goto Laf
            ks2 r0 = r7.f()
            r3.z(r0)
            r3.F(r10)
        Laf:
            r7.setOpticalCenterEnabled(r1)
            r9.recycle()
            int r9 = r7.z
            r7.setCompoundDrawablePadding(r9)
            android.graphics.drawable.Drawable r9 = r7.u
            if (r9 == 0) goto Lbf
            r8 = r2
        Lbf:
            r7.r(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
