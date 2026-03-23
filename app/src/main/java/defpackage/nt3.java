package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class nt3 extends pt3 {
    nt3(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.pt3
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // defpackage.pt3
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // defpackage.pt3
    public final void c(Object obj, long j, boolean z) {
        if (qt3.h) {
            qt3.d(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            qt3.e(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.pt3
    public final void d(Object obj, long j, byte b) {
        if (qt3.h) {
            qt3.d(obj, j, b);
        } else {
            qt3.e(obj, j, b);
        }
    }

    @Override // defpackage.pt3
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.pt3
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.pt3
    public final boolean g(Object obj, long j) {
        return qt3.h ? qt3.y(obj, j) : qt3.z(obj, j);
    }
}
