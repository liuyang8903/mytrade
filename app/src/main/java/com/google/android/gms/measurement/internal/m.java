package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
