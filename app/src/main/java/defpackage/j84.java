package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j84 extends LinkedHashMap {
    private static final j84 n;
    private boolean m;

    static {
        j84 j84Var = new j84();
        n = j84Var;
        j84Var.m = false;
    }

    private j84() {
        this.m = true;
    }

    public static j84 g() {
        return n;
    }

    private static int n(Object obj) {
        return obj instanceof byte[] ? l74.b((byte[]) obj) : obj.hashCode();
    }

    private final void o() {
        if (!this.m) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        o();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final j84 h() {
        return isEmpty() ? new j84() : new j84(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i += n(entry.getValue()) ^ n(entry.getKey());
        }
        return i;
    }

    public final void i() {
        this.m = false;
    }

    public final void k(j84 j84Var) {
        o();
        if (j84Var.isEmpty()) {
            return;
        }
        putAll(j84Var);
    }

    public final boolean m() {
        return this.m;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        o();
        l74.e(obj);
        l74.e(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        o();
        for (Object obj : map.keySet()) {
            l74.e(obj);
            l74.e(map.get(obj));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        o();
        return super.remove(obj);
    }

    private j84(Map map) {
        super(map);
        this.m = true;
    }
}
