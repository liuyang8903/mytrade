package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qh3 extends ni3 {
    final /* synthetic */ Activity q;
    final /* synthetic */ String r;
    final /* synthetic */ String s;
    final /* synthetic */ gj3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    qh3(gj3 gj3Var, Activity activity, String str, String str2) {
        super(gj3Var, true);
        this.t = gj3Var;
        this.q = activity;
        this.r = str;
        this.s = str2;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.t.i;
        ((eh3) kw1.l(eh3Var)).setCurrentScreen(rp1.V(this.q), this.r, this.s, this.m);
    }
}
