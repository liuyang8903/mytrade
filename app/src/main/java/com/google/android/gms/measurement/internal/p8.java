package com.google.android.gms.measurement.internal;

import defpackage.kw1;
import defpackage.q00;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class p8 {
    private final q00 a;
    private long b;

    public p8(q00 q00Var) {
        kw1.l(q00Var);
        this.a = q00Var;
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
