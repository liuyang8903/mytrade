package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class s4 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ f5 d;

    s4(f5 f5Var, String str, String str2, String str3) {
        this.d = f5Var;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        d9 d9Var;
        d9 d9Var2;
        d9Var = this.d.e;
        d9Var.e();
        d9Var2 = this.d.e;
        return d9Var2.W().d0(this.a, this.b, this.c);
    }
}
