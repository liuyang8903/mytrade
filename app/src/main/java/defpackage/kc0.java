package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class kc0 implements vb2 {
    private final CharSequence a;
    private final int b;
    private final int c;
    private final zr0 d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterator, f41 {
        private int m = -1;
        private int n;
        private int o;
        private t11 p;
        private int q;

        a() {
            int e = z22.e(kc0.this.b, 0, kc0.this.a.length());
            this.n = e;
            this.o = e;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        
            if (r0 < r6.r.c) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void b() {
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
                kc0 r0 = defpackage.kc0.this
                int r0 = defpackage.kc0.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L22
                int r0 = r6.q
                int r0 = r0 + r3
                r6.q = r0
                kc0 r4 = defpackage.kc0.this
                int r4 = defpackage.kc0.c(r4)
                if (r0 >= r4) goto L30
            L22:
                int r0 = r6.o
                kc0 r4 = defpackage.kc0.this
                java.lang.CharSequence r4 = defpackage.kc0.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L46
            L30:
                t11 r0 = new t11
                int r1 = r6.n
                kc0 r4 = defpackage.kc0.this
                java.lang.CharSequence r4 = defpackage.kc0.b(r4)
                int r4 = defpackage.lj2.G(r4)
                r0.<init>(r1, r4)
                r6.p = r0
                r6.o = r2
                goto L9b
            L46:
                kc0 r0 = defpackage.kc0.this
                zr0 r0 = defpackage.kc0.a(r0)
                kc0 r4 = defpackage.kc0.this
                java.lang.CharSequence r4 = defpackage.kc0.b(r4)
                int r5 = r6.o
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.r(r4, r5)
                it1 r0 = (defpackage.it1) r0
                if (r0 != 0) goto L76
                t11 r0 = new t11
                int r1 = r6.n
                kc0 r4 = defpackage.kc0.this
                java.lang.CharSequence r4 = defpackage.kc0.b(r4)
                int r4 = defpackage.lj2.G(r4)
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
                t11 r4 = defpackage.z22.i(r4, r2)
                r6.p = r4
                int r2 = r2 + r0
                r6.n = r2
                if (r0 != 0) goto L98
                r1 = 1
            L98:
                int r2 = r2 + r1
                r6.o = r2
            L9b:
                r6.m = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kc0.a.b():void");
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public t11 next() {
            if (this.m == -1) {
                b();
            }
            if (this.m == 0) {
                throw new NoSuchElementException();
            }
            t11 t11Var = this.p;
            v11.c(t11Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.p = null;
            this.m = -1;
            return t11Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.m == -1) {
                b();
            }
            return this.m == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public kc0(CharSequence charSequence, int i, int i2, zr0 zr0Var) {
        v11.e(charSequence, "input");
        v11.e(zr0Var, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = zr0Var;
    }

    @Override // defpackage.vb2
    public Iterator iterator() {
        return new a();
    }
}
