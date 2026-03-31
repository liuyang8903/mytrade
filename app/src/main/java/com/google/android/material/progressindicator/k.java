package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import com.google.android.material.progressindicator.h;
import defpackage.fj1;
import defpackage.gj1;
import defpackage.pi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k extends h {
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;
    private boolean m;
    private float n;
    Pair o;

    k(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.f = 300.0f;
        this.o = new Pair(new h.b(), new h.b());
    }

    private void j(PathMeasure pathMeasure, Path path, Pair pair, float f, float f2, float f3, float f4) {
        int i = this.m ? ((LinearProgressIndicatorSpec) this.a).j : ((LinearProgressIndicatorSpec) this.a).k;
        if (pathMeasure == this.d && i != this.l) {
            this.l = i;
            g();
        }
        path.rewind();
        float f5 = (-this.f) / 2.0f;
        boolean b = ((LinearProgressIndicatorSpec) this.a).b(this.m);
        if (b) {
            float f6 = this.f;
            float f7 = this.k;
            float f8 = f6 / f7;
            float f9 = f4 / f8;
            float f10 = f8 / (f8 + 1.0f);
            f = (f + f9) * f10;
            f2 = (f2 + f9) * f10;
            f5 -= f4 * f7;
        }
        float length = f * pathMeasure.getLength();
        float length2 = f2 * pathMeasure.getLength();
        pathMeasure.getSegment(length, length2, path, true);
        h.b bVar = (h.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.a, bVar.b);
        h.b bVar2 = (h.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.a, bVar2.b);
        this.e.reset();
        this.e.setTranslate(f5, 0.0f);
        bVar.f(f5, 0.0f);
        bVar2.f(f5, 0.0f);
        if (b) {
            float f11 = this.j * f3;
            this.e.postScale(1.0f, f11);
            bVar.e(1.0f, f11);
            bVar2.e(1.0f, f11);
        }
        path.transform(this.e);
    }

    private void k(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float f5;
        float f6;
        Paint paint2;
        Canvas canvas2;
        float a = gj1.a(f, 0.0f, 1.0f);
        float a2 = gj1.a(f2, 0.0f, 1.0f);
        float f7 = fj1.f(1.0f - this.n, 1.0f, a);
        float f8 = fj1.f(1.0f - this.n, 1.0f, a2);
        int a3 = (int) ((i2 * gj1.a(f7, 0.0f, 0.01f)) / 0.01f);
        int a4 = (int) ((i3 * (1.0f - gj1.a(f8, 0.99f, 1.0f))) / 0.01f);
        float f9 = this.f;
        int i4 = (int) ((f7 * f9) + a3);
        int i5 = (int) ((f8 * f9) - a4);
        float f10 = this.h;
        float f11 = this.i;
        if (f10 != f11) {
            float max = Math.max(f10, f11);
            float f12 = this.f;
            float f13 = max / f12;
            float f14 = fj1.f(this.h, this.i, gj1.a(i4 / f12, 0.0f, f13) / f13);
            float f15 = this.h;
            float f16 = this.i;
            float f17 = this.f;
            f6 = fj1.f(f15, f16, gj1.a((f17 - i5) / f17, 0.0f, f13) / f13);
            f5 = f14;
        } else {
            f5 = f10;
            f6 = f5;
        }
        float f18 = (-this.f) / 2.0f;
        boolean z2 = ((LinearProgressIndicatorSpec) this.a).b(this.m) && z && f3 > 0.0f;
        if (i4 <= i5) {
            float f19 = i4 + f5;
            float f20 = i5 - f6;
            float f21 = f5 * 2.0f;
            float f22 = 2.0f * f6;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.g);
            ((h.b) this.o.first).c();
            ((h.b) this.o.second).c();
            ((h.b) this.o.first).f(f19 + f18, 0.0f);
            ((h.b) this.o.second).f(f18 + f20, 0.0f);
            if (i4 == 0 && f20 + f6 < f19 + f5) {
                Pair pair = this.o;
                h.b bVar = (h.b) pair.first;
                float f23 = this.g;
                m(canvas, paint, bVar, f21, f23, f5, (h.b) pair.second, f22, f23, f6, true);
                return;
            }
            if (f19 - f5 > f20 - f6) {
                Pair pair2 = this.o;
                h.b bVar2 = (h.b) pair2.second;
                float f24 = this.g;
                m(canvas, paint, bVar2, f22, f24, f6, (h.b) pair2.first, f21, f24, f5, false);
                return;
            }
            float f25 = f6;
            float f26 = f5;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(((LinearProgressIndicatorSpec) this.a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z2) {
                paint2 = paint;
                PathMeasure pathMeasure = this.d;
                Path path = this.c;
                Pair pair3 = this.o;
                float f27 = this.f;
                j(pathMeasure, path, pair3, f19 / f27, f20 / f27, f3, f4);
                canvas2 = canvas;
                canvas2.drawPath(this.c, paint2);
            } else {
                Pair pair4 = this.o;
                Object obj = pair4.first;
                float f28 = ((h.b) obj).a[0];
                float f29 = ((h.b) obj).a[1];
                Object obj2 = pair4.second;
                canvas.drawLine(f28, f29, ((h.b) obj2).a[0], ((h.b) obj2).a[1], paint);
                paint2 = paint;
                canvas2 = canvas;
            }
            if (((LinearProgressIndicatorSpec) this.a).g()) {
                return;
            }
            if (f19 > 0.0f && f26 > 0.0f) {
                l(canvas2, paint2, (h.b) this.o.first, f21, this.g, f26);
            }
            if (f20 >= this.f || f25 <= 0.0f) {
                return;
            }
            l(canvas, paint, (h.b) this.o.second, f22, this.g, f25);
        }
    }

    private void l(Canvas canvas, Paint paint, h.b bVar, float f, float f2, float f3) {
        m(canvas, paint, bVar, f, f2, f3, null, 0.0f, 0.0f, 0.0f, false);
    }

    private void m(Canvas canvas, Paint paint, h.b bVar, float f, float f2, float f3, h.b bVar2, float f4, float f5, float f6, boolean z) {
        char c;
        float f7;
        float f8;
        float min = Math.min(f2, this.g);
        float f9 = (-f) / 2.0f;
        float f10 = (-min) / 2.0f;
        float f11 = f / 2.0f;
        float f12 = min / 2.0f;
        RectF rectF = new RectF(f9, f10, f11, f12);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (bVar2 != null) {
            float min2 = Math.min(f5, this.g);
            float min3 = Math.min(f4 / 2.0f, (f6 * min2) / this.g);
            RectF rectF2 = new RectF();
            if (z) {
                c = 0;
                float f13 = (bVar2.a[0] - min3) - (bVar.a[0] - f3);
                if (f13 > 0.0f) {
                    bVar2.f((-f13) / 2.0f, 0.0f);
                    f8 = f4 + f13;
                } else {
                    f8 = f4;
                }
                rectF2.set(0.0f, f10, f11, f12);
            } else {
                c = 0;
                float f14 = (bVar2.a[0] + min3) - (bVar.a[0] + f3);
                if (f14 < 0.0f) {
                    bVar2.f((-f14) / 2.0f, 0.0f);
                    f7 = f4 - f14;
                } else {
                    f7 = f4;
                }
                rectF2.set(f9, f10, 0.0f, f12);
                f8 = f7;
            }
            RectF rectF3 = new RectF((-f8) / 2.0f, (-min2) / 2.0f, f8 / 2.0f, min2 / 2.0f);
            float[] fArr = bVar2.a;
            canvas.translate(fArr[c], fArr[1]);
            canvas.rotate(i(bVar2.b));
            Path path = new Path();
            path.addRoundRect(rectF3, min3, min3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-i(bVar2.b));
            float[] fArr2 = bVar2.a;
            canvas.translate(-fArr2[c], -fArr2[1]);
            float[] fArr3 = bVar.a;
            canvas.translate(fArr3[c], fArr3[1]);
            canvas.rotate(i(bVar.b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f3, f3, paint);
        } else {
            float[] fArr4 = bVar.a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(i(bVar.b));
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.h
    void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        if (this.f != rect.width()) {
            this.f = rect.width();
            g();
        }
        float e = e();
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - e) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.a).q) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f2 = this.f / 2.0f;
        float f3 = e / 2.0f;
        canvas.clipRect(-f2, -f3, f2, f3);
        b bVar = this.a;
        this.g = ((LinearProgressIndicatorSpec) bVar).a * f;
        this.h = Math.min(((LinearProgressIndicatorSpec) bVar).a / 2, ((LinearProgressIndicatorSpec) bVar).a()) * f;
        b bVar2 = this.a;
        this.j = ((LinearProgressIndicatorSpec) bVar2).l * f;
        this.i = Math.min(((LinearProgressIndicatorSpec) bVar2).a / 2.0f, ((LinearProgressIndicatorSpec) bVar2).i()) * f;
        if (z || z2) {
            if ((z && ((LinearProgressIndicatorSpec) this.a).g == 2) || (z2 && ((LinearProgressIndicatorSpec) this.a).h == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && ((LinearProgressIndicatorSpec) this.a).h != 3)) {
                canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.a).a * (1.0f - f)) / 2.0f);
            }
        }
        if (z2 && ((LinearProgressIndicatorSpec) this.a).h == 3) {
            this.n = f;
        } else {
            this.n = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.h
    void b(Canvas canvas, Paint paint, int i, int i2) {
        int a = pi1.a(i, i2);
        this.m = false;
        if (((LinearProgressIndicatorSpec) this.a).r <= 0 || a == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(a);
        b bVar = this.a;
        h.b bVar2 = new h.b(new float[]{(this.f / 2.0f) - (((LinearProgressIndicatorSpec) bVar).s != null ? ((LinearProgressIndicatorSpec) bVar).s.floatValue() + (((LinearProgressIndicatorSpec) this.a).r / 2.0f) : this.g / 2.0f), 0.0f}, new float[]{1.0f, 0.0f});
        b bVar3 = this.a;
        l(canvas, paint, bVar2, ((LinearProgressIndicatorSpec) bVar3).r, ((LinearProgressIndicatorSpec) bVar3).r, (this.h * ((LinearProgressIndicatorSpec) bVar3).r) / this.g);
    }

    @Override // com.google.android.material.progressindicator.h
    void c(Canvas canvas, Paint paint, h.a aVar, int i) {
        int a = pi1.a(aVar.c, i);
        this.m = aVar.h;
        float f = aVar.a;
        float f2 = aVar.b;
        int i2 = aVar.d;
        k(canvas, paint, f, f2, a, i2, i2, aVar.e, aVar.f, true);
    }

    @Override // com.google.android.material.progressindicator.h
    void d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int a = pi1.a(i, i2);
        this.m = false;
        k(canvas, paint, f, f2, a, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.h
    int e() {
        b bVar = this.a;
        return ((LinearProgressIndicatorSpec) bVar).a + (((LinearProgressIndicatorSpec) bVar).l * 2);
    }

    @Override // com.google.android.material.progressindicator.h
    int f() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.h
    void g() {
        this.b.rewind();
        if (((LinearProgressIndicatorSpec) this.a).b(this.m)) {
            int i = this.m ? ((LinearProgressIndicatorSpec) this.a).j : ((LinearProgressIndicatorSpec) this.a).k;
            float f = this.f;
            int i2 = (int) (f / i);
            this.k = f / i2;
            for (int i3 = 0; i3 <= i2; i3++) {
                int i4 = i3 * 2;
                float f2 = i4 + 1;
                this.b.cubicTo(i4 + 0.48f, 0.0f, f2 - 0.48f, 1.0f, f2, 1.0f);
                float f3 = i4 + 2;
                this.b.cubicTo(f2 + 0.48f, 1.0f, f3 - 0.48f, 0.0f, f3, 0.0f);
            }
            this.e.reset();
            this.e.setScale(this.k / 2.0f, -2.0f);
            this.e.postTranslate(0.0f, 1.0f);
            this.b.transform(this.e);
        } else {
            this.b.lineTo(this.f, 0.0f);
        }
        this.d.setPath(this.b, false);
    }
}
