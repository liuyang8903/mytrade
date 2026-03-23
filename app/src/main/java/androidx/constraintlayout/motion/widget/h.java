package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.c;
import defpackage.n41;
import defpackage.vg0;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class h implements Comparable {
    static String[] B = {"position", "x", "y", "width", "height", "pathRotate"};
    vg0 m;
    float o;
    float p;
    float q;
    float r;
    float s;
    float t;
    int n = 0;
    float u = Float.NaN;
    float v = Float.NaN;
    int w = n41.a;
    LinkedHashMap x = new LinkedHashMap();
    int y = 0;
    double[] z = new double[18];
    double[] A = new double[18];

    private boolean c(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void a(c.a aVar) {
        this.m = vg0.c(aVar.c.c);
        c.C0015c c0015c = aVar.c;
        this.w = c0015c.d;
        this.u = c0015c.g;
        this.n = c0015c.e;
        this.v = aVar.b.e;
        for (String str : aVar.f.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) aVar.f.get(str);
            if (aVar2.c() != a.b.STRING_TYPE) {
                this.x.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        return Float.compare(this.p, hVar.p);
    }

    void d(h hVar, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | c(this.p, hVar.p);
        zArr[1] = zArr[1] | c(this.q, hVar.q) | z;
        zArr[2] = z | c(this.r, hVar.r) | zArr[2];
        zArr[3] = zArr[3] | c(this.s, hVar.s);
        zArr[4] = c(this.t, hVar.t) | zArr[4];
    }

    void e(double[] dArr, int[] iArr) {
        float[] fArr = {this.p, this.q, this.r, this.s, this.t, this.u};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[r1];
                i++;
            }
        }
    }

    void f(int[] iArr, double[] dArr, float[] fArr, int i) {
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
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    int g(String str, double[] dArr, int i) {
        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.x.get(str);
        if (aVar.f() == 1) {
            dArr[i] = aVar.d();
            return 1;
        }
        int f = aVar.f();
        aVar.e(new float[f]);
        int i2 = 0;
        while (i2 < f) {
            dArr[i] = r1[i2];
            i2++;
            i++;
        }
        return f;
    }

    int h(String str) {
        return ((androidx.constraintlayout.widget.a) this.x.get(str)).f();
    }

    void i(int[] iArr, double[] dArr, float[] fArr, int i) {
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
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = f2 + 0.0f;
        fArr[i + 2] = f6 + 0.0f;
        fArr[i + 3] = f2 + 0.0f;
        fArr[i + 4] = f6 + 0.0f;
        int i4 = i + 6;
        fArr[i + 5] = f7 + 0.0f;
        fArr[i4] = f + 0.0f;
        fArr[i + 7] = f7 + 0.0f;
    }

    boolean j(String str) {
        return this.x.containsKey(str);
    }

    void k(float f, float f2, float f3, float f4) {
        this.q = f;
        this.r = f2;
        this.s = f3;
        this.t = f4;
    }

    void l(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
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

    void m(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f;
        float f2;
        float f3 = this.q;
        float f4 = this.r;
        float f5 = this.s;
        float f6 = this.t;
        if (iArr.length != 0 && this.z.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.z = new double[i];
            this.A = new double[i];
        }
        Arrays.fill(this.z, Double.NaN);
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            double[] dArr4 = this.z;
            int i4 = iArr[i3];
            dArr4[i4] = dArr[i3];
            this.A[i4] = dArr2[i3];
        }
        float f7 = Float.NaN;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (true) {
            double[] dArr5 = this.z;
            if (i2 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i2]) && (dArr3 == null || dArr3[i2] == 0.0d)) {
                f = f7;
                f2 = f3;
            } else {
                double d = dArr3 != null ? dArr3[i2] : 0.0d;
                if (!Double.isNaN(this.z[i2])) {
                    d = this.z[i2] + d;
                }
                f = f7;
                float f12 = (float) d;
                f2 = f3;
                float f13 = (float) this.A[i2];
                if (i2 != 1) {
                    if (i2 == 2) {
                        f10 = f13;
                        f3 = f2;
                        f4 = f12;
                    } else if (i2 == 3) {
                        f9 = f13;
                        f3 = f2;
                        f5 = f12;
                    } else if (i2 == 4) {
                        f11 = f13;
                        f3 = f2;
                        f6 = f12;
                    } else if (i2 == 5) {
                        f3 = f2;
                        f7 = f12;
                    }
                    f7 = f;
                } else {
                    f7 = f;
                    f8 = f13;
                    f3 = f12;
                }
                i2++;
            }
            f3 = f2;
            f7 = f;
            i2++;
        }
        float f14 = f7;
        float f15 = f3;
        if (!Float.isNaN(f14)) {
            view.setRotation((float) ((Float.isNaN(Float.NaN) ? 0.0f : Float.NaN) + f14 + Math.toDegrees(Math.atan2(f10 + (f11 / 2.0f), f8 + (f9 / 2.0f)))));
        } else if (!Float.isNaN(Float.NaN)) {
            view.setRotation(Float.NaN);
        }
        float f16 = f15 + 0.5f;
        int i5 = (int) f16;
        float f17 = f4 + 0.5f;
        int i6 = (int) f17;
        int i7 = (int) (f16 + f5);
        int i8 = (int) (f17 + f6);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }
}
