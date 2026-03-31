package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l33 {
    public static final Object a(k33 k33Var, String str, lv0 lv0Var) {
        k61.e(k33Var, "<this>");
        k61.e(str, "label");
        k61.e(lv0Var, "block");
        boolean isEnabled = k33Var.isEnabled();
        if (isEnabled) {
            try {
                k33Var.a(str);
            } catch (Throwable th) {
                f51.b(1);
                if (isEnabled) {
                    k33Var.b();
                }
                f51.a(1);
                throw th;
            }
        }
        Object invoke = lv0Var.invoke();
        f51.b(1);
        if (isEnabled) {
            k33Var.b();
        }
        f51.a(1);
        return invoke;
    }
}
