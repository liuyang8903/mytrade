package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.v60;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    private float A;
    protected float B;
    protected float C;
    protected float D;
    protected float E;
    protected float F;
    protected float G;
    boolean H;
    View[] I;
    private float J;
    private float K;
    private boolean L;
    private boolean M;
    private float v;
    private float w;
    private float x;
    ConstraintLayout y;
    private float z;

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.z = 1.0f;
        this.A = 1.0f;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = true;
        this.I = null;
        this.J = 0.0f;
        this.K = 0.0f;
    }

    private void x() {
        int i;
        if (this.y == null || (i = this.n) == 0) {
            return;
        }
        View[] viewArr = this.I;
        if (viewArr == null || viewArr.length != i) {
            this.I = new View[i];
        }
        for (int i2 = 0; i2 < this.n; i2++) {
            this.I[i2] = this.y.i(this.m[i2]);
        }
    }

    private void y() {
        if (this.y == null) {
            return;
        }
        if (this.I == null) {
            x();
        }
        w();
        double radians = Float.isNaN(this.x) ? 0.0d : Math.toRadians(this.x);
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f = this.z;
        float f2 = f * cos;
        float f3 = this.A;
        float f4 = (-f3) * sin;
        float f5 = f * sin;
        float f6 = f3 * cos;
        for (int i = 0; i < this.n; i++) {
            View view = this.I[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f7 = left - this.B;
            float f8 = top - this.C;
            float f9 = (((f2 * f7) + (f4 * f8)) - f7) + this.J;
            float f10 = (((f7 * f5) + (f6 * f8)) - f8) + this.K;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.A);
            view.setScaleX(this.z);
            if (!Float.isNaN(this.x)) {
                view.setRotation(this.x);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void i(ConstraintLayout constraintLayout) {
        h(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        this.q = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.w1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.D1) {
                    this.L = true;
                } else if (index == yb2.K1) {
                    this.M = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = (ConstraintLayout) getParent();
        if (this.L || this.M) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.n; i++) {
                View i2 = this.y.i(this.m[i]);
                if (i2 != null) {
                    if (this.L) {
                        i2.setVisibility(visibility);
                    }
                    if (this.M && elevation > 0.0f) {
                        i2.setTranslationZ(i2.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintLayout constraintLayout) {
        x();
        this.B = Float.NaN;
        this.C = Float.NaN;
        v60 b = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        b.f1(0);
        b.G0(0);
        w();
        layout(((int) this.F) - getPaddingLeft(), ((int) this.G) - getPaddingTop(), ((int) this.D) + getPaddingRight(), ((int) this.E) + getPaddingBottom());
        y();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void s(ConstraintLayout constraintLayout) {
        this.y = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.x = rotation;
        } else {
            if (Float.isNaN(this.x)) {
                return;
            }
            this.x = rotation;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        g();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.v = f;
        y();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.w = f;
        y();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.x = f;
        y();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.z = f;
        y();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.A = f;
        y();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.J = f;
        y();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.K = f;
        y();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        g();
    }

    protected void w() {
        if (this.y == null) {
            return;
        }
        if (this.H || Float.isNaN(this.B) || Float.isNaN(this.C)) {
            if (!Float.isNaN(this.v) && !Float.isNaN(this.w)) {
                this.C = this.w;
                this.B = this.v;
                return;
            }
            View[] m = m(this.y);
            int left = m[0].getLeft();
            int top = m[0].getTop();
            int right = m[0].getRight();
            int bottom = m[0].getBottom();
            for (int i = 0; i < this.n; i++) {
                View view = m[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.D = right;
            this.E = bottom;
            this.F = left;
            this.G = top;
            if (Float.isNaN(this.v)) {
                this.B = (left + right) / 2;
            } else {
                this.B = this.v;
            }
            if (Float.isNaN(this.w)) {
                this.C = (top + bottom) / 2;
            } else {
                this.C = this.w;
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.z = 1.0f;
        this.A = 1.0f;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = true;
        this.I = null;
        this.J = 0.0f;
        this.K = 0.0f;
    }
}
