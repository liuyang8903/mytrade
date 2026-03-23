package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gc1 extends fc1 {
    public static Map h() {
        zh0 zh0Var = zh0.m;
        v11.c(zh0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return zh0Var;
    }

    public static Object i(Map map, Object obj) {
        v11.e(map, "<this>");
        return ec1.a(map, obj);
    }

    public static final Map j(Map map) {
        v11.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : fc1.g(map) : h();
    }

    public static Map k(Map map, it1 it1Var) {
        v11.e(map, "<this>");
        v11.e(it1Var, "pair");
        if (map.isEmpty()) {
            return fc1.f(it1Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(it1Var.c(), it1Var.d());
        return linkedHashMap;
    }

    public static final void l(Map map, Iterable iterable) {
        v11.e(map, "<this>");
        v11.e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            it1 it1Var = (it1) it.next();
            map.put(it1Var.a(), it1Var.b());
        }
    }

    public static Map m(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return j(n(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return n(iterable, new LinkedHashMap(fc1.e(collection.size())));
        }
        return fc1.f((it1) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map n(Iterable iterable, Map map) {
        v11.e(iterable, "<this>");
        v11.e(map, "destination");
        l(map, iterable);
        return map;
    }

    public static Map o(Map map) {
        v11.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? p(map) : fc1.g(map) : h();
    }

    public static Map p(Map map) {
        v11.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
