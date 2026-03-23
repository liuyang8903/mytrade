package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class i7 extends n {
    final /* synthetic */ y7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i7(y7 y7Var, i5 i5Var) {
        super(i5Var);
        this.e = y7Var;
    }

    @Override // com.google.android.gms.measurement.internal.n
    public final void c() {
        y7 y7Var = this.e;
        y7Var.h();
        if (y7Var.z()) {
            y7Var.a.b().v().a("Inactivity, disconnecting from the service");
            y7Var.Q();
        }
    }
}
