package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class oh3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ Bundle s;
    final /* synthetic */ gj3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    oh3(gj3 gj3Var, String str, String str2, Bundle bundle) {
        super(gj3Var, true);
        this.t = gj3Var;
        this.q = str;
        this.r = str2;
        this.s = bundle;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.t.i;
        ((eh3) kw1.l(eh3Var)).clearConditionalUserProperty(this.q, this.r, this.s);
    }
}
