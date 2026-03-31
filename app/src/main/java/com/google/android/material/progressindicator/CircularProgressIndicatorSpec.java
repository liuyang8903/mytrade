package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.m92;
import defpackage.tb2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends b {
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.j);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, CircularProgressIndicator.C);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(y92.S0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(y92.R0);
        TypedArray i3 = z03.i(context, attributeSet, tb2.b2, i, i2, new int[0]);
        this.o = i3.getInt(tb2.c2, 0);
        this.p = Math.max(xi1.d(context, i3, tb2.g2, dimensionPixelSize), this.a * 2);
        this.q = xi1.d(context, i3, tb2.f2, dimensionPixelSize2);
        this.r = i3.getInt(tb2.e2, 0);
        this.s = i3.getBoolean(tb2.d2, true);
        i3.recycle();
        h();
    }
}
