package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.c02;
import defpackage.j22;
import defpackage.md1;
import defpackage.o02;
import defpackage.xo2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends b {
    public int h;
    public int i;
    public int j;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.m);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.B);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(o02.K0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(o02.J0);
        TypedArray i3 = xo2.i(context, attributeSet, j22.q2, i, i2, new int[0]);
        this.h = Math.max(md1.d(context, i3, j22.t2, dimensionPixelSize), this.a * 2);
        this.i = md1.d(context, i3, j22.s2, dimensionPixelSize2);
        this.j = i3.getInt(j22.r2, 0);
        i3.recycle();
        e();
    }
}
