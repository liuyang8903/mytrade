package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q94 extends s94 {
    q94(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.s94
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // defpackage.s94
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // defpackage.s94
    public final void c(Object obj, long j, boolean z) {
        if (t94.h) {
            t94.d(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            t94.e(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.s94
    public final void d(Object obj, long j, byte b) {
        if (t94.h) {
            t94.d(obj, j, b);
        } else {
            t94.e(obj, j, b);
        }
    }

    @Override // defpackage.s94
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.s94
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.s94
    public final boolean g(Object obj, long j) {
        return t94.h ? t94.y(obj, j) : t94.z(obj, j);
    }
}
