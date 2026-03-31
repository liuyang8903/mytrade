package com.google.android.gms.measurement.internal;

import defpackage.j10;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class p8 {
    private final j10 a;
    private long b;

    public p8(j10 j10Var) {
        x42.l(j10Var);
        this.a = j10Var;
    }

    public final void a() {
        this.b = 0L;
    }

    public final void b() {
        this.b = this.a.b();
    }

    public final boolean c(long j) {
        return this.b == 0 || this.a.b() - this.b >= 3600000;
    }
}
