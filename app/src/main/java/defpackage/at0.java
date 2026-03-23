package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class at0 implements vb2 {
    private final jr0 a;
    private final lr0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private Object m;
        private int n = -2;

        a() {
        }

        private final void b() {
            Object g;
            if (this.n == -2) {
                g = at0.this.a.b();
            } else {
                lr0 lr0Var = at0.this.b;
                Object obj = this.m;
                v11.b(obj);
                g = lr0Var.g(obj);
            }
            this.m = g;
            this.n = g == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n < 0) {
                b();
            }
            return this.n == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.n < 0) {
                b();
            }
            if (this.n == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.m;
            v11.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.n = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public at0(jr0 jr0Var, lr0 lr0Var) {
        v11.e(jr0Var, "getInitialValue");
        v11.e(lr0Var, "getNextValue");
        this.a = jr0Var;
        this.b = lr0Var;
    }

    @Override // defpackage.vb2
    public Iterator iterator() {
        return new a();
    }
}
