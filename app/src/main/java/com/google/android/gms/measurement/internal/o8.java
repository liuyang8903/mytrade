package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import defpackage.mg3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class o8 extends u3 {
    private Handler c;
    protected final n8 d;
    protected final m8 e;
    protected final k8 f;

    o8(n4 n4Var) {
        super(n4Var);
        this.d = new n8(this);
        this.e = new m8(this);
        this.f = new k8(this);
    }

    static /* bridge */ /* synthetic */ void q(o8 o8Var, long j) {
        o8Var.h();
        o8Var.s();
        o8Var.a.b().v().b("Activity paused, time", Long.valueOf(j));
        o8Var.f.a(j);
        if (o8Var.a.z().D()) {
            o8Var.e.b(j);
        }
    }

    static /* bridge */ /* synthetic */ void r(o8 o8Var, long j) {
        o8Var.h();
        o8Var.s();
        o8Var.a.b().v().b("Activity resumed, time", Long.valueOf(j));
        if (o8Var.a.z().D() || o8Var.a.F().q.b()) {
            o8Var.e.c(j);
        }
        o8Var.f.b();
        n8 n8Var = o8Var.d;
        n8Var.a.h();
        if (n8Var.a.a.o()) {
            n8Var.b(n8Var.a.a.c().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.c == null) {
            this.c = new mg3(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    protected final boolean n() {
        return false;
    }
}
