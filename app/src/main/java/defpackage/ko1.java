package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ko1 extends pj2 {
    private int f;

    public ko1(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        h(qj2.c(i));
    }

    private final void f() {
        this.f = qj2.a(c()) - this.e;
    }

    private final void g(int i) {
        long[] jArr;
        if (i == 0) {
            jArr = qj2.a;
        } else {
            long[] jArr2 = new long[((i + 15) & (-8)) >> 3];
            f8.t(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.a = jArr;
        int i2 = i >> 3;
        long j = 255 << ((i & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        f();
    }

    private final void h(int i) {
        int max = i > 0 ? Math.max(7, qj2.b(i)) : 0;
        this.d = max;
        g(max);
        this.b = new Object[max];
        this.c = new Object[max];
    }
}
