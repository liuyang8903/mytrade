package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class z8 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n = "_err";
    final /* synthetic */ Bundle o;
    final /* synthetic */ a9 p;

    z8(a9 a9Var, String str, String str2, Bundle bundle) {
        this.p = a9Var;
        this.m = str;
        this.o = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p.a.k((zzaw) x42.l(this.p.a.h0().w0(this.m, this.n, this.o, "auto", this.p.a.c().a(), false, true)), this.m);
    }
}
