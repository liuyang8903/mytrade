package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class rg0 implements nr0 {
    private final nr0 m;
    public final nv0 n;
    public final bw0 o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a implements or0 {
        final /* synthetic */ hd2 n;
        final /* synthetic */ or0 o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: rg0$a$a, reason: collision with other inner class name */
        static final class C0172a extends u80 {
            /* synthetic */ Object m;
            int o;

            C0172a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.o |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        a(hd2 hd2Var, or0 or0Var) {
            this.n = hd2Var;
            this.o = or0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.or0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r6, defpackage.s80 r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof rg0.a.C0172a
                if (r0 == 0) goto L13
                r0 = r7
                rg0$a$a r0 = (rg0.a.C0172a) r0
                int r1 = r0.o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.o = r1
                goto L18
            L13:
                rg0$a$a r0 = new rg0$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.o
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.bf2.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                defpackage.bf2.b(r7)
                rg0 r7 = defpackage.rg0.this
                nv0 r7 = r7.n
                java.lang.Object r7 = r7.invoke(r6)
                hd2 r2 = r5.n
                java.lang.Object r2 = r2.m
                sw2 r4 = defpackage.nw1.a
                if (r2 == r4) goto L58
                rg0 r4 = defpackage.rg0.this
                bw0 r4 = r4.o
                java.lang.Object r2 = r4.invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                b83 r6 = defpackage.b83.a
                return r6
            L58:
                hd2 r2 = r5.n
                r2.m = r7
                or0 r7 = r5.o
                r0.o = r3
                java.lang.Object r6 = r7.a(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                b83 r6 = defpackage.b83.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rg0.a.a(java.lang.Object, s80):java.lang.Object");
        }
    }

    public rg0(nr0 nr0Var, nv0 nv0Var, bw0 bw0Var) {
        this.m = nr0Var;
        this.n = nv0Var;
        this.o = bw0Var;
    }

    @Override // defpackage.nr0
    public Object b(or0 or0Var, s80 s80Var) {
        hd2 hd2Var = new hd2();
        hd2Var.m = nw1.a;
        Object b = this.m.b(new a(hd2Var, or0Var), s80Var);
        return b == l61.e() ? b : b83.a;
    }
}
