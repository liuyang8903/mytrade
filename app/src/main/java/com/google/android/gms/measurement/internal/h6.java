package com.google.android.gms.measurement.internal;

import defpackage.bc4;
import defpackage.xs3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class h6 implements Runnable {
    final /* synthetic */ xs3 m;
    final /* synthetic */ int n;
    final /* synthetic */ long o;
    final /* synthetic */ boolean p;
    final /* synthetic */ xs3 q;
    final /* synthetic */ m6 r;

    h6(m6 m6Var, xs3 xs3Var, int i, long j, boolean z, xs3 xs3Var2) {
        this.r = m6Var;
        this.m = xs3Var;
        this.n = i;
        this.o = j;
        this.p = z;
        this.q = xs3Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.J(this.m);
        m6.c0(this.r, this.m, this.n, this.o, false, this.p);
        bc4.c();
        if (this.r.a.z().B(null, z2.u0)) {
            m6.b0(this.r, this.m, this.q);
        }
    }
}
