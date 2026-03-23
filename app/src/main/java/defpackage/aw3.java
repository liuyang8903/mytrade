package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class aw3 implements xq1, nq1, gq1, rw3 {
    private final Executor a;
    private final tj2 b;
    private final px3 c;

    public aw3(Executor executor, tj2 tj2Var, px3 px3Var) {
        this.a = executor;
        this.b = tj2Var;
        this.c = px3Var;
    }

    @Override // defpackage.xq1
    public final void a(Object obj) {
        this.c.p(obj);
    }

    @Override // defpackage.rw3
    public final void b(bn2 bn2Var) {
        this.a.execute(new xu3(this, bn2Var));
    }

    @Override // defpackage.gq1
    public final void c() {
        this.c.q();
    }

    @Override // defpackage.nq1
    public final void d(Exception exc) {
        this.c.o(exc);
    }
}
