package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ut3 implements rw3 {
    private final Executor a;
    private final Object b = new Object();
    private xq1 c;

    public ut3(Executor executor, xq1 xq1Var) {
        this.a = executor;
        this.c = xq1Var;
    }

    @Override // defpackage.rw3
    public final void b(bn2 bn2Var) {
        if (bn2Var.m()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new ct3(this, bn2Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
