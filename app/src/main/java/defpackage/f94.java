package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class f94 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ x94 n;

    f94(x94 x94Var, gz2 gz2Var) {
        this.n = x94Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        yy1 yy1Var;
        yy1 yy1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                x94 x94Var = this.n;
                yy1Var = x94Var.c;
                if (yy1Var != null) {
                    yy1Var2 = x94Var.c;
                    yy1Var2.a(this.m.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
