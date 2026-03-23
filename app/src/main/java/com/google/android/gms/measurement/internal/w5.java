package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w5 implements Runnable {
    final /* synthetic */ Bundle m;
    final /* synthetic */ m6 n;

    w5(m6 m6Var, Bundle bundle) {
        this.n = m6Var;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6 m6Var = this.n;
        Bundle bundle = this.m;
        m6Var.h();
        m6Var.i();
        kw1.l(bundle);
        String f = kw1.f(bundle.getString("name"));
        if (!m6Var.a.o()) {
            m6Var.a.b().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            m6Var.a.L().s(new zzac(bundle.getString("app_id"), "", new zzlc(f, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), m6Var.a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
