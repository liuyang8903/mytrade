package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import defpackage.n92;
import defpackage.pi1;
import defpackage.tb2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class b {
    public int a;
    public int b;
    public float c;
    public boolean d;
    public int[] e = new int[0];
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public float n;

    protected b(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(y92.T0);
        TypedArray i3 = z03.i(context, attributeSet, tb2.S, i, i2, new int[0]);
        this.a = xi1.d(context, i3, tb2.c0, dimensionPixelSize);
        TypedValue peekValue = i3.peekValue(tb2.b0);
        if (peekValue != null) {
            int i4 = peekValue.type;
            if (i4 == 5) {
                this.b = Math.min(TypedValue.complexToDimensionPixelSize(peekValue.data, i3.getResources().getDisplayMetrics()), this.a / 2);
                this.d = false;
            } else if (i4 == 6) {
                this.c = Math.min(peekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.d = true;
            }
        }
        this.g = i3.getInt(tb2.Y, 0);
        this.h = i3.getInt(tb2.T, 0);
        this.i = i3.getDimensionPixelSize(tb2.W, 0);
        int abs = Math.abs(i3.getDimensionPixelSize(tb2.f0, 0));
        this.j = Math.abs(i3.getDimensionPixelSize(tb2.g0, abs));
        this.k = Math.abs(i3.getDimensionPixelSize(tb2.h0, abs));
        this.l = Math.abs(i3.getDimensionPixelSize(tb2.d0, 0));
        this.m = i3.getDimensionPixelSize(tb2.e0, 0);
        this.n = i3.getFloat(tb2.U, 1.0f);
        e(context, i3);
        f(context, i3);
        i3.recycle();
    }

    private void e(Context context, TypedArray typedArray) {
        int i = tb2.V;
        if (!typedArray.hasValue(i)) {
            this.e = new int[]{pi1.b(context, n92.w, -1)};
            return;
        }
        if (typedArray.peekValue(i).type != 1) {
            this.e = new int[]{typedArray.getColor(i, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
        this.e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(Context context, TypedArray typedArray) {
        int i = tb2.a0;
        if (typedArray.hasValue(i)) {
            this.f = typedArray.getColor(i, -1);
            return;
        }
        this.f = this.e[0];
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = obtainStyledAttributes.getFloat(0, 0.2f);
        obtainStyledAttributes.recycle();
        this.f = pi1.a(this.f, (int) (f * 255.0f));
    }

    public int a() {
        return this.d ? (int) (this.a * this.c) : this.b;
    }

    public boolean b(boolean z) {
        if (this.l <= 0) {
            return false;
        }
        if (z || this.k <= 0) {
            return z && this.j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.h != 0;
    }

    public boolean d() {
        return this.g != 0;
    }

    public boolean g() {
        return this.d && this.c == 0.5f;
    }

    void h() {
        if (this.i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
