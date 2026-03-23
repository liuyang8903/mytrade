package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class me0 implements vn0 {
    private final vn0 m;
    public final lr0 n;
    public final zr0 o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a implements wn0 {
        final /* synthetic */ p32 n;
        final /* synthetic */ wn0 o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: me0$a$a, reason: collision with other inner class name */
        static final class C0116a extends p70 {
            /* synthetic */ Object p;
            int r;

            C0116a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        a(p32 p32Var, wn0 wn0Var) {
            this.n = p32Var;
            this.o = wn0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.wn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r6, defpackage.n70 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof me0.a.C0116a
                if (r0 == 0) goto L13
                r0 = r7
                me0$a$a r0 = (me0.a.C0116a) r0
                int r1 = r0.r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.r = r1
                goto L18
            L13:
                me0$a$a r0 = new me0$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.r
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.g52.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                defpackage.g52.b(r7)
                me0 r7 = defpackage.me0.this
                lr0 r7 = r7.n
                java.lang.Object r7 = r7.g(r6)
                p32 r2 = r5.n
                java.lang.Object r2 = r2.m
                qk2 r4 = defpackage.po1.a
                if (r2 == r4) goto L58
                me0 r4 = defpackage.me0.this
                zr0 r4 = r4.o
                java.lang.Object r2 = r4.r(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                qu2 r6 = defpackage.qu2.a
                return r6
            L58:
                p32 r2 = r5.n
                r2.m = r7
                wn0 r7 = r5.o
                r0.r = r3
                java.lang.Object r6 = r7.a(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                qu2 r6 = defpackage.qu2.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: me0.a.a(java.lang.Object, n70):java.lang.Object");
        }
    }

    public me0(vn0 vn0Var, lr0 lr0Var, zr0 zr0Var) {
        this.m = vn0Var;
        this.n = lr0Var;
        this.o = zr0Var;
    }

    @Override // defpackage.vn0
    public Object b(wn0 wn0Var, n70 n70Var) {
        p32 p32Var = new p32();
        p32Var.m = po1.a;
        Object b = this.m.b(new a(p32Var, wn0Var), n70Var);
        return b == w11.c() ? b : qu2.a;
    }
}
