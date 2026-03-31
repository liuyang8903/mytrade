package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class na0 {
    public static final a b = new a(null);
    private final float[] a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final na0 a(float f, float f2, float f3, float f4, float f5, float f6) {
            float f7 = f3 - f;
            float f8 = f4 - f2;
            long c = da3.c(f7, f8);
            float f9 = f5 - f;
            float f10 = f6 - f2;
            long c2 = da3.c(f9, f10);
            long m = da3.m(c);
            long m2 = da3.m(c2);
            boolean z = a32.c(m, f9, f10) >= 0.0f;
            float d = a32.d(c, c2);
            if (d > 0.999f) {
                return b(f3, f4, f5, f6);
            }
            float d2 = ((((da3.d(f7, f8) * 4.0f) / 3.0f) * (((float) Math.sqrt(2 * r9)) - ((float) Math.sqrt(r5 - (d * d))))) / (1 - d)) * (z ? 1.0f : -1.0f);
            return oa0.a(f3, f4, f3 + (a32.g(m) * d2), f4 + (a32.h(m) * d2), f5 - (a32.g(m2) * d2), f6 - (a32.h(m2) * d2), f5, f6);
        }

        public final na0 b(float f, float f2, float f3, float f4) {
            return oa0.a(f, f2, da3.i(f, f3, 0.33333334f), da3.i(f2, f4, 0.33333334f), da3.i(f, f3, 0.6666667f), da3.i(f2, f4, 0.6666667f), f3, f4);
        }

        private a() {
        }
    }

    public /* synthetic */ na0(long j, long j2, long j3, long j4, qc0 qc0Var) {
        this(j, j2, j3, j4);
    }

    private final boolean o(float f) {
        return Math.abs(f) < 1.0E-4f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x01c7, code lost:
    
        if (r3 > r9) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01c9, code lost:
    
        r9 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0218, code lost:
    
        if (r3 > r9) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(float[] r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na0.a(float[], boolean):void");
    }

    public final float b() {
        return this.a[0];
    }

    public final float c() {
        return this.a[1];
    }

    public final float d() {
        return this.a[6];
    }

    public final float e() {
        return this.a[7];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof na0) {
            return Arrays.equals(this.a, ((na0) obj).a);
        }
        return false;
    }

    public final float f() {
        return this.a[2];
    }

    public final float g() {
        return this.a[3];
    }

    public final float h() {
        return this.a[4];
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final float i() {
        return this.a[5];
    }

    public final float[] j() {
        return this.a;
    }

    public final long k(float f) {
        float f2 = 1 - f;
        float f3 = f2 * f2 * f2;
        float f4 = 3 * f;
        float f5 = f4 * f2 * f2;
        float f6 = f4 * f * f2;
        float f7 = f * f * f;
        return br0.b((b() * f3) + (f() * f5) + (h() * f6) + (d() * f7), (c() * f3) + (g() * f5) + (i() * f6) + (e() * f7));
    }

    public final na0 l() {
        return oa0.a(d(), e(), h(), i(), f(), g(), b(), c());
    }

    public final i12 m(float f) {
        float f2 = 1 - f;
        long k = k(f);
        float f3 = f2 * f2;
        float f4 = 2 * f2 * f;
        float f5 = f * f;
        return f53.a(oa0.a(b(), c(), (b() * f2) + (f() * f), (c() * f2) + (g() * f), (b() * f3) + (f() * f4) + (h() * f5), (c() * f3) + (g() * f4) + (i() * f5), a32.g(k), a32.h(k)), oa0.a(a32.g(k), a32.h(k), (f() * f3) + (h() * f4) + (d() * f5), (g() * f3) + (i() * f4) + (e() * f5), (h() * f2) + (d() * f), (i() * f2) + (e() * f), d(), e()));
    }

    public final na0 n(b32 b32Var) {
        k61.e(b32Var, "f");
        eo1 eo1Var = new eo1();
        f8.l(this.a, eo1Var.j(), 0, 0, 0, 14, null);
        eo1Var.q(b32Var);
        return eo1Var;
    }

    public final boolean p() {
        return Math.abs(b() - d()) < 1.0E-4f && Math.abs(c() - e()) < 1.0E-4f;
    }

    public String toString() {
        return "anchor0: (" + b() + ", " + c() + ") control0: (" + f() + ", " + g() + "), control1: (" + h() + ", " + i() + "), anchor1: (" + d() + ", " + e() + ')';
    }

    public na0(float[] fArr) {
        k61.e(fArr, "points");
        this.a = fArr;
        if (fArr.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public /* synthetic */ na0(float[] fArr, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? new float[8] : fArr);
    }

    private na0(long j, long j2, long j3, long j4) {
        this(new float[]{a32.g(j), a32.h(j), a32.g(j2), a32.h(j2), a32.g(j3), a32.h(j3), a32.g(j4), a32.h(j4)});
    }
}
