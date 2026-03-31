package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class oh1 extends nh1 {
    public static Map h() {
        mk0 mk0Var = mk0.m;
        k61.c(mk0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return mk0Var;
    }

    public static Object i(Map map, Object obj) {
        k61.e(map, "<this>");
        return mh1.a(map, obj);
    }

    public static Map j(i12... i12VarArr) {
        k61.e(i12VarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(nh1.e(i12VarArr.length));
        n(linkedHashMap, i12VarArr);
        return linkedHashMap;
    }

    public static final Map k(Map map) {
        k61.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : nh1.g(map) : h();
    }

    public static Map l(Map map, i12 i12Var) {
        k61.e(map, "<this>");
        k61.e(i12Var, "pair");
        if (map.isEmpty()) {
            return nh1.f(i12Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(i12Var.c(), i12Var.d());
        return linkedHashMap;
    }

    public static final void m(Map map, Iterable iterable) {
        k61.e(map, "<this>");
        k61.e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            i12 i12Var = (i12) it.next();
            map.put(i12Var.a(), i12Var.b());
        }
    }

    public static final void n(Map map, i12[] i12VarArr) {
        k61.e(map, "<this>");
        k61.e(i12VarArr, "pairs");
        for (i12 i12Var : i12VarArr) {
            map.put(i12Var.a(), i12Var.b());
        }
    }

    public static Map o(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return k(p(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return p(iterable, new LinkedHashMap(nh1.e(collection.size())));
        }
        return nh1.f((i12) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map p(Iterable iterable, Map map) {
        k61.e(iterable, "<this>");
        k61.e(map, "destination");
        m(map, iterable);
        return map;
    }

    public static Map q(Map map) {
        k61.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? r(map) : nh1.g(map) : h();
    }

    public static Map r(Map map) {
        k61.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
