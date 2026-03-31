package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class da3 {
    private static final long a = br0.b(0.0f, 0.0f);
    private static final float b = 3.1415927f;
    private static final float c = 6.2831855f;

    public static final float a(float f, float f2) {
        float atan2 = (float) Math.atan2(f2, f);
        float f3 = c;
        return (atan2 + f3) % f3;
    }

    public static final long b(float f) {
        double d = f;
        return br0.b((float) Math.cos(d), (float) Math.sin(d));
    }

    public static final long c(float f, float f2) {
        float d = d(f, f2);
        if (d > 0.0f) {
            return br0.b(f / d, f2 / d);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    public static final float d(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static final float e(float f, float f2) {
        return (f * f) + (f2 * f2);
    }

    public static final float f(float f, float f2, float f3, rp0 rp0Var) {
        k61.e(rp0Var, "f");
        while (f2 - f > f3) {
            float f4 = 2;
            float f5 = 3;
            float f6 = ((f4 * f) + f2) / f5;
            float f7 = ((f4 * f2) + f) / f5;
            if (rp0Var.a(f6) < rp0Var.a(f7)) {
                f2 = f7;
            } else {
                f = f6;
            }
        }
        return (f + f2) / 2;
    }

    public static final float g() {
        return b;
    }

    public static final float h() {
        return c;
    }

    public static final float i(float f, float f2, float f3) {
        return ((1 - f3) * f) + (f3 * f2);
    }

    public static final float j(float f, float f2) {
        return ((f % f2) + f2) % f2;
    }

    public static final long k(float f, float f2, long j) {
        return a32.k(a32.l(b(f2), f), j);
    }

    public static /* synthetic */ long l(float f, float f2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = a;
        }
        return k(f, f2, j);
    }

    public static final long m(long j) {
        return br0.b(-a32.h(j), a32.g(j));
    }

    public static final float n(float f) {
        return f * f;
    }
}
