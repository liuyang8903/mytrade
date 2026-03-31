package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class y81 {
    public static final Object a(w81 w81Var, Object obj) {
        k61.e(w81Var, "<this>");
        if (w81Var.c(obj)) {
            k61.c(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + w81Var.a());
    }
}
