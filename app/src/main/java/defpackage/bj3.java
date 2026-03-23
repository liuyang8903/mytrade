package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class bj3 extends ni3 {
    final /* synthetic */ Activity q;
    final /* synthetic */ ng3 r;
    final /* synthetic */ ej3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bj3(ej3 ej3Var, Activity activity, ng3 ng3Var) {
        super(ej3Var.m, true);
        this.s = ej3Var;
        this.q = activity;
        this.r = ng3Var;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.s.m.i;
        ((eh3) kw1.l(eh3Var)).onActivitySaveInstanceState(rp1.V(this.q), this.r, this.n);
    }
}
