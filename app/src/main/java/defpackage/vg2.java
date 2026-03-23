package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vg2 {
    private static final Object a = new Object();

    public static final Object c(ug2 ug2Var, int i) {
        Object obj;
        v11.e(ug2Var, "<this>");
        int a2 = m60.a(ug2Var.n, ug2Var.p, i);
        if (a2 < 0 || (obj = ug2Var.o[a2]) == a) {
            return null;
        }
        return obj;
    }

    public static final Object d(ug2 ug2Var, int i, Object obj) {
        Object obj2;
        v11.e(ug2Var, "<this>");
        int a2 = m60.a(ug2Var.n, ug2Var.p, i);
        return (a2 < 0 || (obj2 = ug2Var.o[a2]) == a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(ug2 ug2Var) {
        int i = ug2Var.p;
        int[] iArr = ug2Var.n;
        Object[] objArr = ug2Var.o;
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
        ug2Var.m = false;
        ug2Var.p = i2;
    }
}
