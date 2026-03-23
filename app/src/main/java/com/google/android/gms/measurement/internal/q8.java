package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
