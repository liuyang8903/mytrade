package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w3 {
    private final String a;
    private boolean b;
    private String c;
    final /* synthetic */ x3 d;

    public w3(x3 x3Var, String str, String str2) {
        this.d = x3Var;
        kw1.f(str);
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
