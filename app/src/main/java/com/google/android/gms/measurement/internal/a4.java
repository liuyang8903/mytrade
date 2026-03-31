package com.google.android.gms.measurement.internal;

import defpackage.il3;
import defpackage.n02;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a4 {
    final n4 a;

    a4(d9 d9Var) {
        this.a = d9Var.c0();
    }

    final boolean a() {
        try {
            n02 a = il3.a(this.a.f());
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
