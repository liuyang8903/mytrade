package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.yb2;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.j {
    private boolean v;
    private boolean w;
    private float x;
    protected View[] y;

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = false;
        this.w = false;
        n(attributeSet);
    }

    public float getProgress() {
        return this.x;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.x8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.z8) {
                    this.v = obtainStyledAttributes.getBoolean(index, this.v);
                } else if (index == yb2.y8) {
                    this.w = obtainStyledAttributes.getBoolean(index, this.w);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f) {
        this.x = f;
        int i = 0;
        if (this.n > 0) {
            this.y = m((ConstraintLayout) getParent());
            while (i < this.n) {
                D(this.y[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                D(childAt, f);
            }
            i++;
        }
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this.w;
    }

    public boolean y() {
        return this.v;
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = false;
        this.w = false;
        n(attributeSet);
    }

    public void A(Canvas canvas) {
    }

    public void B(Canvas canvas) {
    }

    public void z(MotionLayout motionLayout) {
    }

    public void C(MotionLayout motionLayout, HashMap hashMap) {
    }

    public void D(View view, float f) {
    }

    public void c(MotionLayout motionLayout, int i) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.j
    public void b(MotionLayout motionLayout, int i, int i2) {
    }

    public void a(MotionLayout motionLayout, int i, int i2, float f) {
    }
}
