package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class li0 implements Comparable {
    public static final a m = new a(null);
    private static final long n = e(0);
    private static final long o;
    private static final long p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    static {
        long g;
        long g2;
        g = ni0.g(4611686018427387903L);
        o = g;
        g2 = ni0.g(-4611686018427387903L);
        p = g2;
    }

    private static final long d(long j, long j2, long j3) {
        long l;
        long g;
        long k;
        long k2;
        long i;
        l = ni0.l(j3);
        long j4 = j2 + l;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            g = ni0.g(jc2.h(j4, -4611686018427387903L, 4611686018427387903L));
            return g;
        }
        k = ni0.k(l);
        long j5 = j3 - k;
        k2 = ni0.k(j4);
        i = ni0.i(k2 + j5);
        return i;
    }

    public static long e(long j) {
        if (!mi0.a()) {
            return j;
        }
        if (l(j)) {
            long i = i(j);
            if (-4611686018426999999L <= i && i < 4611686018427000000L) {
                return j;
            }
            throw new AssertionError(i(j) + " ns is out of nanoseconds range");
        }
        long i2 = i(j);
        if (-4611686018427387903L > i2 || i2 >= 4611686018427387904L) {
            throw new AssertionError(i(j) + " ms is out of milliseconds range");
        }
        long i3 = i(j);
        if (-4611686018426L > i3) {
            return j;
        }
        if (i3 >= 4611686018427L) {
            return j;
        }
        throw new AssertionError(i(j) + " ms is denormalized");
    }

    public static final long f(long j) {
        return (k(j) && j(j)) ? i(j) : p(j, pi0.p);
    }

    private static final pi0 g(long j) {
        return l(j) ? pi0.n : pi0.p;
    }

    private static final long i(long j) {
        return j >> 1;
    }

    public static final boolean j(long j) {
        return !m(j);
    }

    private static final boolean k(long j) {
        return (((int) j) & 1) == 1;
    }

    private static final boolean l(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean m(long j) {
        return j == o || j == p;
    }

    public static final boolean n(long j) {
        return j > 0;
    }

    public static final long o(long j, long j2) {
        long h;
        long j3;
        if (m(j)) {
            if (j(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m(j2)) {
            return j2;
        }
        if ((((int) j) & 1) != (((int) j2) & 1)) {
            return k(j) ? d(j, i(j), i(j2)) : d(j, i(j2), i(j));
        }
        long i = i(j) + i(j2);
        if (l(j)) {
            j3 = ni0.j(i);
            return j3;
        }
        h = ni0.h(i);
        return h;
    }

    public static final long p(long j, pi0 pi0Var) {
        k61.e(pi0Var, "unit");
        if (j == o) {
            return Long.MAX_VALUE;
        }
        if (j == p) {
            return Long.MIN_VALUE;
        }
        return qi0.a(i(j), g(j), pi0Var);
    }
}
