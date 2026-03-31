package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class i6 implements Runnable {
    final /* synthetic */ boolean m;
    final /* synthetic */ m6 n;

    i6(m6 m6Var, boolean z) {
        this.n = m6Var;
        this.m = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean o = this.n.a.o();
        boolean n = this.n.a.n();
        this.n.a.k(this.m);
        if (n == this.m) {
            this.n.a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.m));
        }
        if (this.n.a.o() == o || this.n.a.o() != this.n.a.n()) {
            this.n.a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.m), Boolean.valueOf(o));
        }
        this.n.P();
    }
}
