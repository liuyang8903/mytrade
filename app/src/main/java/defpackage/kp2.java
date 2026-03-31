package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class kp2 {
    private final lp2[] a = new lp2[4];
    private final Matrix[] b = new Matrix[4];
    private final Matrix[] c = new Matrix[4];
    private final PointF d = new PointF();
    private final Path e = new Path();
    private final Path f = new Path();
    private final lp2 g = new lp2();
    private final float[] h = new float[2];
    private final float[] i = new float[2];
    private final Path j = new Path();
    private final Path k = new Path();
    private boolean l = true;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a {
        static final kp2 a = new kp2();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a(lp2 lp2Var, Matrix matrix, int i);

        void b(lp2 lp2Var, Matrix matrix, int i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c {
        public final jp2 a;
        public final Path b;
        public final RectF c;
        public final b d;
        public final float e;

        c(jp2 jp2Var, float f, RectF rectF, b bVar, Path path) {
            this.d = bVar;
            this.a = jp2Var;
            this.e = f;
            this.c = rectF;
            this.b = path;
        }
    }

    public kp2() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new lp2();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    private float a(int i) {
        return ((i + 1) % 4) * 90;
    }

    private void b(c cVar, int i) {
        this.h[0] = this.a[i].k();
        this.h[1] = this.a[i].l();
        this.b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = cVar.b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].d(this.b[i], cVar.b);
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.a(this.a[i], this.b[i], i);
        }
    }

    private void c(c cVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        this.i[0] = this.a[i2].k();
        this.i[1] = this.a[i2].l();
        this.b[i2].mapPoints(this.i);
        float f = this.h[0];
        float[] fArr = this.i;
        float max = Math.max(((float) Math.hypot(f - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float j = j(cVar.c, i);
        this.g.n(0.0f, 0.0f);
        lj0 k = k(i, cVar.a);
        k.d(max, j, cVar.e, this.g);
        this.j.reset();
        this.g.d(this.c[i], this.j);
        if (this.l && (k.a() || m(this.j, i) || m(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.k();
            this.h[1] = this.g.l();
            this.c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr2 = this.h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.g.d(this.c[i], this.e);
        } else {
            this.g.d(this.c[i], cVar.b);
        }
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.b(this.g, this.c[i], i);
        }
    }

    private void g(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private d90 i(int i, jp2 jp2Var) {
        return i != 1 ? i != 2 ? i != 3 ? jp2Var.s() : jp2Var.q() : jp2Var.i() : jp2Var.k();
    }

    private float j(RectF rectF, int i) {
        float[] fArr = this.h;
        lp2 lp2Var = this.a[i];
        fArr[0] = lp2Var.c;
        fArr[1] = lp2Var.d;
        this.b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
    }

    private lj0 k(int i, jp2 jp2Var) {
        return i != 1 ? i != 2 ? i != 3 ? jp2Var.o() : jp2Var.p() : jp2Var.n() : jp2Var.h();
    }

    public static kp2 l() {
        return a.a;
    }

    private boolean m(Path path, int i) {
        this.k.reset();
        this.a[i].d(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void n(c cVar, int i, float[] fArr) {
        i(i, cVar.a).b(this.a[i], 90.0f, cVar.e, cVar.c, fArr == null ? h(i, cVar.a) : new x00(fArr[i]));
        float a2 = a(i);
        this.b[i].reset();
        g(i, cVar.c, this.d);
        Matrix matrix = this.b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i].preRotate(a2);
    }

    private void o(int i) {
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        float a2 = a(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(a2);
    }

    public void d(jp2 jp2Var, float f, RectF rectF, b bVar, Path path) {
        f(jp2Var, null, f, rectF, bVar, path);
    }

    public void e(jp2 jp2Var, float f, RectF rectF, Path path) {
        d(jp2Var, f, rectF, null, path);
    }

    public void f(jp2 jp2Var, float[] fArr, float f, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(jp2Var, f, rectF, bVar, path);
        for (int i = 0; i < 4; i++) {
            n(cVar, i, fArr);
            o(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(cVar, i2);
            c(cVar, i2);
        }
        path.close();
        this.e.close();
        if (this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path.Op.UNION);
    }

    c90 h(int i, jp2 jp2Var) {
        return i != 1 ? i != 2 ? i != 3 ? jp2Var.t() : jp2Var.r() : jp2Var.j() : jp2Var.l();
    }
}
