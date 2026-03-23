package com.google.android.gms.measurement.internal;

import defpackage.g53;
import defpackage.ns1;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a4 {
    final n4 a;

    a4(d9 d9Var) {
        this.a = d9Var.c0();
    }

    final boolean a() {
        try {
            ns1 a = g53.a(this.a.f());
            if (a != null) {
                return a.e("com.android.vending", ChatMessage.IS_IMAGE).versionCode >= 80837300;
            }
            this.a.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
