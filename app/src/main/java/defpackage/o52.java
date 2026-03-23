package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class o52 extends l {
    private final List n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements ListIterator, f41 {
        private final ListIterator m;

        a(int i) {
            int J;
            List list = o52.this.n;
            J = r10.J(o52.this, i);
            this.m = list.listIterator(J);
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
            int I;
            I = r10.I(o52.this, this.m.previousIndex());
            return I;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.m.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            int I;
            I = r10.I(o52.this, this.m.nextIndex());
            return I;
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

    public o52(List list) {
        v11.e(list, "delegate");
        this.n = list;
    }

    @Override // defpackage.l, java.util.List
    public Object get(int i) {
        int H;
        List list = this.n;
        H = r10.H(this, i);
        return list.get(H);
    }

    @Override // defpackage.e
    public int h() {
        return this.n.size();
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
