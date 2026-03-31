package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class pv2 implements up2 {
    private final up2 m;
    private final bw0 n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        /* synthetic */ Object m;
        int o;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return pv2.this.b(null, this);
        }
    }

    public pv2(up2 up2Var, bw0 bw0Var) {
        this.m = up2Var;
        this.n = bw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.up2, defpackage.nr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(defpackage.or0 r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof pv2.a
            if (r0 == 0) goto L13
            r0 = r7
            pv2$a r0 = (pv2.a) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            pv2$a r0 = new pv2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            defpackage.bf2.b(r7)
            goto L46
        L31:
            defpackage.bf2.b(r7)
            up2 r7 = r5.m
            ov2 r2 = new ov2
            bw0 r4 = r5.n
            r2.<init>(r6, r4)
            r0.o = r3
            java.lang.Object r6 = r7.b(r2, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            r91 r6 = new r91
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv2.b(or0, s80):java.lang.Object");
    }
}
