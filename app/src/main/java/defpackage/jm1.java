package defpackage;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class jm1 {
    public static final jm1 a = new jm1();
    private static final a b = new a(null, null, null);
    private static a c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public final Method a;
        public final Method b;
        public final Method c;

        public a(Method method, Method method2, Method method3) {
            this.a = method;
            this.b = method2;
            this.c = method3;
        }
    }

    private jm1() {
    }

    private final a a(hc hcVar) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), hcVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), hcVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = b;
            c = aVar2;
            return aVar2;
        }
    }

    public final String b(hc hcVar) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        k61.e(hcVar, "continuation");
        a aVar = c;
        if (aVar == null) {
            aVar = a(hcVar);
        }
        if (aVar != b && (method = aVar.a) != null && (invoke = method.invoke(hcVar.getClass(), null)) != null && (method2 = aVar.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = aVar.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                return (String) invoke3;
            }
        }
        return null;
    }
}
