package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jc2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private int m;
        final /* synthetic */ fc2 n;

        a(fc2 fc2Var) {
            this.n = fc2Var;
            this.m = fc2Var.d();
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public fc2 next() {
            fc2 fc2Var = this.n;
            int d = fc2Var.d();
            int i = this.m;
            this.m = i - 1;
            return fc2Var.f(d - i);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements Iterator, f41 {
        private int m;
        final /* synthetic */ fc2 n;

        b(fc2 fc2Var) {
            this.n = fc2Var;
            this.m = fc2Var.d();
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            fc2 fc2Var = this.n;
            int d = fc2Var.d();
            int i = this.m;
            this.m = i - 1;
            return fc2Var.e(d - i);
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements Iterable, f41 {
        final /* synthetic */ fc2 m;

        public c(fc2 fc2Var) {
            this.m = fc2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements Iterable, f41 {
        final /* synthetic */ fc2 m;

        public d(fc2 fc2Var) {
            this.m = fc2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.m);
        }
    }

    public static final Iterable a(fc2 fc2Var) {
        v11.e(fc2Var, "<this>");
        return new c(fc2Var);
    }

    public static final Iterable b(fc2 fc2Var) {
        v11.e(fc2Var, "<this>");
        return new d(fc2Var);
    }
}
