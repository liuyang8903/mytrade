package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import defpackage.a7;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.mp2;
import defpackage.zi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, mp2 {
    private final b v;
    private boolean w;
    private boolean x;
    private boolean y;
    private static final int[] z = {R.attr.state_checkable};
    private static final int[] A = {R.attr.state_checked};
    private static final int[] B = {m92.t0};
    private static final int C = lb2.E;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.L);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.v.j().getBounds());
        return rectF;
    }

    private void h() {
        if (Build.VERSION.SDK_INT > 26) {
            this.v.i();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.v.k();
    }

    public ColorStateList getCardForegroundColor() {
        return this.v.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.v.m();
    }

    public int getCheckedIconGravity() {
        return this.v.n();
    }

    public int getCheckedIconMargin() {
        return this.v.o();
    }

    public int getCheckedIconSize() {
        return this.v.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.v.q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.v.A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.v.A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.v.A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.v.A().top;
    }

    public float getProgress() {
        return this.v.u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.v.s();
    }

    public ColorStateList getRippleColor() {
        return this.v.v();
    }

    public jp2 getShapeAppearanceModel() {
        return this.v.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.v.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.v.y();
    }

    public int getStrokeWidth() {
        return this.v.z();
    }

    public boolean i() {
        b bVar = this.v;
        return bVar != null && bVar.D();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.x;
    }

    public boolean j() {
        return this.y;
    }

    void k(int i, int i2, int i3, int i4) {
        super.f(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v.d0();
        zi1.f(this, this.v.j());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (i()) {
            View.mergeDrawableStates(onCreateDrawableState, z);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, A);
        }
        if (j()) {
            View.mergeDrawableStates(onCreateDrawableState, B);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(i());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.v.H(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.w) {
            if (!this.v.C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.v.I(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.v.J(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.v.f0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.v.K(colorStateList);
    }

    public void setCheckable(boolean z2) {
        this.v.L(z2);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (this.x != z2) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.v.O(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.v.n() != i) {
            this.v.P(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.v.Q(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.v.Q(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.v.O(a7.b(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.v.R(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.v.R(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.v.S(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z2) {
        super.setClickable(z2);
        b bVar = this.v;
        if (bVar != null) {
            bVar.d0();
        }
    }

    public void setDragged(boolean z2) {
        if (this.y != z2) {
            this.y = z2;
            refreshDrawableState();
            h();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.v.h0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z2) {
        super.setPreventCornerOverlap(z2);
        this.v.h0();
        this.v.e0();
    }

    public void setProgress(float f) {
        this.v.U(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.v.T(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.v.V(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.v.V(a7.a(getContext(), i));
    }

    @Override // defpackage.mp2
    public void setShapeAppearanceModel(jp2 jp2Var) {
        setClipToOutline(jp2Var.v(getBoundsAsRectF()));
        this.v.W(jp2Var);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        this.v.Y(i);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z2) {
        super.setUseCompatPadding(z2);
        this.v.h0();
        this.v.e0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (i() && isEnabled()) {
            this.x = !this.x;
            refreshDrawableState();
            h();
            this.v.N(this.x, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialCardView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.card.MaterialCardView.C
            android.content.Context r7 = defpackage.ej1.d(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            r7 = 0
            r6.x = r7
            r6.y = r7
            r0 = 1
            r6.w = r0
            android.content.Context r0 = r6.getContext()
            int[] r2 = defpackage.tb2.C5
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r7 = defpackage.z03.i(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.b r8 = new com.google.android.material.card.b
            r8.<init>(r6, r1, r3, r4)
            r6.v = r8
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r8.J(r9)
            int r9 = super.getContentPaddingLeft()
            int r0 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r8.Z(r9, r0, r1, r2)
            r8.G(r7)
            r7.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.v.J(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.v.X(colorStateList);
        invalidate();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
