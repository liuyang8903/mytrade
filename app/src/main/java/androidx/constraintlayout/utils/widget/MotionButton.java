package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionButton extends AppCompatButton {
    private float p;
    private float q;
    private Path r;
    ViewOutlineProvider s;
    RectF t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), (Math.min(r3, r4) * MotionButton.this.p) / 2.0f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.q);
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = 0.0f;
        this.q = Float.NaN;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.H5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.R5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == yb2.S5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.q;
    }

    public float getRoundPercent() {
        return this.p;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.q = f;
            float f2 = this.p;
            this.p = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.q != f;
        this.q = f;
        if (f != 0.0f) {
            if (this.r == null) {
                this.r = new Path();
            }
            if (this.t == null) {
                this.t = new RectF();
            }
            if (this.s == null) {
                b bVar = new b();
                this.s = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.t.set(0.0f, 0.0f, getWidth(), getHeight());
            this.r.reset();
            Path path = this.r;
            RectF rectF = this.t;
            float f3 = this.q;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.p != f;
        this.p = f;
        if (f != 0.0f) {
            if (this.r == null) {
                this.r = new Path();
            }
            if (this.t == null) {
                this.t = new RectF();
            }
            if (this.s == null) {
                a aVar = new a();
                this.s = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.p) / 2.0f;
            this.t.set(0.0f, 0.0f, width, height);
            this.r.reset();
            this.r.addRoundRect(this.t, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = 0.0f;
        this.q = Float.NaN;
        c(context, attributeSet);
    }
}
