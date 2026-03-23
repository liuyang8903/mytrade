package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import defpackage.e50;
import defpackage.eg3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y3 implements Runnable {
    final /* synthetic */ eg3 m;
    final /* synthetic */ ServiceConnection n;
    final /* synthetic */ z3 o;

    y3(z3 z3Var, eg3 eg3Var, ServiceConnection serviceConnection) {
        this.o = z3Var;
        this.m = eg3Var;
        this.n = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        z3 z3Var = this.o;
        a4 a4Var = z3Var.b;
        str = z3Var.a;
        eg3 eg3Var = this.m;
        ServiceConnection serviceConnection = this.n;
        a4Var.a.a().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        Bundle bundle2 = null;
        try {
            Bundle a = eg3Var.a(bundle);
            if (a == null) {
                a4Var.a.b().r().a("Install Referrer Service returned a null response");
            } else {
                bundle2 = a;
            }
        } catch (Exception e) {
            a4Var.a.b().r().b("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        a4Var.a.a().h();
        n4.t();
        if (bundle2 != null) {
            long j = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                a4Var.a.b().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    a4Var.a.b().r().a("No referrer defined in Install Referrer response");
                } else {
                    a4Var.a.b().v().b("InstallReferrer API result", string);
                    Bundle t0 = a4Var.a.N().t0(Uri.parse("?".concat(string)));
                    if (t0 == null) {
                        a4Var.a.b().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = t0.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                a4Var.a.b().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                t0.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == a4Var.a.F().f.a()) {
                            a4Var.a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (a4Var.a.o()) {
                            a4Var.a.F().f.b(j);
                            a4Var.a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            t0.putString("_cis", "referrer API v2");
                            a4Var.a.I().t("auto", "_cmp", t0, str);
                        }
                    }
                }
            }
        }
        e50.b().c(a4Var.a.f(), serviceConnection);
    }
}
