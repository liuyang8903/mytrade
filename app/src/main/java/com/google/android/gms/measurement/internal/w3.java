package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class w3 {
    private final String a;
    private boolean b;
    private String c;
    final /* synthetic */ x3 d;

    public w3(x3 x3Var, String str, String str2) {
        this.d = x3Var;
        x42.f(str);
        this.a = str;
    }

    public final String a() {
        if (!this.b) {
            this.b = true;
            this.c = this.d.o().getString(this.a, null);
        }
        return this.c;
    }

    public final void b(String str) {
        SharedPreferences.Editor edit = this.d.o().edit();
        edit.putString(this.a, str);
        edit.apply();
        this.c = str;
    }
}
