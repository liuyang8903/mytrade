package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import defpackage.c02;
import defpackage.j22;
import defpackage.md1;
import defpackage.tc1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class b {
    final a a;
    final a b;
    final a c;
    final a d;
    final a e;
    final a f;
    final a g;
    final Paint h;

    b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(tc1.d(context, c02.M, h.class.getCanonicalName()), j22.k5);
        this.a = a.a(context, obtainStyledAttributes.getResourceId(j22.o5, 0));
        this.g = a.a(context, obtainStyledAttributes.getResourceId(j22.m5, 0));
        this.b = a.a(context, obtainStyledAttributes.getResourceId(j22.n5, 0));
        this.c = a.a(context, obtainStyledAttributes.getResourceId(j22.p5, 0));
        ColorStateList a = md1.a(context, obtainStyledAttributes, j22.q5);
        this.d = a.a(context, obtainStyledAttributes.getResourceId(j22.s5, 0));
        this.e = a.a(context, obtainStyledAttributes.getResourceId(j22.r5, 0));
        this.f = a.a(context, obtainStyledAttributes.getResourceId(j22.t5, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
