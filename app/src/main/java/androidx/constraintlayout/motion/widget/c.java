package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import defpackage.e90;
import defpackage.g03;
import defpackage.is1;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c {
    private e90 a;
    private d b;
    protected androidx.constraintlayout.widget.a c;
    private String d;
    private int e = 0;
    public int f = 0;
    ArrayList g = new ArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Comparator {
        a() {
        }

        public int a(p pVar, p pVar2) {
            throw null;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            g03.a(obj);
            g03.a(obj2);
            return a(null, null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends c {
        b() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.constraintlayout.motion.widget.c$c, reason: collision with other inner class name */
    static class C0010c extends c {
        float[] h = new float[1];

        C0010c() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            this.h[0] = a(f);
            this.c.i(view, this.h);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class d {
        private final int a;
        float[] c;
        double[] d;
        float[] e;
        float[] f;
        float[] g;
        int h;
        e90 i;
        double[] j;
        double[] k;
        float l;
        is1 b = new is1();
        public HashMap m = new HashMap();

        d(int i, int i2, int i3) {
            this.h = i;
            this.a = i2;
            this.b.g(i);
            this.c = new float[i3];
            this.d = new double[i3];
            this.e = new float[i3];
            this.f = new float[i3];
            this.g = new float[i3];
        }

        public double a(float f) {
            e90 e90Var = this.i;
            if (e90Var != null) {
                double d = f;
                e90Var.g(d, this.k);
                this.i.d(d, this.j);
            } else {
                double[] dArr = this.k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double e = this.b.e(d2);
            double d3 = this.b.d(d2);
            double[] dArr2 = this.k;
            return dArr2[0] + (e * dArr2[1]) + (d3 * this.j[1]);
        }

        public double b(float f) {
            e90 e90Var = this.i;
            if (e90Var != null) {
                e90Var.d(f, this.j);
            } else {
                double[] dArr = this.j;
                dArr[0] = this.f[0];
                dArr[1] = this.c[0];
            }
            return this.j[0] + (this.b.e(f) * this.j[1]);
        }

        public void c(float f) {
            this.l = f;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.d.length, 2);
            float[] fArr = this.c;
            this.j = new double[fArr.length + 1];
            this.k = new double[fArr.length + 1];
            if (this.d[0] > 0.0d) {
                this.b.a(0.0d, this.e[0]);
            }
            double[] dArr2 = this.d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.b.a(1.0d, this.e[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = this.f[i];
                int i2 = 0;
                while (true) {
                    if (i2 < this.c.length) {
                        dArr[i2][1] = r4[i2];
                        i2++;
                    }
                }
                this.b.a(this.d[i], this.e[i]);
            }
            this.b.f();
            double[] dArr3 = this.d;
            if (dArr3.length > 1) {
                this.i = e90.a(0, dArr3, dArr);
            } else {
                this.i = null;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class e extends c {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setElevation(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class g extends c {
        boolean h = false;

        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
                return;
            }
            if (this.h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f)));
                } catch (IllegalAccessException e) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class h extends c {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class i extends c {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class j extends c {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class k extends c {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class l extends c {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class m extends c {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class n extends c {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class o extends c {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class p {
    }

    static c c(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0010c();
        }
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new b();
            case "rotation":
                return new h();
            case "elevation":
                return new e();
            case "transitionPathRotate":
                return new f();
            case "alpha":
                return new b();
            case "waveOffset":
                return new b();
            default:
                return null;
        }
    }

    public float a(float f2) {
        return (float) this.b.b(f2);
    }

    public float b(float f2) {
        return (float) this.b.a(f2);
    }

    public abstract void d(View view, float f2);

    public void e(String str) {
        this.d = str;
    }

    public void f(float f2) {
        int size = this.g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 2);
        this.b = new d(this.e, this.f, size);
        Iterator it = this.g.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
        this.b.c(f2);
        this.a = e90.a(0, dArr, dArr2);
    }

    public boolean g() {
        return this.f == 1;
    }

    public String toString() {
        String str = this.d;
        new DecimalFormat("##.##");
        Iterator it = this.g.iterator();
        if (!it.hasNext()) {
            return str;
        }
        g03.a(it.next());
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("[");
        throw null;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class f extends c {
        f() {
        }

        public void h(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // androidx.constraintlayout.motion.widget.c
        public void d(View view, float f) {
        }
    }
}
