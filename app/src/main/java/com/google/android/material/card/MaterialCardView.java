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
import defpackage.b22;
import defpackage.c02;
import defpackage.he2;
import defpackage.ke2;
import defpackage.od1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, ke2 {
    private final b v;
    private boolean w;
    private boolean x;
    private boolean y;
    private static final int[] z = {R.attr.state_checkable};
    private static final int[] A = {R.attr.state_checked};
    private static final int[] B = {c02.s0};
    private static final int C = b22.B;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.O);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.v.l().getBounds());
        return rectF;
    }

    private void h() {
        if (Build.VERSION.SDK_INT > 26) {
            this.v.k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.v.m();
    }

    public ColorStateList getCardForegroundColor() {
        return this.v.n();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.v.o();
    }

    public int getCheckedIconGravity() {
        return this.v.p();
    }

    public int getCheckedIconMargin() {
        return this.v.q();
    }

    public int getCheckedIconSize() {
        return this.v.r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.v.s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.v.C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.v.C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.v.C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.v.C().top;
    }

    public float getProgress() {
        return this.v.w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.v.u();
    }

    public ColorStateList getRippleColor() {
        return this.v.x();
    }

    public he2 getShapeAppearanceModel() {
        return this.v.y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.v.z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.v.A();
    }

    public int getStrokeWidth() {
        return this.v.B();
    }

    public boolean i() {
        b bVar = this.v;
        return bVar != null && bVar.F();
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
        this.v.f0();
        od1.f(this, this.v.l());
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
        this.v.J(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.w) {
            if (!this.v.E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.v.K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.v.L(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.v.h0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.v.M(colorStateList);
    }

    public void setCheckable(boolean z2) {
        this.v.N(z2);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (this.x != z2) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.v.Q(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.v.p() != i) {
            this.v.R(i);
        }
    }

    public void setCheckedIconMargin(int i) {
        this.v.S(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.v.S(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.v.Q(a7.b(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.v.T(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.v.T(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.v.U(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z2) {
        super.setClickable(z2);
        b bVar = this.v;
        if (bVar != null) {
            bVar.f0();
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
        this.v.j0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z2) {
        super.setPreventCornerOverlap(z2);
        this.v.j0();
        this.v.g0();
    }

    public void setProgress(float f) {
        this.v.W(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.v.V(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.v.X(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.v.X(a7.a(getContext(), i));
    }

    @Override // defpackage.ke2
    public void setShapeAppearanceModel(he2 he2Var) {
        setClipToOutline(he2Var.u(getBoundsAsRectF()));
        this.v.Y(he2Var);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        this.v.a0(i);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z2) {
        super.setUseCompatPadding(z2);
        this.v.j0();
        this.v.g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (i() && isEnabled()) {
            this.x = !this.x;
            refreshDrawableState();
            h();
            this.v.P(this.x, true);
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
            android.content.Context r7 = defpackage.qd1.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            r7 = 0
            r6.x = r7
            r6.y = r7
            r0 = 1
            r6.w = r0
            android.content.Context r0 = r6.getContext()
            int[] r2 = defpackage.j22.F5
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r7 = defpackage.xo2.i(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.b r8 = new com.google.android.material.card.b
            r8.<init>(r6, r1, r3, r4)
            r6.v = r8
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r8.L(r9)
            int r9 = super.getContentPaddingLeft()
            int r0 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r8.b0(r9, r0, r1, r2)
            r8.I(r7)
            r7.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.v.L(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.v.Z(colorStateList);
        invalidate();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
