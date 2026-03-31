package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class ds0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ int n;

        public a(nr0 nr0Var, int i) {
            this.m = nr0Var;
            this.n = i;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new b(new fd2(), this.n, or0Var), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b implements or0 {
        final /* synthetic */ fd2 m;
        final /* synthetic */ int n;
        final /* synthetic */ or0 o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends u80 {
            /* synthetic */ Object m;
            int o;

            a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.o |= Integer.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        b(fd2 fd2Var, int i, or0 or0Var) {
            this.m = fd2Var;
            this.n = i;
            this.o = or0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r6, defpackage.s80 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof ds0.b.a
                if (r0 == 0) goto L13
                r0 = r7
                ds0$b$a r0 = (ds0.b.a) r0
                int r1 = r0.o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.o = r1
                goto L18
            L13:
                ds0$b$a r0 = new ds0$b$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.o
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.bf2.b(r7)
                goto L47
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                defpackage.bf2.b(r7)
                fd2 r7 = r5.m
                int r2 = r7.m
                int r4 = r5.n
                if (r2 < r4) goto L4a
                or0 r7 = r5.o
                r0.o = r3
                java.lang.Object r6 = r7.a(r6, r0)
                if (r6 != r1) goto L47
                return r1
            L47:
                b83 r6 = defpackage.b83.a
                return r6
            L4a:
                int r2 = r2 + r3
                r7.m = r2
                b83 r6 = defpackage.b83.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ds0.b.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ bw0 n;

        public c(nr0 nr0Var, bw0 bw0Var) {
            this.m = nr0Var;
            this.n = bw0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new d(new ed2(), or0Var, this.n), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d implements or0 {
        final /* synthetic */ ed2 m;
        final /* synthetic */ or0 n;
        final /* synthetic */ bw0 o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends u80 {
            Object m;
            Object n;
            /* synthetic */ Object o;
            int q;

            a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return d.this.a(null, this);
            }
        }

        d(ed2 ed2Var, or0 or0Var, bw0 bw0Var) {
            this.m = ed2Var;
            this.n = or0Var;
            this.o = bw0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r8.a(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
        
            if (r8.a(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r7, defpackage.s80 r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof ds0.d.a
                if (r0 == 0) goto L13
                r0 = r8
                ds0$d$a r0 = (ds0.d.a) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                ds0$d$a r0 = new ds0$d$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.o
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.q
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                defpackage.bf2.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.n
                java.lang.Object r2 = r0.m
                ds0$d r2 = (ds0.d) r2
                defpackage.bf2.b(r8)
                goto L6c
            L41:
                defpackage.bf2.b(r8)
                goto L59
            L45:
                defpackage.bf2.b(r8)
                ed2 r8 = r6.m
                boolean r8 = r8.m
                if (r8 == 0) goto L5c
                or0 r8 = r6.n
                r0.q = r5
                java.lang.Object r7 = r8.a(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                b83 r7 = defpackage.b83.a
                return r7
            L5c:
                bw0 r8 = r6.o
                r0.m = r6
                r0.n = r7
                r0.q = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                ed2 r8 = r2.m
                r8.m = r5
                or0 r8 = r2.n
                r2 = 0
                r0.m = r2
                r0.n = r2
                r0.q = r3
                java.lang.Object r7 = r8.a(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                b83 r7 = defpackage.b83.a
                return r7
            L8b:
                b83 r7 = defpackage.b83.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ds0.d.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ bw0 n;

        public static final class a extends u80 {
            /* synthetic */ Object m;
            int n;
            Object p;

            public a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.n |= Integer.MIN_VALUE;
                return e.this.b(null, this);
            }
        }

        public e(nr0 nr0Var, bw0 bw0Var) {
            this.m = nr0Var;
            this.n = bw0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.nr0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.or0 r6, defpackage.s80 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof ds0.e.a
                if (r0 == 0) goto L13
                r0 = r7
                ds0$e$a r0 = (ds0.e.a) r0
                int r1 = r0.n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.n = r1
                goto L18
            L13:
                ds0$e$a r0 = new ds0$e$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.n
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.p
                ds0$f r6 = (ds0.f) r6
                defpackage.bf2.b(r7)     // Catch: defpackage.a -> L2d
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
                defpackage.bf2.b(r7)
                nr0 r7 = r5.m
                ds0$f r2 = new ds0$f
                bw0 r4 = r5.n
                r2.<init>(r4, r6)
                r0.p = r2     // Catch: defpackage.a -> L4e
                r0.n = r3     // Catch: defpackage.a -> L4e
                java.lang.Object r6 = r7.b(r2, r0)     // Catch: defpackage.a -> L4e
                if (r6 != r1) goto L53
                return r1
            L4e:
                r7 = move-exception
                r6 = r2
            L50:
                defpackage.rr0.a(r7, r6)
            L53:
                b83 r6 = defpackage.b83.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ds0.e.b(or0, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f implements or0 {
        final /* synthetic */ bw0 m;
        final /* synthetic */ or0 n;

        public static final class a extends u80 {
            Object m;
            /* synthetic */ Object n;
            int o;
            Object q;

            public a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.n = obj;
                this.o |= Integer.MIN_VALUE;
                return f.this.a(null, this);
            }
        }

        public f(bw0 bw0Var, or0 or0Var) {
            this.m = bw0Var;
            this.n = or0Var;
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
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof ds0.f.a
                if (r0 == 0) goto L13
                r0 = r9
                ds0$f$a r0 = (ds0.f.a) r0
                int r1 = r0.o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.o = r1
                goto L18
            L13:
                ds0$f$a r0 = new ds0$f$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.n
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.o
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.m
                ds0$f r8 = (ds0.f) r8
                defpackage.bf2.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.q
                java.lang.Object r2 = r0.m
                ds0$f r2 = (ds0.f) r2
                defpackage.bf2.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                defpackage.bf2.b(r9)
                bw0 r9 = r7.m
                r0.m = r7
                r0.q = r8
                r0.o = r4
                r2 = 6
                defpackage.f51.c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                defpackage.f51.c(r2)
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
                or0 r2 = r8.n
                r0.m = r8
                r5 = 0
                r0.q = r5
                r0.o = r3
                java.lang.Object r9 = r2.a(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                b83 r8 = defpackage.b83.a
                return r8
            L81:
                a r9 = new a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ds0.f.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    public static final nr0 a(nr0 nr0Var, int i) {
        if (i >= 0) {
            return new a(nr0Var, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    public static final nr0 b(nr0 nr0Var, bw0 bw0Var) {
        return new c(nr0Var, bw0Var);
    }

    public static final nr0 c(nr0 nr0Var, bw0 bw0Var) {
        return new e(nr0Var, bw0Var);
    }
}
