package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q8 extends n {
    final /* synthetic */ r8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q8(r8 r8Var, i5 i5Var) {
        super(i5Var);
        this.e = r8Var;
    }

    @Override // com.google.android.gms.measurement.internal.n
    public final void c() {
        this.e.m();
        this.e.a.b().v().a("Starting upload from DelayedRunnable");
        this.e.b.C();
    }
}
