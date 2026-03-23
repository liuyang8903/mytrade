package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import defpackage.x12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CropView extends View {
    private static final Paint y = new Paint();
    private Bitmap m;
    private Rect n;
    private float o;
    private float p;
    private Point q;
    private PointF r;
    private int s;
    private PointF t;
    private int u;
    private int v;
    private Point w;
    private float x;

    public CropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = null;
        this.n = new Rect();
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = new Point();
        this.r = new PointF();
        this.s = 0;
        this.t = new PointF();
        this.u = 0;
        this.v = 0;
        this.w = new Point();
        this.x = 1.0f;
        setLayerType(1, null);
    }

    private void a() {
        if (this.m == null) {
            return;
        }
        Point point = this.q;
        int i = point.x;
        int i2 = point.y;
        int width = (int) (i + (r0.getWidth() * this.o));
        int height = (int) (i2 + (this.m.getHeight() * this.o));
        if (i > 0) {
            this.q.x -= i;
        }
        if (i2 > 0) {
            this.q.y -= i2;
        }
        if (width < this.n.width()) {
            this.q.x += this.n.width() - width;
        }
        if (height < this.n.height()) {
            this.q.y += this.n.height() - height;
        }
    }

    private void b() {
        int min = (int) (Math.min(getWidth(), getHeight()) * 0.9f);
        int width = (getWidth() - min) / 2;
        int height = (getHeight() - min) / 2;
        this.n.set(width, height, width + min, height + min);
        Bitmap bitmap = this.m;
        if (bitmap == null) {
            return;
        }
        int min2 = Math.min(bitmap.getWidth(), this.m.getHeight());
        if (min2 == 0) {
            this.o = 1.0f;
        } else {
            this.o = min / min2;
        }
        this.p = this.o;
        float f = min;
        this.q.x = (int) ((f - (this.m.getWidth() * this.o)) / 2.0f);
        this.q.y = (int) ((f - (this.m.getHeight() * this.o)) / 2.0f);
    }

    private static float c(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    private float d(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float c = c(f, f2, f5, f6);
        float c2 = c(f3, f4, f7, f8);
        if (c2 <= 0.0f || c <= 0.0f) {
            return f9;
        }
        float f10 = (c2 / c) * f9;
        float f11 = this.p;
        if (f10 < f11) {
            f10 = f11;
        }
        Rect rect = this.n;
        float f12 = f - rect.left;
        float f13 = f2 - rect.top;
        Point point = this.w;
        int i = point.x;
        int i2 = (int) ((f12 - i) / f9);
        int i3 = point.y;
        int i4 = (int) ((f13 - i3) / f9);
        Point point2 = this.q;
        point2.x = (int) (i + ((((int) ((f12 - i) / f10)) - i2) * f10));
        point2.y = (int) (i3 + ((((int) ((f13 - i3) / f10)) - i4) * f10));
        return f10;
    }

    public Bitmap getResult() {
        if (this.m == null) {
            return null;
        }
        a();
        float f = -this.q.x;
        float f2 = this.o;
        int i = (int) (f / f2);
        int i2 = (int) ((-r0.y) / f2);
        int width = (int) (this.n.width() / this.o);
        int height = (int) (this.n.height() / this.o);
        try {
            try {
                return Bitmap.createBitmap(this.m, i, i2, width, height);
            } catch (OutOfMemoryError unused) {
                System.gc();
                try {
                    return Bitmap.createBitmap(this.m, i, i2, width, height);
                } catch (OutOfMemoryError unused2) {
                    Context context = getContext();
                    if (context != null) {
                        try {
                            Toast.makeText(context, x12.i, 1).show();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    return null;
                }
            }
        } catch (IllegalArgumentException unused3) {
            return null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(-16777216);
        Paint paint = y;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        Rect rect = this.n;
        canvas.translate(rect.left, rect.top);
        Point point = this.q;
        canvas.translate(point.x, point.y);
        float f = this.o;
        canvas.scale(f, f);
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        }
        canvas.restore();
        Rect rect2 = this.n;
        int i = rect2.left;
        int i2 = rect2.right;
        int i3 = rect2.top;
        int i4 = rect2.bottom;
        paint.setColor(Color.argb(180, 0, 0, 0));
        float f2 = i;
        canvas.drawRect(0.0f, 0.0f, f2, getHeight(), paint);
        float f3 = i2;
        canvas.drawRect(f3, 0.0f, getWidth(), getHeight(), paint);
        canvas.drawRect(f2, 0.0f, f3, i3, paint);
        canvas.drawRect(f2, i4, f3, getHeight(), paint);
        paint.setColor(Color.argb(180, 255, 255, 255));
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(this.n, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        b();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.v < 0) {
            this.v = 0;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.v = 1;
            int actionIndex = motionEvent.getActionIndex();
            this.s = actionIndex;
            this.r.set(motionEvent.getX(actionIndex), motionEvent.getY(this.s));
        } else if (actionMasked == 1) {
            this.v = 0;
            this.r.set(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            int i = this.v;
            if (i == 1) {
                this.q.x = (int) (r0.x + (motionEvent.getX(this.s) - this.r.x));
                Point point = this.q;
                float f = point.y;
                float y2 = motionEvent.getY(this.s);
                PointF pointF = this.r;
                point.y = (int) (f + (y2 - pointF.y));
                pointF.set(motionEvent.getX(), motionEvent.getY());
            } else if (i == 2) {
                PointF pointF2 = this.r;
                float f2 = pointF2.x;
                float f3 = pointF2.y;
                float x = motionEvent.getX(this.s);
                float y3 = motionEvent.getY(this.s);
                PointF pointF3 = this.t;
                this.o = d(f2, f3, x, y3, pointF3.x, pointF3.y, motionEvent.getX(this.u), motionEvent.getY(this.u), this.x);
            }
        } else if (actionMasked == 5) {
            this.v++;
            int actionIndex2 = motionEvent.getActionIndex();
            this.u = actionIndex2;
            this.t.set(motionEvent.getX(actionIndex2), motionEvent.getY(this.u));
            this.x = this.o;
            Point point2 = this.w;
            Point point3 = this.q;
            point2.set(point3.x, point3.y);
        } else if (actionMasked == 6) {
            this.v = 0;
            this.r.set(motionEvent.getX(this.s), motionEvent.getY(this.s));
            this.t.set(motionEvent.getX(this.u), motionEvent.getY(this.u));
        }
        a();
        invalidate();
        return true;
    }

    public void setSource(Bitmap bitmap) {
        this.m = bitmap;
        b();
        invalidate();
    }

    public CropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
        this.n = new Rect();
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = new Point();
        this.r = new PointF();
        this.s = 0;
        this.t = new PointF();
        this.u = 0;
        this.v = 0;
        this.w = new Point();
        this.x = 1.0f;
        setLayerType(1, null);
    }
}
