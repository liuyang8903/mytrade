package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e8 implements Collection, Set, g41 {
    private int[] m;
    private Object[] n;
    private int o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a extends ly0 {
        public a() {
            super(e8.this.l());
        }

        @Override // defpackage.ly0
        protected Object b(int i) {
            return e8.this.s(i);
        }

        @Override // defpackage.ly0
        protected void c(int i) {
            e8.this.m(i);
        }
    }

    public e8() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i;
        int c;
        int l = l();
        if (obj == null) {
            c = g8.d(this);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            c = g8.c(this, obj, hashCode);
        }
        if (c >= 0) {
            return false;
        }
        int i2 = ~c;
        if (l >= i().length) {
            int i3 = 8;
            if (l >= 8) {
                i3 = (l >> 1) + l;
            } else if (l < 4) {
                i3 = 4;
            }
            int[] i4 = i();
            Object[] h = h();
            g8.a(this, i3);
            if (l != l()) {
                throw new ConcurrentModificationException();
            }
            if (!(i().length == 0)) {
                i8.i(i4, i(), 0, 0, i4.length, 6, null);
                i8.j(h, h(), 0, 0, h.length, 6, null);
            }
        }
        if (i2 < l) {
            int i5 = i2 + 1;
            i8.f(i(), i(), i5, i2, l);
            i8.h(h(), h(), i5, i2, l);
        }
        if (l != l() || i2 >= i().length) {
            throw new ConcurrentModificationException();
        }
        i()[i2] = i;
        h()[i2] = obj;
        r(l() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        v11.e(collection, "elements");
        f(l() + collection.size());
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (l() != 0) {
            p(m60.a);
            o(m60.c);
            r(0);
        }
        if (l() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        v11.e(collection, "elements");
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
            int l = l();
            for (int i = 0; i < l; i++) {
                if (!((Set) obj).contains(s(i))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final void f(int i) {
        int l = l();
        if (i().length < i) {
            int[] i2 = i();
            Object[] h = h();
            g8.a(this, i);
            if (l() > 0) {
                i8.i(i2, i(), 0, 0, l(), 6, null);
                i8.j(h, h(), 0, 0, l(), 6, null);
            }
        }
        if (l() != l) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object[] h() {
        return this.n;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] i = i();
        int l = l();
        int i2 = 0;
        for (int i3 = 0; i3 < l; i3++) {
            i2 += i[i3];
        }
        return i2;
    }

    public final int[] i() {
        return this.m;
    }

    public final int indexOf(Object obj) {
        return obj == null ? g8.d(this) : g8.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return l() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public int k() {
        return this.o;
    }

    public final int l() {
        return this.o;
    }

    public final Object m(int i) {
        int i2;
        Object[] objArr;
        int l = l();
        Object obj = h()[i];
        if (l <= 1) {
            clear();
            return obj;
        }
        int i3 = l - 1;
        if (i().length <= 8 || l() >= i().length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                i8.f(i(), i(), i, i4, l);
                i8.h(h(), h(), i, i4, l);
            }
            h()[i3] = null;
        } else {
            int l2 = l() > 8 ? l() + (l() >> 1) : 8;
            int[] i5 = i();
            Object[] h = h();
            g8.a(this, l2);
            if (i > 0) {
                i8.i(i5, i(), 0, 0, i, 6, null);
                objArr = h;
                i8.j(objArr, h(), 0, 0, i, 6, null);
                i2 = i;
            } else {
                i2 = i;
                objArr = h;
            }
            if (i2 < i3) {
                int i6 = i2 + 1;
                i8.f(i5, i(), i2, i6, l);
                i8.h(objArr, h(), i2, i6, l);
            }
        }
        if (l != l()) {
            throw new ConcurrentModificationException();
        }
        r(i3);
        return obj;
    }

    public final void o(Object[] objArr) {
        v11.e(objArr, "<set-?>");
        this.n = objArr;
    }

    public final void p(int[] iArr) {
        v11.e(iArr, "<set-?>");
        this.m = iArr;
    }

    public final void r(int i) {
        this.o = i;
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
        v11.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        v11.e(collection, "elements");
        boolean z = false;
        for (int l = l() - 1; -1 < l; l--) {
            if (!j10.M(collection, h()[l])) {
                m(l);
                z = true;
            }
        }
        return z;
    }

    public final Object s(int i) {
        return h()[i];
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return k();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return i8.k(this.n, 0, this.o);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(l() * 14);
        sb.append('{');
        int l = l();
        for (int i = 0; i < l; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object s = s(i);
            if (s != this) {
                sb.append(s);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        v11.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public e8(int i) {
        this.m = m60.a;
        this.n = m60.c;
        if (i > 0) {
            g8.a(this, i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        v11.e(objArr, "array");
        Object[] a2 = f8.a(objArr, this.o);
        i8.h(this.n, a2, 0, 0, this.o);
        v11.d(a2, "result");
        return a2;
    }

    public /* synthetic */ e8(int i, int i2, sa0 sa0Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
