package com.google.android.gms.measurement.internal;

import defpackage.lx3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class m9 implements Runnable {
    final /* synthetic */ lx3 m;
    final /* synthetic */ AppMeasurementDynamiteService n;

    m9(AppMeasurementDynamiteService appMeasurementDynamiteService, lx3 lx3Var) {
        this.n = appMeasurementDynamiteService;
        this.m = lx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.e.N().D(this.m, this.n.e.n());
    }
}
