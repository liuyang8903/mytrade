package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class os3 {
    static String a(ms3 ms3Var, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(ms3Var, sb, 0);
        return sb.toString();
    }

    static final void b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(et3.a(bq3.t((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof bq3) {
            sb.append(": \"");
            sb.append(et3.a((bq3) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof br3) {
            sb.append(" {");
            d((br3) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        b(sb, i4, "key", entry.getKey());
        b(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    private static final String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    private static void d(ms3 ms3Var, StringBuilder sb, int i) {
        boolean equals;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : ms3Var.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String substring = str.startsWith("get") ? str.substring(3) : str;
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List")) {
                String concat = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1, substring.length() - 4)));
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    b(sb, i, c(concat), br3.s(method2, ms3Var, new Object[0]));
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map")) {
                String concat2 = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1, substring.length() - 3)));
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    b(sb, i, c(concat2), br3.s(method3, ms3Var, new Object[0]));
                }
            }
            if (((Method) hashMap2.get("set".concat(substring))) != null && (!substring.endsWith("Bytes") || !hashMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                String concat3 = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1)));
                Method method4 = (Method) hashMap.get("get".concat(substring));
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object s = br3.s(method4, ms3Var, new Object[0]);
                    if (method5 == null) {
                        if (s instanceof Boolean) {
                            if (((Boolean) s).booleanValue()) {
                                b(sb, i, c(concat3), s);
                            }
                        } else if (s instanceof Integer) {
                            if (((Integer) s).intValue() != 0) {
                                b(sb, i, c(concat3), s);
                            }
                        } else if (s instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) s).floatValue()) != 0) {
                                b(sb, i, c(concat3), s);
                            }
                        } else if (!(s instanceof Double)) {
                            if (s instanceof String) {
                                equals = s.equals("");
                            } else if (s instanceof bq3) {
                                equals = s.equals(bq3.n);
                            } else if (!(s instanceof ms3)) {
                                if ((s instanceof Enum) && ((Enum) s).ordinal() == 0) {
                                }
                                b(sb, i, c(concat3), s);
                            } else if (s != ((ms3) s).b()) {
                                b(sb, i, c(concat3), s);
                            }
                            if (!equals) {
                                b(sb, i, c(concat3), s);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) s).doubleValue()) != 0) {
                            b(sb, i, c(concat3), s);
                        }
                    } else if (((Boolean) br3.s(method5, ms3Var, new Object[0])).booleanValue()) {
                        b(sb, i, c(concat3), s);
                    }
                }
            }
        }
        ht3 ht3Var = ((br3) ms3Var).zzc;
        if (ht3Var != null) {
            ht3Var.g(sb, i);
        }
    }
}
