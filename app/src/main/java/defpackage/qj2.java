package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qj2 implements re2 {
    private final re2 m;
    private final zr0 n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        /* synthetic */ Object p;
        int r;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return qj2.this.b(null, this);
        }
    }

    public qj2(re2 re2Var, zr0 zr0Var) {
        this.m = re2Var;
        this.n = zr0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.re2, defpackage.vn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(defpackage.wn0 r6, defpackage.n70 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof qj2.a
            if (r0 == 0) goto L13
            r0 = r7
            qj2$a r0 = (qj2.a) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            qj2$a r0 = new qj2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.p
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.r
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            defpackage.g52.b(r7)
            goto L46
        L31:
            defpackage.g52.b(r7)
            re2 r7 = r5.m
            pj2 r2 = new pj2
            zr0 r4 = r5.n
            r2.<init>(r6, r4)
            r0.r = r3
            java.lang.Object r6 = r7.b(r2, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            u41 r6 = new u41
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj2.b(wn0, n70):java.lang.Object");
    }
}
