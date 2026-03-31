package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ge0 implements um2 {
    private final CharSequence a;
    private final int b;
    private final int c;
    private final bw0 d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterator, b91 {
        private int m = -1;
        private int n;
        private int o;
        private e61 p;
        private int q;

        a() {
            int f = jc2.f(ge0.this.b, 0, ge0.this.a.length());
            this.n = f;
            this.o = f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        
            if (r0 < r6.r.c) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void c() {
            /*
                r6 = this;
                int r0 = r6.o
                r1 = 0
                if (r0 >= 0) goto Lb
                r6.m = r1
                r0 = 0
                r6.p = r0
                return
            Lb:
                ge0 r0 = defpackage.ge0.this
                int r0 = defpackage.ge0.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L22
                int r0 = r6.q
                int r0 = r0 + r3
                r6.q = r0
                ge0 r4 = defpackage.ge0.this
                int r4 = defpackage.ge0.c(r4)
                if (r0 >= r4) goto L30
            L22:
                int r0 = r6.o
                ge0 r4 = defpackage.ge0.this
                java.lang.CharSequence r4 = defpackage.ge0.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L46
            L30:
                e61 r0 = new e61
                int r1 = r6.n
                ge0 r4 = defpackage.ge0.this
                java.lang.CharSequence r4 = defpackage.ge0.b(r4)
                int r4 = defpackage.jv2.O(r4)
                r0.<init>(r1, r4)
                r6.p = r0
                r6.o = r2
                goto L9b
            L46:
                ge0 r0 = defpackage.ge0.this
                bw0 r0 = defpackage.ge0.a(r0)
                ge0 r4 = defpackage.ge0.this
                java.lang.CharSequence r4 = defpackage.ge0.b(r4)
                int r5 = r6.o
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                i12 r0 = (defpackage.i12) r0
                if (r0 != 0) goto L76
                e61 r0 = new e61
                int r1 = r6.n
                ge0 r4 = defpackage.ge0.this
                java.lang.CharSequence r4 = defpackage.ge0.b(r4)
                int r4 = defpackage.jv2.O(r4)
                r0.<init>(r1, r4)
                r6.p = r0
                r6.o = r2
                goto L9b
            L76:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.n
                e61 r4 = defpackage.jc2.j(r4, r2)
                r6.p = r4
                int r2 = r2 + r0
                r6.n = r2
                if (r0 != 0) goto L98
                r1 = r3
            L98:
                int r2 = r2 + r1
                r6.o = r2
            L9b:
                r6.m = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ge0.a.c():void");
        }

        @Override // java.util.Iterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public e61 next() {
            if (this.m == -1) {
                c();
            }
            if (this.m == 0) {
                throw new NoSuchElementException();
            }
            e61 e61Var = this.p;
            k61.c(e61Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.p = null;
            this.m = -1;
            return e61Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.m == -1) {
                c();
            }
            return this.m == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ge0(CharSequence charSequence, int i, int i2, bw0 bw0Var) {
        k61.e(charSequence, "input");
        k61.e(bw0Var, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = bw0Var;
    }

    @Override // defpackage.um2
    public Iterator iterator() {
        return new a();
    }
}
