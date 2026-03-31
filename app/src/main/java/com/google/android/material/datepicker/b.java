package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import defpackage.ai1;
import defpackage.m92;
import defpackage.tb2;
import defpackage.xi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(ai1.f(context, m92.J, h.class.getCanonicalName()), tb2.h5);
        this.a = a.a(context, obtainStyledAttributes.getResourceId(tb2.l5, 0));
        this.g = a.a(context, obtainStyledAttributes.getResourceId(tb2.j5, 0));
        this.b = a.a(context, obtainStyledAttributes.getResourceId(tb2.k5, 0));
        this.c = a.a(context, obtainStyledAttributes.getResourceId(tb2.m5, 0));
        ColorStateList a = xi1.a(context, obtainStyledAttributes, tb2.n5);
        this.d = a.a(context, obtainStyledAttributes.getResourceId(tb2.p5, 0));
        this.e = a.a(context, obtainStyledAttributes.getResourceId(tb2.o5, 0));
        this.f = a.a(context, obtainStyledAttributes.getResourceId(tb2.q5, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
