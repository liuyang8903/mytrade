package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ov2 implements or0 {
    private final or0 m;
    private final bw0 n;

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
            return ov2.this.b(this);
        }
    }

    public ov2(or0 or0Var, bw0 bw0Var) {
        this.m = or0Var;
        this.n = bw0Var;
    }

    @Override // defpackage.or0
    public Object a(Object obj, s80 s80Var) {
        return this.m.a(obj, s80Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (((defpackage.ov2) r7).b(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [hi2] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.s80 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ov2.a
            if (r0 == 0) goto L13
            r0 = r7
            ov2$a r0 = (ov2.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            ov2$a r0 = new ov2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.bf2.b(r7)
            goto L79
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.n
            hi2 r2 = (defpackage.hi2) r2
            java.lang.Object r4 = r0.m
            ov2 r4 = (defpackage.ov2) r4
            defpackage.bf2.b(r7)     // Catch: java.lang.Throwable -> L40
            goto L60
        L40:
            r7 = move-exception
            goto L7f
        L42:
            defpackage.bf2.b(r7)
            hi2 r2 = new hi2
            or0 r7 = r6.m
            f90 r5 = r0.getContext()
            r2.<init>(r7, r5)
            bw0 r7 = r6.n     // Catch: java.lang.Throwable -> L40
            r0.m = r6     // Catch: java.lang.Throwable -> L40
            r0.n = r2     // Catch: java.lang.Throwable -> L40
            r0.q = r4     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch: java.lang.Throwable -> L40
            if (r7 != r1) goto L5f
            goto L78
        L5f:
            r4 = r6
        L60:
            r2.releaseIntercepted()
            or0 r7 = r4.m
            boolean r2 = r7 instanceof defpackage.ov2
            if (r2 == 0) goto L7c
            ov2 r7 = (defpackage.ov2) r7
            r2 = 0
            r0.m = r2
            r0.n = r2
            r0.q = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            b83 r7 = defpackage.b83.a
            return r7
        L7c:
            b83 r7 = defpackage.b83.a
            return r7
        L7f:
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov2.b(s80):java.lang.Object");
    }
}
