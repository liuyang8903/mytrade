package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xr3 {
    public static Object a(Class cls, String str, up3... up3VarArr) {
        return b(cls, "isIsolated", null, false, up3VarArr);
    }

    private static Object b(Class cls, String str, Object obj, boolean z, up3... up3VarArr) {
        int length = up3VarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (up3VarArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        up3 up3Var = up3VarArr[0];
        obj2.getClass();
        throw null;
    }
}
