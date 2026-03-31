package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t3 {
    private final String a;
    private final long b;
    private boolean c;
    private long d;
    final /* synthetic */ x3 e;

    public t3(x3 x3Var, String str, long j) {
        this.e = x3Var;
        x42.f(str);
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
