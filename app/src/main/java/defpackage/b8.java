package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b8 implements Collection, Set, c91 {
    private int[] m;
    private Object[] n;
    private int o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a extends u21 {
        public a() {
            super(b8.this.k());
        }

        @Override // defpackage.u21
        protected Object c(int i) {
            return b8.this.r(i);
        }

        @Override // defpackage.u21
        protected void e(int i) {
            b8.this.m(i);
        }
    }

    public b8() {
        this(0, 1, null);
    }

    public final void a(int i) {
        int k = k();
        if (h().length < i) {
            int[] h = h();
            Object[] f = f();
            d8.a(this, i);
            if (k() > 0) {
                f8.m(h, h(), 0, 0, k(), 6, null);
                f8.n(f, f(), 0, 0, k(), 6, null);
            }
        }
        if (k() != k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i;
        int c;
        int k = k();
        if (obj == null) {
            c = d8.d(this);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            c = d8.c(this, obj, hashCode);
        }
        if (c >= 0) {
            return false;
        }
        int i2 = ~c;
        if (k >= h().length) {
            int i3 = 8;
            if (k >= 8) {
                i3 = (k >> 1) + k;
            } else if (k < 4) {
                i3 = 4;
            }
            int[] h = h();
            Object[] f = f();
            d8.a(this, i3);
            if (k != k()) {
                throw new ConcurrentModificationException();
            }
            if (!(h().length == 0)) {
                f8.m(h, h(), 0, 0, h.length, 6, null);
                f8.n(f, f(), 0, 0, f.length, 6, null);
            }
        }
        if (i2 < k) {
            int i4 = i2 + 1;
            f8.h(h(), h(), i4, i2, k);
            f8.j(f(), f(), i4, i2, k);
        }
        if (k != k() || i2 >= h().length) {
            throw new ConcurrentModificationException();
        }
        h()[i2] = i;
        f()[i2] = obj;
        p(k() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        k61.e(collection, "elements");
        a(k() + collection.size());
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (k() != 0) {
            o(t70.a);
            n(t70.c);
            p(0);
        }
        if (k() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        k61.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int k = k();
            for (int i = 0; i < k; i++) {
                if (!((Set) obj).contains(r(i))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Object[] f() {
        return this.n;
    }

    public final int[] h() {
        return this.m;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] h = h();
        int k = k();
        int i = 0;
        for (int i2 = 0; i2 < k; i2++) {
            i += h[i2];
        }
        return i;
    }

    public int i() {
        return this.o;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d8.d(this) : d8.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return k() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final int k() {
        return this.o;
    }

    public final Object m(int i) {
        int i2;
        Object[] objArr;
        int k = k();
        Object obj = f()[i];
        if (k <= 1) {
            clear();
            return obj;
        }
        int i3 = k - 1;
        if (h().length <= 8 || k() >= h().length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                f8.h(h(), h(), i, i4, k);
                f8.j(f(), f(), i, i4, k);
            }
            f()[i3] = null;
        } else {
            int k2 = k() > 8 ? k() + (k() >> 1) : 8;
            int[] h = h();
            Object[] f = f();
            d8.a(this, k2);
            if (i > 0) {
                f8.m(h, h(), 0, 0, i, 6, null);
                objArr = f;
                f8.n(objArr, f(), 0, 0, i, 6, null);
                i2 = i;
            } else {
                i2 = i;
                objArr = f;
            }
            if (i2 < i3) {
                int i5 = i2 + 1;
                f8.h(h, h(), i2, i5, k);
                f8.j(objArr, f(), i2, i5, k);
            }
        }
        if (k != k()) {
            throw new ConcurrentModificationException();
        }
        p(i3);
        return obj;
    }

    public final void n(Object[] objArr) {
        k61.e(objArr, "<set-?>");
        this.n = objArr;
    }

    public final void o(int[] iArr) {
        k61.e(iArr, "<set-?>");
        this.m = iArr;
    }

    public final void p(int i) {
        this.o = i;
    }

    public final Object r(int i) {
        return f()[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        m(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        k61.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        k61.e(collection, "elements");
        boolean z = false;
        for (int k = k() - 1; -1 < k; k--) {
            if (!j20.Q(collection, f()[k])) {
                m(k);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return i();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return f8.p(this.n, 0, this.o);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(k() * 14);
        sb.append('{');
        int k = k();
        for (int i = 0; i < k; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object r = r(i);
            if (r != this) {
                sb.append(r);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k61.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public b8(int i) {
        this.m = t70.a;
        this.n = t70.c;
        if (i > 0) {
            d8.a(this, i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        k61.e(objArr, "array");
        Object[] a2 = c8.a(objArr, this.o);
        f8.j(this.n, a2, 0, 0, this.o);
        k61.d(a2, "result");
        return a2;
    }

    public /* synthetic */ b8(int i, int i2, qc0 qc0Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
