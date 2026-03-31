package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class nh1 extends mh1 {
    public static Map b(Map map) {
        k61.e(map, "builder");
        return ((zg1) map).n();
    }

    public static Map c() {
        return new zg1();
    }

    public static Map d(int i) {
        return new zg1(i);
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

    public static final Map f(i12 i12Var) {
        k61.e(i12Var, "pair");
        Map singletonMap = Collections.singletonMap(i12Var.c(), i12Var.d());
        k61.d(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static final Map g(Map map) {
        k61.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        k61.d(singletonMap, "with(...)");
        return singletonMap;
    }
}
