package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class li3 extends ni3 {
    final /* synthetic */ Long q;
    final /* synthetic */ String r;
    final /* synthetic */ String s;
    final /* synthetic */ Bundle t;
    final /* synthetic */ boolean u;
    final /* synthetic */ boolean v;
    final /* synthetic */ gj3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    li3(gj3 gj3Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(gj3Var, true);
        this.w = gj3Var;
        this.q = l;
        this.r = str;
        this.s = str2;
        this.t = bundle;
        this.u = z;
        this.v = z2;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        Long l = this.q;
        long longValue = l == null ? this.m : l.longValue();
        eh3Var = this.w.i;
        ((eh3) kw1.l(eh3Var)).logEvent(this.r, this.s, this.t, this.u, this.v, longValue);
    }
}
