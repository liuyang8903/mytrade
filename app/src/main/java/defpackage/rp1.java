package defpackage;

import android.os.IBinder;
import defpackage.ix0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rp1 extends ix0.a {
    private final Object e;

    private rp1(Object obj) {
        this.e = obj;
    }

    public static ix0 V(Object obj) {
        return new rp1(obj);
    }

    public static Object h(ix0 ix0Var) {
        if (ix0Var instanceof rp1) {
            return ((rp1) ix0Var).e;
        }
        IBinder asBinder = ix0Var.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        kw1.l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(asBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
