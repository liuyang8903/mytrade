package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o73 extends m90 {
    public static final o73 o = new o73();

    private o73() {
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        nl3 nl3Var = (nl3) f90Var.c(nl3.o);
        if (nl3Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        nl3Var.n = true;
    }

    @Override // defpackage.m90
    public boolean o0(f90 f90Var) {
        return false;
    }

    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.m90
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
