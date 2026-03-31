package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n92;
import defpackage.pi1;
import defpackage.pj0;
import defpackage.vc3;
import defpackage.y92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int n0 = lb2.K;
    private static final int[][] o0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final pj0 j0;
    private ColorStateList k0;
    private ColorStateList l0;
    private boolean m0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, n92.L);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.k0 == null) {
            int d = pi1.d(this, m92.p);
            int d2 = pi1.d(this, n92.s);
            float dimension = getResources().getDimension(y92.d1);
            if (this.j0.e()) {
                dimension += vc3.k(this);
            }
            int c = this.j0.c(d, dimension);
            int[][] iArr = o0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = pi1.j(d, d2, 1.0f);
            iArr2[1] = c;
            iArr2[2] = pi1.j(d, d2, 0.38f);
            iArr2[3] = c;
            this.k0 = new ColorStateList(iArr, iArr2);
        }
        return this.k0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.l0 == null) {
            int[][] iArr = o0;
            int[] iArr2 = new int[iArr.length];
            int d = pi1.d(this, m92.p);
            int d2 = pi1.d(this, n92.s);
            int d3 = pi1.d(this, m92.m);
            iArr2[0] = pi1.j(d, d2, 0.54f);
            iArr2[1] = pi1.j(d, d3, 0.32f);
            iArr2[2] = pi1.j(d, d2, 0.12f);
            iArr2[3] = pi1.j(d, d3, 0.12f);
            this.l0 = new ColorStateList(iArr, iArr2);
        }
        return this.l0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.m0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.m0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.m0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SwitchMaterial(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.switchmaterial.SwitchMaterial.n0
            android.content.Context r7 = defpackage.ej1.d(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            pj0 r7 = new pj0
            r7.<init>(r0)
            r6.j0 = r7
            int[] r2 = defpackage.tb2.Sa
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = defpackage.z03.i(r0, r1, r2, r3, r4, r5)
            int r9 = defpackage.tb2.Ta
            boolean r7 = r8.getBoolean(r9, r7)
            r6.m0 = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.switchmaterial.SwitchMaterial.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
