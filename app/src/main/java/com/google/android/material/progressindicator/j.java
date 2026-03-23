package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.g;
import defpackage.gd1;
import defpackage.rd1;
import defpackage.sd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class j extends g {
    private float b;
    private float c;
    private float d;
    private boolean e;
    private float f;

    j(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.b = 300.0f;
    }

    private void h(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        float f3;
        float a = sd1.a(f, 0.0f, 1.0f);
        float a2 = sd1.a(f2, 0.0f, 1.0f);
        float d = rd1.d(1.0f - this.f, 1.0f, a);
        float d2 = rd1.d(1.0f - this.f, 1.0f, a2);
        int a3 = (int) ((i2 * sd1.a(d, 0.0f, 0.01f)) / 0.01f);
        int a4 = (int) ((i3 * (1.0f - sd1.a(d2, 0.99f, 1.0f))) / 0.01f);
        float f4 = this.b;
        int i4 = (int) ((d * f4) + a3);
        int i5 = (int) ((d2 * f4) - a4);
        float f5 = (-f4) / 2.0f;
        if (i4 <= i5) {
            float f6 = this.d;
            float f7 = i4 + f6;
            float f8 = i5 - f6;
            float f9 = f6 * 2.0f;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.c);
            if (f7 >= f8) {
                j(canvas, paint, new PointF(f7 + f5, 0.0f), new PointF(f8 + f5, 0.0f), f9, this.c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f10 = f7 + f5;
            float f11 = f8 + f5;
            canvas.drawLine(f10, 0.0f, f11, 0.0f, paint);
            if (this.e || this.d <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f7 > 0.0f) {
                f3 = f9;
                i(canvas, paint, new PointF(f10, 0.0f), f3, this.c);
            } else {
                f3 = f9;
            }
            if (f8 < this.b) {
                i(canvas, paint, new PointF(f11, 0.0f), f3, this.c);
            }
        }
    }

    private void i(Canvas canvas, Paint paint, PointF pointF, float f, float f2) {
        j(canvas, paint, pointF, null, f, f2);
    }

    private void j(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f, float f2) {
        float min = Math.min(f2, this.c);
        float f3 = f / 2.0f;
        float min2 = Math.min(f3, (this.d * min) / this.c);
        RectF rectF = new RectF((-f) / 2.0f, (-min) / 2.0f, f3, min / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, min2, min2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.g
    void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        this.b = rect.width();
        float f2 = ((LinearProgressIndicatorSpec) this.a).a;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - f2) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.a).j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f3 = this.b / 2.0f;
        float f4 = f2 / 2.0f;
        canvas.clipRect(-f3, -f4, f3, f4);
        b bVar = this.a;
        this.e = ((LinearProgressIndicatorSpec) bVar).a / 2 == ((LinearProgressIndicatorSpec) bVar).b;
        this.c = ((LinearProgressIndicatorSpec) bVar).a * f;
        this.d = Math.min(((LinearProgressIndicatorSpec) bVar).a / 2, ((LinearProgressIndicatorSpec) bVar).b) * f;
        if (z || z2) {
            if ((z && ((LinearProgressIndicatorSpec) this.a).e == 2) || (z2 && ((LinearProgressIndicatorSpec) this.a).f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && ((LinearProgressIndicatorSpec) this.a).f != 3)) {
                canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.a).a * (1.0f - f)) / 2.0f);
            }
        }
        if (z2 && ((LinearProgressIndicatorSpec) this.a).f == 3) {
            this.f = f;
        } else {
            this.f = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.g
    void b(Canvas canvas, Paint paint, int i, int i2) {
        int a = gd1.a(i, i2);
        if (((LinearProgressIndicatorSpec) this.a).k <= 0 || a == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(a);
        PointF pointF = new PointF((this.b / 2.0f) - (this.c / 2.0f), 0.0f);
        b bVar = this.a;
        i(canvas, paint, pointF, ((LinearProgressIndicatorSpec) bVar).k, ((LinearProgressIndicatorSpec) bVar).k);
    }

    @Override // com.google.android.material.progressindicator.g
    void c(Canvas canvas, Paint paint, g.a aVar, int i) {
        int a = gd1.a(aVar.c, i);
        float f = aVar.a;
        float f2 = aVar.b;
        int i2 = aVar.d;
        h(canvas, paint, f, f2, a, i2, i2);
    }

    @Override // com.google.android.material.progressindicator.g
    void d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        h(canvas, paint, f, f2, gd1.a(i, i2), i3, i3);
    }

    @Override // com.google.android.material.progressindicator.g
    int e() {
        return ((LinearProgressIndicatorSpec) this.a).a;
    }

    @Override // com.google.android.material.progressindicator.g
    int f() {
        return -1;
    }
}
