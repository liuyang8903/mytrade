package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class bv1 {
    public static final sc2 a(r rVar, ei0 ei0Var, Object obj) {
        v11.e(rVar, "<this>");
        v11.e(ei0Var, "encoder");
        v11.e(obj, "value");
        sc2 e = rVar.e(ei0Var, obj);
        if (e != null) {
            return e;
        }
        s.a(s32.b(obj.getClass()), rVar.f());
        throw new u41();
    }
}
