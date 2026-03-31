package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g83 extends m90 {
    public static final g83 o = new g83();

    private g83() {
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        ed0.u.u0(runnable, true, false);
    }

    @Override // defpackage.m90
    public void n0(f90 f90Var, Runnable runnable) {
        ed0.u.u0(runnable, true, true);
    }

    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        tb1.a(i);
        return i >= qz2.d ? tb1.b(this, str) : super.q0(i, str);
    }

    @Override // defpackage.m90
    public String toString() {
        return "Dispatchers.IO";
    }
}
