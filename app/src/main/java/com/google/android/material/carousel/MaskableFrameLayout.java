package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.google.android.material.carousel.MaskableFrameLayout;
import defpackage.c90;
import defpackage.gj1;
import defpackage.jp2;
import defpackage.mp2;
import defpackage.np2;
import defpackage.q5;
import defpackage.ry1;
import defpackage.uj;
import defpackage.x00;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaskableFrameLayout extends FrameLayout implements g, mp2 {
    private float m;
    private final RectF n;
    private final Rect o;
    private jp2 p;
    private final np2 q;
    private Boolean r;
    private View.OnHoverListener s;
    private boolean t;

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ c90 a(c90 c90Var) {
        return c90Var instanceof defpackage.c ? x00.b((defpackage.c) c90Var) : c90Var;
    }

    private void c() {
        this.q.f(this, this.n);
    }

    private void d() {
        if (this.m != -1.0f) {
            float b = q5.b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.m);
            setMaskRectF(new RectF(b, 0.0f, getWidth() - b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.q.e(canvas, new uj.a() { // from class: th1
            @Override // uj.a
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

    public jp2 getShapeAppearanceModel() {
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.r;
        if (bool != null) {
            this.q.h(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.r = Boolean.valueOf(this.q.c());
        this.q.h(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!this.n.isEmpty() && (action == 9 || action == 10 || action == 7)) {
            if (!this.n.contains(motionEvent.getX(), motionEvent.getY())) {
                if (this.t && this.s != null) {
                    motionEvent.setAction(10);
                    this.s.onHover(this, motionEvent);
                }
                this.t = false;
                return false;
            }
        }
        if (this.s != null) {
            if (!this.t && action == 7) {
                motionEvent.setAction(9);
                this.t = true;
            }
            if (action == 7 || action == 9) {
                this.t = true;
            }
            this.s.onHover(this, motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.getBoundsInScreen(this.o);
        if (getX() > 0.0f) {
            this.o.left = (int) (r0.left + this.n.left);
        }
        if (getY() > 0.0f) {
            this.o.top = (int) (r0.top + this.n.top);
        }
        Rect rect = this.o;
        rect.right = rect.left + Math.round(this.n.width());
        Rect rect2 = this.o;
        rect2.bottom = rect2.top + Math.round(this.n.height());
        accessibilityNodeInfo.setBoundsInScreen(this.o);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.n.isEmpty()) {
            if (!this.n.contains(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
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
        this.q.h(this, z);
    }

    @Override // com.google.android.material.carousel.g
    public void setMaskRectF(RectF rectF) {
        this.n.set(rectF);
        c();
    }

    @Deprecated
    public void setMaskXPercentage(float f) {
        float a = gj1.a(f, 0.0f, 1.0f);
        if (this.m != a) {
            this.m = a;
            d();
        }
    }

    @Override // android.view.View
    public void setOnHoverListener(View.OnHoverListener onHoverListener) {
        this.s = onHoverListener;
    }

    @Override // defpackage.mp2
    public void setShapeAppearanceModel(jp2 jp2Var) {
        jp2 z = jp2Var.z(new jp2.c() { // from class: sh1
            @Override // jp2.c
            public final c90 a(c90 c90Var) {
                return MaskableFrameLayout.a(c90Var);
            }
        });
        this.p = z;
        this.q.g(this, z);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = -1.0f;
        this.n = new RectF();
        this.o = new Rect();
        this.q = np2.a(this);
        this.r = null;
        this.t = false;
        setShapeAppearanceModel(jp2.f(context, attributeSet, i, 0, 0).m());
    }

    public void setOnMaskChangedListener(ry1 ry1Var) {
    }
}
