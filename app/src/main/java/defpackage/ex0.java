package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ex0 implements um2 {
    private final lv0 a;
    private final nv0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private Object m;
        private int n = -2;

        a() {
        }

        private final void c() {
            Object invoke;
            if (this.n == -2) {
                invoke = ex0.this.a.invoke();
            } else {
                nv0 nv0Var = ex0.this.b;
                Object obj = this.m;
                k61.b(obj);
                invoke = nv0Var.invoke(obj);
            }
            this.m = invoke;
            this.n = invoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n < 0) {
                c();
            }
            return this.n == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.n < 0) {
                c();
            }
            if (this.n == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.m;
            k61.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.n = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ex0(lv0 lv0Var, nv0 nv0Var) {
        k61.e(lv0Var, "getInitialValue");
        k61.e(nv0Var, "getNextValue");
        this.a = lv0Var;
        this.b = nv0Var;
    }

    @Override // defpackage.um2
    public Iterator iterator() {
        return new a();
    }
}
