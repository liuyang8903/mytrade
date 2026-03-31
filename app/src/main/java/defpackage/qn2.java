package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qn2 extends xn2 {
    private final Map a;
    public final Map b;
    private final Map c;
    private final Map d;
    private final Map e;
    private final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn2(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        super(null);
        k61.e(map, "class2ContextualFactory");
        k61.e(map2, "polyBase2Serializers");
        k61.e(map3, "polyBase2DefaultSerializerProvider");
        k61.e(map4, "polyBase2NamedSerializers");
        k61.e(map5, "polyBase2DefaultDeserializerProvider");
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    @Override // defpackage.xn2
    public tn2 a(w81 w81Var, Object obj) {
        k61.e(w81Var, "baseClass");
        k61.e(obj, "value");
        if (!w81Var.c(obj)) {
            return null;
        }
        Map map = (Map) this.b.get(w81Var);
        j91 j91Var = map != null ? (j91) map.get(kd2.b(obj.getClass())) : null;
        if (!dy1.a(j91Var)) {
            j91Var = null;
        }
        if (j91Var != null) {
            return j91Var;
        }
        Object obj2 = this.c.get(w81Var);
        nv0 nv0Var = j53.i(obj2, 1) ? (nv0) obj2 : null;
        if (nv0Var != null) {
            return (tn2) nv0Var.invoke(obj);
        }
        return null;
    }
}
