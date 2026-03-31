package com.google.android.gms.measurement.internal;

import defpackage.lx3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class f8 implements Runnable {
    final /* synthetic */ lx3 m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ boolean p;
    final /* synthetic */ AppMeasurementDynamiteService q;

    f8(AppMeasurementDynamiteService appMeasurementDynamiteService, lx3 lx3Var, String str, String str2, boolean z) {
        this.q = appMeasurementDynamiteService;
        this.m = lx3Var;
        this.n = str;
        this.o = str2;
        this.p = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.e.L().V(this.m, this.n, this.o, this.p);
    }
}
