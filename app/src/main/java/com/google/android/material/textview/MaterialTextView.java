package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.ai1;
import defpackage.ej1;
import defpackage.m92;
import defpackage.tb2;
import defpackage.xi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void s(Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, tb2.w6);
        int w = w(getContext(), obtainStyledAttributes, tb2.z6, tb2.B6);
        obtainStyledAttributes.recycle();
        if (w >= 0) {
            setLineHeight(w);
        }
    }

    private static boolean t(Context context) {
        return ai1.b(context, m92.B0, true);
    }

    private static int u(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, tb2.C6, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(tb2.D6, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private void v(AttributeSet attributeSet, int i, int i2) {
        int u;
        Context context = getContext();
        if (t(context)) {
            Resources.Theme theme = context.getTheme();
            if (x(context, theme, attributeSet, i, i2) || (u = u(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            s(theme, u);
        }
    }

    private static int w(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = xi1.d(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    private static boolean x(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, tb2.C6, i, i2);
        int w = w(context, obtainStyledAttributes, tb2.E6, tb2.F6);
        obtainStyledAttributes.recycle();
        return w != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (t(context)) {
            s(context.getTheme(), i);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i) {
        super(ej1.d(context, attributeSet, i, 0), attributeSet, i);
        v(attributeSet, i, 0);
    }
}
