package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class cm3 implements jy1 {
    final /* synthetic */ iz2 a;
    final /* synthetic */ em3 b;

    cm3(em3 em3Var, iz2 iz2Var) {
        this.b = em3Var;
        this.a = iz2Var;
    }

    @Override // defpackage.jy1
    public final void a(gz2 gz2Var) {
        Map map;
        map = this.b.b;
        map.remove(this.a);
    }
}
