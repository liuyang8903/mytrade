package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionTelltales extends MockView {
    Matrix A;
    int B;
    int C;
    float D;
    private Paint x;
    MotionLayout y;
    float[] z;

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new Paint();
        this.z = new float[2];
        this.A = new Matrix();
        this.B = 0;
        this.C = -65281;
        this.D = 0.25f;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yb2.i9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.j9) {
                    this.C = obtainStyledAttributes.getColor(index, this.C);
                } else if (index == yb2.l9) {
                    this.B = obtainStyledAttributes.getInt(index, this.B);
                } else if (index == yb2.k9) {
                    this.D = obtainStyledAttributes.getFloat(index, this.D);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.x.setColor(this.C);
        this.x.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.A);
        if (this.y == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.y = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (int i2 = 0; i2 < 5; i2++) {
                float f2 = fArr[i2];
                this.y.s0(this, f2, f, this.z, this.B);
                this.A.mapVectors(this.z);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.z;
                float f5 = fArr2[0];
                float f6 = this.D;
                float f7 = f4 - (fArr2[1] * f6);
                this.A.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.x);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.r = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = new Paint();
        this.z = new float[2];
        this.A = new Matrix();
        this.B = 0;
        this.C = -65281;
        this.D = 0.25f;
        a(context, attributeSet);
    }
}
