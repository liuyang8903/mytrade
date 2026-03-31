package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class vr0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        Object o;
        boolean p;
        /* synthetic */ Object q;
        int r;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.r |= Integer.MIN_VALUE;
            return vr0.d(null, null, false, this);
        }
    }

    public static final nr0 b(ad2 ad2Var) {
        return new fk(ad2Var, true, null, 0, null, 28, null);
    }

    public static final Object c(or0 or0Var, ad2 ad2Var, s80 s80Var) {
        Object d = d(or0Var, ad2Var, true, s80Var);
        return d == l61.e() ? d : b83.a;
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
    public static final java.lang.Object d(defpackage.or0 r6, defpackage.ad2 r7, boolean r8, defpackage.s80 r9) {
        /*
            boolean r0 = r9 instanceof vr0.a
            if (r0 == 0) goto L13
            r0 = r9
            vr0$a r0 = (vr0.a) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            vr0$a r0 = new vr0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.q
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.p
            java.lang.Object r6 = r0.o
            ok r6 = (defpackage.ok) r6
            java.lang.Object r7 = r0.n
            ad2 r7 = (defpackage.ad2) r7
            java.lang.Object r2 = r0.m
            or0 r2 = (defpackage.or0) r2
            defpackage.bf2.b(r9)     // Catch: java.lang.Throwable -> L3c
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
            boolean r8 = r0.p
            java.lang.Object r6 = r0.o
            ok r6 = (defpackage.ok) r6
            java.lang.Object r7 = r0.n
            ad2 r7 = (defpackage.ad2) r7
            java.lang.Object r2 = r0.m
            or0 r2 = (defpackage.or0) r2
            defpackage.bf2.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            defpackage.bf2.b(r9)
            defpackage.tr0.p(r6)
            ok r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.m = r6     // Catch: java.lang.Throwable -> L3c
            r0.n = r7     // Catch: java.lang.Throwable -> L3c
            r0.o = r9     // Catch: java.lang.Throwable -> L3c
            r0.p = r8     // Catch: java.lang.Throwable -> L3c
            r0.r = r4     // Catch: java.lang.Throwable -> L3c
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
            r0.m = r2     // Catch: java.lang.Throwable -> L3c
            r0.n = r7     // Catch: java.lang.Throwable -> L3c
            r0.o = r6     // Catch: java.lang.Throwable -> L3c
            r0.p = r8     // Catch: java.lang.Throwable -> L3c
            r0.r = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.a(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            defpackage.dl.a(r7, r6)
        L9a:
            b83 r6 = defpackage.b83.a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            defpackage.dl.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr0.d(or0, ad2, boolean, s80):java.lang.Object");
    }
}
