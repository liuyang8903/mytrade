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
import defpackage.ca2;
import defpackage.cf0;
import defpackage.eb2;
import defpackage.r92;
import defpackage.rh0;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        int i4 = ca2.b;
        int i5 = ca2.c;
        int b = b(i2, i4, i5, i5);
        int i6 = ca2.d;
        int i7 = ca2.e;
        int b2 = b(i2, i6, i7, i7);
        if (i == 0 || i == 1) {
            b = b2;
        } else if (i != 2) {
            throw new IllegalStateException("Unknown button size: " + i);
        }
        Drawable r = rh0.r(resources.getDrawable(b));
        rh0.o(r, resources.getColorStateList(r92.c));
        rh0.p(r, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(r);
        int i8 = r92.a;
        int i9 = r92.b;
        setTextColor((ColorStateList) x42.l(resources.getColorStateList(b(i2, i8, i9, i9))));
        if (i == 0) {
            setText(resources.getString(eb2.p));
        } else if (i == 1) {
            setText(resources.getString(eb2.q));
        } else {
            if (i != 2) {
                throw new IllegalStateException("Unknown button size: " + i);
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (cf0.c(getContext())) {
            setGravity(19);
        }
    }
}
