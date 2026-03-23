package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class m implements Runnable {
    final /* synthetic */ i5 m;
    final /* synthetic */ n n;

    m(n nVar, i5 i5Var) {
        this.n = nVar;
        this.m = i5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.d();
        if (c.a()) {
            this.m.a().z(this);
            return;
        }
        boolean e = this.n.e();
        this.n.c = 0L;
        if (e) {
            this.n.c();
        }
    }
}
