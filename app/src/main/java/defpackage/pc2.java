package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pc2 extends vc2 {
    private final Map a;
    public final Map b;
    private final Map c;
    private final Map d;
    private final Map e;
    private final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc2(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        super(null);
        v11.e(map, "class2ContextualFactory");
        v11.e(map2, "polyBase2Serializers");
        v11.e(map3, "polyBase2DefaultSerializerProvider");
        v11.e(map4, "polyBase2NamedSerializers");
        v11.e(map5, "polyBase2DefaultDeserializerProvider");
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    @Override // defpackage.vc2
    public sc2 a(c41 c41Var, Object obj) {
        v11.e(c41Var, "baseClass");
        v11.e(obj, "value");
        if (!c41Var.c(obj)) {
            return null;
        }
        Map map = (Map) this.b.get(c41Var);
        m41 m41Var = map != null ? (m41) map.get(s32.b(obj.getClass())) : null;
        if (!cq1.a(m41Var)) {
            m41Var = null;
        }
        if (m41Var != null) {
            return m41Var;
        }
        Object obj2 = this.c.get(c41Var);
        lr0 lr0Var = qs2.i(obj2, 1) ? (lr0) obj2 : null;
        if (lr0Var != null) {
            return (sc2) lr0Var.g(obj);
        }
        return null;
    }
}
