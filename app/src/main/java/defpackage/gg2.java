package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gg2 extends j {
    private final j91 a;
    private final Map b;
    private final xn2 c;
    private final Map d;
    private int e;

    public gg2(j91 j91Var, Map map) {
        k61.e(j91Var, "serializer");
        k61.e(map, "typeMap");
        this.a = j91Var;
        this.b = map;
        this.c = yn2.a();
        this.d = new LinkedHashMap();
        this.e = -1;
    }

    private final void C(Object obj) {
        String e = this.a.a().e(this.e);
        ur1 ur1Var = (ur1) this.b.get(e);
        if (ur1Var != null) {
            this.d.put(e, ur1Var instanceof f20 ? ((f20) ur1Var).l(obj) : j20.d(ur1Var.i(obj)));
            return;
        }
        throw new IllegalStateException(("Cannot find NavType for argument " + e + ". Please provide NavType through typeMap.").toString());
    }

    @Override // defpackage.j
    public void A(Object obj) {
        k61.e(obj, "value");
        C(obj);
    }

    public final Map B(Object obj) {
        k61.e(obj, "value");
        super.z(this.a, obj);
        return lh1.q(this.d);
    }

    @Override // defpackage.rk0
    public xn2 k() {
        return this.c;
    }

    @Override // defpackage.j
    public boolean y(gn2 gn2Var, int i) {
        k61.e(gn2Var, "descriptor");
        this.e = i;
        return true;
    }

    @Override // defpackage.j
    public void z(tn2 tn2Var, Object obj) {
        k61.e(tn2Var, "serializer");
        C(obj);
    }
}
