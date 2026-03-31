package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k34 implements uc4 {
    private final Executor a;
    private final Object b = new Object();
    private hy1 c;

    public k34(Executor executor, hy1 hy1Var) {
        this.a = executor;
        this.c = hy1Var;
    }

    @Override // defpackage.uc4
    public final void b(gz2 gz2Var) {
        if (gz2Var.k()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new y14(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
