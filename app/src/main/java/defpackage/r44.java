package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r44 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ z54 n;

    r44(z54 z54Var, gz2 gz2Var) {
        this.n = z54Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        jy1 jy1Var;
        jy1 jy1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                z54 z54Var = this.n;
                jy1Var = z54Var.c;
                if (jy1Var != null) {
                    jy1Var2 = z54Var.c;
                    jy1Var2.a(this.m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
