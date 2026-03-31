package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mi2 implements Iterable {
    c m;
    private c n;
    private final WeakHashMap o = new WeakHashMap();
    private int p = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // mi2.e
        c d(c cVar) {
            return cVar.p;
        }

        @Override // mi2.e
        c e(c cVar) {
            return cVar.o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b extends e {
        b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // mi2.e
        c d(c cVar) {
            return cVar.o;
        }

        @Override // mi2.e
        c e(c cVar) {
            return cVar.p;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c implements Map.Entry {
        final Object m;
        final Object n;
        c o;
        c p;

        c(Object obj, Object obj2) {
            this.m = obj;
            this.n = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.m.equals(cVar.m) && this.n.equals(cVar.n);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.m;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.m.hashCode() ^ this.n.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.m + "=" + this.n;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class d extends f implements Iterator {
        private c m;
        private boolean n = true;

        d() {
        }

        @Override // mi2.f
        void c(c cVar) {
            c cVar2 = this.m;
            if (cVar == cVar2) {
                c cVar3 = cVar2.p;
                this.m = cVar3;
                this.n = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.n) {
                this.n = false;
                this.m = mi2.this.m;
            } else {
                c cVar = this.m;
                this.m = cVar != null ? cVar.o : null;
            }
            return this.m;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n) {
                return mi2.this.m != null;
            }
            c cVar = this.m;
            return (cVar == null || cVar.o == null) ? false : true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static abstract class e extends f implements Iterator {
        c m;
        c n;

        e(c cVar, c cVar2) {
            this.m = cVar2;
            this.n = cVar;
        }

        private c g() {
            c cVar = this.n;
            c cVar2 = this.m;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return e(cVar);
        }

        @Override // mi2.f
        public void c(c cVar) {
            if (this.m == cVar && cVar == this.n) {
                this.n = null;
                this.m = null;
            }
            c cVar2 = this.m;
            if (cVar2 == cVar) {
                this.m = d(cVar2);
            }
            if (this.n == cVar) {
                this.n = g();
            }
        }

        abstract c d(c cVar);

        abstract c e(c cVar);

        @Override // java.util.Iterator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.n;
            this.n = g();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.n != null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class f {
        abstract void c(c cVar);
    }

    public Map.Entry a() {
        return this.m;
    }

    protected c d(Object obj) {
        c cVar = this.m;
        while (cVar != null && !cVar.m.equals(obj)) {
            cVar = cVar.o;
        }
        return cVar;
    }

    public Iterator descendingIterator() {
        b bVar = new b(this.n, this.m);
        this.o.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mi2)) {
            return false;
        }
        mi2 mi2Var = (mi2) obj;
        if (size() != mi2Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = mi2Var.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public d f() {
        d dVar = new d();
        this.o.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry h() {
        return this.n;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Map.Entry) it.next()).hashCode();
        }
        return i;
    }

    c i(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.p++;
        c cVar2 = this.n;
        if (cVar2 == null) {
            this.m = cVar;
            this.n = cVar;
            return cVar;
        }
        cVar2.o = cVar;
        cVar.p = cVar2;
        this.n = cVar;
        return cVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.m, this.n);
        this.o.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Object k(Object obj, Object obj2) {
        c d2 = d(obj);
        if (d2 != null) {
            return d2.n;
        }
        i(obj, obj2);
        return null;
    }

    public Object m(Object obj) {
        c d2 = d(obj);
        if (d2 == null) {
            return null;
        }
        this.p--;
        if (!this.o.isEmpty()) {
            Iterator it = this.o.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(d2);
            }
        }
        c cVar = d2.p;
        if (cVar != null) {
            cVar.o = d2.o;
        } else {
            this.m = d2.o;
        }
        c cVar2 = d2.o;
        if (cVar2 != null) {
            cVar2.p = cVar;
        } else {
            this.n = cVar;
        }
        d2.o = null;
        d2.p = null;
        return d2.n;
    }

    public int size() {
        return this.p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
