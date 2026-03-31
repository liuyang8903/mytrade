package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dz2 implements um2 {
    private final um2 a;
    private final nv0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private final Iterator m;
        private int n = -1;
        private Object o;

        a() {
            this.m = dz2.this.a.iterator();
        }

        private final void c() {
            if (this.m.hasNext()) {
                Object next = this.m.next();
                if (((Boolean) dz2.this.b.invoke(next)).booleanValue()) {
                    this.n = 1;
                    this.o = next;
                    return;
                }
            }
            this.n = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n == -1) {
                c();
            }
            return this.n == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.n == -1) {
                c();
            }
            if (this.n == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.o;
            this.o = null;
            this.n = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public dz2(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "sequence");
        k61.e(nv0Var, "predicate");
        this.a = um2Var;
        this.b = nv0Var;
    }

    @Override // defpackage.um2
    public Iterator iterator() {
        return new a();
    }
}
