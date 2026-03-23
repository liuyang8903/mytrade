package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class zd0 implements Executor {
    public final c80 m;

    public zd0(c80 c80Var) {
        this.m = c80Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c80 c80Var = this.m;
        sh0 sh0Var = sh0.m;
        if (c80Var.h0(sh0Var)) {
            this.m.X(sh0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.m.toString();
    }
}
