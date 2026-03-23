package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class aa1 {
    private final LinkedHashMap a;

    public aa1(int i, float f) {
        this.a = new LinkedHashMap(i, f, true);
    }

    public final Object a(Object obj) {
        v11.e(obj, "key");
        return this.a.get(obj);
    }

    public final Set b() {
        Set entrySet = this.a.entrySet();
        v11.d(entrySet, "map.entries");
        return entrySet;
    }

    public final boolean c() {
        return this.a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        v11.e(obj, "key");
        v11.e(obj2, "value");
        return this.a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        v11.e(obj, "key");
        return this.a.remove(obj);
    }
}
