package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class wi extends ik {
    private final bw0 q;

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
            return wi.this.i(null, this);
        }
    }

    public /* synthetic */ wi(bw0 bw0Var, f90 f90Var, int i, th thVar, int i2, qc0 qc0Var) {
        this(bw0Var, (i2 & 2) != 0 ? fk0.m : f90Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? th.m : thVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.ik, defpackage.hk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object i(defpackage.t62 r5, defpackage.s80 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof wi.a
            if (r0 == 0) goto L13
            r0 = r6
            wi$a r0 = (wi.a) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            wi$a r0 = new wi$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.m
            t62 r5 = (defpackage.t62) r5
            defpackage.bf2.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.bf2.b(r6)
            r0.m = r5
            r0.p = r3
            java.lang.Object r6 = super.i(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.s()
            if (r5 == 0) goto L4c
            b83 r5 = defpackage.b83.a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi.i(t62, s80):java.lang.Object");
    }

    @Override // defpackage.hk
    protected hk k(f90 f90Var, int i, th thVar) {
        return new wi(this.q, f90Var, i, thVar);
    }

    public wi(bw0 bw0Var, f90 f90Var, int i, th thVar) {
        super(bw0Var, f90Var, i, thVar);
        this.q = bw0Var;
    }
}
