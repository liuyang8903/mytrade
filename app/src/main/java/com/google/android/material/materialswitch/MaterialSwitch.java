package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import defpackage.a7;
import defpackage.b22;
import defpackage.c02;
import defpackage.lf0;
import defpackage.xf0;
import defpackage.z10;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {
    private static final int w0 = b22.u;
    private static final int[] x0 = {c02.x0};
    private Drawable j0;
    private Drawable k0;
    private int l0;
    private Drawable m0;
    private Drawable n0;
    private ColorStateList o0;
    private ColorStateList p0;
    private PorterDuff.Mode q0;
    private ColorStateList r0;
    private ColorStateList s0;
    private PorterDuff.Mode t0;
    private int[] u0;
    private int[] v0;

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.T);
    }

    private void r() {
        this.j0 = xf0.c(this.j0, this.o0, getThumbTintMode());
        this.k0 = xf0.c(this.k0, this.p0, this.q0);
        u();
        Drawable drawable = this.j0;
        Drawable drawable2 = this.k0;
        int i = this.l0;
        super.setThumbDrawable(xf0.b(drawable, drawable2, i, i));
        refreshDrawableState();
    }

    private void s() {
        this.m0 = xf0.c(this.m0, this.r0, getTrackTintMode());
        this.n0 = xf0.c(this.n0, this.s0, this.t0);
        u();
        Drawable drawable = this.m0;
        if (drawable != null && this.n0 != null) {
            drawable = new LayerDrawable(new Drawable[]{this.m0, this.n0});
        } else if (drawable == null) {
            drawable = this.n0;
        }
        if (drawable != null) {
            setSwitchMinWidth(drawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(drawable);
    }

    private static void t(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        lf0.n(drawable, z10.c(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f));
    }

    private void u() {
        if (this.o0 == null && this.p0 == null && this.r0 == null && this.s0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.o0;
        if (colorStateList != null) {
            t(this.j0, colorStateList, this.u0, this.v0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.p0;
        if (colorStateList2 != null) {
            t(this.k0, colorStateList2, this.u0, this.v0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.r0;
        if (colorStateList3 != null) {
            t(this.m0, colorStateList3, this.u0, this.v0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.s0;
        if (colorStateList4 != null) {
            t(this.n0, colorStateList4, this.u0, this.v0, thumbPosition);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.j0;
    }

    public Drawable getThumbIconDrawable() {
        return this.k0;
    }

    public int getThumbIconSize() {
        return this.l0;
    }

    public ColorStateList getThumbIconTintList() {
        return this.p0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.q0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.o0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.n0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.s0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.t0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.m0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.r0;
    }

    @Override // android.view.View
    public void invalidate() {
        u();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.k0 != null) {
            View.mergeDrawableStates(onCreateDrawableState, x0);
        }
        this.u0 = xf0.j(onCreateDrawableState);
        this.v0 = xf0.f(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.j0 = drawable;
        r();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.k0 = drawable;
        r();
    }

    public void setThumbIconResource(int i) {
        setThumbIconDrawable(a7.b(getContext(), i));
    }

    public void setThumbIconSize(int i) {
        if (this.l0 != i) {
            this.l0 = i;
            r();
        }
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.p0 = colorStateList;
        r();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.q0 = mode;
        r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.o0 = colorStateList;
        r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        r();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.n0 = drawable;
        s();
    }

    public void setTrackDecorationResource(int i) {
        setTrackDecorationDrawable(a7.b(getContext(), i));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.s0 = colorStateList;
        s();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.t0 = mode;
        s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.m0 = drawable;
        s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.r0 = colorStateList;
        s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        s();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialSwitch(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.materialswitch.MaterialSwitch.w0
            android.content.Context r8 = defpackage.qd1.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            r8 = -1
            r7.l0 = r8
            android.content.Context r0 = r7.getContext()
            android.graphics.drawable.Drawable r1 = super.getThumbDrawable()
            r7.j0 = r1
            android.content.res.ColorStateList r1 = super.getThumbTintList()
            r7.o0 = r1
            r1 = 0
            super.setThumbTintList(r1)
            android.graphics.drawable.Drawable r2 = super.getTrackDrawable()
            r7.m0 = r2
            android.content.res.ColorStateList r2 = super.getTrackTintList()
            r7.r0 = r2
            super.setTrackTintList(r1)
            int[] r2 = defpackage.j22.o6
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r9
            r3 = r10
            androidx.appcompat.widget.e0 r9 = defpackage.xo2.j(r0, r1, r2, r3, r4, r5)
            int r10 = defpackage.j22.p6
            android.graphics.drawable.Drawable r10 = r9.g(r10)
            r7.k0 = r10
            int r10 = defpackage.j22.q6
            int r10 = r9.f(r10, r8)
            r7.l0 = r10
            int r10 = defpackage.j22.r6
            android.content.res.ColorStateList r10 = r9.c(r10)
            r7.p0 = r10
            int r10 = defpackage.j22.s6
            int r10 = r9.k(r10, r8)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r10 = defpackage.az2.p(r10, r0)
            r7.q0 = r10
            int r10 = defpackage.j22.t6
            android.graphics.drawable.Drawable r10 = r9.g(r10)
            r7.n0 = r10
            int r10 = defpackage.j22.u6
            android.content.res.ColorStateList r10 = r9.c(r10)
            r7.s0 = r10
            int r10 = defpackage.j22.v6
            int r8 = r9.k(r10, r8)
            android.graphics.PorterDuff$Mode r8 = defpackage.az2.p(r8, r0)
            r7.t0 = r8
            r9.x()
            r7.setEnforceSwitchWidth(r6)
            r7.r()
            r7.s()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.materialswitch.MaterialSwitch.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
