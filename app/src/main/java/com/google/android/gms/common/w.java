package com.google.android.gms.common;

import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class w {
    private static final w e = new w(true, 3, 1, null, null);
    final boolean a;
    final String b;
    final Throwable c;
    final int d;

    private w(boolean z, int i, int i2, String str, Throwable th) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    static w b() {
        return e;
    }

    static w c(String str) {
        return new w(false, 1, 5, str, null);
    }

    static w d(String str, Throwable th) {
        return new w(false, 1, 5, str, th);
    }

    static w f(int i) {
        return new w(true, i, 1, null, null);
    }

    static w g(int i, int i2, String str, Throwable th) {
        return new w(false, i, i2, str, th);
    }

    String a() {
        return this.b;
    }

    final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
