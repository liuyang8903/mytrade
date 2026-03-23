package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ei {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ei$a$a, reason: collision with other inner class name */
        public static final class C0093a implements wn0 {
            final /* synthetic */ wn0 m;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ei$a$a$a, reason: collision with other inner class name */
            public static final class C0094a extends p70 {
                /* synthetic */ Object p;
                int q;

                public C0094a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0093a.this.a(null, this);
                }
            }

            public C0093a(wn0 wn0Var) {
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
                    boolean r0 = r6 instanceof ei.a.C0093a.C0094a
                    if (r0 == 0) goto L13
                    r0 = r6
                    ei$a$a$a r0 = (ei.a.C0093a.C0094a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    ei$a$a$a r0 = new ei$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.g52.b(r6)
                    wn0 r6 = r4.m
                    di1 r5 = (defpackage.di1) r5
                    xs1 r5 = r5.b()
                    r0.q = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L45
                    return r1
                L45:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ei.a.C0093a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public a(vn0 vn0Var) {
            this.m = vn0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new C0093a(wn0Var), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends mk2 implements bs0 {
        int q;
        private /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ l80 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n70 n70Var, l80 l80Var, q2 q2Var) {
            super(3, n70Var);
            this.t = l80Var;
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Object obj, n70 n70Var) {
            b bVar = new b(n70Var, this.t, null);
            bVar.r = wn0Var;
            bVar.s = obj;
            return bVar.x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wn0 wn0Var = (wn0) this.r;
                di1 di1Var = new di1(this.t, (xs1) this.s, null);
                this.q = 1;
                if (wn0Var.a(di1Var, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements bs0 {
        int q;
        /* synthetic */ Object r;
        /* synthetic */ Object s;

        c(n70 n70Var) {
            super(3, n70Var);
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(di1 di1Var, di1 di1Var2, n70 n70Var) {
            c cVar = new c(n70Var);
            cVar.r = di1Var;
            cVar.s = di1Var2;
            return cVar.x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                di1 di1Var = (di1) this.r;
                g52.b(obj);
                return di1Var;
            }
            g52.b(obj);
            di1 di1Var2 = (di1) this.r;
            di1 di1Var3 = (di1) this.s;
            this.r = di1Var3;
            this.q = 1;
            return di1Var2.c(this) == c ? c : di1Var3;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends mk2 implements zr0 {
        int q;

        d(q2 q2Var, n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((d) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new d(null, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            int i = this.q;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends mk2 implements bs0 {
        int q;

        e(q2 q2Var, n70 n70Var) {
            super(3, n70Var);
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Throwable th, n70 n70Var) {
            return new e(null, n70Var).x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            int i = this.q;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            return qu2.a;
        }
    }

    public static final vn0 a(vn0 vn0Var, l80 l80Var) {
        v11.e(vn0Var, "<this>");
        v11.e(l80Var, "scope");
        return b(vn0Var, l80Var, null);
    }

    public static final vn0 b(vn0 vn0Var, l80 l80Var, q2 q2Var) {
        v11.e(vn0Var, "<this>");
        v11.e(l80Var, "scope");
        return bo0.G(bo0.B(bo0.D(new a(ao0.b(ao0.d(vn0Var, new b(null, l80Var, q2Var)), new c(null))), new d(q2Var, null)), new e(q2Var, null)), l80Var, cf2.a.b(), 1);
    }
}
