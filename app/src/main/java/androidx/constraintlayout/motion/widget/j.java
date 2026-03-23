package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import defpackage.e90;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j {
    protected e90 a;
    protected int[] b = new int[10];
    protected float[] c = new float[10];
    private int d;
    private String e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends j {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends j {
        String f;
        SparseArray g;
        float[] h;

        public b(String str, SparseArray sparseArray) {
            this.f = str.split(",")[1];
            this.g = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void e(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            this.a.e(f, this.h);
            ((androidx.constraintlayout.widget.a) this.g.valueAt(0)).i(view, this.h);
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void h(int i) {
            int size = this.g.size();
            int f = ((androidx.constraintlayout.widget.a) this.g.valueAt(0)).f();
            double[] dArr = new double[size];
            this.h = new float[f];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, f);
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = this.g.keyAt(i2);
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.g.valueAt(i2);
                dArr[i2] = keyAt * 0.01d;
                aVar.e(this.h);
                int i3 = 0;
                while (true) {
                    if (i3 < this.h.length) {
                        dArr2[i2][i3] = r6[i3];
                        i3++;
                    }
                }
            }
            this.a = e90.a(i, dArr, dArr2);
        }

        public void i(int i, androidx.constraintlayout.widget.a aVar) {
            this.g.append(i, aVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c extends j {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setElevation(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class e extends j {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setPivotX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class f extends j {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setPivotY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class g extends j {
        boolean f = false;

        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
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
                    Log.e("SplineSet", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("SplineSet", "unable to setProgress", e2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class h extends j {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class i extends j {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.constraintlayout.motion.widget.j$j, reason: collision with other inner class name */
    static class C0011j extends j {
        C0011j() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class k extends j {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class l extends j {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class m {
        static void a(int[] iArr, float[] fArr, int i, int i2) {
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

        private static int b(int[] iArr, float[] fArr, int i, int i2) {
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

        private static void c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class n extends j {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class o extends j {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class p extends j {
        p() {
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    static j c(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    static j d(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    public float a(float f2) {
        return (float) this.a.c(f2, 0);
    }

    public float b(float f2) {
        return (float) this.a.f(f2, 0);
    }

    public void e(int i2, float f2) {
        int[] iArr = this.b;
        if (iArr.length < this.d + 1) {
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.c;
            this.c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.b;
        int i3 = this.d;
        iArr2[i3] = i2;
        this.c[i3] = f2;
        this.d = i3 + 1;
    }

    public abstract void f(View view, float f2);

    public void g(String str) {
        this.e = str;
    }

    public void h(int i2) {
        int i3;
        int i4 = this.d;
        if (i4 == 0) {
            return;
        }
        m.a(this.b, this.c, 0, i4 - 1);
        int i5 = 1;
        for (int i6 = 1; i6 < this.d; i6++) {
            int[] iArr = this.b;
            if (iArr[i6 - 1] != iArr[i6]) {
                i5++;
            }
        }
        double[] dArr = new double[i5];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, 1);
        int i7 = 0;
        while (i3 < this.d) {
            if (i3 > 0) {
                int[] iArr2 = this.b;
                i3 = iArr2[i3] == iArr2[i3 + (-1)] ? i3 + 1 : 0;
            }
            dArr[i7] = this.b[i3] * 0.01d;
            dArr2[i7][0] = this.c[i3];
            i7++;
        }
        this.a = e90.a(i2, dArr, dArr2);
    }

    public String toString() {
        String str = this.e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.d; i2++) {
            str = str + "[" + this.b[i2] + " , " + decimalFormat.format(this.c[i2]) + "] ";
        }
        return str;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class d extends j {
        d() {
        }

        public void i(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // androidx.constraintlayout.motion.widget.j
        public void f(View view, float f) {
        }
    }
}
