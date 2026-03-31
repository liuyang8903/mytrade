package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s02 {
    public static final boolean a(dx0 dx0Var, dx0 dx0Var2, bd1 bd1Var) {
        k61.e(dx0Var, "<this>");
        k61.e(dx0Var2, "previous");
        k61.e(bd1Var, "loadType");
        if (dx0Var.a() > dx0Var2.a()) {
            return true;
        }
        if (dx0Var.a() < dx0Var2.a()) {
            return false;
        }
        return s01.a(dx0Var.b(), dx0Var2.b(), bd1Var);
    }
}
