package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class cs0 {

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
            return tr0.f(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b implements or0 {
        final /* synthetic */ or0 m;
        final /* synthetic */ hd2 n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends u80 {
            Object m;
            /* synthetic */ Object n;
            int p;

            a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.n = obj;
                this.p |= Integer.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        b(or0 or0Var, hd2 hd2Var) {
            this.m = or0Var;
            this.n = hd2Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r5, defpackage.s80 r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof cs0.b.a
                if (r0 == 0) goto L13
                r0 = r6
                cs0$b$a r0 = (cs0.b.a) r0
                int r1 = r0.p
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.p = r1
                goto L18
            L13:
                cs0$b$a r0 = new cs0$b$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.n
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.p
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.m
                cs0$b r5 = (cs0.b) r5
                defpackage.bf2.b(r6)     // Catch: java.lang.Throwable -> L2d
                goto L47
            L2d:
                r6 = move-exception
                goto L4c
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                defpackage.bf2.b(r6)
                or0 r6 = r4.m     // Catch: java.lang.Throwable -> L4a
                r0.m = r4     // Catch: java.lang.Throwable -> L4a
                r0.p = r3     // Catch: java.lang.Throwable -> L4a
                java.lang.Object r5 = r6.a(r5, r0)     // Catch: java.lang.Throwable -> L4a
                if (r5 != r1) goto L47
                return r1
            L47:
                b83 r5 = defpackage.b83.a
                return r5
            L4a:
                r6 = move-exception
                r5 = r4
            L4c:
                hd2 r5 = r5.n
                r5.m = r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: cs0.b.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ ew0 n;

        public static final class a extends u80 {
            /* synthetic */ Object m;
            int n;
            Object p;
            Object q;
            Object r;
            long s;
            int t;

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

        public c(nr0 nr0Var, ew0 ew0Var) {
            this.m = nr0Var;
            this.n = ew0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0076 -> B:14:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0097 -> B:11:0x009a). Please report as a decompilation issue!!! */
        @Override // defpackage.nr0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.or0 r12, defpackage.s80 r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof cs0.c.a
                if (r0 == 0) goto L13
                r0 = r13
                cs0$c$a r0 = (cs0.c.a) r0
                int r1 = r0.n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.n = r1
                goto L18
            L13:
                cs0$c$a r0 = new cs0$c$a
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.n
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L52
                if (r2 == r4) goto L42
                if (r2 != r3) goto L3a
                long r5 = r0.s
                java.lang.Object r12 = r0.r
                java.lang.Throwable r12 = (java.lang.Throwable) r12
                java.lang.Object r2 = r0.q
                or0 r2 = (defpackage.or0) r2
                java.lang.Object r7 = r0.p
                cs0$c r7 = (cs0.c) r7
                defpackage.bf2.b(r13)
                goto L9a
            L3a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L42:
                int r12 = r0.t
                long r5 = r0.s
                java.lang.Object r2 = r0.q
                or0 r2 = (defpackage.or0) r2
                java.lang.Object r7 = r0.p
                cs0$c r7 = (cs0.c) r7
                defpackage.bf2.b(r13)
                goto L74
            L52:
                defpackage.bf2.b(r13)
                r5 = 0
                r13 = r11
            L58:
                nr0 r2 = r13.m
                r0.p = r13
                r0.q = r12
                r7 = 0
                r0.r = r7
                r0.s = r5
                r7 = 0
                r0.t = r7
                r0.n = r4
                java.lang.Object r2 = defpackage.tr0.f(r2, r12, r0)
                if (r2 != r1) goto L6f
                goto L96
            L6f:
                r10 = r2
                r2 = r12
                r12 = r7
                r7 = r13
                r13 = r10
            L74:
                java.lang.Throwable r13 = (java.lang.Throwable) r13
                if (r13 == 0) goto La6
                ew0 r12 = r7.n
                java.lang.Long r8 = defpackage.qg.c(r5)
                r0.p = r7
                r0.q = r2
                r0.r = r13
                r0.s = r5
                r0.n = r3
                r9 = 6
                defpackage.f51.c(r9)
                java.lang.Object r12 = r12.h(r2, r13, r8, r0)
                r8 = 7
                defpackage.f51.c(r8)
                if (r12 != r1) goto L97
            L96:
                return r1
            L97:
                r10 = r13
                r13 = r12
                r12 = r10
            L9a:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto La8
                r12 = 1
                long r5 = r5 + r12
                r12 = r4
            La6:
                r13 = r7
                goto La9
            La8:
                throw r12
            La9:
                if (r12 != 0) goto Lae
                b83 r12 = defpackage.b83.a
                return r12
            Lae:
                r12 = r2
                goto L58
            */
            throw new UnsupportedOperationException("Method not decompiled: cs0.c.b(or0, s80):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.nr0 r4, defpackage.or0 r5, defpackage.s80 r6) {
        /*
            boolean r0 = r6 instanceof cs0.a
            if (r0 == 0) goto L13
            r0 = r6
            cs0$a r0 = (cs0.a) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            cs0$a r0 = new cs0$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.m
            hd2 r4 = (defpackage.hd2) r4
            defpackage.bf2.b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L53
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            defpackage.bf2.b(r6)
            hd2 r6 = new hd2
            r6.<init>()
            cs0$b r2 = new cs0$b     // Catch: java.lang.Throwable -> L51
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L51
            r0.m = r6     // Catch: java.lang.Throwable -> L51
            r0.o = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = r4.b(r2, r0)     // Catch: java.lang.Throwable -> L51
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r4 = 0
            return r4
        L51:
            r5 = move-exception
            r4 = r6
        L53:
            java.lang.Object r4 = r4.m
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r6 = c(r5, r4)
            if (r6 != 0) goto L76
            f90 r6 = r0.getContext()
            boolean r6 = b(r5, r6)
            if (r6 != 0) goto L76
            if (r4 != 0) goto L6a
            return r5
        L6a:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L72
            defpackage.nm0.a(r4, r5)
            throw r4
        L72:
            defpackage.nm0.a(r5, r4)
            throw r5
        L76:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs0.a(nr0, or0, s80):java.lang.Object");
    }

    private static final boolean b(Throwable th, f90 f90Var) {
        p71 p71Var = (p71) f90Var.c(p71.d);
        if (p71Var == null || !p71Var.isCancelled()) {
            return false;
        }
        return c(th, p71Var.v());
    }

    private static final boolean c(Throwable th, Throwable th2) {
        return th2 != null && k61.a(th2, th);
    }

    public static final nr0 d(nr0 nr0Var, ew0 ew0Var) {
        return new c(nr0Var, ew0Var);
    }
}
