package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class er2 implements dr2, w90, jm2 {
    private final jm2 m;
    private final /* synthetic */ w90 n;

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
            return er2.this.S(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements nv0 {
        final /* synthetic */ mj m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(mj mjVar) {
            super(1);
            this.m = mjVar;
        }

        public final void a(Throwable th) {
            mj mjVar = this.m;
            we2.a aVar = we2.n;
            mjVar.resumeWith(we2.b(b83.a));
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    public er2(w90 w90Var, jm2 jm2Var) {
        k61.e(w90Var, "scope");
        k61.e(jm2Var, "channel");
        this.m = jm2Var;
        this.n = w90Var;
    }

    @Override // defpackage.w90
    public f90 E() {
        return this.n.E();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // defpackage.dr2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object S(defpackage.lv0 r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof er2.a
            if (r0 == 0) goto L13
            r0 = r7
            er2$a r0 = (er2.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            er2$a r0 = new er2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.n
            p71 r6 = (defpackage.p71) r6
            java.lang.Object r6 = r0.m
            lv0 r6 = (defpackage.lv0) r6
            defpackage.bf2.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L76
        L31:
            r7 = move-exception
            goto L84
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            defpackage.bf2.b(r7)
            f90 r7 = r5.E()     // Catch: java.lang.Throwable -> L31
            p71$b r2 = defpackage.p71.d     // Catch: java.lang.Throwable -> L31
            f90$b r7 = r7.c(r2)     // Catch: java.lang.Throwable -> L31
            if (r7 == 0) goto L7c
            p71 r7 = (defpackage.p71) r7     // Catch: java.lang.Throwable -> L31
            r0.m = r6     // Catch: java.lang.Throwable -> L31
            r0.n = r7     // Catch: java.lang.Throwable -> L31
            r0.q = r3     // Catch: java.lang.Throwable -> L31
            oj r2 = new oj     // Catch: java.lang.Throwable -> L31
            s80 r4 = defpackage.l61.c(r0)     // Catch: java.lang.Throwable -> L31
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L31
            r2.E()     // Catch: java.lang.Throwable -> L31
            er2$b r3 = new er2$b     // Catch: java.lang.Throwable -> L31
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L31
            r7.h0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r7 = r2.x()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = defpackage.l61.e()     // Catch: java.lang.Throwable -> L31
            if (r7 != r2) goto L73
            defpackage.jc0.c(r0)     // Catch: java.lang.Throwable -> L31
        L73:
            if (r7 != r1) goto L76
            return r1
        L76:
            r6.invoke()
            b83 r6 = defpackage.b83.a
            return r6
        L7c:
            java.lang.String r7 = "Internal error, context should have a job."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L31
        L84:
            r6.invoke()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er2.S(lv0, s80):java.lang.Object");
    }

    @Override // defpackage.jm2
    public Object g(Object obj, s80 s80Var) {
        return this.m.g(obj, s80Var);
    }

    @Override // defpackage.jm2
    public boolean m(Throwable th) {
        return this.m.m(th);
    }

    @Override // defpackage.jm2
    public Object r(Object obj) {
        return this.m.r(obj);
    }
}
