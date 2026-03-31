package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v5 implements Runnable {
    final /* synthetic */ Bundle m;
    final /* synthetic */ m6 n;

    v5(m6 m6Var, Bundle bundle) {
        this.n = m6Var;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6 m6Var = this.n;
        Bundle bundle = this.m;
        m6Var.h();
        m6Var.i();
        x42.l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        x42.f(string);
        x42.f(string2);
        x42.l(bundle.get("value"));
        if (!m6Var.a.o()) {
            m6Var.a.b().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzlc zzlcVar = new zzlc(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzaw w0 = m6Var.a.N().w0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            m6Var.a.L().s(new zzac(bundle.getString("app_id"), string2, zzlcVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), m6Var.a.N().w0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), w0, bundle.getLong("time_to_live"), m6Var.a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
