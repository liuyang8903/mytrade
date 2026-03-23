package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xu3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ aw3 n;

    xu3(aw3 aw3Var, bn2 bn2Var) {
        this.n = aw3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tj2 tj2Var;
        try {
            tj2Var = this.n.b;
            bn2 a = tj2Var.a(this.m.i());
            if (a == null) {
                this.n.d(new NullPointerException("Continuation returned null"));
                return;
            }
            aw3 aw3Var = this.n;
            Executor executor = jn2.b;
            a.e(executor, aw3Var);
            a.d(executor, this.n);
            a.a(executor, this.n);
        } catch (CancellationException unused) {
            this.n.c();
        } catch (m62 e) {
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
