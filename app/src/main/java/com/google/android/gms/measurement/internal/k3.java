package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class k3 {
    public final String a;
    public final String b;
    public final long c;
    public final Bundle d;

    public k3(String str, String str2, Bundle bundle, long j) {
        this.a = str;
        this.b = str2;
        this.d = bundle;
        this.c = j;
    }

    public static k3 b(zzaw zzawVar) {
        return new k3(zzawVar.m, zzawVar.o, zzawVar.n.o0(), zzawVar.p);
    }

    public final zzaw a() {
        return new zzaw(this.a, new zzau(new Bundle(this.d)), this.b, this.c);
    }

    public final String toString() {
        return "origin=" + this.b + ",name=" + this.a + ",params=" + this.d.toString();
    }
}
