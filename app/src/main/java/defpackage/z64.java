package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z64 extends ws3 {
    private final sr3 o;

    public z64(sr3 sr3Var) {
        super("internal.eventLogger");
        this.o = sr3Var;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        i34.h(this.m, 3, list);
        String f = v14Var.b((rt3) list.get(0)).f();
        long a = (long) i34.a(v14Var.b((rt3) list.get(1)).e().doubleValue());
        rt3 b = v14Var.b((rt3) list.get(2));
        this.o.e(f, a, b instanceof jt3 ? i34.g((jt3) b) : new HashMap());
        return rt3.e;
    }
}
