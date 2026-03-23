package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.b12;
import defpackage.c02;
import defpackage.ix2;
import defpackage.o02;
import defpackage.p5;
import defpackage.qg1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {
    private TextView m;
    private Button n;
    private final TimeInterpolator o;
    private int p;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = qg1.g(context, c02.f0, p5.b);
    }

    private static void a(View view, int i, int i2) {
        if (ix2.X(view)) {
            ix2.F0(view, ix2.H(view), i, ix2.G(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    private boolean b(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.m.getPaddingTop() == i2 && this.m.getPaddingBottom() == i3) {
            return z;
        }
        a(this.m, i2, i3);
        return true;
    }

    public Button getActionView() {
        return this.n;
    }

    public TextView getMessageView() {
        return this.m;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.m = (TextView) findViewById(b12.k0);
        this.n = (Button) findViewById(b12.j0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(o02.n);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(o02.m);
        Layout layout = this.m.getLayout();
        boolean z = layout != null && layout.getLineCount() > 1;
        if (!z || this.p <= 0 || this.n.getMeasuredWidth() <= this.p) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setMaxInlineActionWidth(int i) {
        this.p = i;
    }
}
