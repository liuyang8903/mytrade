package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ul3 implements Runnable {
    final /* synthetic */ gn3 m;

    ul3(gn3 gn3Var) {
        this.m = gn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        gq1 gq1Var;
        gq1 gq1Var2;
        obj = this.m.b;
        synchronized (obj) {
            try {
                gn3 gn3Var = this.m;
                gq1Var = gn3Var.c;
                if (gq1Var != null) {
                    gq1Var2 = gn3Var.c;
                    gq1Var2.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
