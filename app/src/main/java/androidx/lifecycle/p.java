package androidx.lifecycle;

import defpackage.ad0;
import defpackage.he3;
import defpackage.j20;
import defpackage.k61;
import defpackage.nb1;
import defpackage.vu2;
import defpackage.x7;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p {
    public static final p a = new p();
    private static final Map b = new HashMap();
    private static final Map c = new HashMap();

    private p() {
    }

    private final f a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            k61.b(newInstance);
            he3.a(newInstance);
            return null;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            k61.b(name);
            if (name.length() != 0) {
                k61.b(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                k61.d(canonicalName, "substring(...)");
            }
            k61.b(canonicalName);
            String c2 = c(canonicalName);
            if (name.length() != 0) {
                c2 = name + '.' + c2;
            }
            Class<?> cls2 = Class.forName(c2);
            k61.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static final String c(String str) {
        k61.e(str, "className");
        return vu2.D(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g = g(cls);
        map.put(cls, Integer.valueOf(g));
        return g;
    }

    private final boolean e(Class cls) {
        return cls != null && nb1.class.isAssignableFrom(cls);
    }

    public static final l f(Object obj) {
        k61.e(obj, "object");
        boolean z = obj instanceof l;
        boolean z2 = obj instanceof ad0;
        if (z && z2) {
            return new c((ad0) obj, (l) obj);
        }
        if (z2) {
            return new c((ad0) obj, null);
        }
        if (z) {
            return (l) obj;
        }
        Class<?> cls = obj.getClass();
        p pVar = a;
        if (pVar.d(cls) != 2) {
            return new u(obj);
        }
        Object obj2 = c.get(cls);
        k61.b(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            pVar.a((Constructor) list.get(0), obj);
            return new d0(null);
        }
        int size = list.size();
        f[] fVarArr = new f[size];
        for (int i = 0; i < size; i++) {
            a.a((Constructor) list.get(i), obj);
            fVarArr[i] = null;
        }
        return new b(fVarArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b2 = b(cls);
        if (b2 != null) {
            c.put(cls, j20.d(b2));
            return 2;
        }
        if (a.c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            k61.b(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = c.get(superclass);
            k61.b(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator a2 = x7.a(cls.getInterfaces());
        while (a2.hasNext()) {
            Class cls2 = (Class) a2.next();
            if (e(cls2)) {
                k61.b(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = c.get(cls2);
                k61.b(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        c.put(cls, arrayList);
        return 2;
    }
}
