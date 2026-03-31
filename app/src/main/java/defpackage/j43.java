package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j43 implements um2 {
    private final um2 a;
    private final nv0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private final Iterator m;

        a() {
            this.m = j43.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return j43.this.b.invoke(this.m.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j43(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "sequence");
        k61.e(nv0Var, "transformer");
        this.a = um2Var;
        this.b = nv0Var;
    }

    @Override // defpackage.um2
    public Iterator iterator() {
        return new a();
    }
}
