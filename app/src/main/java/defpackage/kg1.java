package defpackage;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class kg1 {
    public static final kg1 a = new kg1();
    private static final a b = new a(null, null, null);
    private static a c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    private kg1() {
    }

    private final a a(cc ccVar) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), ccVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), ccVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = b;
            c = aVar2;
            return aVar2;
        }
    }

    public final String b(cc ccVar) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        v11.e(ccVar, "continuation");
        a aVar = c;
        if (aVar == null) {
            aVar = a(ccVar);
        }
        if (aVar != b && (method = aVar.a) != null && (invoke = method.invoke(ccVar.getClass(), null)) != null && (method2 = aVar.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = aVar.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                return (String) invoke3;
            }
        }
        return null;
    }
}
