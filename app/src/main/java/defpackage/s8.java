package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(eu1 eu1Var, int i) {
        if (i >= 0 && i < eu1Var.d()) {
            int b = i - eu1Var.b();
            if (b < 0 || b >= eu1Var.a()) {
                return null;
            }
            return eu1Var.getItem(b);
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + eu1Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(eu1 eu1Var, int i) {
        return c(eu1Var, i);
    }
}
