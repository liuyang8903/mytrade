package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e94 extends ws3 {
    final /* synthetic */ za4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e94(w94 w94Var, String str, za4 za4Var) {
        super("getValue");
        this.o = za4Var;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        i34.h("getValue", 2, list);
        rt3 b = v14Var.b((rt3) list.get(0));
        rt3 b2 = v14Var.b((rt3) list.get(1));
        String l = this.o.l(b.f());
        return l != null ? new au3(l) : b2;
    }
}
