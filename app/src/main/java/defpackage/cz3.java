package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class cz3 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ m04 n;

    cz3(m04 m04Var, gz2 gz2Var) {
        this.n = m04Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sd4 sd4Var;
        sd4 sd4Var2;
        sd4 sd4Var3;
        t80 t80Var;
        try {
            t80Var = this.n.b;
            gz2 gz2Var = (gz2) t80Var.a(this.m);
            if (gz2Var == null) {
                this.n.d(new NullPointerException("Continuation returned null"));
                return;
            }
            m04 m04Var = this.n;
            Executor executor = mz2.b;
            gz2Var.e(executor, m04Var);
            gz2Var.d(executor, this.n);
            gz2Var.a(executor, this.n);
        } catch (tg2 e) {
            if (e.getCause() instanceof Exception) {
                sd4Var3 = this.n.c;
                sd4Var3.o((Exception) e.getCause());
            } else {
                sd4Var2 = this.n.c;
                sd4Var2.o(e);
            }
        } catch (Exception e2) {
            sd4Var = this.n.c;
            sd4Var.o(e2);
        }
    }
}
