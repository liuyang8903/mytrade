package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xf2 implements wf2, l80, kb2 {
    private final kb2 m;
    private final /* synthetic */ l80 n;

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
            return xf2.this.X(null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        final /* synthetic */ wi n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(wi wiVar) {
            super(1);
            this.n = wiVar;
        }

        public final void a(Throwable th) {
            wi wiVar = this.n;
            b52.a aVar = b52.m;
            wiVar.i(b52.a(qu2.a));
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    public xf2(l80 l80Var, kb2 kb2Var) {
        v11.e(l80Var, "scope");
        v11.e(kb2Var, "channel");
        this.m = kb2Var;
        this.n = l80Var;
    }

    @Override // defpackage.l80
    public z70 L() {
        return this.n.L();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // defpackage.wf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object X(defpackage.jr0 r6, defpackage.n70 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof xf2.a
            if (r0 == 0) goto L13
            r0 = r7
            xf2$a r0 = (xf2.a) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            xf2$a r0 = new xf2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.q
            t21 r6 = (defpackage.t21) r6
            java.lang.Object r6 = r0.p
            jr0 r6 = (defpackage.jr0) r6
            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L31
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
            defpackage.g52.b(r7)
            z70 r7 = r5.L()     // Catch: java.lang.Throwable -> L31
            t21$b r2 = defpackage.t21.d     // Catch: java.lang.Throwable -> L31
            z70$b r7 = r7.b(r2)     // Catch: java.lang.Throwable -> L31
            if (r7 == 0) goto L7c
            t21 r7 = (defpackage.t21) r7     // Catch: java.lang.Throwable -> L31
            r0.p = r6     // Catch: java.lang.Throwable -> L31
            r0.q = r7     // Catch: java.lang.Throwable -> L31
            r0.t = r3     // Catch: java.lang.Throwable -> L31
            xi r2 = new xi     // Catch: java.lang.Throwable -> L31
            n70 r4 = defpackage.w11.b(r0)     // Catch: java.lang.Throwable -> L31
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L31
            r2.D()     // Catch: java.lang.Throwable -> L31
            xf2$b r3 = new xf2$b     // Catch: java.lang.Throwable -> L31
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L31
            r7.c0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r7 = r2.z()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = defpackage.w11.c()     // Catch: java.lang.Throwable -> L31
            if (r7 != r2) goto L73
            defpackage.la0.c(r0)     // Catch: java.lang.Throwable -> L31
        L73:
            if (r7 != r1) goto L76
            return r1
        L76:
            r6.b()
            qu2 r6 = defpackage.qu2.a
            return r6
        L7c:
            java.lang.String r7 = "Internal error, context should have a job."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L31
        L84:
            r6.b()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf2.X(jr0, n70):java.lang.Object");
    }

    @Override // defpackage.kb2
    public Object l(Object obj, n70 n70Var) {
        return this.m.l(obj, n70Var);
    }

    @Override // defpackage.kb2
    public boolean t(Throwable th) {
        return this.m.t(th);
    }

    @Override // defpackage.kb2
    public Object y(Object obj) {
        return this.m.y(obj);
    }
}
