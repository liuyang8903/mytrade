package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a50 {
    private final ji1 a;
    private final vn0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: a50$a$a, reason: collision with other inner class name */
        public static final class C0003a implements wn0 {
            final /* synthetic */ wn0 m;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: a50$a$a$a, reason: collision with other inner class name */
            public static final class C0004a extends p70 {
                /* synthetic */ Object p;
                int q;

                public C0004a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0003a.this.a(null, this);
                }
            }

            public C0003a(wn0 wn0Var) {
                this.m = wn0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.n70 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof a50.a.C0003a.C0004a
                    if (r0 == 0) goto L13
                    r0 = r6
                    a50$a$a$a r0 = (a50.a.C0003a.C0004a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    a50$a$a$a r0 = new a50$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r6)
                    goto L47
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.g52.b(r6)
                    wn0 r6 = r4.m
                    it1 r5 = (defpackage.it1) r5
                    java.lang.Object r5 = r5.d()
                    if (r5 == 0) goto L47
                    r0.q = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: a50.a.C0003a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public a(vn0 vn0Var) {
            this.m = vn0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new C0003a(wn0Var), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    public a50(Object obj) {
        ji1 a2 = qh2.a(new it1(Integer.MIN_VALUE, obj));
        this.a = a2;
        this.b = new a(a2);
    }

    public final vn0 a() {
        return this.b;
    }

    public final void b(Object obj) {
        v11.e(obj, "data");
        ji1 ji1Var = this.a;
        ji1Var.setValue(new it1(Integer.valueOf(((Number) ((it1) ji1Var.getValue()).c()).intValue() + 1), obj));
    }

    public /* synthetic */ a50(Object obj, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? null : obj);
    }
}
