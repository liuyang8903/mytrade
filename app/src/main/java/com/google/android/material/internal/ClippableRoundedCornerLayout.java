package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {
    private Path m;
    private float n;

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a() {
        this.m = null;
        this.n = 0.0f;
        invalidate();
    }

    public void b(float f, float f2, float f3, float f4, float f5) {
        d(new RectF(f, f2, f3, f4), f5);
    }

    public void c(Rect rect, float f) {
        b(rect.left, rect.top, rect.right, rect.bottom, f);
    }

    public void d(RectF rectF, float f) {
        if (this.m == null) {
            this.m = new Path();
        }
        this.n = f;
        this.m.reset();
        this.m.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.m.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.m == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.m);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public void e(float f) {
        b(getLeft(), getTop(), getRight(), getBottom(), f);
    }

    public float getCornerRadius() {
        return this.n;
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
