package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.lb2;
import defpackage.tb2;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    Drawable m;
    Rect n;
    private Rect o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements by1 {
        a() {
        }

        @Override // defpackage.by1
        public bf3 a(View view, bf3 bf3Var) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.n == null) {
                scrimInsetsFrameLayout.n = new Rect();
            }
            ScrimInsetsFrameLayout.this.n.set(bf3Var.k(), bf3Var.m(), bf3Var.l(), bf3Var.j());
            ScrimInsetsFrameLayout.this.e(bf3Var);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!bf3Var.n() || ScrimInsetsFrameLayout.this.m == null);
            ScrimInsetsFrameLayout.this.postInvalidateOnAnimation();
            return bf3Var.c();
        }
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.n == null || this.m == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.p) {
            this.o.set(0, 0, width, this.n.top);
            this.m.setBounds(this.o);
            this.m.draw(canvas);
        }
        if (this.q) {
            this.o.set(0, height - this.n.bottom, width, height);
            this.m.setBounds(this.o);
            this.m.draw(canvas);
        }
        if (this.r) {
            Rect rect = this.o;
            Rect rect2 = this.n;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.m.setBounds(this.o);
            this.m.draw(canvas);
        }
        if (this.s) {
            Rect rect3 = this.o;
            Rect rect4 = this.n;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.m.setBounds(this.o);
            this.m.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.q = z;
    }

    public void setDrawLeftInsetForeground(boolean z) {
        this.r = z;
    }

    public void setDrawRightInsetForeground(boolean z) {
        this.s = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.p = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.m = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new Rect();
        this.p = true;
        this.q = true;
        this.r = true;
        this.s = true;
        TypedArray i2 = z03.i(context, attributeSet, tb2.F8, i, lb2.n, new int[0]);
        this.m = i2.getDrawable(tb2.G8);
        i2.recycle();
        setWillNotDraw(true);
        ab3.t0(this, new a());
    }

    protected void e(bf3 bf3Var) {
    }
}
