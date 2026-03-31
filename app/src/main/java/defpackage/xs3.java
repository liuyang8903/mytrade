package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xs3 {
    public static final xs3 b = new xs3(null, null);
    private final EnumMap a;

    public xs3(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(ts3.class);
        this.a = enumMap;
        enumMap.put((EnumMap) ts3.AD_STORAGE, (ts3) bool);
        enumMap.put((EnumMap) ts3.ANALYTICS_STORAGE, (ts3) bool2);
    }

    public static xs3 a(Bundle bundle) {
        if (bundle == null) {
            return b;
        }
        EnumMap enumMap = new EnumMap(ts3.class);
        for (ts3 ts3Var : ts3.values()) {
            enumMap.put((EnumMap) ts3Var, (ts3) n(bundle.getString(ts3Var.m)));
        }
        return new xs3(enumMap);
    }

    public static xs3 b(String str) {
        EnumMap enumMap = new EnumMap(ts3.class);
        if (str != null) {
            int i = 0;
            while (true) {
                ts3[] ts3VarArr = ts3.p;
                int length = ts3VarArr.length;
                if (i >= 2) {
                    break;
                }
                ts3 ts3Var = ts3VarArr[i];
                int i2 = i + 2;
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    Boolean bool = null;
                    if (charAt != '-') {
                        if (charAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (charAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put((EnumMap) ts3Var, (ts3) bool);
                }
                i++;
            }
        }
        return new xs3(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (ts3 ts3Var : ts3.values()) {
            if (bundle.containsKey(ts3Var.m) && (string = bundle.getString(ts3Var.m)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean j(int i, int i2) {
        return i <= i2;
    }

    static final int m(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    private static Boolean n(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final xs3 c(xs3 xs3Var) {
        EnumMap enumMap = new EnumMap(ts3.class);
        for (ts3 ts3Var : ts3.values()) {
            Boolean bool = (Boolean) this.a.get(ts3Var);
            Boolean bool2 = (Boolean) xs3Var.a.get(ts3Var);
            if (bool == null) {
                bool = bool2;
            } else if (bool2 != null) {
                bool = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
            }
            enumMap.put((EnumMap) ts3Var, (ts3) bool);
        }
        return new xs3(enumMap);
    }

    public final xs3 d(xs3 xs3Var) {
        EnumMap enumMap = new EnumMap(ts3.class);
        for (ts3 ts3Var : ts3.values()) {
            Boolean bool = (Boolean) this.a.get(ts3Var);
            if (bool == null) {
                bool = (Boolean) xs3Var.a.get(ts3Var);
            }
            enumMap.put((EnumMap) ts3Var, (ts3) bool);
        }
        return new xs3(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.a.get(ts3.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xs3)) {
            return false;
        }
        xs3 xs3Var = (xs3) obj;
        for (ts3 ts3Var : ts3.values()) {
            if (m((Boolean) this.a.get(ts3Var)) != m((Boolean) xs3Var.a.get(ts3Var))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.a.get(ts3.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("G1");
        ts3[] ts3VarArr = ts3.p;
        int length = ts3VarArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(ts3VarArr[i]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int i = 17;
        while (it.hasNext()) {
            i = (i * 31) + m((Boolean) it.next());
        }
        return i;
    }

    public final boolean i(ts3 ts3Var) {
        Boolean bool = (Boolean) this.a.get(ts3Var);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(xs3 xs3Var) {
        return l(xs3Var, (ts3[]) this.a.keySet().toArray(new ts3[0]));
    }

    public final boolean l(xs3 xs3Var, ts3... ts3VarArr) {
        for (ts3 ts3Var : ts3VarArr) {
            Boolean bool = (Boolean) this.a.get(ts3Var);
            Boolean bool2 = (Boolean) xs3Var.a.get(ts3Var);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        ts3[] values = ts3.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            ts3 ts3Var = values[i];
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(ts3Var.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(ts3Var);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public xs3(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(ts3.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
