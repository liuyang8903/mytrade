package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.p.a.k((zzaw) kw1.l(this.p.a.h0().w0(this.m, this.n, this.o, "auto", this.p.a.c().a(), false, true)), this.m);
    }
}
