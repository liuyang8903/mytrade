package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b62 extends j {
    private final m41 a;
    private final Map b;
    private final vc2 c;
    private final Map d;
    private int e;

    public b62(m41 m41Var, Map map) {
        v11.e(m41Var, "serializer");
        v11.e(map, "typeMap");
        this.a = m41Var;
        this.b = map;
        this.c = wc2.a();
        this.d = new LinkedHashMap();
        this.e = -1;
    }

    private final void C(Object obj) {
        String e = this.a.a().e(this.e);
        ml1 ml1Var = (ml1) this.b.get(e);
        if (ml1Var != null) {
            this.d.put(e, ml1Var instanceof g10 ? ((g10) ml1Var).l(obj) : j10.d(ml1Var.i(obj)));
            return;
        }
        throw new IllegalStateException(("Cannot find NavType for argument " + e + ". Please provide NavType through typeMap.").toString());
    }

    @Override // defpackage.j
    public void A(Object obj) {
        v11.e(obj, "value");
        C(obj);
    }

    public final Map B(Object obj) {
        v11.e(obj, "value");
        super.z(this.a, obj);
        return dc1.o(this.d);
    }

    @Override // defpackage.ei0
    public vc2 k() {
        return this.c;
    }

    @Override // defpackage.j
    public boolean y(fc2 fc2Var, int i) {
        v11.e(fc2Var, "descriptor");
        this.e = i;
        return true;
    }

    @Override // defpackage.j
    public void z(sc2 sc2Var, Object obj) {
        v11.e(sc2Var, "serializer");
        C(obj);
    }
}
