package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ig0 implements Comparable {
    public static final a m = new a(null);
    private static final long n = a(0);
    private static final long o;
    private static final long p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    static {
        long b;
        long b2;
        b = kg0.b(4611686018427387903L);
        o = b;
        b2 = kg0.b(-4611686018427387903L);
        p = b2;
    }

    public static long a(long j) {
        if (!jg0.a()) {
            return j;
        }
        if (c(j)) {
            long b = b(j);
            if (-4611686018426999999L <= b && b < 4611686018427000000L) {
                return j;
            }
            throw new AssertionError(b(j) + " ns is out of nanoseconds range");
        }
        long b2 = b(j);
        if (-4611686018427387903L > b2 || b2 >= 4611686018427387904L) {
            throw new AssertionError(b(j) + " ms is out of milliseconds range");
        }
        long b3 = b(j);
        if (-4611686018426L > b3) {
            return j;
        }
        if (b3 >= 4611686018427L) {
            return j;
        }
        throw new AssertionError(b(j) + " ms is denormalized");
    }

    private static final long b(long j) {
        return j >> 1;
    }

    private static final boolean c(long j) {
        return (((int) j) & 1) == 0;
    }
}
