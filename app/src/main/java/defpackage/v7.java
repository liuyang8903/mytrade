package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v7 extends p {
    public static final a p = new a(null);
    private static final Object[] q = new Object[0];
    private int m;
    private Object[] n;
    private int o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public v7(int i) {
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

    private final void h(int i, Collection collection) {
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

    private final void i(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.n;
        i8.j(objArr2, objArr, 0, this.m, objArr2.length);
        Object[] objArr3 = this.n;
        int length = objArr3.length;
        int i2 = this.m;
        i8.j(objArr3, objArr, length - i2, 0, i2);
        this.m = 0;
        this.n = objArr;
    }

    private final int k(int i) {
        return i == 0 ? k8.P(this.n) : i - 1;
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
            this.n = new Object[jc2.a(i, 10)];
        } else {
            i(l.Companion.e(objArr.length, i));
        }
    }

    private final int o(int i) {
        if (i == k8.P(this.n)) {
            return 0;
        }
        return i + 1;
    }

    private final int r(int i) {
        return i < 0 ? i + this.n.length : i;
    }

    private final void s(int i, int i2) {
        if (i < i2) {
            i8.r(this.n, null, i, i2);
            return;
        }
        Object[] objArr = this.n;
        i8.r(objArr, null, i, objArr.length);
        i8.r(this.n, null, 0, i2);
    }

    private final int t(int i) {
        Object[] objArr = this.n;
        return i >= objArr.length ? i - objArr.length : i;
    }

    private final void w() {
        ((AbstractList) this).modCount++;
    }

    private final void y(int i, int i2) {
        int t = t(this.m + (i - 1));
        int t2 = t(this.m + (i2 - 1));
        while (i > 0) {
            int i3 = t + 1;
            int min = Math.min(i, Math.min(i3, t2 + 1));
            Object[] objArr = this.n;
            int i4 = t2 - min;
            int i5 = t - min;
            i8.j(objArr, objArr, i4 + 1, i5 + 1, i3);
            t = r(i5);
            t2 = r(i4);
            i -= min;
        }
    }

    private final void z(int i, int i2) {
        int t = t(this.m + i2);
        int t2 = t(this.m + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.n;
            i2 = Math.min(size, Math.min(objArr.length - t, objArr.length - t2));
            Object[] objArr2 = this.n;
            int i3 = t + i2;
            i8.j(objArr2, objArr2, t2, t, i3);
            t = t(i3);
            t2 = t(t2 + i2);
        }
    }

    @Override // defpackage.p
    public int a() {
        return this.o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        k61.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        w();
        m(size() + collection.size());
        h(t(this.m + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        w();
        m(size() + 1);
        int k = k(this.m);
        this.m = k;
        this.n[k] = obj;
        this.o = size() + 1;
    }

    public final void addLast(Object obj) {
        w();
        m(size() + 1);
        this.n[t(this.m + size())] = obj;
        this.o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            w();
            s(this.m, t(this.m + size()));
        }
        this.m = 0;
        this.o = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.p
    public Object f(int i) {
        l.Companion.b(i, size());
        if (i == l20.l(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        w();
        int t = t(this.m + i);
        Object obj = this.n[t];
        if (i < (size() >> 1)) {
            int i2 = this.m;
            if (t >= i2) {
                Object[] objArr = this.n;
                i8.j(objArr, objArr, i2 + 1, i2, t);
            } else {
                Object[] objArr2 = this.n;
                i8.j(objArr2, objArr2, 1, 0, t);
                Object[] objArr3 = this.n;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.m;
                i8.j(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.n;
            int i4 = this.m;
            objArr4[i4] = null;
            this.m = o(i4);
        } else {
            int t2 = t(this.m + l20.l(this));
            if (t <= t2) {
                Object[] objArr5 = this.n;
                i8.j(objArr5, objArr5, t, t + 1, t2 + 1);
            } else {
                Object[] objArr6 = this.n;
                i8.j(objArr6, objArr6, t, t + 1, objArr6.length);
                Object[] objArr7 = this.n;
                objArr7[objArr7.length - 1] = objArr7[0];
                i8.j(objArr7, objArr7, 0, 1, t2 + 1);
            }
            this.n[t2] = null;
        }
        this.o = size() - 1;
        return obj;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.n[this.m];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        l.Companion.b(i, size());
        return this.n[t(this.m + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int t = t(this.m + size());
        int i2 = this.m;
        if (i2 < t) {
            while (i2 < t) {
                if (k61.a(obj, this.n[i2])) {
                    i = this.m;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < t) {
            return -1;
        }
        int length = this.n.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < t; i3++) {
                    if (k61.a(obj, this.n[i3])) {
                        i2 = i3 + this.n.length;
                        i = this.m;
                    }
                }
                return -1;
            }
            if (k61.a(obj, this.n[i2])) {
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
        return this.n[t(this.m + l20.l(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int P;
        int i;
        int t = t(this.m + size());
        int i2 = this.m;
        if (i2 < t) {
            P = t - 1;
            if (i2 <= P) {
                while (!k61.a(obj, this.n[P])) {
                    if (P != i2) {
                        P--;
                    }
                }
                i = this.m;
                return P - i;
            }
            return -1;
        }
        if (i2 > t) {
            int i3 = t - 1;
            while (true) {
                if (-1 >= i3) {
                    P = k8.P(this.n);
                    int i4 = this.m;
                    if (i4 <= P) {
                        while (!k61.a(obj, this.n[P])) {
                            if (P != i4) {
                                P--;
                            }
                        }
                        i = this.m;
                    }
                } else {
                    if (k61.a(obj, this.n[i3])) {
                        P = i3 + this.n.length;
                        i = this.m;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    public final Object n() {
        if (isEmpty()) {
            return null;
        }
        return this.n[this.m];
    }

    public final Object p() {
        if (isEmpty()) {
            return null;
        }
        return this.n[t(this.m + l20.l(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        f(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int t;
        k61.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.n.length != 0) {
            int t2 = t(this.m + size());
            int i = this.m;
            if (i < t2) {
                t = i;
                while (i < t2) {
                    Object obj = this.n[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.n[t] = obj;
                        t++;
                    }
                    i++;
                }
                i8.r(this.n, null, t, t2);
            } else {
                int length = this.n.length;
                boolean z2 = false;
                int i2 = i;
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
                t = t(i2);
                for (int i3 = 0; i3 < t2; i3++) {
                    Object[] objArr2 = this.n;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.n[t] = obj3;
                        t = o(t);
                    }
                }
                z = z2;
            }
            if (z) {
                w();
                this.o = r(t - this.m);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        w();
        Object[] objArr = this.n;
        int i = this.m;
        Object obj = objArr[i];
        objArr[i] = null;
        this.m = o(i);
        this.o = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        w();
        int t = t(this.m + l20.l(this));
        Object[] objArr = this.n;
        Object obj = objArr[t];
        objArr[t] = null;
        this.o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        l.Companion.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            f(i);
            return;
        }
        w();
        if (i < size() - i2) {
            y(i, i2);
            int t = t(this.m + i3);
            s(this.m, t);
            this.m = t;
        } else {
            z(i, i2);
            int t2 = t(this.m + size());
            s(r(t2 - i3), t2);
        }
        this.o = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int t;
        k61.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.n.length != 0) {
            int t2 = t(this.m + size());
            int i = this.m;
            if (i < t2) {
                t = i;
                while (i < t2) {
                    Object obj = this.n[i];
                    if (collection.contains(obj)) {
                        this.n[t] = obj;
                        t++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                i8.r(this.n, null, t, t2);
            } else {
                int length = this.n.length;
                boolean z2 = false;
                int i2 = i;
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
                t = t(i2);
                for (int i3 = 0; i3 < t2; i3++) {
                    Object[] objArr2 = this.n;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.n[t] = obj3;
                        t = o(t);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                w();
                this.o = r(t - this.m);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        l.Companion.b(i, size());
        int t = t(this.m + i);
        Object[] objArr = this.n;
        Object obj2 = objArr[t];
        objArr[t] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        k61.e(objArr, "array");
        if (objArr.length < size()) {
            objArr = g8.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int t = t(this.m + size());
        int i = this.m;
        if (i < t) {
            i8.n(this.n, objArr2, 0, i, t, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.n;
            i8.j(objArr3, objArr2, 0, this.m, objArr3.length);
            Object[] objArr4 = this.n;
            i8.j(objArr4, objArr2, objArr4.length - this.m, 0, t);
        }
        return k20.e(size(), objArr2);
    }

    public final Object x() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        l.Companion.c(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        w();
        m(size() + 1);
        int t = t(this.m + i);
        if (i < ((size() + 1) >> 1)) {
            int k = k(t);
            int k2 = k(this.m);
            int i2 = this.m;
            if (k >= i2) {
                Object[] objArr = this.n;
                objArr[k2] = objArr[i2];
                i8.j(objArr, objArr, i2, i2 + 1, k + 1);
            } else {
                Object[] objArr2 = this.n;
                i8.j(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.n;
                objArr3[objArr3.length - 1] = objArr3[0];
                i8.j(objArr3, objArr3, 0, 1, k + 1);
            }
            this.n[k] = obj;
            this.m = k2;
        } else {
            int t2 = t(this.m + size());
            if (t < t2) {
                Object[] objArr4 = this.n;
                i8.j(objArr4, objArr4, t + 1, t, t2);
            } else {
                Object[] objArr5 = this.n;
                i8.j(objArr5, objArr5, 1, 0, t2);
                Object[] objArr6 = this.n;
                objArr6[0] = objArr6[objArr6.length - 1];
                i8.j(objArr6, objArr6, t + 1, t, objArr6.length - 1);
            }
            this.n[t] = obj;
        }
        this.o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        k61.e(collection, "elements");
        l.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        w();
        m(size() + collection.size());
        int t = t(this.m + size());
        int t2 = t(this.m + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.m;
            int i3 = i2 - size;
            if (t2 < i2) {
                Object[] objArr = this.n;
                i8.j(objArr, objArr, i3, i2, objArr.length);
                if (size >= t2) {
                    Object[] objArr2 = this.n;
                    i8.j(objArr2, objArr2, objArr2.length - size, 0, t2);
                } else {
                    Object[] objArr3 = this.n;
                    i8.j(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.n;
                    i8.j(objArr4, objArr4, 0, size, t2);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.n;
                i8.j(objArr5, objArr5, i3, i2, t2);
            } else {
                Object[] objArr6 = this.n;
                i3 += objArr6.length;
                int i4 = t2 - i2;
                int length = objArr6.length - i3;
                if (length >= i4) {
                    i8.j(objArr6, objArr6, i3, i2, t2);
                } else {
                    i8.j(objArr6, objArr6, i3, i2, i2 + length);
                    Object[] objArr7 = this.n;
                    i8.j(objArr7, objArr7, 0, this.m + length, t2);
                }
            }
            this.m = i3;
            h(r(t2 - size), collection);
        } else {
            int i5 = t2 + size;
            if (t2 < t) {
                int i6 = size + t;
                Object[] objArr8 = this.n;
                if (i6 <= objArr8.length) {
                    i8.j(objArr8, objArr8, i5, t2, t);
                } else if (i5 >= objArr8.length) {
                    i8.j(objArr8, objArr8, i5 - objArr8.length, t2, t);
                } else {
                    int length2 = t - (i6 - objArr8.length);
                    i8.j(objArr8, objArr8, 0, length2, t);
                    Object[] objArr9 = this.n;
                    i8.j(objArr9, objArr9, i5, t2, length2);
                }
            } else {
                Object[] objArr10 = this.n;
                i8.j(objArr10, objArr10, size, 0, t);
                Object[] objArr11 = this.n;
                if (i5 >= objArr11.length) {
                    i8.j(objArr11, objArr11, i5 - objArr11.length, t2, objArr11.length);
                } else {
                    i8.j(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.n;
                    i8.j(objArr12, objArr12, i5, t2, objArr12.length - size);
                }
            }
            h(t2, collection);
        }
        return true;
    }

    public v7() {
        this.n = q;
    }

    public v7(Collection collection) {
        k61.e(collection, "elements");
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
