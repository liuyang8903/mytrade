package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kn2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private int m;
        final /* synthetic */ gn2 n;

        a(gn2 gn2Var) {
            this.n = gn2Var;
            this.m = gn2Var.d();
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public gn2 next() {
            gn2 gn2Var = this.n;
            int d = gn2Var.d();
            int i = this.m;
            this.m = i - 1;
            return gn2Var.f(d - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements Iterator, b91 {
        private int m;
        final /* synthetic */ gn2 n;

        b(gn2 gn2Var) {
            this.n = gn2Var;
            this.m = gn2Var.d();
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            gn2 gn2Var = this.n;
            int d = gn2Var.d();
            int i = this.m;
            this.m = i - 1;
            return gn2Var.e(d - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements Iterable, b91 {
        final /* synthetic */ gn2 m;

        public c(gn2 gn2Var) {
            this.m = gn2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.m);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements Iterable, b91 {
        final /* synthetic */ gn2 m;

        public d(gn2 gn2Var) {
            this.m = gn2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.m);
        }
    }

    public static final Iterable a(gn2 gn2Var) {
        k61.e(gn2Var, "<this>");
        return new c(gn2Var);
    }

    public static final Iterable b(gn2 gn2Var) {
        k61.e(gn2Var, "<this>");
        return new d(gn2Var);
    }
}
