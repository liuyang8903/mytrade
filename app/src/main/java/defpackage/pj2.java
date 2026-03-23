package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pj2 implements wn0 {
    private final wn0 m;
    private final zr0 n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return pj2.this.b(this);
        }
    }

    public pj2(wn0 wn0Var, zr0 zr0Var) {
        this.m = wn0Var;
        this.n = zr0Var;
    }

    @Override // defpackage.wn0
    public Object a(Object obj, n70 n70Var) {
        return this.m.a(obj, n70Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (((defpackage.pj2) r7).b(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [s72] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.n70 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof pj2.a
            if (r0 == 0) goto L13
            r0 = r7
            pj2$a r0 = (pj2.a) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            pj2$a r0 = new pj2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.g52.b(r7)
            goto L79
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.q
            s72 r2 = (defpackage.s72) r2
            java.lang.Object r4 = r0.p
            pj2 r4 = (defpackage.pj2) r4
            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L40
            goto L60
        L40:
            r7 = move-exception
            goto L7f
        L42:
            defpackage.g52.b(r7)
            s72 r2 = new s72
            wn0 r7 = r6.m
            z70 r5 = r0.e()
            r2.<init>(r7, r5)
            zr0 r7 = r6.n     // Catch: java.lang.Throwable -> L40
            r0.p = r6     // Catch: java.lang.Throwable -> L40
            r0.q = r2     // Catch: java.lang.Throwable -> L40
            r0.t = r4     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r7.r(r2, r0)     // Catch: java.lang.Throwable -> L40
            if (r7 != r1) goto L5f
            goto L78
        L5f:
            r4 = r6
        L60:
            r2.y()
            wn0 r7 = r4.m
            boolean r2 = r7 instanceof defpackage.pj2
            if (r2 == 0) goto L7c
            pj2 r7 = (defpackage.pj2) r7
            r2 = 0
            r0.p = r2
            r0.q = r2
            r0.t = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            qu2 r7 = defpackage.qu2.a
            return r7
        L7c:
            qu2 r7 = defpackage.qu2.a
            return r7
        L7f:
            r2.y()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj2.b(n70):java.lang.Object");
    }
}
