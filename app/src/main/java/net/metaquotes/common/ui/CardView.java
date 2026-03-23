package net.metaquotes.common.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import defpackage.l22;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    private int A;
    private float B;
    private float C;
    private int D;
    private final Runnable E;
    private boolean F;
    private net.metaquotes.common.ui.a m;
    private int n;
    private float o;
    private float p;
    private float q;
    private Paint r;
    private int s;
    private int t;
    private int u;
    private int v;
    private Handler w;
    private float x;
    private boolean y;
    private boolean z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CardView.this.invalidate();
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(float f, float f2) {
        this.x = Math.max(this.s, this.t);
        this.B = f;
        this.C = f2;
        this.y = true;
        this.z = false;
        invalidate();
    }

    private void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l22.D);
            this.n = obtainStyledAttributes.getColor(2, this.n);
            this.o = obtainStyledAttributes.getDimension(5, this.o);
            this.p = obtainStyledAttributes.getDimension(4, this.p);
            this.q = obtainStyledAttributes.getDimension(3, this.q);
            int i = this.n;
            this.D = i;
            this.D = obtainStyledAttributes.getColor(15, i);
            this.v = obtainStyledAttributes.getColor(14, this.v);
            this.u = obtainStyledAttributes.getColor(16, this.u);
            obtainStyledAttributes.recycle();
        }
        this.w = new Handler();
        Paint paint = new Paint();
        this.r = paint;
        paint.setAlpha(this.v);
        this.r.setColor(this.D);
        this.r.setAntiAlias(true);
        this.r.setStyle(Paint.Style.FILL);
        setClickable(true);
        setFocusable(true);
        setWillNotDraw(false);
        if (getBackground() == null) {
            Resources resources = getResources();
            int i2 = this.n;
            float f = this.p;
            float f2 = this.o;
            net.metaquotes.common.ui.a aVar = new net.metaquotes.common.ui.a(resources, i2, f, f2, f2);
            this.m = aVar;
            setBackgroundDrawable(aVar);
        }
    }

    private boolean c(float f) {
        RectF rectF;
        net.metaquotes.common.ui.a aVar = this.m;
        if (aVar == null || (rectF = aVar.e) == null) {
            return true;
        }
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        float f6 = this.B;
        float f7 = (f2 - f6) * (f2 - f6);
        float f8 = this.C;
        float f9 = f * f;
        return f7 + ((f3 - f8) * (f3 - f8)) < f9 && ((f4 - f6) * (f4 - f6)) + ((f5 - f8) * (f5 - f8)) < f9 && ((f2 - f6) * (f2 - f6)) + ((f5 - f8) * (f5 - f8)) < f9 && ((f4 - f6) * (f4 - f6)) + ((f3 - f8) * (f3 - f8)) < f9;
    }

    private boolean d(float f, float f2) {
        net.metaquotes.common.ui.a aVar = this.m;
        return (aVar == null || aVar.e.isEmpty()) ? f < 0.0f || f > ((float) getWidth()) || f2 < 0.0f || f2 > ((float) getHeight()) : !this.m.e.contains((int) f, (int) f2);
    }

    private void e(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.F = true;
            a(motionEvent.getX(), motionEvent.getY());
        } else if (action != 2) {
            if (this.z) {
                return;
            }
            this.z = true;
        } else {
            if (!d(motionEvent.getX(), motionEvent.getY()) || this.z) {
                return;
            }
            this.z = true;
        }
    }

    private void f() {
        this.F = false;
        setAlpha(1.0f);
        this.y = false;
        this.A = 0;
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.F && getAlpha() > 0.4f) {
            setAlpha(getAlpha() - 0.05f);
        }
        float f = (this.x * (this.A * 10.0f)) / this.u;
        int i = this.z ? 4 : 1;
        if (c(f) && this.z) {
            f();
        }
        if (this.y) {
            this.w.postDelayed(this.E, 10L);
            net.metaquotes.common.ui.a aVar = this.m;
            if (aVar == null || aVar.e.isEmpty()) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
            } else {
                canvas.clipRect(this.m.e);
            }
            canvas.drawCircle(this.B, this.C, f, this.r);
            if (this.r.getAlpha() > 0.4f) {
                this.r.setAlpha((int) (this.v - 0.05f));
            }
            this.A += i;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.s = i;
        this.t = i2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable instanceof net.metaquotes.common.ui.a) {
            this.m = (net.metaquotes.common.ui.a) drawable;
        } else {
            this.m = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 2.0f;
        this.p = 2.0f;
        this.q = 0.0f;
        this.u = 400;
        this.v = ChatMessage.IS_IMAGE;
        this.x = 0.0f;
        this.y = false;
        this.z = false;
        this.A = 0;
        this.B = -1.0f;
        this.C = -1.0f;
        this.E = new a();
        this.F = false;
        b(context, attributeSet);
    }
}
