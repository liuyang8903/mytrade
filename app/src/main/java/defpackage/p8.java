package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(k22 k22Var, int i) {
        if (i >= 0 && i < k22Var.d()) {
            int b = i - k22Var.b();
            if (b < 0 || b >= k22Var.a()) {
                return null;
            }
            return k22Var.getItem(b);
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + k22Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(k22 k22Var, int i) {
        return c(k22Var, i);
    }
}
