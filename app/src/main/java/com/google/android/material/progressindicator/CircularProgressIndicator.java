package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.lb2;
import defpackage.m92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CircularProgressIndicator extends a {
    public static final int C = lb2.H;

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.j);
    }

    private void t() {
        c cVar = new c((CircularProgressIndicatorSpec) this.m);
        setIndeterminateDrawable(j.v(getContext(), (CircularProgressIndicatorSpec) this.m, cVar));
        setProgressDrawable(f.A(getContext(), (CircularProgressIndicatorSpec) this.m, cVar));
    }

    public int getIndeterminateAnimationType() {
        return ((CircularProgressIndicatorSpec) this.m).o;
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.m).r;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.m).q;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.m).p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        if (((CircularProgressIndicatorSpec) this.m).o == i) {
            return;
        }
        if (r() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        b bVar = this.m;
        ((CircularProgressIndicatorSpec) bVar).o = i;
        ((CircularProgressIndicatorSpec) bVar).h();
        getIndeterminateDrawable().A(i == 1 ? new e(getContext(), (CircularProgressIndicatorSpec) this.m) : new d((CircularProgressIndicatorSpec) this.m));
        o();
        invalidate();
    }

    public void setIndicatorDirection(int i) {
        ((CircularProgressIndicatorSpec) this.m).r = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        b bVar = this.m;
        if (((CircularProgressIndicatorSpec) bVar).q != i) {
            ((CircularProgressIndicatorSpec) bVar).q = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        int max = Math.max(i, getTrackThickness() * 2);
        b bVar = this.m;
        if (((CircularProgressIndicatorSpec) bVar).p != max) {
            ((CircularProgressIndicatorSpec) bVar).p = max;
            ((CircularProgressIndicatorSpec) bVar).h();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((CircularProgressIndicatorSpec) this.m).h();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, C);
        t();
        this.w = true;
    }
}
