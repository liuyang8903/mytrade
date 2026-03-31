package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class py3 extends ry3 {
    final /* synthetic */ Long q;
    final /* synthetic */ String r;
    final /* synthetic */ String s;
    final /* synthetic */ Bundle t;
    final /* synthetic */ boolean u;
    final /* synthetic */ boolean v;
    final /* synthetic */ kz3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    py3(kz3 kz3Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(kz3Var, true);
        this.w = kz3Var;
        this.q = l;
        this.r = str;
        this.s = str2;
        this.t = bundle;
        this.u = z;
        this.v = z2;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        Long l = this.q;
        long longValue = l == null ? this.m : l.longValue();
        ix3Var = this.w.i;
        ((ix3) x42.l(ix3Var)).logEvent(this.r, this.s, this.t, this.u, this.v, longValue);
    }
}
