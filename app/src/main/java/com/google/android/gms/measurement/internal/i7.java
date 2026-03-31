package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
