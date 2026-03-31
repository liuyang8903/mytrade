package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fh1 extends LinkedHashMap {
    private static final fh1 n;
    private boolean m;

    static {
        fh1 fh1Var = new fh1();
        n = fh1Var;
        fh1Var.q();
    }

    private fh1() {
        this.m = true;
    }

    static int g(Map map) {
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            i += h(entry.getValue()) ^ h(entry.getKey());
        }
        return i;
    }

    private static int h(Object obj) {
        return obj instanceof byte[] ? j61.d((byte[]) obj) : obj.hashCode();
    }

    private static void i(Map map) {
        for (Object obj : map.keySet()) {
            j61.a(obj);
            j61.a(map.get(obj));
        }
    }

    public static fh1 k() {
        return n;
    }

    private void m() {
        if (!p()) {
            throw new UnsupportedOperationException();
        }
    }

    private static boolean n(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    static boolean o(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !n(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && o(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return g(this);
    }

    public boolean p() {
        return this.m;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        m();
        j61.a(obj);
        j61.a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        m();
        i(map);
        super.putAll(map);
    }

    public void q() {
        this.m = false;
    }

    public void r(fh1 fh1Var) {
        m();
        if (fh1Var.isEmpty()) {
            return;
        }
        putAll(fh1Var);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m();
        return super.remove(obj);
    }

    public fh1 s() {
        return isEmpty() ? new fh1() : new fh1(this);
    }

    private fh1(Map map) {
        super(map);
        this.m = true;
    }
}
