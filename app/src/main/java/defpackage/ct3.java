package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ct3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ ut3 n;

    ct3(ut3 ut3Var, bn2 bn2Var) {
        this.n = ut3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        xq1 xq1Var;
        xq1 xq1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                ut3 ut3Var = this.n;
                xq1Var = ut3Var.c;
                if (xq1Var != null) {
                    xq1Var2 = ut3Var.c;
                    xq1Var2.a(this.m.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
