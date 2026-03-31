package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c5 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ f5 b;

    c5(f5 f5Var, String str) {
        this.b = f5Var;
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        d9 d9Var;
        d9 d9Var2;
        d9Var = this.b.e;
        d9Var.e();
        d9Var2 = this.b.e;
        return d9Var2.W().c0(this.a);
    }
}
