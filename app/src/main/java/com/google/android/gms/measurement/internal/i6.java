package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
