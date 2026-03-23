package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import defpackage.b22;
import defpackage.c02;
import defpackage.gd1;
import defpackage.n40;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    private static final int s = b22.G;
    private static final int[][] t = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList q;
    private boolean r;

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.n0);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.q == null) {
            int d = gd1.d(this, c02.o);
            int d2 = gd1.d(this, c02.s);
            int d3 = gd1.d(this, c02.w);
            int[][] iArr = t;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = gd1.k(d3, d, 1.0f);
            iArr2[1] = gd1.k(d3, d2, 0.54f);
            iArr2[2] = gd1.k(d3, d2, 0.38f);
            iArr2[3] = gd1.k(d3, d2, 0.38f);
            this.q = new ColorStateList(iArr, iArr2);
        }
        return this.q;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r && n40.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.r = z;
        if (z) {
            n40.d(this, getMaterialThemeColorsTintList());
        } else {
            n40.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialRadioButton(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.radiobutton.MaterialRadioButton.s
            android.content.Context r7 = defpackage.qd1.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = defpackage.j22.i6
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = defpackage.xo2.i(r0, r1, r2, r3, r4, r5)
            int r9 = defpackage.j22.j6
            boolean r1 = r8.hasValue(r9)
            if (r1 == 0) goto L27
            android.content.res.ColorStateList r9 = defpackage.md1.a(r0, r8, r9)
            defpackage.n40.d(r6, r9)
        L27:
            int r9 = defpackage.j22.k6
            boolean r7 = r8.getBoolean(r9, r7)
            r6.r = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.radiobutton.MaterialRadioButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
