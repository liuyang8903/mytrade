package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qg3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ ai3 n;

    qg3(ai3 ai3Var, bn2 bn2Var) {
        this.n = ai3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        px3 px3Var;
        px3 px3Var2;
        px3 px3Var3;
        o70 o70Var;
        px3 px3Var4;
        px3 px3Var5;
        if (this.m.k()) {
            px3Var5 = this.n.c;
            px3Var5.q();
            return;
        }
        try {
            o70Var = this.n.b;
            Object a = o70Var.a(this.m);
            px3Var4 = this.n.c;
            px3Var4.p(a);
        } catch (m62 e) {
            if (e.getCause() instanceof Exception) {
                px3Var3 = this.n.c;
                px3Var3.o((Exception) e.getCause());
            } else {
                px3Var2 = this.n.c;
                px3Var2.o(e);
            }
        } catch (Exception e2) {
            px3Var = this.n.c;
            px3Var.o(e2);
        }
    }
}
