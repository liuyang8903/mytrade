package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class es2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends z51 {
        private int m;
        final /* synthetic */ cs2 n;

        a(cs2 cs2Var) {
            this.n = cs2Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m < this.n.s();
        }

        @Override // defpackage.z51
        public int nextInt() {
            cs2 cs2Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return cs2Var.o(i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Iterator, b91 {
        private int m;
        final /* synthetic */ cs2 n;

        b(cs2 cs2Var) {
            this.n = cs2Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m < this.n.s();
        }

        @Override // java.util.Iterator
        public Object next() {
            cs2 cs2Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return cs2Var.t(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final z51 a(cs2 cs2Var) {
        k61.e(cs2Var, "<this>");
        return new a(cs2Var);
    }

    public static final Iterator b(cs2 cs2Var) {
        k61.e(cs2Var, "<this>");
        return new b(cs2Var);
    }
}
