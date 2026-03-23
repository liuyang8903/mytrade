package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class nh3 extends ni3 {
    final /* synthetic */ Bundle q;
    final /* synthetic */ gj3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    nh3(gj3 gj3Var, Bundle bundle) {
        super(gj3Var, true);
        this.r = gj3Var;
        this.q = bundle;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.r.i;
        ((eh3) kw1.l(eh3Var)).setConditionalUserProperty(this.q, this.m);
    }
}
