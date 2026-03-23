package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.b22;
import defpackage.c02;
import defpackage.c70;
import defpackage.ix2;
import defpackage.nd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaterialDivider extends View {
    private static final int r = b22.M;
    private final nd1 m;
    private int n;
    private int o;
    private int p;
    private int q;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.Q);
    }

    public int getDividerColor() {
        return this.o;
    }

    public int getDividerInsetEnd() {
        return this.q;
    }

    public int getDividerInsetStart() {
        return this.p;
    }

    public int getDividerThickness() {
        return this.n;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = ix2.C(this) == 1;
        int i2 = z ? this.q : this.p;
        if (z) {
            width = getWidth();
            i = this.p;
        } else {
            width = getWidth();
            i = this.q;
        }
        this.m.setBounds(i2, 0, width - i, getBottom() - getTop());
        this.m.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.n;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i) {
        if (this.o != i) {
            this.o = i;
            this.m.b0(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(int i) {
        setDividerColor(c70.c(getContext(), i));
    }

    public void setDividerInsetEnd(int i) {
        this.q = i;
    }

    public void setDividerInsetEndResource(int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(int i) {
        this.p = i;
    }

    public void setDividerInsetStartResource(int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(int i) {
        if (this.n != i) {
            this.n = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialDivider(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.divider.MaterialDivider.r
            android.content.Context r7 = defpackage.qd1.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            nd1 r7 = new nd1
            r7.<init>()
            r6.m = r7
            int[] r2 = defpackage.j22.c6
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = defpackage.xo2.i(r0, r1, r2, r3, r4, r5)
            int r9 = defpackage.j22.g6
            android.content.res.Resources r1 = r6.getResources()
            int r2 = defpackage.o02.T
            int r1 = r1.getDimensionPixelSize(r2)
            int r9 = r8.getDimensionPixelSize(r9, r1)
            r6.n = r9
            int r9 = defpackage.j22.f6
            int r9 = r8.getDimensionPixelOffset(r9, r7)
            r6.p = r9
            int r9 = defpackage.j22.e6
            int r7 = r8.getDimensionPixelOffset(r9, r7)
            r6.q = r7
            int r7 = defpackage.j22.d6
            android.content.res.ColorStateList r7 = defpackage.md1.a(r0, r8, r7)
            int r7 = r7.getDefaultColor()
            r6.setDividerColor(r7)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.divider.MaterialDivider.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
