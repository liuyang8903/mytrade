package defpackage;

import android.content.Context;
import defpackage.t52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class s52 {
    public static final s52 a = new s52();

    private s52() {
    }

    public static final t52.a a(Context context, Class cls, String str) {
        v11.e(context, "context");
        v11.e(cls, "klass");
        if (str == null || yi2.O(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new t52.a(context, cls, str);
    }

    public static final Object b(Class cls, String str) {
        String str2;
        v11.e(cls, "klass");
        v11.e(str, "suffix");
        Package r0 = cls.getPackage();
        v11.b(r0);
        String name = r0.getName();
        String canonicalName = cls.getCanonicalName();
        v11.b(canonicalName);
        v11.d(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            v11.d(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str3 = yi2.w(canonicalName, '.', '_', false, 4, null) + str;
        try {
            if (name.length() == 0) {
                str2 = str3;
            } else {
                str2 = name + '.' + str3;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            v11.c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            return cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
        }
    }

    public static final t52.a c(Context context, Class cls) {
        v11.e(context, "context");
        v11.e(cls, "klass");
        return new t52.a(context, cls, null);
    }
}
