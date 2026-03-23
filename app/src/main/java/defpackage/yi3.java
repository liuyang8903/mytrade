package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class yi3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ ik3 n;

    yi3(ik3 ik3Var, bn2 bn2Var) {
        this.n = ik3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        px3 px3Var;
        px3 px3Var2;
        px3 px3Var3;
        o70 o70Var;
        try {
            o70Var = this.n.b;
            bn2 bn2Var = (bn2) o70Var.a(this.m);
            if (bn2Var == null) {
                this.n.d(new NullPointerException("Continuation returned null"));
                return;
            }
            ik3 ik3Var = this.n;
            Executor executor = jn2.b;
            bn2Var.e(executor, ik3Var);
            bn2Var.d(executor, this.n);
            bn2Var.a(executor, this.n);
        } catch (m62 e) {
            if (e.getCause() instanceof Exception) {
                px3Var3 = this.n.c;
                px3Var3.o((Exception) e.getCause());
            } else {
                px3Var2 = this.n.c;
                px3Var2.o(e);
            }
        } catch (Exception e2) {
            px3Var = this.n.c;
            px3Var.o(e2);
        }
    }
}
