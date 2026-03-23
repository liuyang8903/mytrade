package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class oo3 implements Runnable {
    final /* synthetic */ bn2 m;
    final /* synthetic */ wp3 n;

    oo3(wp3 wp3Var, bn2 bn2Var) {
        this.n = wp3Var;
        this.m = bn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        iq1 iq1Var;
        iq1 iq1Var2;
        obj = this.n.b;
        synchronized (obj) {
            try {
                wp3 wp3Var = this.n;
                iq1Var = wp3Var.c;
                if (iq1Var != null) {
                    iq1Var2 = wp3Var.c;
                    iq1Var2.a(this.m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
