package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a74 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ c84 n;

    a74(c84 c84Var, gz2 gz2Var) {
        this.n = c84Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        oy1 oy1Var;
        oy1 oy1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                c84 c84Var = this.n;
                oy1Var = c84Var.c;
                if (oy1Var != null) {
                    oy1Var2 = c84Var.c;
                    oy1Var2.d((Exception) x42.l(this.m.h()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
