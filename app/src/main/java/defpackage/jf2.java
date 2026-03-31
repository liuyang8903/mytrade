package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class jf2 extends l {
    private final List m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements ListIterator, b91 {
        private final ListIterator m;

        a(int i) {
            int N;
            List list = jf2.this.m;
            N = r20.N(jf2.this, i);
            this.m = list.listIterator(N);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.m.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.m.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.m.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            int M;
            M = r20.M(jf2.this, this.m.previousIndex());
            return M;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.m.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            int M;
            M = r20.M(jf2.this, this.m.nextIndex());
            return M;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public jf2(List list) {
        k61.e(list, "delegate");
        this.m = list;
    }

    @Override // defpackage.l, java.util.List
    public Object get(int i) {
        int L;
        List list = this.m;
        L = r20.L(this, i);
        return list.get(L);
    }

    @Override // defpackage.e
    public int getSize() {
        return this.m.size();
    }

    @Override // defpackage.l, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.l, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.l, java.util.List
    public ListIterator listIterator(int i) {
        return new a(i);
    }
}
