package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e9 implements Runnable {
    final /* synthetic */ n9 m;
    final /* synthetic */ AppMeasurementDynamiteService n;

    e9(AppMeasurementDynamiteService appMeasurementDynamiteService, n9 n9Var) {
        this.n = appMeasurementDynamiteService;
        this.m = n9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.e.I().H(this.m);
    }
}
