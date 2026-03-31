package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class f81 {
    private static final sw2 a = new sw2("COMPLETING_ALREADY");
    public static final sw2 b = new sw2("COMPLETING_WAITING_CHILDREN");
    private static final sw2 c = new sw2("COMPLETING_RETRY");
    private static final sw2 d = new sw2("TOO_LATE_TO_CANCEL");
    private static final sw2 e = new sw2("SEALED");
    private static final dk0 f = new dk0(false);
    private static final dk0 g = new dk0(true);

    public static final Object g(Object obj) {
        return obj instanceof s21 ? new t21((s21) obj) : obj;
    }

    public static final Object h(Object obj) {
        s21 s21Var;
        t21 t21Var = obj instanceof t21 ? (t21) obj : null;
        return (t21Var == null || (s21Var = t21Var.a) == null) ? obj : s21Var;
    }
}
