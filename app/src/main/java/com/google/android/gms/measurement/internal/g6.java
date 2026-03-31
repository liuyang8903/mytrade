package com.google.android.gms.measurement.internal;

import defpackage.bc4;
import defpackage.xs3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g6 implements Runnable {
    final /* synthetic */ xs3 m;
    final /* synthetic */ long n;
    final /* synthetic */ int o;
    final /* synthetic */ long p;
    final /* synthetic */ boolean q;
    final /* synthetic */ xs3 r;
    final /* synthetic */ m6 s;

    g6(m6 m6Var, xs3 xs3Var, long j, int i, long j2, boolean z, xs3 xs3Var2) {
        this.s = m6Var;
        this.m = xs3Var;
        this.n = j;
        this.o = i;
        this.p = j2;
        this.q = z;
        this.r = xs3Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s.J(this.m);
        this.s.z(this.n, false);
        m6.c0(this.s, this.m, this.o, this.p, true, this.q);
        bc4.c();
        if (this.s.a.z().B(null, z2.u0)) {
            m6.b0(this.s, this.m, this.r);
        }
    }
}
