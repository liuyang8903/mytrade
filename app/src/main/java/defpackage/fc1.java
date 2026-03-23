package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class fc1 extends ec1 {
    public static Map b(Map map) {
        v11.e(map, "builder");
        return ((wb1) map).n();
    }

    public static Map c() {
        return new wb1();
    }

    public static Map d(int i) {
        return new wb1(i);
    }

    public static int e(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final Map f(it1 it1Var) {
        v11.e(it1Var, "pair");
        Map singletonMap = Collections.singletonMap(it1Var.c(), it1Var.d());
        v11.d(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static final Map g(Map map) {
        v11.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        v11.d(singletonMap, "with(...)");
        return singletonMap;
    }
}
