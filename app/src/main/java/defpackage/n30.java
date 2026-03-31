package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class n30 {
    public static int a(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int b(Object obj, Object obj2, nv0... nv0VarArr) {
        k61.e(nv0VarArr, "selectors");
        if (nv0VarArr.length > 0) {
            return c(obj, obj2, nv0VarArr);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final int c(Object obj, Object obj2, nv0[] nv0VarArr) {
        for (nv0 nv0Var : nv0VarArr) {
            int a = a((Comparable) nv0Var.invoke(obj), (Comparable) nv0Var.invoke(obj2));
            if (a != 0) {
                return a;
            }
        }
        return 0;
    }
}
