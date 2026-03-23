package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.c02;
import defpackage.j22;
import defpackage.xo2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends b {
    public int h;
    public int i;
    boolean j;
    public int k;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.H);
    }

    @Override // com.google.android.material.progressindicator.b
    void e() {
        super.e();
        if (this.k < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.h == 0) {
            if (this.b > 0 && this.g == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.B);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray i3 = xo2.i(context, attributeSet, j22.q4, c02.H, LinearProgressIndicator.B, new int[0]);
        this.h = i3.getInt(j22.r4, 1);
        this.i = i3.getInt(j22.s4, 0);
        this.k = Math.min(i3.getDimensionPixelSize(j22.t4, 0), this.a);
        i3.recycle();
        e();
        this.j = this.i == 1;
    }
}
