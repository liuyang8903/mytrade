package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
