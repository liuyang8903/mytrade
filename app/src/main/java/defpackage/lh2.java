package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class lh2 implements cf2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ oh2 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: lh2$a$a, reason: collision with other inner class name */
        static final class C0109a implements wn0 {
            final /* synthetic */ n32 m;
            final /* synthetic */ wn0 n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: lh2$a$a$a, reason: collision with other inner class name */
            static final class C0110a extends p70 {
                /* synthetic */ Object p;
                int r;

                C0110a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.r |= Integer.MIN_VALUE;
                    return C0109a.this.b(0, this);
                }
            }

            C0109a(n32 n32Var, wn0 wn0Var) {
                this.m = n32Var;
                this.n = wn0Var;
            }

            @Override // defpackage.wn0
            public /* bridge */ /* synthetic */ Object a(Object obj, n70 n70Var) {
                return b(((Number) obj).intValue(), n70Var);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object b(int r5, defpackage.n70 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof lh2.a.C0109a.C0110a
                    if (r0 == 0) goto L13
                    r0 = r6
                    lh2$a$a$a r0 = (lh2.a.C0109a.C0110a) r0
                    int r1 = r0.r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.r = r1
                    goto L18
                L13:
                    lh2$a$a$a r0 = new lh2$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.r
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.g52.b(r6)
                    if (r5 <= 0) goto L4e
                    n32 r5 = r4.m
                    boolean r6 = r5.m
                    if (r6 != 0) goto L4e
                    r5.m = r3
                    wn0 r5 = r4.n
                    af2 r6 = defpackage.af2.START
                    r0.r = r3
                    java.lang.Object r5 = r5.a(r6, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                L4e:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: lh2.a.C0109a.b(int, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(oh2 oh2Var, n70 n70Var) {
            super(2, n70Var);
            this.s = oh2Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((a) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wn0 wn0Var = (wn0) this.r;
                n32 n32Var = new n32();
                oh2 oh2Var = this.s;
                C0109a c0109a = new C0109a(n32Var, wn0Var);
                this.q = 1;
                if (oh2Var.b(c0109a, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            throw new u41();
        }
    }

    @Override // defpackage.cf2
    public vn0 a(oh2 oh2Var) {
        return bo0.t(new a(oh2Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
