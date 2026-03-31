package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class cg0 implements Executor {
    public final m90 m;

    public cg0(m90 m90Var) {
        this.m = m90Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m90 m90Var = this.m;
        fk0 fk0Var = fk0.m;
        if (m90Var.o0(fk0Var)) {
            this.m.m0(fk0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.m.toString();
    }
}
