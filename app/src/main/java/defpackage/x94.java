package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x94 implements uc4 {
    private final Executor a;
    private final Object b = new Object();
    private yy1 c;

    public x94(Executor executor, yy1 yy1Var) {
        this.a = executor;
        this.c = yy1Var;
    }

    @Override // defpackage.uc4
    public final void b(gz2 gz2Var) {
        if (gz2Var.m()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new f94(this, gz2Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
