package defpackage;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ic3 extends is2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends ic3 {
        a() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b extends ic3 {
        String f;
        SparseArray g;
        float[] h;

        public b(String str, SparseArray sparseArray) {
            this.f = str.split(",")[1];
            this.g = sparseArray;
        }

        @Override // defpackage.is2
        public void c(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // defpackage.is2
        public void e(int i) {
            int size = this.g.size();
            int f = ((androidx.constraintlayout.widget.a) this.g.valueAt(0)).f();
            double[] dArr = new double[size];
            this.h = new float[f];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, f);
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = this.g.keyAt(i2);
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.g.valueAt(i2);
                dArr[i2] = keyAt * 0.01d;
                aVar.d(this.h);
                int i3 = 0;
                while (true) {
                    if (i3 < this.h.length) {
                        dArr2[i2][i3] = r6[i3];
                        i3++;
                    }
                }
            }
            this.a = ra0.a(i, dArr, dArr2);
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            this.a.e(f, this.h);
            ((androidx.constraintlayout.widget.a) this.g.valueAt(0)).i(view, this.h);
        }

        public void i(int i, androidx.constraintlayout.widget.a aVar) {
            this.g.append(i, aVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c extends ic3 {
        c() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setElevation(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e extends ic3 {
        e() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setPivotX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class f extends ic3 {
        f() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setPivotY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g extends ic3 {
        boolean f = false;

        g() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
                return;
            }
            if (this.f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f)));
                } catch (IllegalAccessException e) {
                    Log.e("ViewSpline", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("ViewSpline", "unable to setProgress", e2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class h extends ic3 {
        h() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class i extends ic3 {
        i() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class j extends ic3 {
        j() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class k extends ic3 {
        k() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class l extends ic3 {
        l() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class m extends ic3 {
        m() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class n extends ic3 {
        n() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class o extends ic3 {
        o() {
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    public static ic3 f(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static ic3 g(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    public abstract void h(View view, float f2);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class d extends ic3 {
        public void i(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // defpackage.ic3
        public void h(View view, float f) {
        }
    }
}
