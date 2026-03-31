package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class od4 extends ws3 {
    private final zd4 o;

    public od4(zd4 zd4Var) {
        super("internal.registerCallback");
        this.o = zd4Var;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        i34.h(this.m, 3, list);
        String f = v14Var.b((rt3) list.get(0)).f();
        rt3 b = v14Var.b((rt3) list.get(1));
        if (!(b instanceof ot3)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        rt3 b2 = v14Var.b((rt3) list.get(2));
        if (!(b2 instanceof jt3)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        jt3 jt3Var = (jt3) b2;
        if (!jt3Var.a("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.o.a(f, jt3Var.a("priority") ? i34.b(jt3Var.n("priority").e().doubleValue()) : 1000, (ot3) b, jt3Var.n("type").f());
        return rt3.e;
    }
}
