package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class uw3 implements Runnable {
    final /* synthetic */ gz2 m;
    final /* synthetic */ ey3 n;

    uw3(ey3 ey3Var, gz2 gz2Var) {
        this.n = ey3Var;
        this.m = gz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sd4 sd4Var;
        sd4 sd4Var2;
        sd4 sd4Var3;
        t80 t80Var;
        sd4 sd4Var4;
        sd4 sd4Var5;
        if (this.m.k()) {
            sd4Var5 = this.n.c;
            sd4Var5.q();
            return;
        }
        try {
            t80Var = this.n.b;
            Object a = t80Var.a(this.m);
            sd4Var4 = this.n.c;
            sd4Var4.p(a);
        } catch (tg2 e) {
            if (e.getCause() instanceof Exception) {
                sd4Var3 = this.n.c;
                sd4Var3.o((Exception) e.getCause());
            } else {
                sd4Var2 = this.n.c;
                sd4Var2.o(e);
            }
        } catch (Exception e2) {
            sd4Var = this.n.c;
            sd4Var.o(e2);
        }
    }
}
