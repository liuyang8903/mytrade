package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t3 {
    private final String a;
    private final long b;
    private boolean c;
    private long d;
    final /* synthetic */ x3 e;

    public t3(x3 x3Var, String str, long j) {
        this.e = x3Var;
        kw1.f(str);
        this.a = str;
        this.b = j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.o().getLong(this.a, this.b);
        }
        return this.d;
    }

    public final void b(long j) {
        SharedPreferences.Editor edit = this.e.o().edit();
        edit.putLong(this.a, j);
        edit.apply();
        this.d = j;
    }
}
