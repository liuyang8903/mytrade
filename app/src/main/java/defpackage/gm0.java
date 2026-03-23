package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gm0 implements vb2 {
    private final vb2 a;
    private final boolean b;
    private final lr0 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private final Iterator m;
        private int n = -1;
        private Object o;

        a() {
            this.m = gm0.this.a.iterator();
        }

        private final void b() {
            while (this.m.hasNext()) {
                Object next = this.m.next();
                if (((Boolean) gm0.this.c.g(next)).booleanValue() == gm0.this.b) {
                    this.o = next;
                    this.n = 1;
                    return;
                }
            }
            this.n = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n == -1) {
                b();
            }
            return this.n == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.n == -1) {
                b();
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

    public gm0(vb2 vb2Var, boolean z, lr0 lr0Var) {
        v11.e(vb2Var, "sequence");
        v11.e(lr0Var, "predicate");
        this.a = vb2Var;
        this.b = z;
        this.c = lr0Var;
    }

    @Override // defpackage.vb2
    public Iterator iterator() {
        return new a();
    }
}
