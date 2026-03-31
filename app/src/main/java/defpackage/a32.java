package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a32 {
    public static final boolean a(long j, long j2) {
        return (g(j) * h(j2)) - (h(j) * g(j2)) > 0.0f;
    }

    public static final long b(long j, float f) {
        return br0.b(g(j) / f, h(j) / f);
    }

    public static final float c(long j, float f, float f2) {
        return (g(j) * f) + (h(j) * f2);
    }

    public static final float d(long j, long j2) {
        return (g(j) * g(j2)) + (h(j) * h(j2));
    }

    public static final long e(long j) {
        float f = f(j);
        if (f > 0.0f) {
            return b(j, f);
        }
        throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
    }

    public static final float f(long j) {
        return (float) Math.sqrt((g(j) * g(j)) + (h(j) * h(j)));
    }

    public static final float g(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float h(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long i(long j, long j2, float f) {
        return br0.b(da3.i(g(j), g(j2), f), da3.i(h(j), h(j2), f));
    }

    public static final long j(long j, long j2) {
        return br0.b(g(j) - g(j2), h(j) - h(j2));
    }

    public static final long k(long j, long j2) {
        return br0.b(g(j) + g(j2), h(j) + h(j2));
    }

    public static final long l(long j, float f) {
        return br0.b(g(j) * f, h(j) * f);
    }

    public static final long m(long j, b32 b32Var) {
        k61.e(b32Var, "f");
        long a = b32Var.a(g(j), h(j));
        return br0.b(Float.intBitsToFloat((int) (a >> 32)), Float.intBitsToFloat((int) (a & 4294967295L)));
    }
}
