package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k8 {
    private j8 a;
    final /* synthetic */ o8 b;

    k8(o8 o8Var) {
        this.b = o8Var;
    }

    final void a(long j) {
        Handler handler;
        this.a = new j8(this, this.b.a.c().a(), j);
        handler = this.b.c;
        handler.postDelayed(this.a, 2000L);
    }

    final void b() {
        Handler handler;
        this.b.h();
        j8 j8Var = this.a;
        if (j8Var != null) {
            handler = this.b.c;
            handler.removeCallbacks(j8Var);
        }
        this.b.a.F().q.a(false);
    }
}
