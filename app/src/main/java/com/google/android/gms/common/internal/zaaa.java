package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import defpackage.ad0;
import defpackage.h02;
import defpackage.kw1;
import defpackage.lf0;
import defpackage.s02;
import defpackage.u12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int b(int i, int i2, int i3, int i4) {
        if (i == 0) {
            return i2;
        }
        if (i == 1) {
            return i3;
        }
        if (i == 2) {
            return i4;
        }
        throw new IllegalStateException("Unknown color scheme: " + i);
    }

    public final void a(Resources resources, int i, int i2) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i3 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i3);
        setMinWidth(i3);
        int i4 = s02.b;
        int i5 = s02.c;
        int b = b(i2, i4, i5, i5);
        int i6 = s02.d;
        int i7 = s02.e;
        int b2 = b(i2, i6, i7, i7);
        if (i == 0 || i == 1) {
            b = b2;
        } else if (i != 2) {
            throw new IllegalStateException("Unknown button size: " + i);
        }
        Drawable r = lf0.r(resources.getDrawable(b));
        lf0.o(r, resources.getColorStateList(h02.c));
        lf0.p(r, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(r);
        int i8 = h02.a;
        int i9 = h02.b;
        setTextColor((ColorStateList) kw1.l(resources.getColorStateList(b(i2, i8, i9, i9))));
        if (i == 0) {
            setText(resources.getString(u12.p));
        } else if (i == 1) {
            setText(resources.getString(u12.q));
        } else {
            if (i != 2) {
                throw new IllegalStateException("Unknown button size: " + i);
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (ad0.c(getContext())) {
            setGravity(19);
        }
    }
}
