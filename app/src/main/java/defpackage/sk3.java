package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sk3 {
    public static final void a(a70 a70Var, rk3 rk3Var, String str) {
        k61.e(a70Var, "<this>");
        k61.e(rk3Var, "info");
        k61.e(str, "tag");
        try {
            a70Var.accept(rk3Var);
        } catch (Throwable th) {
            ge1.e().d(str, "Exception handler threw an exception", th);
        }
    }
}
