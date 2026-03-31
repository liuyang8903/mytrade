package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class kr2 {
    public static final b b = new b(null);
    private final c a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a extends CancellationException {
        private final kr2 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kr2 kr2Var) {
            super("Cancelled isolated runner");
            k61.e(kr2Var, "runner");
            this.m = kr2Var;
        }

        public final kr2 a() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c {
        private final kr2 a;
        private final boolean b;
        private final no1 c;
        private p71 d;
        private int e;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends u80 {
            Object m;
            Object n;
            Object o;
            /* synthetic */ Object p;
            int r;

            a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends u80 {
            Object m;
            Object n;
            Object o;
            int p;
            /* synthetic */ Object q;
            int s;

            b(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.q = obj;
                this.s |= Integer.MIN_VALUE;
                return c.this.b(0, null, this);
            }
        }

        public c(kr2 kr2Var, boolean z) {
            k61.e(kr2Var, "singleRunner");
            this.a = kr2Var;
            this.b = z;
            this.c = to1.b(false, 1, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0059 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:11:0x0055, B:13:0x0059, B:14:0x005e), top: B:10:0x0055 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(defpackage.p71 r6, defpackage.s80 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kr2.c.a
                if (r0 == 0) goto L13
                r0 = r7
                kr2$c$a r0 = (kr2.c.a) r0
                int r1 = r0.r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.r = r1
                goto L18
            L13:
                kr2$c$a r0 = new kr2$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.p
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.r
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L40
                if (r2 != r3) goto L38
                java.lang.Object r6 = r0.o
                no1 r6 = (defpackage.no1) r6
                java.lang.Object r1 = r0.n
                p71 r1 = (defpackage.p71) r1
                java.lang.Object r0 = r0.m
                kr2$c r0 = (kr2.c) r0
                defpackage.bf2.b(r7)
                r7 = r6
                r6 = r1
                goto L55
            L38:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L40:
                defpackage.bf2.b(r7)
                no1 r7 = r5.c
                r0.m = r5
                r0.n = r6
                r0.o = r7
                r0.r = r3
                java.lang.Object r0 = r7.g(r4, r0)
                if (r0 != r1) goto L54
                return r1
            L54:
                r0 = r5
            L55:
                p71 r1 = r0.d     // Catch: java.lang.Throwable -> L5c
                if (r6 != r1) goto L5e
                r0.d = r4     // Catch: java.lang.Throwable -> L5c
                goto L5e
            L5c:
                r6 = move-exception
                goto L66
            L5e:
                b83 r6 = defpackage.b83.a     // Catch: java.lang.Throwable -> L5c
                r7.e(r4)
                b83 r6 = defpackage.b83.a
                return r6
            L66:
                r7.e(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kr2.c.a(p71, s80):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            r12.e(new kr2.a(r6.a));
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0097 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0037, B:14:0x00ac, B:15:0x00b0, B:23:0x0072, B:25:0x0076, B:27:0x007c, B:30:0x0082, B:35:0x008b, B:37:0x0097), top: B:7:0x0023 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, p71] */
        /* JADX WARN: Type inference failed for: r11v1, types: [no1] */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v4, types: [no1] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object b(int r10, defpackage.p71 r11, defpackage.s80 r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof kr2.c.b
                if (r0 == 0) goto L13
                r0 = r12
                kr2$c$b r0 = (kr2.c.b) r0
                int r1 = r0.s
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.s = r1
                goto L18
            L13:
                kr2$c$b r0 = new kr2$c$b
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.q
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.s
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L59
                if (r2 == r4) goto L47
                if (r2 != r3) goto L3f
                int r10 = r0.p
                java.lang.Object r11 = r0.o
                no1 r11 = (defpackage.no1) r11
                java.lang.Object r1 = r0.n
                p71 r1 = (defpackage.p71) r1
                java.lang.Object r0 = r0.m
                kr2$c r0 = (kr2.c) r0
                defpackage.bf2.b(r12)     // Catch: java.lang.Throwable -> L3c
                goto Laa
            L3c:
                r10 = move-exception
                goto Lb8
            L3f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L47:
                int r10 = r0.p
                java.lang.Object r11 = r0.o
                no1 r11 = (defpackage.no1) r11
                java.lang.Object r2 = r0.n
                p71 r2 = (defpackage.p71) r2
                java.lang.Object r6 = r0.m
                kr2$c r6 = (kr2.c) r6
                defpackage.bf2.b(r12)
                goto L72
            L59:
                defpackage.bf2.b(r12)
                no1 r12 = r9.c
                r0.m = r9
                r0.n = r11
                r0.o = r12
                r0.p = r10
                r0.s = r4
                java.lang.Object r2 = r12.g(r5, r0)
                if (r2 != r1) goto L6f
                goto La7
            L6f:
                r6 = r9
                r2 = r11
                r11 = r12
            L72:
                p71 r12 = r6.d     // Catch: java.lang.Throwable -> L3c
                if (r12 == 0) goto L89
                boolean r7 = r12.b()     // Catch: java.lang.Throwable -> L3c
                if (r7 == 0) goto L89
                int r7 = r6.e     // Catch: java.lang.Throwable -> L3c
                if (r7 < r10) goto L89
                if (r7 != r10) goto L87
                boolean r7 = r6.b     // Catch: java.lang.Throwable -> L3c
                if (r7 == 0) goto L87
                goto L89
            L87:
                r4 = 0
                goto Lb0
            L89:
                if (r12 == 0) goto L95
                kr2$a r7 = new kr2$a     // Catch: java.lang.Throwable -> L3c
                kr2 r8 = r6.a     // Catch: java.lang.Throwable -> L3c
                r7.<init>(r8)     // Catch: java.lang.Throwable -> L3c
                r12.e(r7)     // Catch: java.lang.Throwable -> L3c
            L95:
                if (r12 == 0) goto Lac
                r0.m = r6     // Catch: java.lang.Throwable -> L3c
                r0.n = r2     // Catch: java.lang.Throwable -> L3c
                r0.o = r11     // Catch: java.lang.Throwable -> L3c
                r0.p = r10     // Catch: java.lang.Throwable -> L3c
                r0.s = r3     // Catch: java.lang.Throwable -> L3c
                java.lang.Object r12 = r12.t(r0)     // Catch: java.lang.Throwable -> L3c
                if (r12 != r1) goto La8
            La7:
                return r1
            La8:
                r1 = r2
                r0 = r6
            Laa:
                r6 = r0
                r2 = r1
            Lac:
                r6.d = r2     // Catch: java.lang.Throwable -> L3c
                r6.e = r10     // Catch: java.lang.Throwable -> L3c
            Lb0:
                java.lang.Boolean r10 = defpackage.qg.a(r4)     // Catch: java.lang.Throwable -> L3c
                r11.e(r5)
                return r10
            Lb8:
                r11.e(r5)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kr2.c.b(int, p71, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return kr2.this.b(0, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ int q;
        final /* synthetic */ nv0 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, nv0 nv0Var, s80 s80Var) {
            super(2, s80Var);
            this.q = i;
            this.r = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            e eVar = kr2.this.new e(this.q, this.r, s80Var);
            eVar.o = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
        
            if (r9.a(r1, r8) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        
            if (r9.invoke(r8) == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [p71] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [p71] */
        /* JADX WARN: Type inference failed for: r3v2, types: [kr2$c] */
        /* JADX WARN: Type inference failed for: r9v15, types: [kr2$c] */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r8.n
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L3c
                if (r1 == r5) goto L34
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L25
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1c:
                java.lang.Object r0 = r8.o
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                defpackage.bf2.b(r9)
                goto La0
            L25:
                defpackage.bf2.b(r9)
                goto La1
            L2a:
                java.lang.Object r1 = r8.o
                p71 r1 = (defpackage.p71) r1
                defpackage.bf2.b(r9)     // Catch: java.lang.Throwable -> L32
                goto L7c
            L32:
                r9 = move-exception
                goto L8e
            L34:
                java.lang.Object r1 = r8.o
                p71 r1 = (defpackage.p71) r1
                defpackage.bf2.b(r9)
                goto L67
            L3c:
                defpackage.bf2.b(r9)
                java.lang.Object r9 = r8.o
                w90 r9 = (defpackage.w90) r9
                f90 r9 = r9.E()
                p71$b r1 = defpackage.p71.d
                f90$b r9 = r9.c(r1)
                if (r9 == 0) goto La4
                p71 r9 = (defpackage.p71) r9
                kr2 r1 = defpackage.kr2.this
                kr2$c r1 = defpackage.kr2.a(r1)
                int r6 = r8.q
                r8.o = r9
                r8.n = r5
                java.lang.Object r1 = r1.b(r6, r9, r8)
                if (r1 != r0) goto L64
                goto L9e
            L64:
                r7 = r1
                r1 = r9
                r9 = r7
            L67:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto La1
                nv0 r9 = r8.r     // Catch: java.lang.Throwable -> L32
                r8.o = r1     // Catch: java.lang.Throwable -> L32
                r8.n = r4     // Catch: java.lang.Throwable -> L32
                java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
                if (r9 != r0) goto L7c
                goto L9e
            L7c:
                kr2 r9 = defpackage.kr2.this
                kr2$c r9 = defpackage.kr2.a(r9)
                r2 = 0
                r8.o = r2
                r8.n = r3
                java.lang.Object r9 = r9.a(r1, r8)
                if (r9 != r0) goto La1
                goto L9e
            L8e:
                kr2 r3 = defpackage.kr2.this
                kr2$c r3 = defpackage.kr2.a(r3)
                r8.o = r9
                r8.n = r2
                java.lang.Object r1 = r3.a(r1, r8)
                if (r1 != r0) goto L9f
            L9e:
                return r0
            L9f:
                r0 = r9
            La0:
                throw r0
            La1:
                b83 r9 = defpackage.b83.a
                return r9
            La4:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Internal error. coroutineScope should've created a job."
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kr2.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((e) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public kr2(boolean z) {
        this.a = new c(this, z);
    }

    public static /* synthetic */ Object c(kr2 kr2Var, int i, nv0 nv0Var, s80 s80Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return kr2Var.b(i, nv0Var, s80Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r5, defpackage.nv0 r6, defpackage.s80 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kr2.d
            if (r0 == 0) goto L13
            r0 = r7
            kr2$d r0 = (kr2.d) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            kr2$d r0 = new kr2$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.m
            kr2 r5 = (defpackage.kr2) r5
            defpackage.bf2.b(r7)     // Catch: kr2.a -> L2d
            goto L53
        L2d:
            r6 = move-exception
            goto L4d
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            defpackage.bf2.b(r7)
            kr2$e r7 = new kr2$e     // Catch: kr2.a -> L4b
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: kr2.a -> L4b
            r0.m = r4     // Catch: kr2.a -> L4b
            r0.p = r3     // Catch: kr2.a -> L4b
            java.lang.Object r5 = defpackage.x90.d(r7, r0)     // Catch: kr2.a -> L4b
            if (r5 != r1) goto L53
            return r1
        L4b:
            r6 = move-exception
            r5 = r4
        L4d:
            kr2 r7 = r6.a()
            if (r7 != r5) goto L56
        L53:
            b83 r5 = defpackage.b83.a
            return r5
        L56:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.b(int, nv0, s80):java.lang.Object");
    }

    public /* synthetic */ kr2(boolean z, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? true : z);
    }
}
