package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pg2 {
    private final no1 a = to1.b(false, 1, null);
    private final z30 b = b40.b(null, 1, null);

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
            return pg2.this.c(this);
        }
    }

    public final Object a(s80 s80Var) {
        Object c0 = this.b.c0(s80Var);
        return c0 == l61.e() ? c0 : b83.a;
    }

    protected abstract Object b(s80 s80Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.s80 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof pg2.a
            if (r0 == 0) goto L13
            r0 = r7
            pg2$a r0 = (pg2.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            pg2$a r0 = new pg2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.n
            no1 r1 = (defpackage.no1) r1
            java.lang.Object r0 = r0.m
            pg2 r0 = (defpackage.pg2) r0
            defpackage.bf2.b(r7)     // Catch: java.lang.Throwable -> L35
            goto L8b
        L35:
            r7 = move-exception
            goto L96
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3f:
            java.lang.Object r2 = r0.n
            no1 r2 = (defpackage.no1) r2
            java.lang.Object r4 = r0.m
            pg2 r4 = (defpackage.pg2) r4
            defpackage.bf2.b(r7)
            r7 = r2
            goto L6a
        L4c:
            defpackage.bf2.b(r7)
            z30 r7 = r6.b
            boolean r7 = r7.d0()
            if (r7 == 0) goto L5a
            b83 r7 = defpackage.b83.a
            return r7
        L5a:
            no1 r7 = r6.a
            r0.m = r6
            r0.n = r7
            r0.q = r4
            java.lang.Object r2 = r7.g(r5, r0)
            if (r2 != r1) goto L69
            goto L88
        L69:
            r4 = r6
        L6a:
            z30 r2 = r4.b     // Catch: java.lang.Throwable -> L78
            boolean r2 = r2.d0()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L7c
            b83 r0 = defpackage.b83.a     // Catch: java.lang.Throwable -> L78
            r7.e(r5)
            return r0
        L78:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L96
        L7c:
            r0.m = r4     // Catch: java.lang.Throwable -> L78
            r0.n = r7     // Catch: java.lang.Throwable -> L78
            r0.q = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r4.b(r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != r1) goto L89
        L88:
            return r1
        L89:
            r1 = r7
            r0 = r4
        L8b:
            z30 r7 = r0.b     // Catch: java.lang.Throwable -> L35
            b83 r0 = defpackage.b83.a     // Catch: java.lang.Throwable -> L35
            r7.V(r0)     // Catch: java.lang.Throwable -> L35
            r1.e(r5)
            return r0
        L96:
            r1.e(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg2.c(s80):java.lang.Object");
    }
}
