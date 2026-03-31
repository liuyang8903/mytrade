package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y14 implements Runnable {
    final /* synthetic */ k34 m;

    y14(k34 k34Var) {
        this.m = k34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        hy1 hy1Var;
        hy1 hy1Var2;
        obj = this.m.b;
        synchronized (obj) {
            try {
                k34 k34Var = this.m;
                hy1Var = k34Var.c;
                if (hy1Var != null) {
                    hy1Var2 = k34Var.c;
                    hy1Var2.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
