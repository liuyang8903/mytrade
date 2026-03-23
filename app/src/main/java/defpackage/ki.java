package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ki {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    ki(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    private static ki b(float f, float f2, float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        ki kiVar = null;
        float f6 = 1000.0f;
        float f7 = 0.0f;
        while (Math.abs(f7 - f4) > 0.01f) {
            float f8 = ((f4 - f7) / 2.0f) + f7;
            int p = e(f8, f2, f).p();
            float b = li.b(p);
            float abs = Math.abs(f3 - b);
            if (abs < 0.2f) {
                ki c = c(p);
                float a = c.a(e(c.k(), c.i(), f));
                if (a <= 1.0f) {
                    kiVar = c;
                    f5 = abs;
                    f6 = a;
                }
            }
            if (f5 == 0.0f && f6 == 0.0f) {
                return kiVar;
            }
            if (b < f3) {
                f7 = f8;
            } else {
                f4 = f8;
            }
        }
        return kiVar;
    }

    static ki c(int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i, kz2.k, fArr, fArr2);
        return new ki(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i, kz2 kz2Var, float[] fArr, float[] fArr2) {
        li.f(i, fArr2);
        float[][] fArr3 = li.a;
        float f = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f2 = fArr4[0] * f;
        float f3 = fArr2[1];
        float f4 = f2 + (fArr4[1] * f3);
        float f5 = fArr2[2];
        float f6 = f4 + (fArr4[2] * f5);
        float[] fArr5 = fArr3[1];
        float f7 = (fArr5[0] * f) + (fArr5[1] * f3) + (fArr5[2] * f5);
        float[] fArr6 = fArr3[2];
        float f8 = (f * fArr6[0]) + (f3 * fArr6[1]) + (f5 * fArr6[2]);
        float f9 = kz2Var.i()[0] * f6;
        float f10 = kz2Var.i()[1] * f7;
        float f11 = kz2Var.i()[2] * f8;
        float pow = (float) Math.pow((kz2Var.c() * Math.abs(f9)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((kz2Var.c() * Math.abs(f10)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((kz2Var.c() * Math.abs(f11)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f9) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f10) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f11) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d = signum3;
        float f12 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) ((signum + signum2) - (d * 2.0d))) / 9.0f;
        float f14 = signum2 * 20.0f;
        float f15 = (((signum * 20.0f) + f14) + (21.0f * signum3)) / 20.0f;
        float f16 = (((signum * 40.0f) + f14) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f17 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) Math.pow((f16 * kz2Var.f()) / kz2Var.a(), kz2Var.b() * kz2Var.j())) * 100.0f;
        float b = (4.0f / kz2Var.b()) * ((float) Math.sqrt(pow4 / 100.0f)) * (kz2Var.a() + 4.0f) * kz2Var.d();
        float sqrt = ((float) Math.sqrt(pow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, kz2Var.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) atan2) < 20.14d ? 360.0f + atan2 : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kz2Var.g()) * kz2Var.h()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d));
        float d2 = kz2Var.d() * sqrt;
        float sqrt2 = ((float) Math.sqrt((r4 * kz2Var.b()) / (kz2Var.a() + 4.0f))) * 50.0f;
        float f18 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((0.0228f * d2) + 1.0f)) * 43.85965f;
        double d3 = f17;
        float cos = ((float) Math.cos(d3)) * log;
        float sin = log * ((float) Math.sin(d3));
        fArr2[0] = atan2;
        fArr2[1] = sqrt;
        if (fArr != null) {
            fArr[0] = pow4;
            fArr[1] = b;
            fArr[2] = d2;
            fArr[3] = sqrt2;
            fArr[4] = f18;
            fArr[5] = cos;
            fArr[6] = sin;
        }
    }

    private static ki e(float f, float f2, float f3) {
        return f(f, f2, f3, kz2.k);
    }

    private static ki f(float f, float f2, float f3, kz2 kz2Var) {
        float b = (4.0f / kz2Var.b()) * ((float) Math.sqrt(f / 100.0d)) * (kz2Var.a() + 4.0f) * kz2Var.d();
        float d = kz2Var.d() * f2;
        float sqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(r4))) * kz2Var.b()) / (kz2Var.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float log = ((float) Math.log((d * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new ki(f3, f2, f, b, d, sqrt, f4, ((float) Math.cos(d2)) * log, log * ((float) Math.sin(d2)));
    }

    public static int m(float f, float f2, float f3) {
        return n(f, f2, f3, kz2.k);
    }

    static int n(float f, float f2, float f3, kz2 kz2Var) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return li.a(f3);
        }
        float min = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f4 = f2;
        ki kiVar = null;
        float f5 = 0.0f;
        boolean z = true;
        while (Math.abs(f5 - f2) >= 0.4f) {
            ki b = b(min, f4, f3);
            if (!z) {
                if (b == null) {
                    f2 = f4;
                } else {
                    f5 = f4;
                    kiVar = b;
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
            } else {
                if (b != null) {
                    return b.o(kz2Var);
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
                z = false;
            }
        }
        return kiVar == null ? li.a(f3) : kiVar.o(kz2Var);
    }

    float a(ki kiVar) {
        float l = l() - kiVar.l();
        float g = g() - kiVar.g();
        float h = h() - kiVar.h();
        return (float) (Math.pow(Math.sqrt((l * l) + (g * g) + (h * h)), 0.63d) * 1.41d);
    }

    float g() {
        return this.h;
    }

    float h() {
        return this.i;
    }

    float i() {
        return this.b;
    }

    float j() {
        return this.a;
    }

    float k() {
        return this.c;
    }

    float l() {
        return this.g;
    }

    int o(kz2 kz2Var) {
        float pow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, kz2Var.e()), 0.73d), 1.1111111111111112d);
        double j = (j() * 3.1415927f) / 180.0f;
        float cos = ((float) (Math.cos(2.0d + j) + 3.8d)) * 0.25f;
        float a = kz2Var.a() * ((float) Math.pow(k() / 100.0d, (1.0d / kz2Var.b()) / kz2Var.j()));
        float g = cos * 3846.1538f * kz2Var.g() * kz2Var.h();
        float f = a / kz2Var.f();
        float sin = (float) Math.sin(j);
        float cos2 = (float) Math.cos(j);
        float f2 = (((0.305f + f) * 23.0f) * pow) / (((g * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f3 = cos2 * f2;
        float f4 = f2 * sin;
        float f5 = f * 460.0f;
        float f6 = (((451.0f * f3) + f5) + (288.0f * f4)) / 1403.0f;
        float f7 = ((f5 - (891.0f * f3)) - (261.0f * f4)) / 1403.0f;
        float signum = Math.signum(f6) * (100.0f / kz2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f6) * 27.13d) / (400.0d - Math.abs(f6))), 2.380952380952381d));
        float signum2 = Math.signum(f7) * (100.0f / kz2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f7) * 27.13d) / (400.0d - Math.abs(f7))), 2.380952380952381d));
        float signum3 = Math.signum(((f5 - (f3 * 220.0f)) - (f4 * 6300.0f)) / 1403.0f) * (100.0f / kz2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f8 = signum / kz2Var.i()[0];
        float f9 = signum2 / kz2Var.i()[1];
        float f10 = signum3 / kz2Var.i()[2];
        float[][] fArr = li.b;
        float[] fArr2 = fArr[0];
        float f11 = (fArr2[0] * f8) + (fArr2[1] * f9) + (fArr2[2] * f10);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[0] * f8) + (fArr3[1] * f9) + (fArr3[2] * f10);
        float[] fArr4 = fArr[2];
        return z10.b(f11, f12, (f8 * fArr4[0]) + (f9 * fArr4[1]) + (f10 * fArr4[2]));
    }

    int p() {
        return o(kz2.k);
    }
}
