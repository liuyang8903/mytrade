package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sr2 implements vb2 {
    private final vb2 a;
    private final lr0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private final Iterator m;

        a() {
            this.m = sr2.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return sr2.this.b.g(this.m.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public sr2(vb2 vb2Var, lr0 lr0Var) {
        v11.e(vb2Var, "sequence");
        v11.e(lr0Var, "transformer");
        this.a = vb2Var;
        this.b = lr0Var;
    }

    @Override // defpackage.vb2
    public Iterator iterator() {
        return new a();
    }
}
