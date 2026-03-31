package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class bg2 {
    private final long a;
    private final long b;
    private final long c;
    private final b90 d;
    private final long e;
    private final long f;
    private final float g;
    private final float h;
    private final float i;
    private final float j;
    private final float k;
    private long l;

    public /* synthetic */ bg2(long j, long j2, long j3, b90 b90Var, qc0 qc0Var) {
        this(j, j2, j3, b90Var);
    }

    private final float a(float f) {
        if (f > e()) {
            return this.h;
        }
        float f2 = this.k;
        if (f > f2) {
            return (this.h * (f - f2)) / (e() - this.k);
        }
        return 0.0f;
    }

    private final na0 b(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        long e = a32.e(a32.j(j2, j));
        long k = a32.k(j, a32.l(a32.l(e, f), 1 + f2));
        long j6 = j3;
        long i = a32.i(j6, a32.b(a32.k(j3, j4), 2.0f), f2);
        long k2 = a32.k(j5, a32.l(da3.c(a32.g(i) - a32.g(j5), a32.h(i) - a32.h(j5)), f3));
        br0 g = g(j2, e, k2, da3.m(a32.j(k2, j5)));
        if (g != null) {
            j6 = g.g();
        }
        return new na0(k, a32.b(a32.k(k, a32.l(j6, 2.0f)), 3.0f), j6, k2, null);
    }

    private final br0 g(long j, long j2, long j3, long j4) {
        long m = da3.m(j4);
        float d = a32.d(j2, m);
        if (Math.abs(d) < 1.0E-4f) {
            return null;
        }
        float d2 = a32.d(a32.j(j3, j), m);
        if (Math.abs(d) < Math.abs(d2) * 1.0E-4f) {
            return null;
        }
        return br0.a(a32.k(j, a32.l(j2, d2 / d)));
    }

    public final long c() {
        return this.l;
    }

    public final List d(float f, float f2) {
        float min = Math.min(f, f2);
        float f3 = this.k;
        if (f3 < 1.0E-4f || min < 1.0E-4f || this.g < 1.0E-4f) {
            long j = this.b;
            this.l = j;
            return j20.d(na0.b.b(a32.g(j), a32.h(this.b), a32.g(this.b), a32.h(this.b)));
        }
        float min2 = Math.min(min, f3);
        float a = a(f);
        float a2 = a(f2);
        float f4 = (this.g * min2) / this.k;
        this.l = a32.k(this.b, a32.l(a32.e(a32.b(a32.k(this.e, this.f), 2.0f)), (float) Math.sqrt(da3.n(f4) + da3.n(min2))));
        long k = a32.k(this.b, a32.l(this.e, min2));
        long k2 = a32.k(this.b, a32.l(this.f, min2));
        na0 b = b(min2, a, this.b, this.a, k, k2, this.l, f4);
        na0 l = b(min2, a2, this.b, this.c, k2, k, this.l, f4).l();
        return j20.m(b, na0.b.a(a32.g(this.l), a32.h(this.l), b.d(), b.e(), l.b(), l.c()), l);
    }

    public final float e() {
        return (1 + this.h) * this.k;
    }

    public final float f() {
        return this.k;
    }

    private bg2(long j, long j2, long j3, b90 b90Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = b90Var;
        long e = a32.e(a32.j(j, j2));
        this.e = e;
        long e2 = a32.e(a32.j(j3, j2));
        this.f = e2;
        float a = b90Var != null ? b90Var.a() : 0.0f;
        this.g = a;
        this.h = b90Var != null ? b90Var.b() : 0.0f;
        float d = a32.d(e, e2);
        this.i = d;
        float f = 1;
        float sqrt = (float) Math.sqrt(f - da3.n(d));
        this.j = sqrt;
        this.k = ((double) sqrt) > 0.001d ? (a * (d + f)) / sqrt : 0.0f;
        this.l = br0.b(0.0f, 0.0f);
    }
}
