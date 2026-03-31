package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gf2 {
    public static Object a(int i, Object obj, xv0 xv0Var, hf2 hf2Var) {
        Object apply;
        if (i < 1) {
            return xv0Var.apply(obj);
        }
        do {
            apply = xv0Var.apply(obj);
            obj = hf2Var.a(obj, apply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return apply;
    }
}
