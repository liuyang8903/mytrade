package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import defpackage.b52;
import defpackage.jp2;
import defpackage.tb2;
import defpackage.xi1;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a {
    private final Rect a;
    private final ColorStateList b;
    private final ColorStateList c;
    private final ColorStateList d;
    private final int e;
    private final jp2 f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, jp2 jp2Var, Rect rect) {
        b52.d(rect.left);
        b52.d(rect.top);
        b52.d(rect.right);
        b52.d(rect.bottom);
        this.a = rect;
        this.b = colorStateList2;
        this.c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = jp2Var;
    }

    static a a(Context context, int i) {
        b52.b(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, tb2.r5);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(tb2.s5, 0), obtainStyledAttributes.getDimensionPixelOffset(tb2.u5, 0), obtainStyledAttributes.getDimensionPixelOffset(tb2.t5, 0), obtainStyledAttributes.getDimensionPixelOffset(tb2.v5, 0));
        ColorStateList a = xi1.a(context, obtainStyledAttributes, tb2.w5);
        ColorStateList a2 = xi1.a(context, obtainStyledAttributes, tb2.B5);
        ColorStateList a3 = xi1.a(context, obtainStyledAttributes, tb2.z5);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(tb2.A5, 0);
        jp2 m = jp2.b(context, obtainStyledAttributes.getResourceId(tb2.x5, 0), obtainStyledAttributes.getResourceId(tb2.y5, 0)).m();
        obtainStyledAttributes.recycle();
        return new a(a, a2, a3, dimensionPixelSize, m, rect);
    }

    int b() {
        return this.a.bottom;
    }

    int c() {
        return this.a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        yi1 yi1Var = new yi1();
        yi1 yi1Var2 = new yi1();
        yi1Var.setShapeAppearanceModel(this.f);
        yi1Var2.setShapeAppearanceModel(this.f);
        if (colorStateList == null) {
            colorStateList = this.c;
        }
        yi1Var.i0(colorStateList);
        yi1Var.t0(this.e, this.d);
        if (colorStateList2 == null) {
            colorStateList2 = this.b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.b.withAlpha(30), yi1Var, yi1Var2);
        Rect rect = this.a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
