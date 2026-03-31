package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.c;
import defpackage.aj0;
import defpackage.cr0;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class h implements Comparable {
    static String[] F = {"position", "x", "y", "width", "height", "pathRotate"};
    LinkedHashMap A;
    int B;
    int C;
    double[] D;
    double[] E;
    aj0 m;
    float o;
    float p;
    float q;
    float r;
    float s;
    float t;
    int w;
    int x;
    float y;
    g z;
    int n = 0;
    float u = Float.NaN;
    float v = Float.NaN;

    public h() {
        int i = a.f;
        this.w = i;
        this.x = i;
        this.y = Float.NaN;
        this.z = null;
        this.A = new LinkedHashMap();
        this.B = 0;
        this.D = new double[18];
        this.E = new double[18];
    }

    private boolean f(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void d(c.a aVar) {
        this.m = aj0.c(aVar.d.d);
        c.C0014c c0014c = aVar.d;
        this.w = c0014c.e;
        this.x = c0014c.b;
        this.u = c0014c.i;
        this.n = c0014c.f;
        this.C = c0014c.c;
        this.v = aVar.c.e;
        this.y = aVar.e.C;
        for (String str : aVar.g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) aVar.g.get(str);
            if (aVar2 != null && aVar2.e()) {
                this.A.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        return Float.compare(this.p, hVar.p);
    }

    void g(h hVar, boolean[] zArr, String[] strArr, boolean z) {
        boolean f = f(this.q, hVar.q);
        boolean f2 = f(this.r, hVar.r);
        zArr[0] = zArr[0] | f(this.p, hVar.p);
        boolean z2 = f | f2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | f(this.s, hVar.s);
        zArr[4] = f(this.t, hVar.t) | zArr[4];
    }

    void i(double[] dArr, int[] iArr) {
        float[] fArr = {this.p, this.q, this.r, this.s, this.t, this.u};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[r1];
                i++;
            }
        }
    }

    void j(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.q;
        float f2 = this.r;
        float f3 = this.s;
        float f4 = this.t;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        g gVar = this.z;
        if (gVar != null) {
            float[] fArr2 = new float[2];
            gVar.i(d, fArr2, new float[2]);
            float f6 = fArr2[0];
            float f7 = fArr2[1];
            double d2 = f6;
            double d3 = f;
            double d4 = f2;
            f = (float) ((d2 + (Math.sin(d4) * d3)) - (f3 / 2.0f));
            f2 = (float) ((f7 - (d3 * Math.cos(d4))) - (f4 / 2.0f));
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    void k(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f;
        float f2 = this.q;
        float f3 = this.r;
        float f4 = this.s;
        float f5 = this.t;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f10 = (float) dArr[i];
            float f11 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f2 = f10;
                f6 = f11;
            } else if (i2 == 2) {
                f3 = f10;
                f8 = f11;
            } else if (i2 == 3) {
                f4 = f10;
                f7 = f11;
            } else if (i2 == 4) {
                f5 = f10;
                f9 = f11;
            }
        }
        float f12 = (f7 / 2.0f) + f6;
        float f13 = (f9 / 2.0f) + f8;
        g gVar = this.z;
        if (gVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            gVar.i(d, fArr3, fArr4);
            float f14 = fArr3[0];
            float f15 = fArr3[1];
            float f16 = fArr4[0];
            float f17 = fArr4[1];
            f = 2.0f;
            double d2 = f2;
            double d3 = f3;
            f2 = (float) ((f14 + (Math.sin(d3) * d2)) - (f4 / 2.0f));
            f3 = (float) ((f15 - (Math.cos(d3) * d2)) - (f5 / 2.0f));
            double d4 = f6;
            double sin = f16 + (Math.sin(d3) * d4);
            double d5 = f8;
            float cos = (float) (sin + (Math.cos(d3) * d5));
            f13 = (float) ((f17 - (d4 * Math.cos(d3))) + (Math.sin(d3) * d5));
            f12 = cos;
        } else {
            f = 2.0f;
        }
        fArr[0] = f2 + (f4 / f) + 0.0f;
        fArr[1] = f3 + (f5 / f) + 0.0f;
        fArr2[0] = f12;
        fArr2[1] = f13;
    }

    int l(String str, double[] dArr, int i) {
        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.A.get(str);
        int i2 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.f() == 1) {
            dArr[i] = aVar.c();
            return 1;
        }
        int f = aVar.f();
        aVar.d(new float[f]);
        while (i2 < f) {
            dArr[i] = r2[i2];
            i2++;
            i++;
        }
        return f;
    }

    int m(String str) {
        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.A.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.f();
    }

    void n(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.q;
        float f2 = this.r;
        float f3 = this.s;
        float f4 = this.t;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        g gVar = this.z;
        if (gVar != null) {
            float j = gVar.j();
            float k = this.z.k();
            double d = f;
            double d2 = f2;
            float sin = (float) ((j + (Math.sin(d2) * d)) - (f3 / 2.0f));
            f2 = (float) ((k - (d * Math.cos(d2))) - (f4 / 2.0f));
            f = sin;
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = f2 + 0.0f;
        fArr[i + 2] = f6 + 0.0f;
        fArr[i + 3] = f2 + 0.0f;
        fArr[i + 4] = f6 + 0.0f;
        fArr[i + 5] = f7 + 0.0f;
        fArr[i + 6] = f + 0.0f;
        fArr[i + 7] = f7 + 0.0f;
    }

    boolean o(String str) {
        return this.A.containsKey(str);
    }

    void p(d dVar, h hVar, h hVar2) {
        float f = dVar.a / 100.0f;
        this.o = f;
        this.n = dVar.j;
        float f2 = Float.isNaN(dVar.k) ? f : dVar.k;
        float f3 = Float.isNaN(dVar.l) ? f : dVar.l;
        float f4 = hVar2.s;
        float f5 = hVar.s;
        float f6 = hVar2.t;
        float f7 = hVar.t;
        this.p = this.o;
        float f8 = hVar.q;
        float f9 = hVar.r;
        float f10 = f;
        float f11 = (hVar2.q + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f12 = (hVar2.r + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f13 = ((f4 - f5) * f2) / 2.0f;
        this.q = (int) ((f8 + (f11 * f10)) - f13);
        float f14 = ((f6 - f7) * f3) / 2.0f;
        this.r = (int) ((f9 + (f12 * f10)) - f14);
        this.s = (int) (f5 + r9);
        this.t = (int) (f7 + r12);
        float f15 = Float.isNaN(dVar.m) ? f10 : dVar.m;
        float f16 = Float.isNaN(dVar.p) ? 0.0f : dVar.p;
        if (!Float.isNaN(dVar.n)) {
            f10 = dVar.n;
        }
        float f17 = Float.isNaN(dVar.o) ? 0.0f : dVar.o;
        this.B = 0;
        this.q = (int) (((hVar.q + (f15 * f11)) + (f17 * f12)) - f13);
        this.r = (int) (((hVar.r + (f11 * f16)) + (f12 * f10)) - f14);
        this.m = aj0.c(dVar.h);
        this.w = dVar.i;
    }

    void q(d dVar, h hVar, h hVar2) {
        float f = dVar.a / 100.0f;
        this.o = f;
        this.n = dVar.j;
        float f2 = Float.isNaN(dVar.k) ? f : dVar.k;
        float f3 = Float.isNaN(dVar.l) ? f : dVar.l;
        float f4 = hVar2.s - hVar.s;
        float f5 = hVar2.t - hVar.t;
        this.p = this.o;
        if (!Float.isNaN(dVar.m)) {
            f = dVar.m;
        }
        float f6 = hVar.q;
        float f7 = hVar.s;
        float f8 = hVar.r;
        float f9 = hVar.t;
        float f10 = f;
        float f11 = (hVar2.q + (hVar2.s / 2.0f)) - ((f7 / 2.0f) + f6);
        float f12 = (hVar2.r + (hVar2.t / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = f11 * f10;
        float f14 = (f4 * f2) / 2.0f;
        this.q = (int) ((f6 + f13) - f14);
        float f15 = f12 * f10;
        float f16 = (f5 * f3) / 2.0f;
        this.r = (int) ((f8 + f15) - f16);
        this.s = (int) (f7 + r7);
        this.t = (int) (f9 + r8);
        float f17 = Float.isNaN(dVar.n) ? 0.0f : dVar.n;
        this.B = 1;
        float f18 = (int) ((hVar.q + f13) - f14);
        float f19 = (int) ((hVar.r + f15) - f16);
        this.q = f18 + ((-f12) * f17);
        this.r = f19 + (f11 * f17);
        this.x = this.x;
        this.m = aj0.c(dVar.h);
        this.w = dVar.i;
    }

    void r(int i, int i2, d dVar, h hVar, h hVar2) {
        float min;
        float f;
        float f2 = dVar.a / 100.0f;
        this.o = f2;
        this.n = dVar.j;
        this.B = dVar.q;
        float f3 = Float.isNaN(dVar.k) ? f2 : dVar.k;
        float f4 = Float.isNaN(dVar.l) ? f2 : dVar.l;
        float f5 = hVar2.s;
        float f6 = hVar.s;
        float f7 = hVar2.t;
        float f8 = hVar.t;
        this.p = this.o;
        this.s = (int) (f6 + ((f5 - f6) * f3));
        this.t = (int) (f8 + ((f7 - f8) * f4));
        int i3 = dVar.q;
        if (i3 == 1) {
            float f9 = Float.isNaN(dVar.m) ? f2 : dVar.m;
            float f10 = hVar2.q;
            float f11 = hVar.q;
            this.q = (f9 * (f10 - f11)) + f11;
            if (!Float.isNaN(dVar.n)) {
                f2 = dVar.n;
            }
            float f12 = hVar2.r;
            float f13 = hVar.r;
            this.r = (f2 * (f12 - f13)) + f13;
        } else if (i3 != 2) {
            float f14 = Float.isNaN(dVar.m) ? f2 : dVar.m;
            float f15 = hVar2.q;
            float f16 = hVar.q;
            this.q = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(dVar.n)) {
                f2 = dVar.n;
            }
            float f17 = hVar2.r;
            float f18 = hVar.r;
            this.r = (f2 * (f17 - f18)) + f18;
        } else {
            if (Float.isNaN(dVar.m)) {
                float f19 = hVar2.q;
                float f20 = hVar.q;
                min = ((f19 - f20) * f2) + f20;
            } else {
                min = Math.min(f4, f3) * dVar.m;
            }
            this.q = min;
            if (Float.isNaN(dVar.n)) {
                float f21 = hVar2.r;
                float f22 = hVar.r;
                f = (f2 * (f21 - f22)) + f22;
            } else {
                f = dVar.n;
            }
            this.r = f;
        }
        this.x = hVar.x;
        this.m = aj0.c(dVar.h);
        this.w = dVar.i;
    }

    void s(int i, int i2, d dVar, h hVar, h hVar2) {
        float f = dVar.a / 100.0f;
        this.o = f;
        this.n = dVar.j;
        float f2 = Float.isNaN(dVar.k) ? f : dVar.k;
        float f3 = Float.isNaN(dVar.l) ? f : dVar.l;
        float f4 = hVar2.s;
        float f5 = hVar.s;
        float f6 = hVar2.t;
        float f7 = hVar.t;
        this.p = this.o;
        float f8 = hVar.q;
        float f9 = hVar.r;
        float f10 = hVar2.q + (f4 / 2.0f);
        float f11 = hVar2.r + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.q = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.r = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.s = (int) (f5 + f12);
        this.t = (int) (f7 + f13);
        this.B = 2;
        if (!Float.isNaN(dVar.m)) {
            this.q = (int) (dVar.m * ((int) (i - this.s)));
        }
        if (!Float.isNaN(dVar.n)) {
            this.r = (int) (dVar.n * ((int) (i2 - this.t)));
        }
        this.x = this.x;
        this.m = aj0.c(dVar.h);
        this.w = dVar.i;
    }

    void t(float f, float f2, float f3, float f4) {
        this.q = f;
        this.r = f2;
        this.s = f3;
        this.t = f4;
    }

    void u(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void v(float f, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f2;
        float f3 = this.q;
        float f4 = this.r;
        float f5 = this.s;
        float f6 = this.t;
        if (iArr.length != 0 && this.D.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.D = new double[i];
            this.E = new double[i];
        }
        Arrays.fill(this.D, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.D;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.E[i3] = dArr2[i2];
        }
        float f7 = Float.NaN;
        int i4 = 0;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (true) {
            double[] dArr5 = this.D;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f2 = f7;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.D[i4])) {
                    d = this.D[i4] + d;
                }
                f2 = f7;
                float f12 = (float) d;
                float f13 = (float) this.E[i4];
                if (i4 == 1) {
                    f7 = f2;
                    f8 = f13;
                    f3 = f12;
                } else if (i4 == 2) {
                    f7 = f2;
                    f9 = f13;
                    f4 = f12;
                } else if (i4 == 3) {
                    f7 = f2;
                    f10 = f13;
                    f5 = f12;
                } else if (i4 == 4) {
                    f7 = f2;
                    f11 = f13;
                    f6 = f12;
                } else if (i4 == 5) {
                    f7 = f12;
                }
                i4++;
            }
            f7 = f2;
            i4++;
        }
        float f14 = f7;
        g gVar = this.z;
        if (gVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            gVar.i(f, fArr, fArr2);
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr2[0];
            float f18 = fArr2[1];
            double d2 = f15;
            double d3 = f3;
            double d4 = f4;
            f3 = (float) ((d2 + (Math.sin(d4) * d3)) - (f5 / 2.0f));
            f4 = (float) ((f16 - (Math.cos(d4) * d3)) - (f6 / 2.0f));
            double d5 = f17;
            double d6 = f8;
            double sin = d5 + (Math.sin(d4) * d6);
            double cos = Math.cos(d4) * d3;
            double d7 = f9;
            float f19 = (float) (sin + (cos * d7));
            float cos2 = (float) ((f18 - (d6 * Math.cos(d4))) + (Math.sin(d4) * d3 * d7));
            if (dArr2.length >= 2) {
                dArr2[0] = f19;
                dArr2[1] = cos2;
            }
            if (!Float.isNaN(f14)) {
                view.setRotation((float) (f14 + Math.toDegrees(Math.atan2(cos2, f19))));
            }
        } else if (!Float.isNaN(f14)) {
            view.setRotation((float) (0.0f + f14 + Math.toDegrees(Math.atan2(f9 + (f11 / 2.0f), f8 + (f10 / 2.0f)))));
        }
        if (view instanceof cr0) {
            ((cr0) view).a(f3, f4, f5 + f3, f6 + f4);
            return;
        }
        float f20 = f3 + 0.5f;
        int i5 = (int) f20;
        float f21 = f4 + 0.5f;
        int i6 = (int) f21;
        int i7 = (int) (f20 + f5);
        int i8 = (int) (f21 + f6);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }

    public void w(g gVar, h hVar) {
        double d = ((this.q + (this.s / 2.0f)) - hVar.q) - (hVar.s / 2.0f);
        double d2 = ((this.r + (this.t / 2.0f)) - hVar.r) - (hVar.t / 2.0f);
        this.z = gVar;
        this.q = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.y)) {
            this.r = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.r = (float) Math.toRadians(this.y);
        }
    }

    public h(int i, int i2, d dVar, h hVar, h hVar2) {
        int i3 = a.f;
        this.w = i3;
        this.x = i3;
        this.y = Float.NaN;
        this.z = null;
        this.A = new LinkedHashMap();
        this.B = 0;
        this.D = new double[18];
        this.E = new double[18];
        if (hVar.x != a.f) {
            r(i, i2, dVar, hVar, hVar2);
            return;
        }
        int i4 = dVar.q;
        if (i4 == 1) {
            q(dVar, hVar, hVar2);
        } else if (i4 != 2) {
            p(dVar, hVar, hVar2);
        } else {
            s(i, i2, dVar, hVar, hVar2);
        }
    }
}
