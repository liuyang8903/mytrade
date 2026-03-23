package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.b22;
import defpackage.c02;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CircularProgressIndicator extends a {
    public static final int B = b22.E;

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.m);
    }

    private void s() {
        c cVar = new c((CircularProgressIndicatorSpec) this.m);
        setIndeterminateDrawable(i.t(getContext(), (CircularProgressIndicatorSpec) this.m, cVar));
        setProgressDrawable(e.v(getContext(), (CircularProgressIndicatorSpec) this.m, cVar));
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.m).j;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.m).i;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.m).h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndicatorDirection(int i) {
        ((CircularProgressIndicatorSpec) this.m).j = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        b bVar = this.m;
        if (((CircularProgressIndicatorSpec) bVar).i != i) {
            ((CircularProgressIndicatorSpec) bVar).i = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        int max = Math.max(i, getTrackThickness() * 2);
        b bVar = this.m;
        if (((CircularProgressIndicatorSpec) bVar).h != max) {
            ((CircularProgressIndicatorSpec) bVar).h = max;
            ((CircularProgressIndicatorSpec) bVar).e();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((CircularProgressIndicatorSpec) this.m).e();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, B);
        s();
    }
}
