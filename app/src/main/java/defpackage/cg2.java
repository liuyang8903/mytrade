package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class cg2 {
    public static final b b = new b(null);
    private final c a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a extends CancellationException {
        private final cg2 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cg2 cg2Var) {
            super("Cancelled isolated runner");
            v11.e(cg2Var, "runner");
            this.m = cg2Var;
        }

        public final cg2 a() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c {
        private final cg2 a;
        private final boolean b;
        private final ki1 c;
        private t21 d;
        private int e;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends p70 {
            Object p;
            Object q;
            Object r;
            /* synthetic */ Object s;
            int u;

            a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.s = obj;
                this.u |= Integer.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends p70 {
            Object p;
            Object q;
            Object r;
            int s;
            /* synthetic */ Object t;
            int v;

            b(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
                return c.this.b(0, null, this);
            }
        }

        public c(cg2 cg2Var, boolean z) {
            v11.e(cg2Var, "singleRunner");
            this.a = cg2Var;
            this.b = z;
            this.c = mi1.b(false, 1, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0059 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:11:0x0055, B:13:0x0059, B:14:0x005e), top: B:10:0x0055 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(defpackage.t21 r6, defpackage.n70 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof cg2.c.a
                if (r0 == 0) goto L13
                r0 = r7
                cg2$c$a r0 = (cg2.c.a) r0
                int r1 = r0.u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.u = r1
                goto L18
            L13:
                cg2$c$a r0 = new cg2$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.s
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.u
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L40
                if (r2 != r3) goto L38
                java.lang.Object r6 = r0.r
                ki1 r6 = (defpackage.ki1) r6
                java.lang.Object r1 = r0.q
                t21 r1 = (defpackage.t21) r1
                java.lang.Object r0 = r0.p
                cg2$c r0 = (cg2.c) r0
                defpackage.g52.b(r7)
                r7 = r6
                r6 = r1
                goto L55
            L38:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L40:
                defpackage.g52.b(r7)
                ki1 r7 = r5.c
                r0.p = r5
                r0.q = r6
                r0.r = r7
                r0.u = r3
                java.lang.Object r0 = r7.b(r4, r0)
                if (r0 != r1) goto L54
                return r1
            L54:
                r0 = r5
            L55:
                t21 r1 = r0.d     // Catch: java.lang.Throwable -> L5c
                if (r6 != r1) goto L5e
                r0.d = r4     // Catch: java.lang.Throwable -> L5c
                goto L5e
            L5c:
                r6 = move-exception
                goto L66
            L5e:
                qu2 r6 = defpackage.qu2.a     // Catch: java.lang.Throwable -> L5c
                r7.a(r4)
                qu2 r6 = defpackage.qu2.a
                return r6
            L66:
                r7.a(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: cg2.c.a(t21, n70):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            r12.c(new cg2.a(r6.a));
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0097 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0037, B:14:0x00ac, B:15:0x00b0, B:23:0x0072, B:25:0x0076, B:27:0x007c, B:30:0x0082, B:35:0x008b, B:37:0x0097), top: B:7:0x0023 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, t21] */
        /* JADX WARN: Type inference failed for: r11v1, types: [ki1] */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v4, types: [ki1] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object b(int r10, defpackage.t21 r11, defpackage.n70 r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof cg2.c.b
                if (r0 == 0) goto L13
                r0 = r12
                cg2$c$b r0 = (cg2.c.b) r0
                int r1 = r0.v
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.v = r1
                goto L18
            L13:
                cg2$c$b r0 = new cg2$c$b
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.t
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.v
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L59
                if (r2 == r4) goto L47
                if (r2 != r3) goto L3f
                int r10 = r0.s
                java.lang.Object r11 = r0.r
                ki1 r11 = (defpackage.ki1) r11
                java.lang.Object r1 = r0.q
                t21 r1 = (defpackage.t21) r1
                java.lang.Object r0 = r0.p
                cg2$c r0 = (cg2.c) r0
                defpackage.g52.b(r12)     // Catch: java.lang.Throwable -> L3c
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
                int r10 = r0.s
                java.lang.Object r11 = r0.r
                ki1 r11 = (defpackage.ki1) r11
                java.lang.Object r2 = r0.q
                t21 r2 = (defpackage.t21) r2
                java.lang.Object r6 = r0.p
                cg2$c r6 = (cg2.c) r6
                defpackage.g52.b(r12)
                goto L72
            L59:
                defpackage.g52.b(r12)
                ki1 r12 = r9.c
                r0.p = r9
                r0.q = r11
                r0.r = r12
                r0.s = r10
                r0.v = r4
                java.lang.Object r2 = r12.b(r5, r0)
                if (r2 != r1) goto L6f
                goto La7
            L6f:
                r6 = r9
                r2 = r11
                r11 = r12
            L72:
                t21 r12 = r6.d     // Catch: java.lang.Throwable -> L3c
                if (r12 == 0) goto L89
                boolean r7 = r12.a()     // Catch: java.lang.Throwable -> L3c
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
                cg2$a r7 = new cg2$a     // Catch: java.lang.Throwable -> L3c
                cg2 r8 = r6.a     // Catch: java.lang.Throwable -> L3c
                r7.<init>(r8)     // Catch: java.lang.Throwable -> L3c
                r12.c(r7)     // Catch: java.lang.Throwable -> L3c
            L95:
                if (r12 == 0) goto Lac
                r0.p = r6     // Catch: java.lang.Throwable -> L3c
                r0.q = r2     // Catch: java.lang.Throwable -> L3c
                r0.r = r11     // Catch: java.lang.Throwable -> L3c
                r0.s = r10     // Catch: java.lang.Throwable -> L3c
                r0.v = r3     // Catch: java.lang.Throwable -> L3c
                java.lang.Object r12 = r12.n(r0)     // Catch: java.lang.Throwable -> L3c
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
                java.lang.Boolean r10 = defpackage.ig.a(r4)     // Catch: java.lang.Throwable -> L3c
                r11.a(r5)
                return r10
            Lb8:
                r11.a(r5)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: cg2.c.b(int, t21, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends p70 {
        Object p;
        /* synthetic */ Object q;
        int s;

        d(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return cg2.this.b(0, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ int t;
        final /* synthetic */ lr0 u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, lr0 lr0Var, n70 n70Var) {
            super(2, n70Var);
            this.t = i;
            this.u = lr0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((e) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            e eVar = cg2.this.new e(this.t, this.u, n70Var);
            eVar.r = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
        
            if (r9.a(r1, r8) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        
            if (r9.g(r8) == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [t21] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [t21] */
        /* JADX WARN: Type inference failed for: r3v2, types: [cg2$c] */
        /* JADX WARN: Type inference failed for: r9v15, types: [cg2$c] */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r8.q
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
                java.lang.Object r0 = r8.r
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                defpackage.g52.b(r9)
                goto La0
            L25:
                defpackage.g52.b(r9)
                goto La1
            L2a:
                java.lang.Object r1 = r8.r
                t21 r1 = (defpackage.t21) r1
                defpackage.g52.b(r9)     // Catch: java.lang.Throwable -> L32
                goto L7c
            L32:
                r9 = move-exception
                goto L8e
            L34:
                java.lang.Object r1 = r8.r
                t21 r1 = (defpackage.t21) r1
                defpackage.g52.b(r9)
                goto L67
            L3c:
                defpackage.g52.b(r9)
                java.lang.Object r9 = r8.r
                l80 r9 = (defpackage.l80) r9
                z70 r9 = r9.L()
                t21$b r1 = defpackage.t21.d
                z70$b r9 = r9.b(r1)
                if (r9 == 0) goto La4
                t21 r9 = (defpackage.t21) r9
                cg2 r1 = defpackage.cg2.this
                cg2$c r1 = defpackage.cg2.a(r1)
                int r6 = r8.t
                r8.r = r9
                r8.q = r5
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
                lr0 r9 = r8.u     // Catch: java.lang.Throwable -> L32
                r8.r = r1     // Catch: java.lang.Throwable -> L32
                r8.q = r4     // Catch: java.lang.Throwable -> L32
                java.lang.Object r9 = r9.g(r8)     // Catch: java.lang.Throwable -> L32
                if (r9 != r0) goto L7c
                goto L9e
            L7c:
                cg2 r9 = defpackage.cg2.this
                cg2$c r9 = defpackage.cg2.a(r9)
                r2 = 0
                r8.r = r2
                r8.q = r3
                java.lang.Object r9 = r9.a(r1, r8)
                if (r9 != r0) goto La1
                goto L9e
            L8e:
                cg2 r3 = defpackage.cg2.this
                cg2$c r3 = defpackage.cg2.a(r3)
                r8.r = r9
                r8.q = r2
                java.lang.Object r1 = r3.a(r1, r8)
                if (r1 != r0) goto L9f
            L9e:
                return r0
            L9f:
                r0 = r9
            La0:
                throw r0
            La1:
                qu2 r9 = defpackage.qu2.a
                return r9
            La4:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Internal error. coroutineScope should've created a job."
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: cg2.e.x(java.lang.Object):java.lang.Object");
        }
    }

    public cg2(boolean z) {
        this.a = new c(this, z);
    }

    public static /* synthetic */ Object c(cg2 cg2Var, int i, lr0 lr0Var, n70 n70Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return cg2Var.b(i, lr0Var, n70Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r5, defpackage.lr0 r6, defpackage.n70 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof cg2.d
            if (r0 == 0) goto L13
            r0 = r7
            cg2$d r0 = (cg2.d) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            cg2$d r0 = new cg2$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.q
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.p
            cg2 r5 = (defpackage.cg2) r5
            defpackage.g52.b(r7)     // Catch: cg2.a -> L2d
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
            defpackage.g52.b(r7)
            cg2$e r7 = new cg2$e     // Catch: cg2.a -> L4b
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: cg2.a -> L4b
            r0.p = r4     // Catch: cg2.a -> L4b
            r0.s = r3     // Catch: cg2.a -> L4b
            java.lang.Object r5 = defpackage.m80.b(r7, r0)     // Catch: cg2.a -> L4b
            if (r5 != r1) goto L53
            return r1
        L4b:
            r6 = move-exception
            r5 = r4
        L4d:
            cg2 r7 = r6.a()
            if (r7 != r5) goto L56
        L53:
            qu2 r5 = defpackage.qu2.a
            return r5
        L56:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.b(int, lr0, n70):java.lang.Object");
    }

    public /* synthetic */ cg2(boolean z, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? true : z);
    }
}
