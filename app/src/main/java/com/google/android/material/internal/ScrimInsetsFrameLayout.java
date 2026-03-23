package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.aq1;
import defpackage.b22;
import defpackage.ix2;
import defpackage.j22;
import defpackage.xo2;
import defpackage.z03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {
    Drawable m;
    Rect n;
    private Rect o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements aq1 {
        a() {
        }

        @Override // defpackage.aq1
        public z03 a(View view, z03 z03Var) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.n == null) {
                scrimInsetsFrameLayout.n = new Rect();
            }
            ScrimInsetsFrameLayout.this.n.set(z03Var.j(), z03Var.l(), z03Var.k(), z03Var.i());
            ScrimInsetsFrameLayout.this.e(z03Var);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!z03Var.m() || ScrimInsetsFrameLayout.this.m == null);
            ix2.h0(ScrimInsetsFrameLayout.this);
            return z03Var.c();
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
        TypedArray i2 = xo2.i(context, attributeSet, j22.t8, i, b22.p, new int[0]);
        this.m = i2.getDrawable(j22.u8);
        i2.recycle();
        setWillNotDraw(true);
        ix2.E0(this, new a());
    }

    protected void e(z03 z03Var) {
    }
}
