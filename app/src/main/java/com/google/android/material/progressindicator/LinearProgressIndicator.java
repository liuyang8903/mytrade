package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.lb2;
import defpackage.m92;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class LinearProgressIndicator extends a {
    public static final int C = lb2.M;

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.C);
    }

    private void t() {
        k kVar = new k((LinearProgressIndicatorSpec) this.m);
        setIndeterminateDrawable(j.w(getContext(), (LinearProgressIndicatorSpec) this.m, kVar));
        setProgressDrawable(f.B(getContext(), (LinearProgressIndicatorSpec) this.m, kVar));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.m).o;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.m).p;
    }

    public int getTrackInnerCornerRadius() {
        return ((LinearProgressIndicatorSpec) this.m).t;
    }

    public Integer getTrackStopIndicatorPadding() {
        return ((LinearProgressIndicatorSpec) this.m).s;
    }

    public int getTrackStopIndicatorSize() {
        return ((LinearProgressIndicatorSpec) this.m).r;
    }

    @Override // com.google.android.material.progressindicator.a, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b bVar = this.m;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) bVar;
        boolean z2 = true;
        if (((LinearProgressIndicatorSpec) bVar).p != 1 && ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) this.m).p != 2) && (getLayoutDirection() != 0 || ((LinearProgressIndicatorSpec) this.m).p != 3))) {
            z2 = false;
        }
        linearProgressIndicatorSpec.q = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        j indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        f progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.a
    public void p(int i, boolean z) {
        b bVar = this.m;
        if (bVar != null && ((LinearProgressIndicatorSpec) bVar).o == 0 && isIndeterminate()) {
            return;
        }
        super.p(i, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec i(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        if (((LinearProgressIndicatorSpec) this.m).o == i) {
            return;
        }
        if (r() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        b bVar = this.m;
        ((LinearProgressIndicatorSpec) bVar).o = i;
        ((LinearProgressIndicatorSpec) bVar).h();
        if (i == 0) {
            getIndeterminateDrawable().A(new l((LinearProgressIndicatorSpec) this.m));
        } else {
            getIndeterminateDrawable().A(new m(getContext(), (LinearProgressIndicatorSpec) this.m));
        }
        o();
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.a
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.m).h();
    }

    public void setIndicatorDirection(int i) {
        b bVar = this.m;
        ((LinearProgressIndicatorSpec) bVar).p = i;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) bVar;
        boolean z = true;
        if (i != 1 && ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) this.m).p != 2) && (getLayoutDirection() != 0 || i != 3))) {
            z = false;
        }
        linearProgressIndicatorSpec.q = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((LinearProgressIndicatorSpec) this.m).h();
        invalidate();
    }

    public void setTrackInnerCornerRadius(int i) {
        b bVar = this.m;
        if (((LinearProgressIndicatorSpec) bVar).t != i) {
            ((LinearProgressIndicatorSpec) bVar).t = Math.round(Math.min(i, ((LinearProgressIndicatorSpec) bVar).a / 2.0f));
            b bVar2 = this.m;
            ((LinearProgressIndicatorSpec) bVar2).v = false;
            ((LinearProgressIndicatorSpec) bVar2).w = true;
            ((LinearProgressIndicatorSpec) bVar2).h();
            invalidate();
        }
    }

    public void setTrackInnerCornerRadiusFraction(float f) {
        b bVar = this.m;
        if (((LinearProgressIndicatorSpec) bVar).u != f) {
            ((LinearProgressIndicatorSpec) bVar).u = Math.min(f, 0.5f);
            b bVar2 = this.m;
            ((LinearProgressIndicatorSpec) bVar2).v = true;
            ((LinearProgressIndicatorSpec) bVar2).w = true;
            ((LinearProgressIndicatorSpec) bVar2).h();
            invalidate();
        }
    }

    public void setTrackStopIndicatorPadding(Integer num) {
        if (Objects.equals(((LinearProgressIndicatorSpec) this.m).s, num)) {
            return;
        }
        ((LinearProgressIndicatorSpec) this.m).s = num;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        b bVar = this.m;
        if (((LinearProgressIndicatorSpec) bVar).r != i) {
            ((LinearProgressIndicatorSpec) bVar).r = Math.min(i, ((LinearProgressIndicatorSpec) bVar).a);
            ((LinearProgressIndicatorSpec) this.m).h();
            invalidate();
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, C);
        t();
        this.w = true;
    }
}
