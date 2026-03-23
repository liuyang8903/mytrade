package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ai3 implements rw3 {
    private final Executor a;
    private final o70 b;
    private final px3 c;

    public ai3(Executor executor, o70 o70Var, px3 px3Var) {
        this.a = executor;
        this.b = o70Var;
        this.c = px3Var;
    }

    @Override // defpackage.rw3
    public final void b(bn2 bn2Var) {
        this.a.execute(new qg3(this, bn2Var));
    }
}
