package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class jo0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ int n;

        public a(vn0 vn0Var, int i) {
            this.m = vn0Var;
            this.n = i;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new b(new o32(), this.n, wn0Var), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b implements wn0 {
        final /* synthetic */ o32 m;
        final /* synthetic */ int n;
        final /* synthetic */ wn0 o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends p70 {
            /* synthetic */ Object p;
            int r;

            a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        b(o32 o32Var, int i, wn0 wn0Var) {
            this.m = o32Var;
            this.n = i;
            this.o = wn0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.wn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r6, defpackage.n70 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof jo0.b.a
                if (r0 == 0) goto L13
                r0 = r7
                jo0$b$a r0 = (jo0.b.a) r0
                int r1 = r0.r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.r = r1
                goto L18
            L13:
                jo0$b$a r0 = new jo0$b$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.r
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.g52.b(r7)
                goto L47
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                defpackage.g52.b(r7)
                o32 r7 = r5.m
                int r2 = r7.m
                int r4 = r5.n
                if (r2 < r4) goto L4a
                wn0 r7 = r5.o
                r0.r = r3
                java.lang.Object r6 = r7.a(r6, r0)
                if (r6 != r1) goto L47
                return r1
            L47:
                qu2 r6 = defpackage.qu2.a
                return r6
            L4a:
                int r2 = r2 + r3
                r7.m = r2
                qu2 r6 = defpackage.qu2.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: jo0.b.a(java.lang.Object, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ zr0 n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends p70 {
            /* synthetic */ Object p;
            int q;
            Object s;

            public a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.p = obj;
                this.q |= Integer.MIN_VALUE;
                return c.this.b(null, this);
            }
        }

        public c(vn0 vn0Var, zr0 zr0Var) {
            this.m = vn0Var;
            this.n = zr0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.vn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.wn0 r6, defpackage.n70 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof jo0.c.a
                if (r0 == 0) goto L13
                r0 = r7
                jo0$c$a r0 = (jo0.c.a) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                jo0$c$a r0 = new jo0$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.q
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.s
                jo0$d r6 = (jo0.d) r6
                defpackage.g52.b(r7)     // Catch: defpackage.a -> L2d
                goto L53
            L2d:
                r7 = move-exception
                goto L50
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                defpackage.g52.b(r7)
                vn0 r7 = r5.m
                jo0$d r2 = new jo0$d
                zr0 r4 = r5.n
                r2.<init>(r4, r6)
                r0.s = r2     // Catch: defpackage.a -> L4e
                r0.q = r3     // Catch: defpackage.a -> L4e
                java.lang.Object r6 = r7.b(r2, r0)     // Catch: defpackage.a -> L4e
                if (r6 != r1) goto L53
                return r1
            L4e:
                r7 = move-exception
                r6 = r2
            L50:
                defpackage.zn0.a(r7, r6)
            L53:
                qu2 r6 = defpackage.qu2.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: jo0.c.b(wn0, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements wn0 {
        final /* synthetic */ zr0 m;
        final /* synthetic */ wn0 n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends p70 {
            Object p;
            /* synthetic */ Object q;
            int r;
            Object t;

            public a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.q = obj;
                this.r |= Integer.MIN_VALUE;
                return d.this.a(null, this);
            }
        }

        public d(zr0 zr0Var, wn0 wn0Var) {
            this.m = zr0Var;
            this.n = wn0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.a(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // defpackage.wn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(java.lang.Object r8, defpackage.n70 r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof jo0.d.a
                if (r0 == 0) goto L13
                r0 = r9
                jo0$d$a r0 = (jo0.d.a) r0
                int r1 = r0.r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.r = r1
                goto L18
            L13:
                jo0$d$a r0 = new jo0$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.q
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.p
                jo0$d r8 = (jo0.d) r8
                defpackage.g52.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.t
                java.lang.Object r2 = r0.p
                jo0$d r2 = (jo0.d) r2
                defpackage.g52.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                defpackage.g52.b(r9)
                zr0 r9 = r7.m
                r0.p = r7
                r0.t = r8
                r0.r = r4
                r2 = 6
                defpackage.u01.c(r2)
                java.lang.Object r9 = r9.r(r8, r0)
                r2 = 7
                defpackage.u01.c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                wn0 r2 = r8.n
                r0.p = r8
                r5 = 0
                r0.t = r5
                r0.r = r3
                java.lang.Object r9 = r2.a(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                qu2 r8 = defpackage.qu2.a
                return r8
            L81:
                a r9 = new a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: jo0.d.a(java.lang.Object, n70):java.lang.Object");
        }
    }

    public static final vn0 a(vn0 vn0Var, int i) {
        if (i >= 0) {
            return new a(vn0Var, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    public static final vn0 b(vn0 vn0Var, zr0 zr0Var) {
        return new c(vn0Var, zr0Var);
    }
}
