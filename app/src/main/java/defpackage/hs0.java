package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class hs0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: hs0$a$a, reason: collision with other inner class name */
        public static final class C0099a implements or0 {
            final /* synthetic */ or0 m;

            /* renamed from: hs0$a$a$a, reason: collision with other inner class name */
            public static final class C0100a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0100a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0099a.this.a(null, this);
                }
            }

            public C0099a(or0 or0Var) {
                this.m = or0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.s80 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof hs0.a.C0099a.C0100a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hs0$a$a$a r0 = (hs0.a.C0099a.C0100a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    hs0$a$a$a r0 = new hs0$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r6)
                    goto L41
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.bf2.b(r6)
                    or0 r6 = r4.m
                    if (r5 == 0) goto L41
                    r0.n = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L41
                    return r1
                L41:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: hs0.a.C0099a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var) {
            this.m = nr0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0099a(or0Var), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ bw0 n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ bw0 n;

            /* renamed from: hs0$b$a$a, reason: collision with other inner class name */
            public static final class C0101a extends u80 {
                /* synthetic */ Object m;
                int n;
                Object p;
                Object q;

                public C0101a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(or0 or0Var, bw0 bw0Var) {
                this.m = or0Var;
                this.n = bw0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                if (r6.a(r2, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r6, defpackage.s80 r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof hs0.b.a.C0101a
                    if (r0 == 0) goto L13
                    r0 = r7
                    hs0$b$a$a r0 = (hs0.b.a.C0101a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    hs0$b$a$a r0 = new hs0$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.bf2.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.q
                    or0 r6 = (defpackage.or0) r6
                    java.lang.Object r2 = r0.p
                    defpackage.bf2.b(r7)
                    goto L5c
                L3e:
                    defpackage.bf2.b(r7)
                    or0 r7 = r5.m
                    bw0 r2 = r5.n
                    r0.p = r6
                    r0.q = r7
                    r0.n = r4
                    r4 = 6
                    defpackage.f51.c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    defpackage.f51.c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.p = r7
                    r0.q = r7
                    r0.n = r3
                    java.lang.Object r6 = r6.a(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    b83 r6 = defpackage.b83.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: hs0.b.a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public b(nr0 nr0Var, bw0 bw0Var) {
            this.m = nr0Var;
            this.n = bw0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new a(or0Var, this.n), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements nr0 {
        final /* synthetic */ nr0 m;

        public c(nr0 nr0Var) {
            this.m = nr0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new d(or0Var, new fd2()), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d implements or0 {
        final /* synthetic */ or0 m;
        final /* synthetic */ fd2 n;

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
                return d.this.a(null, this);
            }
        }

        d(or0 or0Var, fd2 fd2Var) {
            this.m = or0Var;
            this.n = fd2Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof hs0.d.a
                if (r0 == 0) goto L13
                r0 = r9
                hs0$d$a r0 = (hs0.d.a) r0
                int r1 = r0.o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.o = r1
                goto L18
            L13:
                hs0$d$a r0 = new hs0$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.o
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.bf2.b(r9)
                goto L4e
            L29:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L31:
                defpackage.bf2.b(r9)
                or0 r9 = r7.m
                v21 r2 = new v21
                fd2 r4 = r7.n
                int r5 = r4.m
                int r6 = r5 + 1
                r4.m = r6
                if (r5 < 0) goto L51
                r2.<init>(r5, r8)
                r0.o = r3
                java.lang.Object r8 = r9.a(r2, r0)
                if (r8 != r1) goto L4e
                return r1
            L4e:
                b83 r8 = defpackage.b83.a
                return r8
            L51:
                java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
                java.lang.String r9 = "Index overflow has happened"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: hs0.d.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    public static final nr0 a(nr0 nr0Var) {
        return new a(nr0Var);
    }

    public static final nr0 b(nr0 nr0Var, bw0 bw0Var) {
        return new b(nr0Var, bw0Var);
    }

    public static final nr0 c(nr0 nr0Var) {
        return new c(nr0Var);
    }
}
