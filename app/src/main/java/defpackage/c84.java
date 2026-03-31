package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c84 implements uc4 {
    private final Executor a;
    private final Object b = new Object();
    private oy1 c;

    public c84(Executor executor, oy1 oy1Var) {
        this.a = executor;
        this.c = oy1Var;
    }

    @Override // defpackage.uc4
    public final void b(gz2 gz2Var) {
        if (gz2Var.m() || gz2Var.k()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new a74(this, gz2Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
