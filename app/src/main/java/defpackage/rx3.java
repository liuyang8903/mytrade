package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class rx3 extends ry3 {
    final /* synthetic */ Bundle q;
    final /* synthetic */ kz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    rx3(kz3 kz3Var, Bundle bundle) {
        super(kz3Var, true);
        this.r = kz3Var;
        this.q = bundle;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.r.i;
        ((ix3) x42.l(ix3Var)).setConditionalUserProperty(this.q, this.m);
    }
}
