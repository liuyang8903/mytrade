package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.m92;
import defpackage.n92;
import defpackage.pi1;
import defpackage.tb2;
import defpackage.y92;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class LoadingIndicatorSpec {
    boolean a;
    int b;
    int c;
    int d;
    int[] e;
    int f;

    public LoadingIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.D);
    }

    private void a(Context context, TypedArray typedArray) {
        int i = tb2.g4;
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

    public LoadingIndicatorSpec(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LoadingIndicator.o);
    }

    public LoadingIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        this.a = false;
        this.e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(y92.J);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(y92.I);
        TypedArray i3 = z03.i(context, attributeSet, tb2.c4, i, i2, new int[0]);
        this.b = i3.getDimensionPixelSize(tb2.h4, dimensionPixelSize);
        this.c = i3.getDimensionPixelSize(tb2.f4, dimensionPixelSize2);
        this.d = i3.getDimensionPixelSize(tb2.e4, dimensionPixelSize2);
        a(context, i3);
        this.f = i3.getColor(tb2.d4, 0);
        i3.recycle();
    }
}
