package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tc3 {
    public static final tc3 b = new tc3(null, null);
    private final EnumMap a;

    public tc3(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(pc3.class);
        this.a = enumMap;
        enumMap.put((EnumMap) pc3.AD_STORAGE, (pc3) bool);
        enumMap.put((EnumMap) pc3.ANALYTICS_STORAGE, (pc3) bool2);
    }

    public static tc3 a(Bundle bundle) {
        if (bundle == null) {
            return b;
        }
        EnumMap enumMap = new EnumMap(pc3.class);
        for (pc3 pc3Var : pc3.values()) {
            enumMap.put((EnumMap) pc3Var, (pc3) n(bundle.getString(pc3Var.m)));
        }
        return new tc3(enumMap);
    }

    public static tc3 b(String str) {
        EnumMap enumMap = new EnumMap(pc3.class);
        if (str != null) {
            int i = 0;
            while (true) {
                pc3[] pc3VarArr = pc3.p;
                int length = pc3VarArr.length;
                if (i >= 2) {
                    break;
                }
                pc3 pc3Var = pc3VarArr[i];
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
                    enumMap.put((EnumMap) pc3Var, (pc3) bool);
                }
                i++;
            }
        }
        return new tc3(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (pc3 pc3Var : pc3.values()) {
            if (bundle.containsKey(pc3Var.m) && (string = bundle.getString(pc3Var.m)) != null && n(string) == null) {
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

    public final tc3 c(tc3 tc3Var) {
        EnumMap enumMap = new EnumMap(pc3.class);
        for (pc3 pc3Var : pc3.values()) {
            Boolean bool = (Boolean) this.a.get(pc3Var);
            Boolean bool2 = (Boolean) tc3Var.a.get(pc3Var);
            if (bool == null) {
                bool = bool2;
            } else if (bool2 != null) {
                bool = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
            }
            enumMap.put((EnumMap) pc3Var, (pc3) bool);
        }
        return new tc3(enumMap);
    }

    public final tc3 d(tc3 tc3Var) {
        EnumMap enumMap = new EnumMap(pc3.class);
        for (pc3 pc3Var : pc3.values()) {
            Boolean bool = (Boolean) this.a.get(pc3Var);
            if (bool == null) {
                bool = (Boolean) tc3Var.a.get(pc3Var);
            }
            enumMap.put((EnumMap) pc3Var, (pc3) bool);
        }
        return new tc3(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.a.get(pc3.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tc3)) {
            return false;
        }
        tc3 tc3Var = (tc3) obj;
        for (pc3 pc3Var : pc3.values()) {
            if (m((Boolean) this.a.get(pc3Var)) != m((Boolean) tc3Var.a.get(pc3Var))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.a.get(pc3.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("G1");
        pc3[] pc3VarArr = pc3.p;
        int length = pc3VarArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(pc3VarArr[i]);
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

    public final boolean i(pc3 pc3Var) {
        Boolean bool = (Boolean) this.a.get(pc3Var);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(tc3 tc3Var) {
        return l(tc3Var, (pc3[]) this.a.keySet().toArray(new pc3[0]));
    }

    public final boolean l(tc3 tc3Var, pc3... pc3VarArr) {
        for (pc3 pc3Var : pc3VarArr) {
            Boolean bool = (Boolean) this.a.get(pc3Var);
            Boolean bool2 = (Boolean) tc3Var.a.get(pc3Var);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        pc3[] values = pc3.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            pc3 pc3Var = values[i];
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(pc3Var.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(pc3Var);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public tc3(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(pc3.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
