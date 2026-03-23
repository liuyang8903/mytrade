package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class do0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        Object q;
        Object r;
        boolean s;
        /* synthetic */ Object t;
        int u;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.t = obj;
            this.u |= Integer.MIN_VALUE;
            return do0.d(null, null, false, this);
        }
    }

    public static final vn0 b(k32 k32Var) {
        return new nj(k32Var, true, null, 0, null, 28, null);
    }

    public static final Object c(wn0 wn0Var, k32 k32Var, n70 n70Var) {
        Object d = d(wn0Var, k32Var, true, n70Var);
        return d == w11.c() ? d : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r2.a(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0036, B:14:0x0062, B:20:0x0077, B:22:0x007f, B:32:0x0054, B:34:0x005e), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0091 -> B:13:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(defpackage.wn0 r6, defpackage.k32 r7, boolean r8, defpackage.n70 r9) {
        /*
            boolean r0 = r9 instanceof do0.a
            if (r0 == 0) goto L13
            r0 = r9
            do0$a r0 = (do0.a) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            do0$a r0 = new do0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.t
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.u
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.s
            java.lang.Object r6 = r0.r
            wj r6 = (defpackage.wj) r6
            java.lang.Object r7 = r0.q
            k32 r7 = (defpackage.k32) r7
            java.lang.Object r2 = r0.p
            wn0 r2 = (defpackage.wn0) r2
            defpackage.g52.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.s
            java.lang.Object r6 = r0.r
            wj r6 = (defpackage.wj) r6
            java.lang.Object r7 = r0.q
            k32 r7 = (defpackage.k32) r7
            java.lang.Object r2 = r0.p
            wn0 r2 = (defpackage.wn0) r2
            defpackage.g52.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            defpackage.g52.b(r9)
            defpackage.bo0.o(r6)
            wj r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.p = r6     // Catch: java.lang.Throwable -> L3c
            r0.q = r7     // Catch: java.lang.Throwable -> L3c
            r0.r = r9     // Catch: java.lang.Throwable -> L3c
            r0.s = r8     // Catch: java.lang.Throwable -> L3c
            r0.u = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.b(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.p = r2     // Catch: java.lang.Throwable -> L3c
            r0.q = r7     // Catch: java.lang.Throwable -> L3c
            r0.r = r6     // Catch: java.lang.Throwable -> L3c
            r0.s = r8     // Catch: java.lang.Throwable -> L3c
            r0.u = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.a(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            defpackage.lk.a(r7, r6)
        L9a:
            qu2 r6 = defpackage.qu2.a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            defpackage.lk.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do0.d(wn0, k32, boolean, n70):java.lang.Object");
    }
}
