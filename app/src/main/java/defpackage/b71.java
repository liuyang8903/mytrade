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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b71 extends o implements List, RandomAccess, Serializable, g41 {
    private static final b p = new b(null);
    private static final b71 q;
    private Object[] m;
    private int n;
    private boolean o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends o implements List, RandomAccess, Serializable, g41 {
        private Object[] m;
        private final int n;
        private int o;
        private final a p;
        private final b71 q;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: b71$a$a, reason: collision with other inner class name */
        private static final class C0064a implements ListIterator, f41 {
            private final a m;
            private int n;
            private int o;
            private int p;

            public C0064a(a aVar, int i) {
                v11.e(aVar, "list");
                this.m = aVar;
                this.n = i;
                this.o = -1;
                this.p = ((AbstractList) aVar).modCount;
            }

            private final void b() {
                if (((AbstractList) this.m.q).modCount != this.p) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                b();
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
                b();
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
                b();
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
                b();
                int i = this.o;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.m.h(i);
                this.n = this.o;
                this.o = -1;
                this.p = ((AbstractList) this.m).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                b();
                int i = this.o;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.m.set(i, obj);
            }
        }

        public a(Object[] objArr, int i, int i2, a aVar, b71 b71Var) {
            v11.e(objArr, "backing");
            v11.e(b71Var, "root");
            this.m = objArr;
            this.n = i;
            this.o = i2;
            this.p = aVar;
            this.q = b71Var;
            ((AbstractList) this).modCount = ((AbstractList) b71Var).modCount;
        }

        private final int A(int i, int i2, Collection collection, boolean z) {
            a aVar = this.p;
            int A = aVar != null ? aVar.A(i, i2, collection, z) : this.q.G(i, i2, collection, z);
            if (A > 0) {
                w();
            }
            this.o -= A;
            return A;
        }

        private final void p(int i, Collection collection, int i2) {
            w();
            a aVar = this.p;
            if (aVar != null) {
                aVar.p(i, collection, i2);
            } else {
                this.q.u(i, collection, i2);
            }
            this.m = this.q.m;
            this.o += i2;
        }

        private final void r(int i, Object obj) {
            w();
            a aVar = this.p;
            if (aVar != null) {
                aVar.r(i, obj);
            } else {
                this.q.v(i, obj);
            }
            this.m = this.q.m;
            this.o++;
        }

        private final void s() {
            if (((AbstractList) this.q).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void t() {
            if (v()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean u(List list) {
            boolean h;
            h = c71.h(this.m, this.n, this.o, list);
            return h;
        }

        private final boolean v() {
            return this.q.o;
        }

        private final void w() {
            ((AbstractList) this).modCount++;
        }

        private final Object y(int i) {
            w();
            a aVar = this.p;
            this.o--;
            return aVar != null ? aVar.y(i) : this.q.E(i);
        }

        private final void z(int i, int i2) {
            if (i2 > 0) {
                w();
            }
            a aVar = this.p;
            if (aVar != null) {
                aVar.z(i, i2);
            } else {
                this.q.F(i, i2);
            }
            this.o -= i2;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            t();
            s();
            r(this.n + this.o, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            v11.e(collection, "elements");
            t();
            s();
            int size = collection.size();
            p(this.n + this.o, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            t();
            s();
            z(this.n, this.o);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            s();
            if (obj != this) {
                return (obj instanceof List) && u((List) obj);
            }
            return true;
        }

        @Override // defpackage.o
        public int f() {
            s();
            return this.o;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            s();
            l.m.a(i, this.o);
            return this.m[this.n + i];
        }

        @Override // defpackage.o
        public Object h(int i) {
            t();
            s();
            l.m.a(i, this.o);
            return y(this.n + i);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i;
            s();
            i = c71.i(this.m, this.n, this.o);
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            s();
            for (int i = 0; i < this.o; i++) {
                if (v11.a(this.m[this.n + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            s();
            return this.o == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            s();
            for (int i = this.o - 1; i >= 0; i--) {
                if (v11.a(this.m[this.n + i], obj)) {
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
            t();
            s();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                h(indexOf);
            }
            return indexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            v11.e(collection, "elements");
            t();
            s();
            return A(this.n, this.o, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            v11.e(collection, "elements");
            t();
            s();
            return A(this.n, this.o, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i, Object obj) {
            t();
            s();
            l.m.a(i, this.o);
            Object[] objArr = this.m;
            int i2 = this.n;
            Object obj2 = objArr[i2 + i];
            objArr[i2 + i] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            l.m.c(i, i2, this.o);
            return new a(this.m, this.n + i, i2 - i, this, this.q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            v11.e(objArr, "array");
            s();
            int length = objArr.length;
            int i = this.o;
            if (length >= i) {
                Object[] objArr2 = this.m;
                int i2 = this.n;
                i8.h(objArr2, objArr, 0, i2, i + i2);
                return j10.e(this.o, objArr);
            }
            Object[] objArr3 = this.m;
            int i3 = this.n;
            Object[] copyOfRange = Arrays.copyOfRange(objArr3, i3, i + i3, objArr.getClass());
            v11.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String j;
            s();
            j = c71.j(this.m, this.n, this.o, this);
            return j;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            s();
            l.m.b(i, this.o);
            return new C0064a(this, i);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, Object obj) {
            t();
            s();
            l.m.b(i, this.o);
            r(this.n + i, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection collection) {
            v11.e(collection, "elements");
            t();
            s();
            l.m.b(i, this.o);
            int size = collection.size();
            p(this.n + i, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            s();
            Object[] objArr = this.m;
            int i = this.n;
            return i8.k(objArr, i, this.o + i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements ListIterator, f41 {
        private final b71 m;
        private int n;
        private int o;
        private int p;

        public c(b71 b71Var, int i) {
            v11.e(b71Var, "list");
            this.m = b71Var;
            this.n = i;
            this.o = -1;
            this.p = ((AbstractList) b71Var).modCount;
        }

        private final void b() {
            if (((AbstractList) this.m).modCount != this.p) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            b();
            b71 b71Var = this.m;
            int i = this.n;
            this.n = i + 1;
            b71Var.add(i, obj);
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
            b();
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
            b();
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
            b();
            int i = this.o;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.m.h(i);
            this.n = this.o;
            this.o = -1;
            this.p = ((AbstractList) this.m).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            b();
            int i = this.o;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.m.set(i, obj);
        }
    }

    static {
        b71 b71Var = new b71(0);
        b71Var.o = true;
        q = b71Var;
    }

    public b71(int i) {
        this.m = c71.d(i);
    }

    private final void A(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.m;
        if (i > objArr.length) {
            this.m = c71.e(this.m, l.m.d(objArr.length, i));
        }
    }

    private final void B(int i) {
        A(this.n + i);
    }

    private final void C(int i, int i2) {
        B(i2);
        Object[] objArr = this.m;
        i8.h(objArr, objArr, i + i2, i, this.n);
        this.n += i2;
    }

    private final void D() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object E(int i) {
        D();
        Object[] objArr = this.m;
        Object obj = objArr[i];
        i8.h(objArr, objArr, i, i + 1, this.n);
        c71.f(this.m, this.n - 1);
        this.n--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(int i, int i2) {
        if (i2 > 0) {
            D();
        }
        Object[] objArr = this.m;
        i8.h(objArr, objArr, i, i + i2, this.n);
        Object[] objArr2 = this.m;
        int i3 = this.n;
        c71.g(objArr2, i3 - i2, i3);
        this.n -= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int G(int i, int i2, Collection collection, boolean z) {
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
        i8.h(objArr2, objArr2, i + i4, i2 + i, this.n);
        Object[] objArr3 = this.m;
        int i7 = this.n;
        c71.g(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            D();
        }
        this.n -= i6;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(int i, Collection collection, int i2) {
        D();
        C(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.m[i + i3] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i, Object obj) {
        D();
        C(i, 1);
        this.m[i] = obj;
    }

    private final void y() {
        if (this.o) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean z(List list) {
        boolean h;
        h = c71.h(this.m, 0, this.n, list);
        return h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        y();
        v(this.n, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        v11.e(collection, "elements");
        y();
        int size = collection.size();
        u(this.n, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        y();
        F(0, this.n);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && z((List) obj);
        }
        return true;
    }

    @Override // defpackage.o
    public int f() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        l.m.a(i, this.n);
        return this.m[i];
    }

    @Override // defpackage.o
    public Object h(int i) {
        y();
        l.m.a(i, this.n);
        return E(i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i;
        i = c71.i(this.m, 0, this.n);
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.n; i++) {
            if (v11.a(this.m[i], obj)) {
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
            if (v11.a(this.m[i], obj)) {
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
            h(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        v11.e(collection, "elements");
        y();
        return G(0, this.n, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        v11.e(collection, "elements");
        y();
        return G(0, this.n, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        y();
        l.m.a(i, this.n);
        Object[] objArr = this.m;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i, int i2) {
        l.m.c(i, i2, this.n);
        return new a(this.m, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        v11.e(objArr, "array");
        int length = objArr.length;
        int i = this.n;
        if (length >= i) {
            i8.h(this.m, objArr, 0, 0, i);
            return j10.e(this.n, objArr);
        }
        Object[] copyOfRange = Arrays.copyOfRange(this.m, 0, i, objArr.getClass());
        v11.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String j;
        j = c71.j(this.m, 0, this.n, this);
        return j;
    }

    public final List w() {
        y();
        this.o = true;
        return this.n > 0 ? this : q;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        l.m.b(i, this.n);
        return new c(this, i);
    }

    public /* synthetic */ b71(int i, int i2, sa0 sa0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        y();
        l.m.b(i, this.n);
        v(i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        v11.e(collection, "elements");
        y();
        l.m.b(i, this.n);
        int size = collection.size();
        u(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return i8.k(this.m, 0, this.n);
    }
}
