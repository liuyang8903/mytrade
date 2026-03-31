package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bj2 {
    public static Bundle a(Bundle bundle) {
        k61.e(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        k61.e(str, "key");
        return bundle.containsKey(str);
    }

    public static final boolean c(Bundle bundle, Bundle bundle2) {
        boolean c;
        k61.e(bundle2, "other");
        c = ej2.c(bundle, bundle2);
        return c;
    }

    public static final int d(Bundle bundle) {
        int d;
        d = ej2.d(bundle);
        return d;
    }

    public static final boolean e(Bundle bundle, String str) {
        k61.e(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final boolean[] f(Bundle bundle, String str) {
        k61.e(str, "key");
        boolean[] booleanArray = bundle.getBooleanArray(str);
        if (booleanArray != null) {
            return booleanArray;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final Boolean g(Bundle bundle, String str) {
        k61.e(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    public static final float h(Bundle bundle, String str) {
        k61.e(str, "key");
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f != Float.MIN_VALUE) {
            return f;
        }
        if (bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final float[] i(Bundle bundle, String str) {
        k61.e(str, "key");
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray != null) {
            return floatArray;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final int j(Bundle bundle, String str) {
        k61.e(str, "key");
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final int[] k(Bundle bundle, String str) {
        k61.e(str, "key");
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final long l(Bundle bundle, String str) {
        k61.e(str, "key");
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final long[] m(Bundle bundle, String str) {
        k61.e(str, "key");
        long[] longArray = bundle.getLongArray(str);
        if (longArray != null) {
            return longArray;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final List n(Bundle bundle, String str, w81 w81Var) {
        k61.e(str, "key");
        k61.e(w81Var, "parcelableClass");
        ArrayList a = fi.a(bundle, str, t81.a(w81Var));
        if (a != null) {
            return a;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final Bundle o(Bundle bundle, String str) {
        k61.e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final List p(Bundle bundle, String str) {
        k61.e(str, "key");
        return n(bundle, str, kd2.b(Bundle.class));
    }

    public static final Bundle q(Bundle bundle, String str) {
        k61.e(str, "key");
        return bundle.getBundle(str);
    }

    public static final String r(Bundle bundle, String str) {
        k61.e(str, "key");
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final String[] s(Bundle bundle, String str) {
        k61.e(str, "key");
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final List t(Bundle bundle, String str) {
        k61.e(str, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        cj2.a(str);
        throw new r91();
    }

    public static final List u(Bundle bundle, String str) {
        k61.e(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean v(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final boolean w(Bundle bundle, String str) {
        k61.e(str, "key");
        return b(bundle, str) && bundle.get(str) == null;
    }

    public static final int x(Bundle bundle) {
        return bundle.size();
    }

    public static final Map y(Bundle bundle) {
        Map d = lh1.d(bundle.size());
        for (String str : bundle.keySet()) {
            k61.b(str);
            d.put(str, bundle.get(str));
        }
        return lh1.b(d);
    }
}
