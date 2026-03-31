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
public abstract class kc3 extends x13 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends kc3 {
        a() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setAlpha(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b extends kc3 {
        String l;
        SparseArray m;
        SparseArray n = new SparseArray();
        float[] o;
        float[] p;

        public b(String str, SparseArray sparseArray) {
            this.l = str.split(",")[1];
            this.m = sparseArray;
        }

        @Override // defpackage.x13
        public void d(int i) {
            int size = this.m.size();
            int f = ((androidx.constraintlayout.widget.a) this.m.valueAt(0)).f();
            double[] dArr = new double[size];
            int i2 = f + 2;
            this.o = new float[i2];
            this.p = new float[f];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.m.keyAt(i3);
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.m.valueAt(i3);
                float[] fArr = (float[]) this.n.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                aVar.d(this.o);
                int i4 = 0;
                while (true) {
                    if (i4 < this.o.length) {
                        dArr2[i3][i4] = r8[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[f] = fArr[0];
                dArr3[f + 1] = fArr[1];
            }
            this.a = ra0.a(i, dArr, dArr2);
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            this.a.e(f, this.o);
            float[] fArr = this.o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.i;
            if (Float.isNaN(this.j)) {
                float a = k91Var.a(view, this.l, 0);
                this.j = a;
                if (Float.isNaN(a)) {
                    this.j = 0.0f;
                }
            }
            float f4 = (float) ((this.j + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.j = f4;
            this.i = j;
            float a2 = a(f4);
            this.h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.p;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.h;
                float f5 = this.o[i];
                this.h = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * a2) + f3;
                i++;
            }
            ((androidx.constraintlayout.widget.a) this.m.valueAt(0)).i(view, this.p);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c extends kc3 {
        c() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setElevation(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class d extends kc3 {
        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            return this.h;
        }

        public boolean i(View view, k91 k91Var, float f, long j, double d, double d2) {
            view.setRotation(e(f, j, view, k91Var) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e extends kc3 {
        boolean l = false;

        e() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(e(f, j, view, k91Var));
            } else {
                eVar = this;
                if (eVar.l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.e(f, j, view, k91Var)));
                    } catch (IllegalAccessException e) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e2);
                    }
                }
            }
            return eVar.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class f extends kc3 {
        f() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setRotation(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g extends kc3 {
        g() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setRotationX(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class h extends kc3 {
        h() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setRotationY(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class i extends kc3 {
        i() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setScaleX(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class j extends kc3 {
        j() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setScaleY(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class k extends kc3 {
        k() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setTranslationX(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class l extends kc3 {
        l() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setTranslationY(e(f, j, view, k91Var));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class m extends kc3 {
        m() {
        }

        @Override // defpackage.kc3
        public boolean h(View view, float f, long j, k91 k91Var) {
            view.setTranslationZ(e(f, j, view, k91Var));
            return this.h;
        }
    }

    public static kc3 f(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static kc3 g(String str, long j2) {
        kc3 gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.b(j2);
        return gVar;
    }

    public float e(float f2, long j2, View view, k91 k91Var) {
        this.a.e(f2, this.g);
        float[] fArr = this.g;
        float f3 = fArr[1];
        if (f3 == 0.0f) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.j)) {
            float a2 = k91Var.a(view, this.f, 0);
            this.j = a2;
            if (Float.isNaN(a2)) {
                this.j = 0.0f;
            }
        }
        float f4 = (float) ((this.j + (((j2 - this.i) * 1.0E-9d) * f3)) % 1.0d);
        this.j = f4;
        k91Var.b(view, this.f, 0, f4);
        this.i = j2;
        float f5 = this.g[0];
        float a3 = (a(this.j) * f5) + this.g[2];
        this.h = (f5 == 0.0f && f3 == 0.0f) ? false : true;
        return a3;
    }

    public abstract boolean h(View view, float f2, long j2, k91 k91Var);
}
