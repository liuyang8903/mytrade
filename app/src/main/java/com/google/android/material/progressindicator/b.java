package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.c02;
import defpackage.gd1;
import defpackage.j22;
import defpackage.md1;
import defpackage.o02;
import defpackage.xo2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class b {
    public int a;
    public int b;
    public int[] c = new int[0];
    public int d;
    public int e;
    public int f;
    public int g;

    protected b(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(o02.L0);
        TypedArray i3 = xo2.i(context, attributeSet, j22.h0, i, i2, new int[0]);
        this.a = md1.d(context, i3, j22.q0, dimensionPixelSize);
        this.b = Math.min(md1.d(context, i3, j22.p0, 0), this.a / 2);
        this.e = i3.getInt(j22.m0, 0);
        this.f = i3.getInt(j22.i0, 0);
        this.g = i3.getDimensionPixelSize(j22.k0, 0);
        c(context, i3);
        d(context, i3);
        i3.recycle();
    }

    private void c(Context context, TypedArray typedArray) {
        int i = j22.j0;
        if (!typedArray.hasValue(i)) {
            this.c = new int[]{gd1.b(context, c02.u, -1)};
            return;
        }
        if (typedArray.peekValue(i).type != 1) {
            this.c = new int[]{typedArray.getColor(i, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
        this.c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void d(Context context, TypedArray typedArray) {
        int i = j22.o0;
        if (typedArray.hasValue(i)) {
            this.d = typedArray.getColor(i, -1);
            return;
        }
        this.d = this.c[0];
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = obtainStyledAttributes.getFloat(0, 0.2f);
        obtainStyledAttributes.recycle();
        this.d = gd1.a(this.d, (int) (f * 255.0f));
    }

    public boolean a() {
        return this.f != 0;
    }

    public boolean b() {
        return this.e != 0;
    }

    void e() {
        if (this.g < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
