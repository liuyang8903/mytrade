package com.google.android.material.loadingindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import defpackage.aj1;
import defpackage.dg2;
import defpackage.fj1;
import defpackage.lm1;
import defpackage.pi1;
import defpackage.rp2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class c {
    private static final dg2[] d;
    private static final lm1[] e;
    LoadingIndicatorSpec a;
    final Path b = new Path();
    final Matrix c = new Matrix();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class a {
        int a;
        float b;
        float c;

        protected a() {
        }
    }

    static {
        int i = 0;
        dg2[] dg2VarArr = {aj1.Q(aj1.E, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.y, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.r, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.n, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.t, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.v, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), aj1.Q(aj1.m, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
        d = dg2VarArr;
        e = new lm1[dg2VarArr.length];
        while (true) {
            dg2[] dg2VarArr2 = d;
            if (i >= dg2VarArr2.length) {
                return;
            }
            int i2 = i + 1;
            e[i] = new lm1(dg2VarArr2[i], dg2VarArr2[i2 % dg2VarArr2.length]);
            i = i2;
        }
    }

    public c(LoadingIndicatorSpec loadingIndicatorSpec) {
        this.a = loadingIndicatorSpec;
    }

    void a(Canvas canvas, Rect rect) {
        canvas.translate(rect.centerX(), rect.centerY());
        if (this.a.a) {
            float min = Math.min(rect.width() / e(), rect.height() / d());
            canvas.scale(min, min);
        }
        canvas.clipRect((-e()) / 2.0f, (-d()) / 2.0f, e() / 2.0f, d() / 2.0f);
        canvas.rotate(-90.0f);
    }

    void b(Canvas canvas, Paint paint, int i, int i2) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.a;
        float min = Math.min(loadingIndicatorSpec.c, loadingIndicatorSpec.d) / 2.0f;
        paint.setColor(pi1.a(i, i2));
        paint.setStyle(Paint.Style.FILL);
        LoadingIndicatorSpec loadingIndicatorSpec2 = this.a;
        canvas.drawRoundRect(new RectF((-r2) / 2.0f, (-r9) / 2.0f, loadingIndicatorSpec2.c / 2.0f, loadingIndicatorSpec2.d / 2.0f), min, min, paint);
    }

    void c(Canvas canvas, Paint paint, a aVar, int i) {
        paint.setColor(pi1.a(aVar.a, i));
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(aVar.c);
        this.b.rewind();
        int floor = (int) Math.floor(aVar.b);
        lm1[] lm1VarArr = e;
        rp2.b(lm1VarArr[fj1.d(floor, lm1VarArr.length)], aVar.b - floor, this.b);
        Matrix matrix = this.c;
        int i2 = this.a.b;
        matrix.setScale(i2 / 2.0f, i2 / 2.0f);
        this.b.transform(this.c);
        canvas.drawPath(this.b, paint);
        canvas.restore();
    }

    int d() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.a;
        return Math.max(loadingIndicatorSpec.c, loadingIndicatorSpec.b);
    }

    int e() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.a;
        return Math.max(loadingIndicatorSpec.d, loadingIndicatorSpec.b);
    }
}
