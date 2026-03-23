package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import defpackage.e90;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k {
    private static float k = 6.2831855f;
    protected e90 a;
    private int e;
    private String f;
    long i;
    protected int b = 0;
    protected int[] c = new int[10];
    protected float[][] d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    private float[] g = new float[3];
    protected boolean h = false;
    float j = Float.NaN;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends k {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setAlpha(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends k {
        String l;
        SparseArray m;
        SparseArray n = new SparseArray();
        float[] o;
        float[] p;

        public b(String str, SparseArray sparseArray) {
            this.l = str.split(",")[1];
            this.m = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            this.a.e(f, this.o);
            float[] fArr = this.o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            float f4 = (float) ((this.j + (((j - this.i) * 1.0E-9d) * f2)) % 1.0d);
            this.j = f4;
            this.i = j;
            float a = a(f4);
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
                fArr2[i] = (f5 * a) + f3;
                i++;
            }
            ((androidx.constraintlayout.widget.a) this.m.valueAt(0)).i(view, this.p);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public void h(int i) {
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
                aVar.e(this.o);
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
            this.a = e90.a(i, dArr, dArr2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c extends k {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setElevation(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class d extends k {
        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            return this.h;
        }

        public boolean i(View view, androidx.constraintlayout.motion.widget.b bVar, float f, long j, double d, double d2) {
            view.setRotation(b(f, j, view, bVar) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class e extends k {
        boolean l = false;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(b(f, j, view, bVar));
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
                        method.invoke(view, Float.valueOf(eVar.b(f, j, view, bVar)));
                    } catch (IllegalAccessException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("SplineSet", "unable to setProgress", e2);
                    }
                }
            }
            return eVar.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class f extends k {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setRotation(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class g extends k {
        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setRotationX(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class h extends k {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setRotationY(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class i extends k {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setScaleX(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class j extends k {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setScaleY(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.constraintlayout.motion.widget.k$k, reason: collision with other inner class name */
    private static class C0012k {
        static void a(int[] iArr, float[][] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = iArr2[i3 - 1];
                int i5 = i3 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int b = b(iArr, fArr, i4, i6);
                    iArr2[i5] = b - 1;
                    iArr2[i3 - 1] = i4;
                    int i7 = i3 + 1;
                    iArr2[i3] = i6;
                    i3 += 2;
                    iArr2[i7] = b + 1;
                } else {
                    i3 = i5;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            c(iArr, fArr, i4, i2);
            return i4;
        }

        private static void c(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class l extends k {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setTranslationX(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class m extends k {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setTranslationY(b(f, j, view, bVar));
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class n extends k {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.k
        public boolean e(View view, float f, long j, androidx.constraintlayout.motion.widget.b bVar) {
            view.setTranslationZ(b(f, j, view, bVar));
            return this.h;
        }
    }

    static k c(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    static k d(String str, long j2) {
        k gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new l();
                break;
            case "translationY":
                gVar = new m();
                break;
            case "translationZ":
                gVar = new n();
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
        gVar.f(j2);
        return gVar;
    }

    protected float a(float f2) {
        float abs;
        switch (this.b) {
            case 1:
                return Math.signum(f2 * k);
            case 2:
                abs = Math.abs(f2);
                break;
            case 3:
                return (((f2 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f2 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f2 * k);
            case 6:
                float abs2 = 1.0f - Math.abs(((f2 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f2 * k);
        }
        return 1.0f - abs;
    }

    public float b(float f2, long j2, View view, androidx.constraintlayout.motion.widget.b bVar) {
        this.a.e(f2, this.g);
        float[] fArr = this.g;
        float f3 = fArr[1];
        if (f3 == 0.0f) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.j)) {
            float a2 = bVar.a(view, this.f, 0);
            this.j = a2;
            if (Float.isNaN(a2)) {
                this.j = 0.0f;
            }
        }
        float f4 = (float) ((this.j + (((j2 - this.i) * 1.0E-9d) * f3)) % 1.0d);
        this.j = f4;
        bVar.b(view, this.f, 0, f4);
        this.i = j2;
        float f5 = this.g[0];
        float a3 = (a(this.j) * f5) + this.g[2];
        this.h = (f5 == 0.0f && f3 == 0.0f) ? false : true;
        return a3;
    }

    public abstract boolean e(View view, float f2, long j2, androidx.constraintlayout.motion.widget.b bVar);

    protected void f(long j2) {
        this.i = j2;
    }

    public void g(String str) {
        this.f = str;
    }

    public void h(int i2) {
        int i3;
        int i4 = this.e;
        if (i4 == 0) {
            Log.e("SplineSet", "Error no points added to " + this.f);
            return;
        }
        C0012k.a(this.c, this.d, 0, i4 - 1);
        int i5 = 1;
        int i6 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i5 >= iArr.length) {
                break;
            }
            if (iArr[i5] != iArr[i5 - 1]) {
                i6++;
            }
            i5++;
        }
        if (i6 == 0) {
            i6 = 1;
        }
        double[] dArr = new double[i6];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i6, 3);
        int i7 = 0;
        while (i3 < this.e) {
            if (i3 > 0) {
                int[] iArr2 = this.c;
                i3 = iArr2[i3] == iArr2[i3 + (-1)] ? i3 + 1 : 0;
            }
            dArr[i7] = this.c[i3] * 0.01d;
            double[] dArr3 = dArr2[i7];
            float[] fArr = this.d[i3];
            dArr3[0] = fArr[0];
            dArr3[1] = fArr[1];
            dArr3[2] = fArr[2];
            i7++;
        }
        this.a = e90.a(i2, dArr, dArr2);
    }

    public String toString() {
        String str = this.f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.e; i2++) {
            str = str + "[" + this.c[i2] + " , " + decimalFormat.format(this.d[i2]) + "] ";
        }
        return str;
    }
}
