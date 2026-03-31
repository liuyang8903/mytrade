package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import com.google.android.material.progressindicator.h;
import defpackage.fj1;
import defpackage.gj1;
import defpackage.pi1;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c extends h {
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;
    private float m;
    private boolean n;
    private float o;
    private final RectF p;
    private final Pair q;

    c(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.p = new RectF();
        this.q = new Pair(new h.b(), new h.b());
    }

    private void j(Path path, h.b bVar, h.b bVar2) {
        float f = (this.j / 2.0f) * 0.48f;
        h.b bVar3 = new h.b(this, bVar);
        h.b bVar4 = new h.b(this, bVar2);
        bVar3.b(f);
        bVar4.b(-f);
        float[] fArr = bVar3.a;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float[] fArr2 = bVar4.a;
        float f4 = fArr2[0];
        float f5 = fArr2[1];
        float[] fArr3 = bVar2.a;
        path.cubicTo(f2, f3, f4, f5, fArr3[0], fArr3[1]);
    }

    private void k(PathMeasure pathMeasure, Path path, Pair pair, float f, float f2, float f3, float f4) {
        float f5 = this.h * f3;
        int i = this.n ? ((CircularProgressIndicatorSpec) this.a).j : ((CircularProgressIndicatorSpec) this.a).k;
        float f6 = this.i;
        if (f6 != this.m || (pathMeasure == this.d && (f5 != this.k || i != this.l))) {
            this.k = f5;
            this.l = i;
            this.m = f6;
            g();
        }
        path.rewind();
        float f7 = 0.0f;
        float a = gj1.a(f2, 0.0f, 1.0f);
        if (((CircularProgressIndicatorSpec) this.a).b(this.n)) {
            float f8 = f4 / ((float) ((this.i * 6.283185307179586d) / this.j));
            f += f8;
            f7 = 0.0f - (f8 * 360.0f);
        }
        float f9 = f % 1.0f;
        float length = (pathMeasure.getLength() * f9) / 2.0f;
        float length2 = ((f9 + a) * pathMeasure.getLength()) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        h.b bVar = (h.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.a, bVar.b);
        h.b bVar2 = (h.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.a, bVar2.b);
        this.e.reset();
        this.e.setRotate(f7);
        bVar.d(f7);
        bVar2.d(f7);
        path.transform(this.e);
    }

    private void l(PathMeasure pathMeasure, Path path, float f) {
        path.rewind();
        float length = pathMeasure.getLength();
        int max = Math.max(3, (int) ((length / (this.n ? ((CircularProgressIndicatorSpec) this.a).j : ((CircularProgressIndicatorSpec) this.a).k)) / 2.0f)) * 2;
        this.j = length / max;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < max; i++) {
            h.b bVar = new h.b();
            float f2 = i;
            pathMeasure.getPosTan(this.j * f2, bVar.a, bVar.b);
            h.b bVar2 = new h.b();
            float f3 = this.j;
            pathMeasure.getPosTan((f2 * f3) + (f3 / 2.0f), bVar2.a, bVar2.b);
            arrayList.add(bVar);
            bVar2.a(f * 2.0f);
            arrayList.add(bVar2);
        }
        arrayList.add((h.b) arrayList.get(0));
        h.b bVar3 = (h.b) arrayList.get(0);
        float[] fArr = bVar3.a;
        int i2 = 1;
        path.moveTo(fArr[0], fArr[1]);
        while (i2 < arrayList.size()) {
            h.b bVar4 = (h.b) arrayList.get(i2);
            j(path, bVar3, bVar4);
            i2++;
            bVar3 = bVar4;
        }
    }

    private void m(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float f5 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f6 = f % 1.0f;
        if (f6 < 0.0f) {
            f6 += 1.0f;
        }
        if (this.o < 1.0f) {
            float f7 = f6 + f5;
            if (f7 > 1.0f) {
                m(canvas, paint, f6, 1.0f, i, i2, 0, f3, f4, z);
                m(canvas, paint, 1.0f, f7, i, 0, i3, f3, f4, z);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.g / this.i);
        float f8 = f5 - 0.99f;
        if (f8 >= 0.0f) {
            float f9 = ((f8 * degrees) / 180.0f) / 0.01f;
            f5 += f9;
            if (!z) {
                f6 -= f9 / 2.0f;
            }
        }
        float f10 = fj1.f(1.0f - this.o, 1.0f, f6);
        float f11 = fj1.f(0.0f, this.o, f5);
        float degrees2 = (float) Math.toDegrees(i2 / this.i);
        float degrees3 = ((f11 * 360.0f) - degrees2) - ((float) Math.toDegrees(i3 / this.i));
        float f12 = (f10 * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        boolean z2 = ((CircularProgressIndicatorSpec) this.a).b(this.n) && z && f3 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.f);
        float f13 = this.g * 2.0f;
        float f14 = degrees * 2.0f;
        if (degrees3 < f14) {
            float f15 = degrees3 / f14;
            float f16 = f12 + (degrees * f15);
            h.b bVar = new h.b();
            if (z2) {
                float length = ((f16 / 360.0f) * this.d.getLength()) / 2.0f;
                float f17 = this.h * f3;
                float f18 = this.i;
                if (f18 != this.m || f17 != this.k) {
                    this.k = f17;
                    this.m = f18;
                    g();
                }
                this.d.getPosTan(length, bVar.a, bVar.b);
            } else {
                bVar.d(f16 + 90.0f);
                bVar.a(-this.i);
            }
            paint.setStyle(Paint.Style.FILL);
            o(canvas, paint, bVar, f13, this.f, f15);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(((CircularProgressIndicatorSpec) this.a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f19 = f12 + degrees;
        float f20 = degrees3 - f14;
        ((h.b) this.q.first).c();
        ((h.b) this.q.second).c();
        if (z2) {
            k(this.d, this.c, this.q, f19 / 360.0f, f20 / 360.0f, f3, f4);
            canvas.drawPath(this.c, paint);
        } else {
            ((h.b) this.q.first).d(f19 + 90.0f);
            ((h.b) this.q.first).a(-this.i);
            ((h.b) this.q.second).d(f19 + f20 + 90.0f);
            ((h.b) this.q.second).a(-this.i);
            RectF rectF = this.p;
            float f21 = this.i;
            rectF.set(-f21, -f21, f21, f21);
            canvas.drawArc(this.p, f19, f20, false, paint);
        }
        if (((CircularProgressIndicatorSpec) this.a).g() || this.g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        n(canvas, paint, (h.b) this.q.first, f13, this.f);
        n(canvas, paint, (h.b) this.q.second, f13, this.f);
    }

    private void n(Canvas canvas, Paint paint, h.b bVar, float f, float f2) {
        o(canvas, paint, bVar, f, f2, 1.0f);
    }

    private void o(Canvas canvas, Paint paint, h.b bVar, float f, float f2, float f3) {
        float min = Math.min(f2, this.f);
        float f4 = f / 2.0f;
        float min2 = Math.min(f4, (this.g * min) / this.f);
        RectF rectF = new RectF((-f) / 2.0f, (-min) / 2.0f, f4, min / 2.0f);
        canvas.save();
        float[] fArr = bVar.a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i(bVar.b));
        canvas.scale(f3, f3);
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    private int p() {
        b bVar = this.a;
        return ((CircularProgressIndicatorSpec) bVar).p + (((CircularProgressIndicatorSpec) bVar).q * 2);
    }

    @Override // com.google.android.material.progressindicator.h
    void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        float width = rect.width() / f();
        float height = rect.height() / e();
        b bVar = this.a;
        float f2 = (((CircularProgressIndicatorSpec) bVar).p / 2.0f) + ((CircularProgressIndicatorSpec) bVar).q;
        canvas.translate((f2 * width) + rect.left, (f2 * height) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(width, height);
        if (((CircularProgressIndicatorSpec) this.a).r != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        b bVar2 = this.a;
        this.f = ((CircularProgressIndicatorSpec) bVar2).a * f;
        this.g = Math.min(((CircularProgressIndicatorSpec) bVar2).a / 2, ((CircularProgressIndicatorSpec) bVar2).a()) * f;
        b bVar3 = this.a;
        this.h = ((CircularProgressIndicatorSpec) bVar3).l * f;
        float f4 = (((CircularProgressIndicatorSpec) bVar3).p - ((CircularProgressIndicatorSpec) bVar3).a) / 2.0f;
        this.i = f4;
        if (z || z2) {
            float f5 = ((1.0f - f) * ((CircularProgressIndicatorSpec) bVar3).a) / 2.0f;
            if ((z && ((CircularProgressIndicatorSpec) bVar3).g == 2) || (z2 && ((CircularProgressIndicatorSpec) bVar3).h == 1)) {
                this.i = f4 + f5;
            } else if ((z && ((CircularProgressIndicatorSpec) bVar3).g == 1) || (z2 && ((CircularProgressIndicatorSpec) bVar3).h == 2)) {
                this.i = f4 - f5;
            }
        }
        if (z2 && ((CircularProgressIndicatorSpec) bVar3).h == 3) {
            this.o = f;
        } else {
            this.o = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.h
    void c(Canvas canvas, Paint paint, h.a aVar, int i) {
        int a = pi1.a(aVar.c, i);
        canvas.save();
        canvas.rotate(aVar.g);
        this.n = aVar.h;
        float f = aVar.a;
        float f2 = aVar.b;
        int i2 = aVar.d;
        m(canvas, paint, f, f2, a, i2, i2, aVar.e, aVar.f, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.h
    void d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int a = pi1.a(i, i2);
        this.n = false;
        m(canvas, paint, f, f2, a, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.h
    int e() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.h
    int f() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.h
    void g() {
        this.b.rewind();
        this.b.moveTo(1.0f, 0.0f);
        for (int i = 0; i < 2; i++) {
            this.b.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.b.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.b.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.e.reset();
        Matrix matrix = this.e;
        float f = this.i;
        matrix.setScale(f, f);
        this.b.transform(this.e);
        if (((CircularProgressIndicatorSpec) this.a).b(this.n)) {
            this.d.setPath(this.b, false);
            l(this.d, this.b, this.k);
        }
        this.d.setPath(this.b, false);
    }

    @Override // com.google.android.material.progressindicator.h
    void b(Canvas canvas, Paint paint, int i, int i2) {
    }
}
