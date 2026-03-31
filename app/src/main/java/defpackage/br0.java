package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class br0 {
    public final long a;

    private /* synthetic */ br0(long j) {
        this.a = j;
    }

    public static final /* synthetic */ br0 a(long j) {
        return new br0(j);
    }

    public static long b(float f, float f2) {
        return c((Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    public static boolean d(long j, Object obj) {
        return (obj instanceof br0) && j == ((br0) obj).g();
    }

    public static int e(long j) {
        return ar0.a(j);
    }

    public static String f(long j) {
        return '(' + Float.intBitsToFloat((int) (j >> 32)) + ", " + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public final /* synthetic */ long g() {
        return this.a;
    }

    public int hashCode() {
        return e(this.a);
    }

    public String toString() {
        return f(this.a);
    }

    public static long c(long j) {
        return j;
    }
}
