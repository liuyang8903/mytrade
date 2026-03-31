package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ds2 {
    private static final Object a = new Object();

    public static final Object c(cs2 cs2Var, int i) {
        Object obj;
        k61.e(cs2Var, "<this>");
        int a2 = t70.a(cs2Var.n, cs2Var.p, i);
        if (a2 < 0 || (obj = cs2Var.o[a2]) == a) {
            return null;
        }
        return obj;
    }

    public static final Object d(cs2 cs2Var, int i, Object obj) {
        Object obj2;
        k61.e(cs2Var, "<this>");
        int a2 = t70.a(cs2Var.n, cs2Var.p, i);
        return (a2 < 0 || (obj2 = cs2Var.o[a2]) == a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(cs2 cs2Var) {
        int i = cs2Var.p;
        int[] iArr = cs2Var.n;
        Object[] objArr = cs2Var.o;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        cs2Var.m = false;
        cs2Var.p = i2;
    }
}
