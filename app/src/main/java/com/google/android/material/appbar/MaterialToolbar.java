package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import defpackage.ai0;
import defpackage.lb2;
import defpackage.n92;
import defpackage.rh0;
import defpackage.y23;
import defpackage.yi1;
import defpackage.zi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {
    private static final int n0 = lb2.V;
    private static final ImageView.ScaleType[] o0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private Integer i0;
    private boolean j0;
    private boolean k0;
    private ImageView.ScaleType l0;
    private Boolean m0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, n92.P);
    }

    private Pair T(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void U(Context context) {
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : ai0.g(background);
        if (valueOf != null) {
            yi1 yi1Var = new yi1();
            yi1Var.i0(valueOf);
            yi1Var.W(context);
            yi1Var.h0(getElevation());
            setBackground(yi1Var);
        }
    }

    private void V(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    private void W() {
        if (this.j0 || this.k0) {
            TextView g = y23.g(this);
            TextView e = y23.e(this);
            if (g == null && e == null) {
                return;
            }
            Pair T = T(g, e);
            if (this.j0 && g != null) {
                V(g, T);
            }
            if (!this.k0 || e == null) {
                return;
            }
            V(e, T);
        }
    }

    private Drawable X(Drawable drawable) {
        if (drawable == null || this.i0 == null) {
            return drawable;
        }
        Drawable r = rh0.r(drawable.mutate());
        r.setTint(this.i0.intValue());
        return r;
    }

    private void Y() {
        ImageView c = y23.c(this);
        if (c != null) {
            Boolean bool = this.m0;
            if (bool != null) {
                c.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.l0;
            if (scaleType != null) {
                c.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.l0;
    }

    public Integer getNavigationIconTint() {
        return this.i0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zi1.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        W();
        Y();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        zi1.d(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.m0;
        if (bool == null || bool.booleanValue() != z) {
            this.m0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.l0 != scaleType) {
            this.l0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(X(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.i0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.j0 != z) {
            this.j0 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialToolbar(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.appbar.MaterialToolbar.n0
            android.content.Context r7 = defpackage.ej1.d(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = defpackage.tb2.H6
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = defpackage.z03.i(r0, r1, r2, r3, r4, r5)
            int r9 = defpackage.tb2.K6
            boolean r1 = r8.hasValue(r9)
            r2 = -1
            if (r1 == 0) goto L28
            int r9 = r8.getColor(r9, r2)
            r6.setNavigationIconTint(r9)
        L28:
            int r9 = defpackage.tb2.M6
            boolean r9 = r8.getBoolean(r9, r7)
            r6.j0 = r9
            int r9 = defpackage.tb2.L6
            boolean r9 = r8.getBoolean(r9, r7)
            r6.k0 = r9
            int r9 = defpackage.tb2.J6
            int r9 = r8.getInt(r9, r2)
            if (r9 < 0) goto L49
            android.widget.ImageView$ScaleType[] r1 = com.google.android.material.appbar.MaterialToolbar.o0
            int r2 = r1.length
            if (r9 >= r2) goto L49
            r9 = r1[r9]
            r6.l0 = r9
        L49:
            int r9 = defpackage.tb2.I6
            boolean r1 = r8.hasValue(r9)
            if (r1 == 0) goto L5b
            boolean r7 = r8.getBoolean(r9, r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r6.m0 = r7
        L5b:
            r8.recycle()
            r6.U(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.MaterialToolbar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
