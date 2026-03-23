package defpackage;

import android.app.Application;
import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class v82 {
    private static final List a = j10.k(Application.class, x.class);
    private static final List b = j10.d(x.class);

    public static final Constructor c(Class cls, List list) {
        v11.e(cls, "modelClass");
        v11.e(list, "signature");
        Iterator a2 = a8.a(cls.getConstructors());
        while (a2.hasNext()) {
            Constructor constructor = (Constructor) a2.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            v11.d(parameterTypes, "getParameterTypes(...)");
            List Y = i8.Y(parameterTypes);
            if (v11.a(list, Y)) {
                v11.c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == Y.size() && Y.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final tx2 d(Class cls, Constructor constructor, Object... objArr) {
        v11.e(cls, "modelClass");
        v11.e(constructor, "constructor");
        v11.e(objArr, "params");
        try {
            return (tx2) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
