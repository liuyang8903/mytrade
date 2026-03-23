package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class no0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: no0$a$a, reason: collision with other inner class name */
        public static final class C0163a implements wn0 {
            final /* synthetic */ wn0 m;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: no0$a$a$a, reason: collision with other inner class name */
            public static final class C0164a extends p70 {
                /* synthetic */ Object p;
                int q;

                public C0164a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0163a.this.a(null, this);
                }
            }

            public C0163a(wn0 wn0Var) {
                this.m = wn0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.n70 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof no0.a.C0163a.C0164a
                    if (r0 == 0) goto L13
                    r0 = r6
                    no0$a$a$a r0 = (no0.a.C0163a.C0164a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    no0$a$a$a r0 = new no0$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r6)
                    goto L41
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.g52.b(r6)
                    wn0 r6 = r4.m
                    if (r5 == 0) goto L41
                    r0.q = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L41
                    return r1
                L41:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: no0.a.C0163a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public a(vn0 vn0Var) {
            this.m = vn0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new C0163a(wn0Var), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ zr0 n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a implements wn0 {
            final /* synthetic */ wn0 m;
            final /* synthetic */ zr0 n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: no0$b$a$a, reason: collision with other inner class name */
            public static final class C0165a extends p70 {
                /* synthetic */ Object p;
                int q;
                Object s;
                Object t;

                public C0165a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(wn0 wn0Var, zr0 zr0Var) {
                this.m = wn0Var;
                this.n = zr0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                if (r6.a(r2, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r6, defpackage.n70 r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof no0.b.a.C0165a
                    if (r0 == 0) goto L13
                    r0 = r7
                    no0$b$a$a r0 = (no0.b.a.C0165a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    no0$b$a$a r0 = new no0$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.g52.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.t
                    wn0 r6 = (defpackage.wn0) r6
                    java.lang.Object r2 = r0.s
                    defpackage.g52.b(r7)
                    goto L5c
                L3e:
                    defpackage.g52.b(r7)
                    wn0 r7 = r5.m
                    zr0 r2 = r5.n
                    r0.s = r6
                    r0.t = r7
                    r0.q = r4
                    r4 = 6
                    defpackage.u01.c(r4)
                    java.lang.Object r2 = r2.r(r6, r0)
                    r4 = 7
                    defpackage.u01.c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.s = r7
                    r0.t = r7
                    r0.q = r3
                    java.lang.Object r6 = r6.a(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    qu2 r6 = defpackage.qu2.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: no0.b.a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public b(vn0 vn0Var, zr0 zr0Var) {
            this.m = vn0Var;
            this.n = zr0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new a(wn0Var, this.n), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements vn0 {
        final /* synthetic */ vn0 m;

        public c(vn0 vn0Var) {
            this.m = vn0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new d(wn0Var, new o32()), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d implements wn0 {
        final /* synthetic */ wn0 m;
        final /* synthetic */ o32 n;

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
                return d.this.a(null, this);
            }
        }

        d(wn0 wn0Var, o32 o32Var) {
            this.m = wn0Var;
            this.n = o32Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.wn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r8, defpackage.n70 r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof no0.d.a
                if (r0 == 0) goto L13
                r0 = r9
                no0$d$a r0 = (no0.d.a) r0
                int r1 = r0.r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.r = r1
                goto L18
            L13:
                no0$d$a r0 = new no0$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.r
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.g52.b(r9)
                goto L4e
            L29:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L31:
                defpackage.g52.b(r9)
                wn0 r9 = r7.m
                my0 r2 = new my0
                o32 r4 = r7.n
                int r5 = r4.m
                int r6 = r5 + 1
                r4.m = r6
                if (r5 < 0) goto L51
                r2.<init>(r5, r8)
                r0.r = r3
                java.lang.Object r8 = r9.a(r2, r0)
                if (r8 != r1) goto L4e
                return r1
            L4e:
                qu2 r8 = defpackage.qu2.a
                return r8
            L51:
                java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
                java.lang.String r9 = "Index overflow has happened"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: no0.d.a(java.lang.Object, n70):java.lang.Object");
        }
    }

    public static final vn0 a(vn0 vn0Var) {
        return new a(vn0Var);
    }

    public static final vn0 b(vn0 vn0Var, zr0 zr0Var) {
        return new b(vn0Var, zr0Var);
    }

    public static final vn0 c(vn0 vn0Var) {
        return new c(vn0Var);
    }
}
