package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xq3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ zr3 n;

    xq3(zr3 zr3Var, bn2 bn2Var) {
        this.n = zr3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        nq1 nq1Var;
        nq1 nq1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                zr3 zr3Var = this.n;
                nq1Var = zr3Var.c;
                if (nq1Var != null) {
                    nq1Var2 = zr3Var.c;
                    nq1Var2.d((Exception) kw1.l(this.m.h()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
