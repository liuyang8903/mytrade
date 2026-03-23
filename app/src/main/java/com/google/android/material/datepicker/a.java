package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import defpackage.he2;
import defpackage.ix2;
import defpackage.j22;
import defpackage.md1;
import defpackage.nd1;
import defpackage.ow1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a {
    private final Rect a;
    private final ColorStateList b;
    private final ColorStateList c;
    private final ColorStateList d;
    private final int e;
    private final he2 f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, he2 he2Var, Rect rect) {
        ow1.d(rect.left);
        ow1.d(rect.top);
        ow1.d(rect.right);
        ow1.d(rect.bottom);
        this.a = rect;
        this.b = colorStateList2;
        this.c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = he2Var;
    }

    static a a(Context context, int i) {
        ow1.b(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, j22.u5);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(j22.v5, 0), obtainStyledAttributes.getDimensionPixelOffset(j22.x5, 0), obtainStyledAttributes.getDimensionPixelOffset(j22.w5, 0), obtainStyledAttributes.getDimensionPixelOffset(j22.y5, 0));
        ColorStateList a = md1.a(context, obtainStyledAttributes, j22.z5);
        ColorStateList a2 = md1.a(context, obtainStyledAttributes, j22.E5);
        ColorStateList a3 = md1.a(context, obtainStyledAttributes, j22.C5);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(j22.D5, 0);
        he2 m = he2.b(context, obtainStyledAttributes.getResourceId(j22.A5, 0), obtainStyledAttributes.getResourceId(j22.B5, 0)).m();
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
        nd1 nd1Var = new nd1();
        nd1 nd1Var2 = new nd1();
        nd1Var.setShapeAppearanceModel(this.f);
        nd1Var2.setShapeAppearanceModel(this.f);
        if (colorStateList == null) {
            colorStateList = this.c;
        }
        nd1Var.b0(colorStateList);
        nd1Var.k0(this.e, this.d);
        if (colorStateList2 == null) {
            colorStateList2 = this.b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.b.withAlpha(30), nd1Var, nd1Var2);
        Rect rect = this.a;
        ix2.u0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
