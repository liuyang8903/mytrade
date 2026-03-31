package defpackage;

import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j53 {
    public static Collection a(Object obj) {
        if ((obj instanceof b91) && !(obj instanceof c91)) {
            l(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof b91) && !(obj instanceof d91)) {
            l(obj, "kotlin.collections.MutableIterable");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof b91) && !(obj instanceof e91)) {
            l(obj, "kotlin.collections.MutableMap");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i) {
        if (obj != null && !i(obj, i)) {
            l(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static Iterable f(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static Map g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof mw0) {
            return ((mw0) obj).getArity();
        }
        if (obj instanceof lv0) {
            return 0;
        }
        if (obj instanceof nv0) {
            return 1;
        }
        if (obj instanceof bw0) {
            return 2;
        }
        if (obj instanceof dw0) {
            return 3;
        }
        if (obj instanceof ew0) {
            return 4;
        }
        return obj instanceof gw0 ? 6 : -1;
    }

    public static boolean i(Object obj, int i) {
        return (obj instanceof cw0) && h(obj) == i;
    }

    private static Throwable j(Throwable th) {
        return k61.j(th, j53.class.getName());
    }

    public static ClassCastException k(ClassCastException classCastException) {
        throw ((ClassCastException) j(classCastException));
    }

    public static void l(Object obj, String str) {
        m((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void m(String str) {
        throw k(new ClassCastException(str));
    }
}
