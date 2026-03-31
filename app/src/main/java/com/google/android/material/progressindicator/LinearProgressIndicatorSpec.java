package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import defpackage.m92;
import defpackage.tb2;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends b {
    public int o;
    public int p;
    boolean q;
    public int r;
    public Integer s;
    public int t;
    public float u;
    public boolean v;
    public boolean w;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.C);
    }

    @Override // com.google.android.material.progressindicator.b
    public boolean g() {
        return super.g() && i() == a();
    }

    @Override // com.google.android.material.progressindicator.b
    void h() {
        super.h();
        if (this.r < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.o == 0) {
            if ((a() > 0 || (this.w && i() > 0)) && this.i == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public int i() {
        return !this.w ? a() : this.v ? (int) (this.a * this.u) : this.t;
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.C);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray i3 = z03.i(context, attributeSet, tb2.W3, m92.C, LinearProgressIndicator.C, new int[0]);
        this.o = i3.getInt(tb2.X3, 1);
        this.p = i3.getInt(tb2.Y3, 0);
        this.r = Math.min(i3.getDimensionPixelSize(tb2.b4, 0), this.a);
        int i4 = tb2.a4;
        if (i3.hasValue(i4)) {
            this.s = Integer.valueOf(i3.getDimensionPixelSize(i4, 0));
        }
        TypedValue peekValue = i3.peekValue(tb2.Z3);
        if (peekValue != null) {
            int i5 = peekValue.type;
            if (i5 == 5) {
                this.t = Math.min(TypedValue.complexToDimensionPixelSize(peekValue.data, i3.getResources().getDisplayMetrics()), this.a / 2);
                this.v = false;
                this.w = true;
            } else if (i5 == 6) {
                this.u = Math.min(peekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.v = true;
                this.w = true;
            }
        }
        i3.recycle();
        h();
        this.q = this.p == 1;
    }
}
