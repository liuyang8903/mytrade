package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y7 extends o {
    public static final a p = new a(null);
    private static final Object[] q = new Object[0];
    private int m;
    private Object[] n;
    private int o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public y7(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = q;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.n = objArr;
    }

    private final void i(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.n.length;
        while (i < length && it.hasNext()) {
            this.n[i] = it.next();
            i++;
        }
        int i2 = this.m;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.n[i3] = it.next();
        }
        this.o = size() + collection.size();
    }

    private final void k(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.n;
        l8.h(objArr2, objArr, 0, this.m, objArr2.length);
        Object[] objArr3 = this.n;
        int length = objArr3.length;
        int i2 = this.m;
        l8.h(objArr3, objArr, length - i2, 0, i2);
        this.m = 0;
        this.n = objArr;
    }

    private final int l(int i) {
        return i == 0 ? n8.F(this.n) : i - 1;
    }

    private final void m(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.n;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == q) {
            this.n = new Object[z22.a(i, 10)];
        } else {
            k(l.m.d(objArr.length, i));
        }
    }

    private final int p(int i) {
        if (i == n8.F(this.n)) {
            return 0;
        }
        return i + 1;
    }

    private final int s(int i) {
        return i < 0 ? i + this.n.length : i;
    }

    private final void t(int i, int i2) {
        if (i < i2) {
            l8.l(this.n, null, i, i2);
            return;
        }
        Object[] objArr = this.n;
        l8.l(objArr, null, i, objArr.length);
        l8.l(this.n, null, 0, i2);
    }

    private final int u(int i) {
        Object[] objArr = this.n;
        return i >= objArr.length ? i - objArr.length : i;
    }

    private final void v() {
        ((AbstractList) this).modCount++;
    }

    private final void y(int i, int i2) {
        int u = u(this.m + (i - 1));
        int u2 = u(this.m + (i2 - 1));
        while (i > 0) {
            int i3 = u + 1;
            int min = Math.min(i, Math.min(i3, u2 + 1));
            Object[] objArr = this.n;
            int i4 = u2 - min;
            int i5 = u - min;
            l8.h(objArr, objArr, i4 + 1, i5 + 1, i3);
            u = s(i5);
            u2 = s(i4);
            i -= min;
        }
    }

    private final void z(int i, int i2) {
        int u = u(this.m + i2);
        int u2 = u(this.m + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.n;
            i2 = Math.min(size, Math.min(objArr.length - u, objArr.length - u2));
            Object[] objArr2 = this.n;
            int i3 = u + i2;
            l8.h(objArr2, objArr2, u2, u, i3);
            u = u(i3);
            u2 = u(u2 + i2);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        v11.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        v();
        m(size() + collection.size());
        i(u(this.m + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        v();
        m(size() + 1);
        int l = l(this.m);
        this.m = l;
        this.n[l] = obj;
        this.o = size() + 1;
    }

    public final void addLast(Object obj) {
        v();
        m(size() + 1);
        this.n[u(this.m + size())] = obj;
        this.o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            v();
            t(this.m, u(this.m + size()));
        }
        this.m = 0;
        this.o = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.o
    public int f() {
        return this.o;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.n[this.m];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        l.m.a(i, size());
        return this.n[u(this.m + i)];
    }

    @Override // defpackage.o
    public Object h(int i) {
        l.m.a(i, size());
        if (i == l10.j(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        v();
        int u = u(this.m + i);
        Object obj = this.n[u];
        if (i < (size() >> 1)) {
            int i2 = this.m;
            if (u >= i2) {
                Object[] objArr = this.n;
                l8.h(objArr, objArr, i2 + 1, i2, u);
            } else {
                Object[] objArr2 = this.n;
                l8.h(objArr2, objArr2, 1, 0, u);
                Object[] objArr3 = this.n;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.m;
                l8.h(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.n;
            int i4 = this.m;
            objArr4[i4] = null;
            this.m = p(i4);
        } else {
            int u2 = u(this.m + l10.j(this));
            if (u <= u2) {
                Object[] objArr5 = this.n;
                l8.h(objArr5, objArr5, u, u + 1, u2 + 1);
            } else {
                Object[] objArr6 = this.n;
                l8.h(objArr6, objArr6, u, u + 1, objArr6.length);
                Object[] objArr7 = this.n;
                objArr7[objArr7.length - 1] = objArr7[0];
                l8.h(objArr7, objArr7, 0, 1, u2 + 1);
            }
            this.n[u2] = null;
        }
        this.o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int u = u(this.m + size());
        int i2 = this.m;
        if (i2 < u) {
            while (i2 < u) {
                if (v11.a(obj, this.n[i2])) {
                    i = this.m;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < u) {
            return -1;
        }
        int length = this.n.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < u; i3++) {
                    if (v11.a(obj, this.n[i3])) {
                        i2 = i3 + this.n.length;
                        i = this.m;
                    }
                }
                return -1;
            }
            if (v11.a(obj, this.n[i2])) {
                i = this.m;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.n[u(this.m + l10.j(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int F;
        int i;
        int u = u(this.m + size());
        int i2 = this.m;
        if (i2 < u) {
            F = u - 1;
            if (i2 <= F) {
                while (!v11.a(obj, this.n[F])) {
                    if (F != i2) {
                        F--;
                    }
                }
                i = this.m;
                return F - i;
            }
            return -1;
        }
        if (i2 > u) {
            int i3 = u - 1;
            while (true) {
                if (-1 >= i3) {
                    F = n8.F(this.n);
                    int i4 = this.m;
                    if (i4 <= F) {
                        while (!v11.a(obj, this.n[F])) {
                            if (F != i4) {
                                F--;
                            }
                        }
                        i = this.m;
                    }
                } else {
                    if (v11.a(obj, this.n[i3])) {
                        F = i3 + this.n.length;
                        i = this.m;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    public final Object o() {
        if (isEmpty()) {
            return null;
        }
        return this.n[this.m];
    }

    public final Object r() {
        if (isEmpty()) {
            return null;
        }
        return this.n[u(this.m + l10.j(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        h(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int u;
        v11.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.n.length != 0) {
            int u2 = u(this.m + size());
            int i = this.m;
            if (i < u2) {
                u = i;
                while (i < u2) {
                    Object obj = this.n[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.n[u] = obj;
                        u++;
                    }
                    i++;
                }
                l8.l(this.n, null, u, u2);
            } else {
                int length = this.n.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.n;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.n[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                u = u(i2);
                for (int i3 = 0; i3 < u2; i3++) {
                    Object[] objArr2 = this.n;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.n[u] = obj3;
                        u = p(u);
                    }
                }
                z = z2;
            }
            if (z) {
                v();
                this.o = s(u - this.m);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        v();
        Object[] objArr = this.n;
        int i = this.m;
        Object obj = objArr[i];
        objArr[i] = null;
        this.m = p(i);
        this.o = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        v();
        int u = u(this.m + l10.j(this));
        Object[] objArr = this.n;
        Object obj = objArr[u];
        objArr[u] = null;
        this.o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        l.m.c(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            h(i);
            return;
        }
        v();
        if (i < size() - i2) {
            y(i, i2);
            int u = u(this.m + i3);
            t(this.m, u);
            this.m = u;
        } else {
            z(i, i2);
            int u2 = u(this.m + size());
            t(s(u2 - i3), u2);
        }
        this.o = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int u;
        v11.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.n.length != 0) {
            int u2 = u(this.m + size());
            int i = this.m;
            if (i < u2) {
                u = i;
                while (i < u2) {
                    Object obj = this.n[i];
                    if (collection.contains(obj)) {
                        this.n[u] = obj;
                        u++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                l8.l(this.n, null, u, u2);
            } else {
                int length = this.n.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.n;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.n[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                u = u(i2);
                for (int i3 = 0; i3 < u2; i3++) {
                    Object[] objArr2 = this.n;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.n[u] = obj3;
                        u = p(u);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                v();
                this.o = s(u - this.m);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        l.m.a(i, size());
        int u = u(this.m + i);
        Object[] objArr = this.n;
        Object obj2 = objArr[u];
        objArr[u] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        v11.e(objArr, "array");
        if (objArr.length < size()) {
            objArr = j8.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int u = u(this.m + size());
        int i = this.m;
        if (i < u) {
            l8.j(this.n, objArr2, 0, i, u, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.n;
            l8.h(objArr3, objArr2, 0, this.m, objArr3.length);
            Object[] objArr4 = this.n;
            l8.h(objArr4, objArr2, objArr4.length - this.m, 0, u);
        }
        return k10.e(size(), objArr2);
    }

    public final Object w() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        l.m.b(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        v();
        m(size() + 1);
        int u = u(this.m + i);
        if (i < ((size() + 1) >> 1)) {
            int l = l(u);
            int l2 = l(this.m);
            int i2 = this.m;
            if (l >= i2) {
                Object[] objArr = this.n;
                objArr[l2] = objArr[i2];
                l8.h(objArr, objArr, i2, i2 + 1, l + 1);
            } else {
                Object[] objArr2 = this.n;
                l8.h(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.n;
                objArr3[objArr3.length - 1] = objArr3[0];
                l8.h(objArr3, objArr3, 0, 1, l + 1);
            }
            this.n[l] = obj;
            this.m = l2;
        } else {
            int u2 = u(this.m + size());
            if (u < u2) {
                Object[] objArr4 = this.n;
                l8.h(objArr4, objArr4, u + 1, u, u2);
            } else {
                Object[] objArr5 = this.n;
                l8.h(objArr5, objArr5, 1, 0, u2);
                Object[] objArr6 = this.n;
                objArr6[0] = objArr6[objArr6.length - 1];
                l8.h(objArr6, objArr6, u + 1, u, objArr6.length - 1);
            }
            this.n[u] = obj;
        }
        this.o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        v11.e(collection, "elements");
        l.m.b(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        v();
        m(size() + collection.size());
        int u = u(this.m + size());
        int u2 = u(this.m + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.m;
            int i3 = i2 - size;
            if (u2 < i2) {
                Object[] objArr = this.n;
                l8.h(objArr, objArr, i3, i2, objArr.length);
                if (size >= u2) {
                    Object[] objArr2 = this.n;
                    l8.h(objArr2, objArr2, objArr2.length - size, 0, u2);
                } else {
                    Object[] objArr3 = this.n;
                    l8.h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.n;
                    l8.h(objArr4, objArr4, 0, size, u2);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.n;
                l8.h(objArr5, objArr5, i3, i2, u2);
            } else {
                Object[] objArr6 = this.n;
                i3 += objArr6.length;
                int i4 = u2 - i2;
                int length = objArr6.length - i3;
                if (length >= i4) {
                    l8.h(objArr6, objArr6, i3, i2, u2);
                } else {
                    l8.h(objArr6, objArr6, i3, i2, i2 + length);
                    Object[] objArr7 = this.n;
                    l8.h(objArr7, objArr7, 0, this.m + length, u2);
                }
            }
            this.m = i3;
            i(s(u2 - size), collection);
        } else {
            int i5 = u2 + size;
            if (u2 < u) {
                int i6 = size + u;
                Object[] objArr8 = this.n;
                if (i6 <= objArr8.length) {
                    l8.h(objArr8, objArr8, i5, u2, u);
                } else if (i5 >= objArr8.length) {
                    l8.h(objArr8, objArr8, i5 - objArr8.length, u2, u);
                } else {
                    int length2 = u - (i6 - objArr8.length);
                    l8.h(objArr8, objArr8, 0, length2, u);
                    Object[] objArr9 = this.n;
                    l8.h(objArr9, objArr9, i5, u2, length2);
                }
            } else {
                Object[] objArr10 = this.n;
                l8.h(objArr10, objArr10, size, 0, u);
                Object[] objArr11 = this.n;
                if (i5 >= objArr11.length) {
                    l8.h(objArr11, objArr11, i5 - objArr11.length, u2, objArr11.length);
                } else {
                    l8.h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.n;
                    l8.h(objArr12, objArr12, i5, u2, objArr12.length - size);
                }
            }
            i(u2, collection);
        }
        return true;
    }

    public y7() {
        this.n = q;
    }

    public y7(Collection collection) {
        v11.e(collection, "elements");
        Object[] array = collection.toArray(new Object[0]);
        this.n = array;
        this.o = array.length;
        if (array.length == 0) {
            this.n = q;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
