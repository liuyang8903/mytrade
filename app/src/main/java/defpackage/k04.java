package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class k04 {
    final ku3 a;
    final v14 b;
    final v14 c;
    final y54 d;

    public k04() {
        ku3 ku3Var = new ku3();
        this.a = ku3Var;
        v14 v14Var = new v14(null, ku3Var);
        this.c = v14Var;
        this.b = v14Var.a();
        y54 y54Var = new y54();
        this.d = y54Var;
        v14Var.g("require", new rd4(y54Var));
        y54Var.a("internal.platform", new Callable() { // from class: az3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new xd4();
            }
        });
        v14Var.g("runtime.counter", new ss3(Double.valueOf(0.0d)));
    }

    public final rt3 a(v14 v14Var, b34... b34VarArr) {
        rt3 rt3Var = rt3.e;
        for (b34 b34Var : b34VarArr) {
            rt3Var = p44.a(b34Var);
            i34.c(this.c);
            if ((rt3Var instanceof tt3) || (rt3Var instanceof ot3)) {
                rt3Var = this.a.a(v14Var, rt3Var);
            }
        }
        return rt3Var;
    }
}
