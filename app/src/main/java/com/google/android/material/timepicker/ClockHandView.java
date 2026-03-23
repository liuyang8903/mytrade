package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.az2;
import defpackage.b22;
import defpackage.c02;
import defpackage.ix2;
import defpackage.j22;
import defpackage.o02;
import defpackage.p5;
import defpackage.qg1;
import defpackage.rd1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ClockHandView extends View {
    private final int A;
    private float B;
    private boolean C;
    private double D;
    private int E;
    private int F;
    private final int m;
    private final TimeInterpolator n;
    private final ValueAnimator o;
    private boolean p;
    private float q;
    private float r;
    private boolean s;
    private final int t;
    private boolean u;
    private final List v;
    private final int w;
    private final float x;
    private final Paint y;
    private final RectF z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.P);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f, float f2) {
        this.F = rd1.a((float) (getWidth() / 2), (float) (getHeight() / 2), f, f2) > ((float) h(2)) + az2.g(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float h = h(this.F);
        float cos = (((float) Math.cos(this.D)) * h) + f;
        float f2 = height;
        float sin = (h * ((float) Math.sin(this.D))) + f2;
        this.y.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.w, this.y);
        double sin2 = Math.sin(this.D);
        double cos2 = Math.cos(this.D);
        this.y.setStrokeWidth(this.A);
        canvas.drawLine(f, f2, width + ((int) (cos2 * r2)), height + ((int) (r2 * sin2)), this.y);
        canvas.drawCircle(f, f2, this.x, this.y);
    }

    private int f(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    private int h(int i) {
        return i == 2 ? Math.round(this.E * 0.66f) : this.E;
    }

    private Pair j(float f) {
        float g = g();
        if (Math.abs(g - f) > 180.0f) {
            if (g > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (g < 180.0f && f > 180.0f) {
                g += 360.0f;
            }
        }
        return new Pair(Float.valueOf(g), Float.valueOf(f));
    }

    private boolean k(float f, float f2, boolean z, boolean z2, boolean z3) {
        float f3 = f(f, f2);
        boolean z4 = false;
        boolean z5 = g() != f3;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.p) {
            z4 = true;
        }
        n(f3, z4);
        return true;
    }

    private void o(float f, boolean z) {
        float f2 = f % 360.0f;
        this.B = f2;
        this.D = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float h = h(this.F);
        float cos = width + (((float) Math.cos(this.D)) * h);
        float sin = height + (h * ((float) Math.sin(this.D)));
        RectF rectF = this.z;
        int i = this.w;
        rectF.set(cos - i, sin - i, cos + i, sin + i);
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f2, z);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.v.add(bVar);
    }

    public RectF e() {
        return this.z;
    }

    public float g() {
        return this.B;
    }

    public int i() {
        return this.w;
    }

    public void l(int i) {
        this.E = i;
        invalidate();
    }

    public void m(float f) {
        n(f, false);
    }

    public void n(float f, boolean z) {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            o(f, false);
            return;
        }
        Pair j = j(f);
        this.o.setFloatValues(((Float) j.first).floatValue(), ((Float) j.second).floatValue());
        this.o.setDuration(this.m);
        this.o.setInterpolator(this.n);
        this.o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(ClockHandView.this, valueAnimator2);
            }
        });
        this.o.addListener(new a());
        this.o.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.o.isRunning()) {
            return;
        }
        m(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.q = x;
            this.r = y;
            this.s = true;
            this.C = false;
            z = false;
            z2 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.q);
                int i2 = (int) (y - this.r);
                this.s = (i * i) + (i2 * i2) > this.t;
                z = this.C;
                boolean z4 = actionMasked == 1;
                if (this.u) {
                    c(x, y);
                }
                z3 = z4;
                z2 = false;
                this.C |= k(x, y, z, z2, z3);
                return true;
            }
            z = false;
            z2 = false;
        }
        z3 = false;
        this.C |= k(x, y, z, z2, z3);
        return true;
    }

    void p(boolean z) {
        if (this.u && !z) {
            this.F = 1;
        }
        this.u = z;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new ValueAnimator();
        this.v = new ArrayList();
        Paint paint = new Paint();
        this.y = paint;
        this.z = new RectF();
        this.F = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j22.x2, i, b22.R);
        this.m = qg1.f(context, c02.V, 200);
        this.n = qg1.g(context, c02.f0, p5.b);
        this.E = obtainStyledAttributes.getDimensionPixelSize(j22.z2, 0);
        this.w = obtainStyledAttributes.getDimensionPixelSize(j22.A2, 0);
        this.A = getResources().getDimensionPixelSize(o02.R);
        this.x = r7.getDimensionPixelSize(o02.P);
        int color = obtainStyledAttributes.getColor(j22.y2, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m(0.0f);
        this.t = ViewConfiguration.get(context).getScaledTouchSlop();
        ix2.A0(this, 2);
        obtainStyledAttributes.recycle();
    }
}
