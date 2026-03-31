package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class lr2 extends AbstractMap {
    private List m;
    private Map n;
    private boolean o;
    private volatile f p;
    private Map q;
    private volatile c r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends lr2 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.u((Comparable) obj, obj2);
        }

        @Override // defpackage.lr2
        public void s() {
            if (!r()) {
                if (n() > 0) {
                    he3.a(m(0).getKey());
                    throw null;
                }
                Iterator it = p().iterator();
                if (it.hasNext()) {
                    he3.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.s();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c extends f {
        private c() {
            super(lr2.this, null);
        }

        @Override // lr2.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(lr2.this, null);
        }

        /* synthetic */ c(lr2 lr2Var, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class d implements Map.Entry, Comparable {
        private final Comparable m;
        private Object n;

        d(lr2 lr2Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean e(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return e(this.m, entry.getKey()) && e(this.n, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.m;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.m;
            int hashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.n;
            return hashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            lr2.this.j();
            Object obj2 = this.n;
            this.n = obj;
            return obj2;
        }

        public String toString() {
            return this.m + "=" + this.n;
        }

        d(Comparable comparable, Object obj) {
            this.m = comparable;
            this.n = obj;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            lr2.this.u((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            lr2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = lr2.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(lr2.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            lr2.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return lr2.this.size();
        }

        /* synthetic */ f(lr2 lr2Var, a aVar) {
            this();
        }
    }

    /* synthetic */ lr2(a aVar) {
        this();
    }

    private int i(Comparable comparable) {
        int i;
        int size = this.m.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((d) this.m.get(i2)).getKey());
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(((d) this.m.get(i4)).getKey());
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.o) {
            throw new UnsupportedOperationException();
        }
    }

    private void l() {
        j();
        if (!this.m.isEmpty() || (this.m instanceof ArrayList)) {
            return;
        }
        this.m = new ArrayList(16);
    }

    private SortedMap q() {
        j();
        if (this.n.isEmpty() && !(this.n instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.n = treeMap;
            this.q = treeMap.descendingMap();
        }
        return (SortedMap) this.n;
    }

    static lr2 t() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object v(int i) {
        j();
        Object value = ((d) this.m.remove(i)).getValue();
        if (!this.n.isEmpty()) {
            Iterator it = q().entrySet().iterator();
            this.m.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.m.isEmpty()) {
            this.m.clear();
        }
        if (this.n.isEmpty()) {
            return;
        }
        this.n.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return i(comparable) >= 0 || this.n.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.p == null) {
            this.p = new f(this, null);
        }
        return this.p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr2)) {
            return super.equals(obj);
        }
        lr2 lr2Var = (lr2) obj;
        int size = size();
        if (size != lr2Var.size()) {
            return false;
        }
        int n = n();
        if (n != lr2Var.n()) {
            return entrySet().equals(lr2Var.entrySet());
        }
        for (int i = 0; i < n; i++) {
            if (!m(i).equals(lr2Var.m(i))) {
                return false;
            }
        }
        if (n != size) {
            return this.n.equals(lr2Var.n);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int i = i(comparable);
        return i >= 0 ? ((d) this.m.get(i)).getValue() : this.n.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int n = n();
        int i = 0;
        for (int i2 = 0; i2 < n; i2++) {
            i += ((d) this.m.get(i2)).hashCode();
        }
        return o() > 0 ? i + this.n.hashCode() : i;
    }

    Set k() {
        if (this.r == null) {
            this.r = new c(this, null);
        }
        return this.r;
    }

    public Map.Entry m(int i) {
        return (Map.Entry) this.m.get(i);
    }

    public int n() {
        return this.m.size();
    }

    public int o() {
        return this.n.size();
    }

    public Iterable p() {
        return this.n.isEmpty() ? Collections.EMPTY_SET : this.n.entrySet();
    }

    public boolean r() {
        return this.o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int i = i(comparable);
        if (i >= 0) {
            return v(i);
        }
        if (this.n.isEmpty()) {
            return null;
        }
        return this.n.remove(comparable);
    }

    public void s() {
        if (this.o) {
            return;
        }
        this.n = this.n.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.n);
        this.q = this.q.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.q);
        this.o = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.m.size() + this.n.size();
    }

    public Object u(Comparable comparable, Object obj) {
        j();
        int i = i(comparable);
        if (i >= 0) {
            return ((d) this.m.get(i)).setValue(obj);
        }
        l();
        int i2 = -(i + 1);
        if (i2 >= 16) {
            return q().put(comparable, obj);
        }
        if (this.m.size() == 16) {
            d dVar = (d) this.m.remove(15);
            q().put(dVar.getKey(), dVar.getValue());
        }
        this.m.add(i2, new d(comparable, obj));
        return null;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b implements Iterator {
        private int m;
        private Iterator n;

        private b() {
            this.m = lr2.this.m.size();
        }

        private Iterator c() {
            if (this.n == null) {
                this.n = lr2.this.q.entrySet().iterator();
            }
            return this.n;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (c().hasNext()) {
                return (Map.Entry) c().next();
            }
            List list = lr2.this.m;
            int i = this.m - 1;
            this.m = i;
            return (Map.Entry) list.get(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.m;
            return (i > 0 && i <= lr2.this.m.size()) || c().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(lr2 lr2Var, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class e implements Iterator {
        private int m;
        private boolean n;
        private Iterator o;

        private e() {
            this.m = -1;
        }

        private Iterator c() {
            if (this.o == null) {
                this.o = lr2.this.n.entrySet().iterator();
            }
            return this.o;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.n = true;
            int i = this.m + 1;
            this.m = i;
            return i < lr2.this.m.size() ? (Map.Entry) lr2.this.m.get(this.m) : (Map.Entry) c().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m + 1 < lr2.this.m.size() || (!lr2.this.n.isEmpty() && c().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.n) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.n = false;
            lr2.this.j();
            if (this.m >= lr2.this.m.size()) {
                c().remove();
                return;
            }
            lr2 lr2Var = lr2.this;
            int i = this.m;
            this.m = i - 1;
            lr2Var.v(i);
        }

        /* synthetic */ e(lr2 lr2Var, a aVar) {
            this();
        }
    }

    private lr2() {
        this.m = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.n = map;
        this.q = map;
    }
}
