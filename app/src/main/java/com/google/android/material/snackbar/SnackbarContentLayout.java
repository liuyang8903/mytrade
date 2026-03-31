package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.la2;
import defpackage.m92;
import defpackage.q5;
import defpackage.rm1;
import defpackage.y92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {
    private TextView m;
    private Button n;
    private final TimeInterpolator o;
    private int p;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = rm1.g(context, m92.f0, q5.b);
    }

    private static void a(View view, int i, int i2) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i, view.getPaddingEnd(), i2);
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
        this.m = (TextView) findViewById(la2.p0);
        this.n = (Button) findViewById(la2.o0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(y92.o);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(y92.n);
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
