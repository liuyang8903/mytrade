package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class j8 implements Runnable {
    final long m;
    final long n;
    final /* synthetic */ k8 o;

    j8(k8 k8Var, long j, long j2) {
        this.o = k8Var;
        this.m = j;
        this.n = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.b.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.i8
            @Override // java.lang.Runnable
            public final void run() {
                j8 j8Var = j8.this;
                k8 k8Var = j8Var.o;
                long j = j8Var.m;
                long j2 = j8Var.n;
                k8Var.b.h();
                k8Var.b.a.b().q().a("Application going to the background");
                k8Var.b.a.F().q.a(true);
                Bundle bundle = new Bundle();
                if (!k8Var.b.a.z().D()) {
                    k8Var.b.e.b(j2);
                    k8Var.b.e.d(false, false, j2);
                }
                k8Var.b.a.I().v("auto", "_ab", j, bundle);
            }
        });
    }
}
