package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a84 {
    public static Object a(Class cls, String str, x54... x54VarArr) {
        return b(cls, "isIsolated", null, false, x54VarArr);
    }

    private static Object b(Class cls, String str, Object obj, boolean z, x54... x54VarArr) {
        int length = x54VarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (x54VarArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        x54 x54Var = x54VarArr[0];
        obj2.getClass();
        throw null;
    }
}
