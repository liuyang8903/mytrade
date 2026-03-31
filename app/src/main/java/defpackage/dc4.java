package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class dc4 implements yy1, oy1, hy1, uc4 {
    private final Executor a;
    private final sv2 b;
    private final sd4 c;

    public dc4(Executor executor, sv2 sv2Var, sd4 sd4Var) {
        this.a = executor;
        this.b = sv2Var;
        this.c = sd4Var;
    }

    @Override // defpackage.yy1
    public final void a(Object obj) {
        this.c.p(obj);
    }

    @Override // defpackage.uc4
    public final void b(gz2 gz2Var) {
        this.a.execute(new ab4(this, gz2Var));
    }

    @Override // defpackage.hy1
    public final void c() {
        this.c.q();
    }

    @Override // defpackage.oy1
    public final void d(Exception exc) {
        this.c.o(exc);
    }
}
