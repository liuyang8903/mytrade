package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class wg2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends o11 {
        private int m;
        final /* synthetic */ ug2 n;

        a(ug2 ug2Var) {
            this.n = ug2Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m < this.n.r();
        }

        @Override // defpackage.o11
        public int nextInt() {
            ug2 ug2Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return ug2Var.n(i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements Iterator, f41 {
        private int m;
        final /* synthetic */ ug2 n;

        b(ug2 ug2Var) {
            this.n = ug2Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m < this.n.r();
        }

        @Override // java.util.Iterator
        public Object next() {
            ug2 ug2Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return ug2Var.s(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final o11 a(ug2 ug2Var) {
        v11.e(ug2Var, "<this>");
        return new a(ug2Var);
    }

    public static final Iterator b(ug2 ug2Var) {
        v11.e(ug2Var, "<this>");
        return new b(ug2Var);
    }
}
