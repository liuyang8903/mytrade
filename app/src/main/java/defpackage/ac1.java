package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ac1 extends p implements List, RandomAccess, Serializable, c91 {
    private static final b p = new b(null);
    private static final ac1 q;
    private Object[] m;
    private int n;
    private boolean o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends p implements List, RandomAccess, Serializable, c91 {
        private Object[] m;
        private final int n;
        private int o;
        private final a p;
        private final ac1 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: ac1$a$a, reason: collision with other inner class name */
        private static final class C0004a implements ListIterator, b91 {
            private final a m;
            private int n;
            private int o;
            private int p;

            public C0004a(a aVar, int i) {
                k61.e(aVar, "list");
                this.m = aVar;
                this.n = i;
                this.o = -1;
                this.p = ((AbstractList) aVar).modCount;
            }

            private final void c() {
                if (((AbstractList) this.m.q).modCount != this.p) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                c();
                a aVar = this.m;
                int i = this.n;
                this.n = i + 1;
                aVar.add(i, obj);
                this.o = -1;
                this.p = ((AbstractList) this.m).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.n < this.m.o;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.n > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                c();
                if (this.n >= this.m.o) {
                    throw new NoSuchElementException();
                }
                int i = this.n;
                this.n = i + 1;
                this.o = i;
                return this.m.m[this.m.n + this.o];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.n;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                c();
                int i = this.n;
                if (i <= 0) {
                    throw new NoSuchElementException();
                }
                int i2 = i - 1;
                this.n = i2;
                this.o = i2;
                return this.m.m[this.m.n + this.o];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.n - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                c();
                int i = this.o;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.m.f(i);
                this.n = this.o;
                this.o = -1;
                this.p = ((AbstractList) this.m).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                c();
                int i = this.o;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.m.set(i, obj);
            }
        }

        public a(Object[] objArr, int i, int i2, a aVar, ac1 ac1Var) {
            k61.e(objArr, "backing");
            k61.e(ac1Var, "root");
            this.m = objArr;
            this.n = i;
            this.o = i2;
            this.p = aVar;
            this.q = ac1Var;
            ((AbstractList) this).modCount = ((AbstractList) ac1Var).modCount;
        }

        private final int B(int i, int i2, Collection collection, boolean z) {
            a aVar = this.p;
            int B = aVar != null ? aVar.B(i, i2, collection, z) : this.q.I(i, i2, collection, z);
            if (B > 0) {
                x();
            }
            this.o -= B;
            return B;
        }

        private final void o(int i, Collection collection, int i2) {
            x();
            a aVar = this.p;
            if (aVar != null) {
                aVar.o(i, collection, i2);
            } else {
                this.q.t(i, collection, i2);
            }
            this.m = this.q.m;
            this.o += i2;
        }

        private final void p(int i, Object obj) {
            x();
            a aVar = this.p;
            if (aVar != null) {
                aVar.p(i, obj);
            } else {
                this.q.w(i, obj);
            }
            this.m = this.q.m;
            this.o++;
        }

        private final void r() {
            if (((AbstractList) this.q).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void s() {
            if (w()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean t(List list) {
            boolean h;
            h = bc1.h(this.m, this.n, this.o, list);
            return h;
        }

        private final boolean w() {
            return this.q.o;
        }

        private final void x() {
            ((AbstractList) this).modCount++;
        }

        private final Object y(int i) {
            x();
            a aVar = this.p;
            this.o--;
            return aVar != null ? aVar.y(i) : this.q.G(i);
        }

        private final void z(int i, int i2) {
            if (i2 > 0) {
                x();
            }
            a aVar = this.p;
            if (aVar != null) {
                aVar.z(i, i2);
            } else {
                this.q.H(i, i2);
            }
            this.o -= i2;
        }

        @Override // defpackage.p
        public int a() {
            r();
            return this.o;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            s();
            r();
            p(this.n + this.o, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            k61.e(collection, "elements");
            s();
            r();
            int size = collection.size();
            o(this.n + this.o, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            s();
            r();
            z(this.n, this.o);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            r();
            if (obj != this) {
                return (obj instanceof List) && t((List) obj);
            }
            return true;
        }

        @Override // defpackage.p
        public Object f(int i) {
            s();
            r();
            l.Companion.b(i, this.o);
            return y(this.n + i);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            r();
            l.Companion.b(i, this.o);
            return this.m[this.n + i];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i;
            r();
            i = bc1.i(this.m, this.n, this.o);
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            r();
            for (int i = 0; i < this.o; i++) {
                if (k61.a(this.m[this.n + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            r();
            return this.o == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            r();
            for (int i = this.o - 1; i >= 0; i--) {
                if (k61.a(this.m[this.n + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            s();
            r();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                f(indexOf);
            }
            return indexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            k61.e(collection, "elements");
            s();
            r();
            return B(this.n, this.o, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            k61.e(collection, "elements");
            s();
            r();
            return B(this.n, this.o, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i, Object obj) {
            s();
            r();
            l.Companion.b(i, this.o);
            Object[] objArr = this.m;
            int i2 = this.n;
            Object obj2 = objArr[i2 + i];
            objArr[i2 + i] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            l.Companion.d(i, i2, this.o);
            return new a(this.m, this.n + i, i2 - i, this, this.q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            k61.e(objArr, "array");
            r();
            int length = objArr.length;
            int i = this.o;
            if (length >= i) {
                Object[] objArr2 = this.m;
                int i2 = this.n;
                f8.j(objArr2, objArr, 0, i2, i + i2);
                return j20.e(this.o, objArr);
            }
            Object[] objArr3 = this.m;
            int i3 = this.n;
            Object[] copyOfRange = Arrays.copyOfRange(objArr3, i3, i + i3, objArr.getClass());
            k61.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String j;
            r();
            j = bc1.j(this.m, this.n, this.o, this);
            return j;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            r();
            l.Companion.c(i, this.o);
            return new C0004a(this, i);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, Object obj) {
            s();
            r();
            l.Companion.c(i, this.o);
            p(this.n + i, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection collection) {
            k61.e(collection, "elements");
            s();
            r();
            l.Companion.c(i, this.o);
            int size = collection.size();
            o(this.n + i, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            r();
            Object[] objArr = this.m;
            int i = this.n;
            return f8.p(objArr, i, this.o + i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements ListIterator, b91 {
        private final ac1 m;
        private int n;
        private int o;
        private int p;

        public c(ac1 ac1Var, int i) {
            k61.e(ac1Var, "list");
            this.m = ac1Var;
            this.n = i;
            this.o = -1;
            this.p = ((AbstractList) ac1Var).modCount;
        }

        private final void c() {
            if (((AbstractList) this.m).modCount != this.p) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            c();
            ac1 ac1Var = this.m;
            int i = this.n;
            this.n = i + 1;
            ac1Var.add(i, obj);
            this.o = -1;
            this.p = ((AbstractList) this.m).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.n < this.m.n;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.n > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            c();
            if (this.n >= this.m.n) {
                throw new NoSuchElementException();
            }
            int i = this.n;
            this.n = i + 1;
            this.o = i;
            return this.m.m[this.o];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.n;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            c();
            int i = this.n;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.n = i2;
            this.o = i2;
            return this.m.m[this.o];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.n - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            c();
            int i = this.o;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.m.f(i);
            this.n = this.o;
            this.o = -1;
            this.p = ((AbstractList) this.m).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            c();
            int i = this.o;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.m.set(i, obj);
        }
    }

    static {
        ac1 ac1Var = new ac1(0);
        ac1Var.o = true;
        q = ac1Var;
    }

    public ac1(int i) {
        this.m = bc1.d(i);
    }

    private final void B(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.m;
        if (i > objArr.length) {
            this.m = bc1.e(this.m, l.Companion.e(objArr.length, i));
        }
    }

    private final void C(int i) {
        B(this.n + i);
    }

    private final void D(int i, int i2) {
        C(i2);
        Object[] objArr = this.m;
        f8.j(objArr, objArr, i + i2, i, this.n);
        this.n += i2;
    }

    private final void F() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G(int i) {
        F();
        Object[] objArr = this.m;
        Object obj = objArr[i];
        f8.j(objArr, objArr, i, i + 1, this.n);
        bc1.f(this.m, this.n - 1);
        this.n--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i, int i2) {
        if (i2 > 0) {
            F();
        }
        Object[] objArr = this.m;
        f8.j(objArr, objArr, i, i + i2, this.n);
        Object[] objArr2 = this.m;
        int i3 = this.n;
        bc1.g(objArr2, i3 - i2, i3);
        this.n -= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int I(int i, int i2, Collection collection, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.m[i5]) == z) {
                Object[] objArr = this.m;
                i3++;
                objArr[i4 + i] = objArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        Object[] objArr2 = this.m;
        f8.j(objArr2, objArr2, i + i4, i2 + i, this.n);
        Object[] objArr3 = this.m;
        int i7 = this.n;
        bc1.g(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            F();
        }
        this.n -= i6;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int i, Collection collection, int i2) {
        F();
        D(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.m[i + i3] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i, Object obj) {
        F();
        D(i, 1);
        this.m[i] = obj;
    }

    private final void y() {
        if (this.o) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean z(List list) {
        boolean h;
        h = bc1.h(this.m, 0, this.n, list);
        return h;
    }

    @Override // defpackage.p
    public int a() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        y();
        w(this.n, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        k61.e(collection, "elements");
        y();
        int size = collection.size();
        t(this.n, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        y();
        H(0, this.n);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && z((List) obj);
        }
        return true;
    }

    @Override // defpackage.p
    public Object f(int i) {
        y();
        l.Companion.b(i, this.n);
        return G(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        l.Companion.b(i, this.n);
        return this.m[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i;
        i = bc1.i(this.m, 0, this.n);
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.n; i++) {
            if (k61.a(this.m[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.n == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.n - 1; i >= 0; i--) {
            if (k61.a(this.m[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        y();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            f(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        k61.e(collection, "elements");
        y();
        return I(0, this.n, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        k61.e(collection, "elements");
        y();
        return I(0, this.n, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        y();
        l.Companion.b(i, this.n);
        Object[] objArr = this.m;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i, int i2) {
        l.Companion.d(i, i2, this.n);
        return new a(this.m, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        k61.e(objArr, "array");
        int length = objArr.length;
        int i = this.n;
        if (length >= i) {
            f8.j(this.m, objArr, 0, 0, i);
            return j20.e(this.n, objArr);
        }
        Object[] copyOfRange = Arrays.copyOfRange(this.m, 0, i, objArr.getClass());
        k61.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String j;
        j = bc1.j(this.m, 0, this.n, this);
        return j;
    }

    public final List x() {
        y();
        this.o = true;
        return this.n > 0 ? this : q;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        l.Companion.c(i, this.n);
        return new c(this, i);
    }

    public /* synthetic */ ac1(int i, int i2, qc0 qc0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        y();
        l.Companion.c(i, this.n);
        w(i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        k61.e(collection, "elements");
        y();
        l.Companion.c(i, this.n);
        int size = collection.size();
        t(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return f8.p(this.m, 0, this.n);
    }
}
