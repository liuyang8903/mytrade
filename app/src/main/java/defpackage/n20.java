package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n20 {
    public static final int a(Comparable comparable, Comparable comparable2) {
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

    public static int b(Object obj, Object obj2, lr0... lr0VarArr) {
        v11.e(lr0VarArr, "selectors");
        if (lr0VarArr.length > 0) {
            return c(obj, obj2, lr0VarArr);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final int c(Object obj, Object obj2, lr0[] lr0VarArr) {
        for (lr0 lr0Var : lr0VarArr) {
            int a = a((Comparable) lr0Var.g(obj), (Comparable) lr0Var.g(obj2));
            if (a != 0) {
                return a;
            }
        }
        return 0;
    }
}
