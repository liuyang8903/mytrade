package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ab4 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ dc4 n;

    ab4(dc4 dc4Var, gz2 gz2Var) {
        this.n = dc4Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sv2 sv2Var;
        try {
            sv2Var = this.n.b;
            gz2 a = sv2Var.a(this.m.i());
            if (a == null) {
                this.n.d(new NullPointerException("Continuation returned null"));
                return;
            }
            dc4 dc4Var = this.n;
            Executor executor = mz2.b;
            a.e(executor, dc4Var);
            a.d(executor, this.n);
            a.a(executor, this.n);
        } catch (CancellationException unused) {
            this.n.c();
        } catch (tg2 e) {
            if (e.getCause() instanceof Exception) {
                this.n.d((Exception) e.getCause());
            } else {
                this.n.d(e);
            }
        } catch (Exception e2) {
            this.n.d(e2);
        }
    }
}
