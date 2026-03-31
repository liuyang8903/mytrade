package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class bs0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        /* synthetic */ Object n;
        int o;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.o |= Integer.MIN_VALUE;
            return bs0.c(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ dw0 n;

        public static final class a extends u80 {
            /* synthetic */ Object m;
            int n;
            Object p;
            Object q;

            public a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.n |= Integer.MIN_VALUE;
                return b.this.b(null, this);
            }
        }

        public b(nr0 nr0Var, dw0 dw0Var) {
            this.m = nr0Var;
            this.n = dw0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
        @Override // defpackage.nr0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.or0 r9, defpackage.s80 r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof bs0.b.a
                if (r0 == 0) goto L13
                r0 = r10
                bs0$b$a r0 = (bs0.b.a) r0
                int r1 = r0.n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.n = r1
                goto L18
            L13:
                bs0$b$a r0 = new bs0$b$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.n
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L55
                if (r2 == r5) goto L47
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r9 = r0.p
                hi2 r9 = (defpackage.hi2) r9
                defpackage.bf2.b(r10)     // Catch: java.lang.Throwable -> L34
                goto L89
            L34:
                r10 = move-exception
                goto L93
            L36:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.Object r9 = r0.p
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                defpackage.bf2.b(r10)
                goto Lad
            L47:
                java.lang.Object r9 = r0.q
                or0 r9 = (defpackage.or0) r9
                java.lang.Object r2 = r0.p
                bs0$b r2 = (bs0.b) r2
                defpackage.bf2.b(r10)     // Catch: java.lang.Throwable -> L53
                goto L68
            L53:
                r9 = move-exception
                goto L99
            L55:
                defpackage.bf2.b(r10)
                nr0 r10 = r8.m     // Catch: java.lang.Throwable -> L97
                r0.p = r8     // Catch: java.lang.Throwable -> L97
                r0.q = r9     // Catch: java.lang.Throwable -> L97
                r0.n = r5     // Catch: java.lang.Throwable -> L97
                java.lang.Object r10 = r10.b(r9, r0)     // Catch: java.lang.Throwable -> L97
                if (r10 != r1) goto L67
                goto Lac
            L67:
                r2 = r8
            L68:
                hi2 r10 = new hi2
                f90 r4 = r0.getContext()
                r10.<init>(r9, r4)
                dw0 r9 = r2.n     // Catch: java.lang.Throwable -> L8f
                r0.p = r10     // Catch: java.lang.Throwable -> L8f
                r0.q = r6     // Catch: java.lang.Throwable -> L8f
                r0.n = r3     // Catch: java.lang.Throwable -> L8f
                r2 = 6
                defpackage.f51.c(r2)     // Catch: java.lang.Throwable -> L8f
                java.lang.Object r9 = r9.b(r10, r6, r0)     // Catch: java.lang.Throwable -> L8f
                r0 = 7
                defpackage.f51.c(r0)     // Catch: java.lang.Throwable -> L8f
                if (r9 != r1) goto L88
                goto Lac
            L88:
                r9 = r10
            L89:
                r9.releaseIntercepted()
                b83 r9 = defpackage.b83.a
                return r9
            L8f:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L93:
                r9.releaseIntercepted()
                throw r10
            L97:
                r9 = move-exception
                r2 = r8
            L99:
                v13 r10 = new v13
                r10.<init>(r9)
                dw0 r2 = r2.n
                r0.p = r9
                r0.q = r6
                r0.n = r4
                java.lang.Object r10 = defpackage.bs0.a(r10, r2, r9, r0)
                if (r10 != r1) goto Lad
            Lac:
                return r1
            Lad:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: bs0.b.b(or0, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements nr0 {
        final /* synthetic */ bw0 m;
        final /* synthetic */ nr0 n;

        public static final class a extends u80 {
            /* synthetic */ Object m;
            int n;
            Object p;
            Object q;
            Object r;

            public a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.n |= Integer.MIN_VALUE;
                return c.this.b(null, this);
            }
        }

        public c(bw0 bw0Var, nr0 nr0Var) {
            this.m = bw0Var;
            this.n = nr0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
        
            if (r7.b(r2, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // defpackage.nr0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.or0 r7, defpackage.s80 r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof bs0.c.a
                if (r0 == 0) goto L13
                r0 = r8
                bs0$c$a r0 = (bs0.c.a) r0
                int r1 = r0.n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.n = r1
                goto L18
            L13:
                bs0$c$a r0 = new bs0$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.n
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                defpackage.bf2.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.r
                hi2 r7 = (defpackage.hi2) r7
                java.lang.Object r2 = r0.q
                or0 r2 = (defpackage.or0) r2
                java.lang.Object r4 = r0.p
                bs0$c r4 = (bs0.c) r4
                defpackage.bf2.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                defpackage.bf2.b(r8)
                hi2 r8 = new hi2
                f90 r2 = r0.getContext()
                r8.<init>(r7, r2)
                bw0 r2 = r6.m     // Catch: java.lang.Throwable -> L86
                r0.p = r6     // Catch: java.lang.Throwable -> L86
                r0.q = r7     // Catch: java.lang.Throwable -> L86
                r0.r = r8     // Catch: java.lang.Throwable -> L86
                r0.n = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                defpackage.f51.c(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                defpackage.f51.c(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                nr0 r7 = r4.n
                r8 = 0
                r0.p = r8
                r0.q = r8
                r0.r = r8
                r0.n = r3
                java.lang.Object r7 = r7.b(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                b83 r7 = defpackage.b83.a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: bs0.c.b(or0, s80):java.lang.Object");
        }
    }

    public static final void b(or0 or0Var) {
        if (or0Var instanceof v13) {
            throw ((v13) or0Var).m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.or0 r4, defpackage.dw0 r5, java.lang.Throwable r6, defpackage.s80 r7) {
        /*
            boolean r0 = r7 instanceof bs0.a
            if (r0 == 0) goto L13
            r0 = r7
            bs0$a r0 = (bs0.a) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            bs0$a r0 = new bs0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.m
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            defpackage.bf2.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L46
        L2e:
            r4 = move-exception
            goto L49
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            defpackage.bf2.b(r7)
            r0.m = r6     // Catch: java.lang.Throwable -> L2e
            r0.o = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r5.b(r4, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            b83 r4 = defpackage.b83.a
            return r4
        L49:
            if (r6 == 0) goto L50
            if (r6 == r4) goto L50
            defpackage.nm0.a(r4, r6)
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs0.c(or0, dw0, java.lang.Throwable, s80):java.lang.Object");
    }

    public static final nr0 d(nr0 nr0Var, dw0 dw0Var) {
        return new b(nr0Var, dw0Var);
    }

    public static final nr0 e(nr0 nr0Var, bw0 bw0Var) {
        return new c(bw0Var, nr0Var);
    }
}
