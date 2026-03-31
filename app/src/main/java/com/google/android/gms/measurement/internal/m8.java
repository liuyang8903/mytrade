package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.gb4;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class m8 {
    protected long a;
    protected long b;
    private final n c;
    final /* synthetic */ o8 d;

    public m8(o8 o8Var) {
        this.d = o8Var;
        this.c = new l8(this, o8Var.a);
        long b = o8Var.a.c().b();
        this.a = b;
        this.b = b;
    }

    final void a() {
        this.c.b();
        this.a = 0L;
        this.b = 0L;
    }

    final void b(long j) {
        this.c.b();
    }

    final void c(long j) {
        this.d.h();
        this.c.b();
        this.a = j;
        this.b = j;
    }

    public final boolean d(boolean z, boolean z2, long j) {
        this.d.h();
        this.d.i();
        gb4.c();
        if (!this.d.a.z().B(null, z2.f0)) {
            this.d.a.F().o.b(this.d.a.c().a());
        } else if (this.d.a.o()) {
            this.d.a.F().o.b(this.d.a.c().a());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            this.d.a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        this.d.a.b().v().b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        k9.y(this.d.a.K().s(!this.d.a.z().D()), bundle, true);
        if (!z2) {
            this.d.a.I().u("auto", "_e", bundle);
        }
        this.a = j;
        this.c.b();
        this.c.d(3600000L);
        return true;
    }
}
