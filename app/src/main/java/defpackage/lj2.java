package defpackage;

import android.app.Application;
import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lj2 {
    private static final List a = j20.m(Application.class, x.class);
    private static final List b = j20.d(x.class);

    public static final Constructor c(Class cls, List list) {
        k61.e(cls, "modelClass");
        k61.e(list, "signature");
        Iterator a2 = x7.a(cls.getConstructors());
        while (a2.hasNext()) {
            Constructor constructor = (Constructor) a2.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            k61.d(parameterTypes, "getParameterTypes(...)");
            List i0 = f8.i0(parameterTypes);
            if (k61.a(list, i0)) {
                k61.c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == i0.size() && i0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final lb3 d(Class cls, Constructor constructor, Object... objArr) {
        k61.e(cls, "modelClass");
        k61.e(constructor, "constructor");
        k61.e(objArr, "params");
        try {
            return (lb3) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
