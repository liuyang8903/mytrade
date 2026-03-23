package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class w72 implements Iterable {
    c m;
    private c n;
    private final WeakHashMap o = new WeakHashMap();
    private int p = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // w72.e
        c c(c cVar) {
            return cVar.p;
        }

        @Override // w72.e
        c d(c cVar) {
            return cVar.o;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b extends e {
        b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // w72.e
        c c(c cVar) {
            return cVar.o;
        }

        @Override // w72.e
        c d(c cVar) {
            return cVar.p;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class d extends f implements Iterator {
        private c m;
        private boolean n = true;

        d() {
        }

        @Override // w72.f
        void b(c cVar) {
            c cVar2 = this.m;
            if (cVar == cVar2) {
                c cVar3 = cVar2.p;
                this.m = cVar3;
                this.n = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.n) {
                this.n = false;
                this.m = w72.this.m;
            } else {
                c cVar = this.m;
                this.m = cVar != null ? cVar.o : null;
            }
            return this.m;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n) {
                return w72.this.m != null;
            }
            c cVar = this.m;
            return (cVar == null || cVar.o == null) ? false : true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static abstract class e extends f implements Iterator {
        c m;
        c n;

        e(c cVar, c cVar2) {
            this.m = cVar2;
            this.n = cVar;
        }

        private c f() {
            c cVar = this.n;
            c cVar2 = this.m;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // w72.f
        public void b(c cVar) {
            if (this.m == cVar && cVar == this.n) {
                this.n = null;
                this.m = null;
            }
            c cVar2 = this.m;
            if (cVar2 == cVar) {
                this.m = c(cVar2);
            }
            if (this.n == cVar) {
                this.n = f();
            }
        }

        abstract c c(c cVar);

        abstract c d(c cVar);

        @Override // java.util.Iterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.n;
            this.n = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.n != null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class f {
        abstract void b(c cVar);
    }

    public Map.Entry d() {
        return this.m;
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
        if (!(obj instanceof w72)) {
            return false;
        }
        w72 w72Var = (w72) obj;
        if (size() != w72Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = w72Var.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    protected c f(Object obj) {
        c cVar = this.m;
        while (cVar != null && !cVar.m.equals(obj)) {
            cVar = cVar.o;
        }
        return cVar;
    }

    public d h() {
        d dVar = new d();
        this.o.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Map.Entry) it.next()).hashCode();
        }
        return i;
    }

    public Map.Entry i() {
        return this.n;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.m, this.n);
        this.o.put(aVar, Boolean.FALSE);
        return aVar;
    }

    c k(Object obj, Object obj2) {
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

    public Object l(Object obj, Object obj2) {
        c f2 = f(obj);
        if (f2 != null) {
            return f2.n;
        }
        k(obj, obj2);
        return null;
    }

    public Object m(Object obj) {
        c f2 = f(obj);
        if (f2 == null) {
            return null;
        }
        this.p--;
        if (!this.o.isEmpty()) {
            Iterator it = this.o.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(f2);
            }
        }
        c cVar = f2.p;
        if (cVar != null) {
            cVar.o = f2.o;
        } else {
            this.m = f2.o;
        }
        c cVar2 = f2.o;
        if (cVar2 != null) {
            cVar2.p = cVar;
        } else {
            this.n = cVar;
        }
        f2.o = null;
        f2.p = null;
        return f2.n;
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
