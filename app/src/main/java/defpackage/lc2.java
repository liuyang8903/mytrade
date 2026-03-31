package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class lc2 extends kc2 {
    public static int a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long b(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long d(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static float e(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int f(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static int g(int i, r10 r10Var) {
        k61.e(r10Var, "range");
        if (!r10Var.isEmpty()) {
            return i < ((Number) r10Var.a()).intValue() ? ((Number) r10Var.a()).intValue() : i > ((Number) r10Var.f()).intValue() ? ((Number) r10Var.f()).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r10Var + '.');
    }

    public static long h(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static c61 i(int i, int i2) {
        return c61.p.a(i, i2, -1);
    }

    public static e61 j(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? e61.q.a() : new e61(i, i2 - 1);
    }
}
