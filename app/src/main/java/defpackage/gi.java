package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class gi extends qj {
    private final zr0 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        /* synthetic */ Object q;
        int s;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return gi.this.g(null, this);
        }
    }

    public /* synthetic */ gi(zr0 zr0Var, z70 z70Var, int i, jh jhVar, int i2, sa0 sa0Var) {
        this(zr0Var, (i2 & 2) != 0 ? sh0.m : z70Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? jh.SUSPEND : jhVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.qj, defpackage.pj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object g(defpackage.px1 r5, defpackage.n70 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof gi.a
            if (r0 == 0) goto L13
            r0 = r6
            gi$a r0 = (gi.a) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            gi$a r0 = new gi$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.q
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.p
            px1 r5 = (defpackage.px1) r5
            defpackage.g52.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.g52.b(r6)
            r0.p = r5
            r0.s = r3
            java.lang.Object r6 = super.g(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.z()
            if (r5 == 0) goto L4c
            qu2 r5 = defpackage.qu2.a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi.g(px1, n70):java.lang.Object");
    }

    @Override // defpackage.pj
    protected pj h(z70 z70Var, int i, jh jhVar) {
        return new gi(this.q, z70Var, i, jhVar);
    }

    public gi(zr0 zr0Var, z70 z70Var, int i, jh jhVar) {
        super(zr0Var, z70Var, i, jhVar);
        this.q = zr0Var;
    }
}
