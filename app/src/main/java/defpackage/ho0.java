package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class ho0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        /* synthetic */ Object q;
        int r;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.q = obj;
            this.r |= Integer.MIN_VALUE;
            return ho0.c(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ bs0 n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends p70 {
            /* synthetic */ Object p;
            int q;
            Object s;
            Object t;

            public a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.p = obj;
                this.q |= Integer.MIN_VALUE;
                return b.this.b(null, this);
            }
        }

        public b(vn0 vn0Var, bs0 bs0Var) {
            this.m = vn0Var;
            this.n = bs0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
        @Override // defpackage.vn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.wn0 r9, defpackage.n70 r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof ho0.b.a
                if (r0 == 0) goto L13
                r0 = r10
                ho0$b$a r0 = (ho0.b.a) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                ho0$b$a r0 = new ho0$b$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.q
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L55
                if (r2 == r5) goto L47
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r9 = r0.s
                s72 r9 = (defpackage.s72) r9
                defpackage.g52.b(r10)     // Catch: java.lang.Throwable -> L34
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
                java.lang.Object r9 = r0.s
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                defpackage.g52.b(r10)
                goto Lad
            L47:
                java.lang.Object r9 = r0.t
                wn0 r9 = (defpackage.wn0) r9
                java.lang.Object r2 = r0.s
                ho0$b r2 = (ho0.b) r2
                defpackage.g52.b(r10)     // Catch: java.lang.Throwable -> L53
                goto L68
            L53:
                r9 = move-exception
                goto L99
            L55:
                defpackage.g52.b(r10)
                vn0 r10 = r8.m     // Catch: java.lang.Throwable -> L97
                r0.s = r8     // Catch: java.lang.Throwable -> L97
                r0.t = r9     // Catch: java.lang.Throwable -> L97
                r0.q = r5     // Catch: java.lang.Throwable -> L97
                java.lang.Object r10 = r10.b(r9, r0)     // Catch: java.lang.Throwable -> L97
                if (r10 != r1) goto L67
                goto Lac
            L67:
                r2 = r8
            L68:
                s72 r10 = new s72
                z70 r4 = r0.e()
                r10.<init>(r9, r4)
                bs0 r9 = r2.n     // Catch: java.lang.Throwable -> L8f
                r0.s = r10     // Catch: java.lang.Throwable -> L8f
                r0.t = r6     // Catch: java.lang.Throwable -> L8f
                r0.q = r3     // Catch: java.lang.Throwable -> L8f
                r2 = 6
                defpackage.u01.c(r2)     // Catch: java.lang.Throwable -> L8f
                java.lang.Object r9 = r9.f(r10, r6, r0)     // Catch: java.lang.Throwable -> L8f
                r0 = 7
                defpackage.u01.c(r0)     // Catch: java.lang.Throwable -> L8f
                if (r9 != r1) goto L88
                goto Lac
            L88:
                r9 = r10
            L89:
                r9.y()
                qu2 r9 = defpackage.qu2.a
                return r9
            L8f:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L93:
                r9.y()
                throw r10
            L97:
                r9 = move-exception
                r2 = r8
            L99:
                mp2 r10 = new mp2
                r10.<init>(r9)
                bs0 r2 = r2.n
                r0.s = r9
                r0.t = r6
                r0.q = r4
                java.lang.Object r10 = defpackage.ho0.a(r10, r2, r9, r0)
                if (r10 != r1) goto Lad
            Lac:
                return r1
            Lad:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ho0.b.b(wn0, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements vn0 {
        final /* synthetic */ zr0 m;
        final /* synthetic */ vn0 n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends p70 {
            /* synthetic */ Object p;
            int q;
            Object s;
            Object t;
            Object u;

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

        public c(zr0 zr0Var, vn0 vn0Var) {
            this.m = zr0Var;
            this.n = vn0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
        
            if (r7.b(r2, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // defpackage.vn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.wn0 r7, defpackage.n70 r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof ho0.c.a
                if (r0 == 0) goto L13
                r0 = r8
                ho0$c$a r0 = (ho0.c.a) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                ho0$c$a r0 = new ho0$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.q
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                defpackage.g52.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.u
                s72 r7 = (defpackage.s72) r7
                java.lang.Object r2 = r0.t
                wn0 r2 = (defpackage.wn0) r2
                java.lang.Object r4 = r0.s
                ho0$c r4 = (ho0.c) r4
                defpackage.g52.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                defpackage.g52.b(r8)
                s72 r8 = new s72
                z70 r2 = r0.e()
                r8.<init>(r7, r2)
                zr0 r2 = r6.m     // Catch: java.lang.Throwable -> L86
                r0.s = r6     // Catch: java.lang.Throwable -> L86
                r0.t = r7     // Catch: java.lang.Throwable -> L86
                r0.u = r8     // Catch: java.lang.Throwable -> L86
                r0.q = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                defpackage.u01.c(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.r(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                defpackage.u01.c(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.y()
                vn0 r7 = r4.n
                r8 = 0
                r0.s = r8
                r0.t = r8
                r0.u = r8
                r0.q = r3
                java.lang.Object r7 = r7.b(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                qu2 r7 = defpackage.qu2.a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.y()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ho0.c.b(wn0, n70):java.lang.Object");
        }
    }

    public static final void b(wn0 wn0Var) {
        if (wn0Var instanceof mp2) {
            throw ((mp2) wn0Var).m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.wn0 r4, defpackage.bs0 r5, java.lang.Throwable r6, defpackage.n70 r7) {
        /*
            boolean r0 = r7 instanceof ho0.a
            if (r0 == 0) goto L13
            r0 = r7
            ho0$a r0 = (ho0.a) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            ho0$a r0 = new ho0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.q
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.r
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.p
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L2e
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
            defpackage.g52.b(r7)
            r0.p = r6     // Catch: java.lang.Throwable -> L2e
            r0.r = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r5.f(r4, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            qu2 r4 = defpackage.qu2.a
            return r4
        L49:
            if (r6 == 0) goto L50
            if (r6 == r4) goto L50
            defpackage.ak0.a(r4, r6)
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho0.c(wn0, bs0, java.lang.Throwable, n70):java.lang.Object");
    }

    public static final vn0 d(vn0 vn0Var, bs0 bs0Var) {
        return new b(vn0Var, bs0Var);
    }

    public static final vn0 e(vn0 vn0Var, zr0 zr0Var) {
        return new c(zr0Var, vn0Var);
    }
}
