package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cf1 {
    private final LinkedHashMap a;

    public cf1(int i, float f) {
        this.a = new LinkedHashMap(i, f, true);
    }

    public final Object a(Object obj) {
        k61.e(obj, "key");
        return this.a.get(obj);
    }

    public final Set b() {
        Set entrySet = this.a.entrySet();
        k61.d(entrySet, "map.entries");
        return entrySet;
    }

    public final boolean c() {
        return this.a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        k61.e(obj, "key");
        k61.e(obj2, "value");
        return this.a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        k61.e(obj, "key");
        return this.a.remove(obj);
    }
}
