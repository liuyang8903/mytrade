package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l82 {
    public static Bundle a(Bundle bundle) {
        v11.e(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        v11.e(str, "key");
        return bundle.containsKey(str);
    }

    public static final boolean c(Bundle bundle, Bundle bundle2) {
        boolean c;
        v11.e(bundle2, "other");
        c = o82.c(bundle, bundle2);
        return c;
    }

    public static final int d(Bundle bundle) {
        int d;
        d = o82.d(bundle);
        return d;
    }

    public static final boolean e(Bundle bundle, String str) {
        v11.e(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        m82.a(str);
        throw new u41();
    }

    public static final boolean[] f(Bundle bundle, String str) {
        v11.e(str, "key");
        boolean[] booleanArray = bundle.getBooleanArray(str);
        if (booleanArray != null) {
            return booleanArray;
        }
        m82.a(str);
        throw new u41();
    }

    public static final Boolean g(Bundle bundle, String str) {
        v11.e(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    public static final float h(Bundle bundle, String str) {
        v11.e(str, "key");
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f != Float.MIN_VALUE) {
            return f;
        }
        if (bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f;
        }
        m82.a(str);
        throw new u41();
    }

    public static final float[] i(Bundle bundle, String str) {
        v11.e(str, "key");
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray != null) {
            return floatArray;
        }
        m82.a(str);
        throw new u41();
    }

    public static final int j(Bundle bundle, String str) {
        v11.e(str, "key");
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        m82.a(str);
        throw new u41();
    }

    public static final int[] k(Bundle bundle, String str) {
        v11.e(str, "key");
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        m82.a(str);
        throw new u41();
    }

    public static final long l(Bundle bundle, String str) {
        v11.e(str, "key");
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j;
        }
        m82.a(str);
        throw new u41();
    }

    public static final long[] m(Bundle bundle, String str) {
        v11.e(str, "key");
        long[] longArray = bundle.getLongArray(str);
        if (longArray != null) {
            return longArray;
        }
        m82.a(str);
        throw new u41();
    }

    public static final List n(Bundle bundle, String str, c41 c41Var) {
        v11.e(str, "key");
        v11.e(c41Var, "parcelableClass");
        ArrayList a = rh.a(bundle, str, z31.a(c41Var));
        if (a != null) {
            return a;
        }
        m82.a(str);
        throw new u41();
    }

    public static final Bundle o(Bundle bundle, String str) {
        v11.e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        m82.a(str);
        throw new u41();
    }

    public static final List p(Bundle bundle, String str) {
        v11.e(str, "key");
        return n(bundle, str, s32.b(Bundle.class));
    }

    public static final Bundle q(Bundle bundle, String str) {
        v11.e(str, "key");
        return bundle.getBundle(str);
    }

    public static final String r(Bundle bundle, String str) {
        v11.e(str, "key");
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        m82.a(str);
        throw new u41();
    }

    public static final String[] s(Bundle bundle, String str) {
        v11.e(str, "key");
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        m82.a(str);
        throw new u41();
    }

    public static final List t(Bundle bundle, String str) {
        v11.e(str, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        m82.a(str);
        throw new u41();
    }

    public static final List u(Bundle bundle, String str) {
        v11.e(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean v(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final boolean w(Bundle bundle, String str) {
        v11.e(str, "key");
        return b(bundle, str) && bundle.get(str) == null;
    }

    public static final int x(Bundle bundle) {
        return bundle.size();
    }

    public static final Map y(Bundle bundle) {
        Map d = dc1.d(bundle.size());
        for (String str : bundle.keySet()) {
            v11.b(str);
            d.put(str, bundle.get(str));
        }
        return dc1.b(d);
    }
}
