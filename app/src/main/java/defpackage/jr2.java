package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jr2 implements g61 {
    private final String a;
    private final no1 b;
    private final x8 c;
    private final nr0 d;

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
            return jr2.this.c(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        boolean n;
        /* synthetic */ Object o;
        int q;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return jr2.this.a(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((c) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public jr2(String str) {
        k61.e(str, "filePath");
        this.a = str;
        this.b = to1.b(false, 1, null);
        this.c = new x8(0);
        this.d = tr0.v(new c(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.g61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(defpackage.bw0 r7, defpackage.s80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof jr2.b
            if (r0 == 0) goto L13
            r0 = r8
            jr2$b r0 = (jr2.b) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            jr2$b r0 = new jr2$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r7 = r0.n
            java.lang.Object r0 = r0.m
            no1 r0 = (defpackage.no1) r0
            defpackage.bf2.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L57
        L30:
            r8 = move-exception
            goto L61
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            defpackage.bf2.b(r8)
            no1 r8 = r6.b
            boolean r2 = r8.c(r4)
            java.lang.Boolean r5 = defpackage.qg.a(r2)     // Catch: java.lang.Throwable -> L5d
            r0.m = r8     // Catch: java.lang.Throwable -> L5d
            r0.n = r2     // Catch: java.lang.Throwable -> L5d
            r0.q = r3     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch: java.lang.Throwable -> L5d
            if (r7 != r1) goto L54
            return r1
        L54:
            r0 = r8
            r8 = r7
            r7 = r2
        L57:
            if (r7 == 0) goto L5c
            r0.e(r4)
        L5c:
            return r8
        L5d:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L61:
            if (r7 == 0) goto L66
            r0.e(r4)
        L66:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr2.a(bw0, s80):java.lang.Object");
    }

    @Override // defpackage.g61
    public Object b(s80 s80Var) {
        return qg.b(this.c.d());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
    
        if (r9.g(null, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.g61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(defpackage.nv0 r8, defpackage.s80 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof jr2.a
            if (r0 == 0) goto L13
            r0 = r9
            jr2$a r0 = (jr2.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            jr2$a r0 = new jr2$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.m
            no1 r8 = (defpackage.no1) r8
            defpackage.bf2.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L31:
            r9 = move-exception
            goto L73
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.n
            no1 r8 = (defpackage.no1) r8
            java.lang.Object r2 = r0.m
            nv0 r2 = (defpackage.nv0) r2
            defpackage.bf2.b(r9)
            r9 = r8
            r8 = r2
            goto L5b
        L49:
            defpackage.bf2.b(r9)
            no1 r9 = r7.b
            r0.m = r8
            r0.n = r9
            r0.q = r4
            java.lang.Object r2 = r9.g(r5, r0)
            if (r2 != r1) goto L5b
            goto L67
        L5b:
            r0.m = r9     // Catch: java.lang.Throwable -> L6f
            r0.n = r5     // Catch: java.lang.Throwable -> L6f
            r0.q = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L6f
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            r6 = r9
            r9 = r8
            r8 = r6
        L6b:
            r8.e(r5)
            return r9
        L6f:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L73:
            r8.e(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr2.c(nv0, s80):java.lang.Object");
    }

    @Override // defpackage.g61
    public Object d(s80 s80Var) {
        return qg.b(this.c.b());
    }

    @Override // defpackage.g61
    public nr0 e() {
        return this.d;
    }
}
