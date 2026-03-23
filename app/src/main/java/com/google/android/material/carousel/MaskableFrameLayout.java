package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.material.carousel.MaskableFrameLayout;
import defpackage.dj;
import defpackage.e00;
import defpackage.he2;
import defpackage.ke2;
import defpackage.le2;
import defpackage.p5;
import defpackage.qq1;
import defpackage.sd1;
import defpackage.w70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MaskableFrameLayout extends FrameLayout implements h, ke2 {
    private float m;
    private final RectF n;
    private he2 o;
    private final le2 p;
    private Boolean q;

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ w70 a(w70 w70Var) {
        return w70Var instanceof defpackage.c ? e00.b((defpackage.c) w70Var) : w70Var;
    }

    private void c() {
        this.p.f(this, this.n);
    }

    private void d() {
        if (this.m != -1.0f) {
            float b = p5.b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.m);
            setMaskRectF(new RectF(b, 0.0f, getWidth() - b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.p.e(canvas, new dj.a() { // from class: mc1
            @Override // dj.a
            public final void a(Canvas canvas2) {
                super/*android.widget.FrameLayout*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.n;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public RectF getMaskRectF() {
        return this.n;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.m;
    }

    public he2 getShapeAppearanceModel() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.q;
        if (bool != null) {
            this.p.h(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.q = Boolean.valueOf(this.p.c());
        this.p.h(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.m != -1.0f) {
            d();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.n.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.n.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setForceCompatClipping(boolean z) {
        this.p.h(this, z);
    }

    @Override // com.google.android.material.carousel.h
    public void setMaskRectF(RectF rectF) {
        this.n.set(rectF);
        c();
    }

    @Deprecated
    public void setMaskXPercentage(float f) {
        float a = sd1.a(f, 0.0f, 1.0f);
        if (this.m != a) {
            this.m = a;
            d();
        }
    }

    @Override // defpackage.ke2
    public void setShapeAppearanceModel(he2 he2Var) {
        he2 y = he2Var.y(new he2.c() { // from class: lc1
            @Override // he2.c
            public final w70 a(w70 w70Var) {
                return MaskableFrameLayout.a(w70Var);
            }
        });
        this.o = y;
        this.p.g(this, y);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = -1.0f;
        this.n = new RectF();
        this.p = le2.a(this);
        this.q = null;
        setShapeAppearanceModel(he2.f(context, attributeSet, i, 0, 0).m());
    }

    public void setOnMaskChangedListener(qq1 qq1Var) {
    }
}
