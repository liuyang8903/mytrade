package defpackage;

import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qs2 {
    public static Collection a(Object obj) {
        if ((obj instanceof f41) && !(obj instanceof g41)) {
            l(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof f41) && !(obj instanceof h41)) {
            l(obj, "kotlin.collections.MutableIterable");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof f41) && !(obj instanceof i41)) {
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
        if (obj instanceof ks0) {
            return ((ks0) obj).c();
        }
        if (obj instanceof jr0) {
            return 0;
        }
        if (obj instanceof lr0) {
            return 1;
        }
        if (obj instanceof zr0) {
            return 2;
        }
        if (obj instanceof bs0) {
            return 3;
        }
        if (obj instanceof cs0) {
            return 4;
        }
        return obj instanceof es0 ? 6 : -1;
    }

    public static boolean i(Object obj, int i) {
        return (obj instanceof as0) && h(obj) == i;
    }

    private static Throwable j(Throwable th) {
        return v11.j(th, qs2.class.getName());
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
