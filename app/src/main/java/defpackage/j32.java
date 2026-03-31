package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j32 {
    public static final tn2 a(t tVar, rk0 rk0Var, Object obj) {
        k61.e(tVar, "<this>");
        k61.e(rk0Var, "encoder");
        k61.e(obj, "value");
        tn2 e = tVar.e(rk0Var, obj);
        if (e != null) {
            return e;
        }
        u.a(kd2.b(obj.getClass()), tVar.f());
        throw new r91();
    }
}
