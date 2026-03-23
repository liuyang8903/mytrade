package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gk3 {
    final ge3 a;
    final rl3 b;
    final rl3 c;
    final vp3 d;

    public gk3() {
        ge3 ge3Var = new ge3();
        this.a = ge3Var;
        rl3 rl3Var = new rl3(null, ge3Var);
        this.c = rl3Var;
        this.b = rl3Var.a();
        vp3 vp3Var = new vp3();
        this.d = vp3Var;
        rl3Var.g("require", new ox3(vp3Var));
        vp3Var.a("internal.platform", new Callable() { // from class: wi3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new ux3();
            }
        });
        rl3Var.g("runtime.counter", new oc3(Double.valueOf(0.0d)));
    }

    public final nd3 a(rl3 rl3Var, xm3... xm3VarArr) {
        nd3 nd3Var = nd3.e;
        for (xm3 xm3Var : xm3VarArr) {
            nd3Var = mo3.a(xm3Var);
            en3.c(this.c);
            if ((nd3Var instanceof pd3) || (nd3Var instanceof kd3)) {
                nd3Var = this.a.a(rl3Var, nd3Var);
            }
        }
        return nd3Var;
    }
}
