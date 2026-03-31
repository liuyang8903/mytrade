package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class s5 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ long o;
    final /* synthetic */ Bundle p;
    final /* synthetic */ boolean q;
    final /* synthetic */ boolean r;
    final /* synthetic */ boolean s;
    final /* synthetic */ String t;
    final /* synthetic */ m6 u;

    s5(m6 m6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.u = m6Var;
        this.m = str;
        this.n = str2;
        this.o = j;
        this.p = bundle;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.u.w(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }
}
