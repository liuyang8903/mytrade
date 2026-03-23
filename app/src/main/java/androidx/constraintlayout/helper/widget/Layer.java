package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.o22;
import defpackage.o50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    protected float A;
    protected float B;
    protected float C;
    protected float D;
    protected float E;
    protected float F;
    boolean G;
    View[] H;
    private float I;
    private float J;
    private boolean K;
    private boolean L;
    private float u;
    private float v;
    private float w;
    ConstraintLayout x;
    private float y;
    private float z;

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.y = 1.0f;
        this.z = 1.0f;
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = true;
        this.H = null;
        this.I = 0.0f;
        this.J = 0.0f;
    }

    private void v() {
        int i;
        if (this.x == null || (i = this.n) == 0) {
            return;
        }
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != i) {
            this.H = new View[i];
        }
        for (int i2 = 0; i2 < this.n; i2++) {
            this.H[i2] = this.x.i(this.m[i2]);
        }
    }

    private void w() {
        if (this.x == null) {
            return;
        }
        if (this.H == null) {
            v();
        }
        u();
        double radians = Math.toRadians(this.w);
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f = this.y;
        float f2 = f * cos;
        float f3 = this.z;
        float f4 = (-f3) * sin;
        float f5 = f * sin;
        float f6 = f3 * cos;
        for (int i = 0; i < this.n; i++) {
            View view = this.H[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f7 = left - this.A;
            float f8 = top - this.B;
            float f9 = (((f2 * f7) + (f4 * f8)) - f7) + this.I;
            float f10 = (((f7 * f5) + (f6 * f8)) - f8) + this.J;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.z);
            view.setScaleX(this.y);
            view.setRotation(this.w);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void l(AttributeSet attributeSet) {
        super.l(attributeSet);
        this.q = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.h1) {
                    this.K = true;
                } else if (index == o22.o1) {
                    this.L = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void o(ConstraintLayout constraintLayout) {
        v();
        this.A = Float.NaN;
        this.B = Float.NaN;
        o50 b = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        b.F0(0);
        b.i0(0);
        u();
        layout(((int) this.E) - getPaddingLeft(), ((int) this.F) - getPaddingTop(), ((int) this.C) + getPaddingRight(), ((int) this.D) + getPaddingBottom());
        if (Float.isNaN(this.w)) {
            return;
        }
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x = (ConstraintLayout) getParent();
        if (this.K || this.L) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.n; i++) {
                View i2 = this.x.i(this.m[i]);
                if (i2 != null) {
                    if (this.K) {
                        i2.setVisibility(visibility);
                    }
                    if (this.L && elevation > 0.0f) {
                        i2.setTranslationZ(i2.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintLayout constraintLayout) {
        this.x = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.w = rotation;
        } else {
            if (Float.isNaN(this.w)) {
                return;
            }
            this.w = rotation;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        f();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.u = f;
        w();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.v = f;
        w();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.w = f;
        w();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.y = f;
        w();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.z = f;
        w();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.I = f;
        w();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.J = f;
        w();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        f();
    }

    protected void u() {
        if (this.x == null) {
            return;
        }
        if (this.G || Float.isNaN(this.A) || Float.isNaN(this.B)) {
            if (!Float.isNaN(this.u) && !Float.isNaN(this.v)) {
                this.B = this.v;
                this.A = this.u;
                return;
            }
            View[] k = k(this.x);
            int left = k[0].getLeft();
            int top = k[0].getTop();
            int right = k[0].getRight();
            int bottom = k[0].getBottom();
            for (int i = 0; i < this.n; i++) {
                View view = k[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.C = right;
            this.D = bottom;
            this.E = left;
            this.F = top;
            if (Float.isNaN(this.u)) {
                this.A = (left + right) / 2;
            } else {
                this.A = this.u;
            }
            if (Float.isNaN(this.v)) {
                this.B = (top + bottom) / 2;
            } else {
                this.B = this.v;
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.y = 1.0f;
        this.z = 1.0f;
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = true;
        this.H = null;
        this.I = 0.0f;
        this.J = 0.0f;
    }
}
