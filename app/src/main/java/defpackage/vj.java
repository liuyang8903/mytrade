package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vj extends tj {
    private final bs0 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ wn0 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: vj$a$a, reason: collision with other inner class name */
        static final class C0185a implements wn0 {
            final /* synthetic */ p32 m;
            final /* synthetic */ l80 n;
            final /* synthetic */ vj o;
            final /* synthetic */ wn0 p;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: vj$a$a$a, reason: collision with other inner class name */
            static final class C0186a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ vj r;
                final /* synthetic */ wn0 s;
                final /* synthetic */ Object t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0186a(vj vjVar, wn0 wn0Var, Object obj, n70 n70Var) {
                    super(2, n70Var);
                    this.r = vjVar;
                    this.s = wn0Var;
                    this.t = obj;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0186a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0186a(this.r, this.s, this.t, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        bs0 bs0Var = this.r.q;
                        wn0 wn0Var = this.s;
                        Object obj2 = this.t;
                        this.q = 1;
                        if (bs0Var.f(wn0Var, obj2, this) == c) {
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
            /* renamed from: vj$a$a$b */
            static final class b extends p70 {
                Object p;
                Object q;
                Object r;
                /* synthetic */ Object s;
                int u;

                b(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.s = obj;
                    this.u |= Integer.MIN_VALUE;
                    return C0185a.this.a(null, this);
                }
            }

            C0185a(p32 p32Var, l80 l80Var, vj vjVar, wn0 wn0Var) {
                this.m = p32Var;
                this.n = l80Var;
                this.o = vjVar;
                this.p = wn0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.n70 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof vj.a.C0185a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    vj$a$a$b r0 = (vj.a.C0185a.b) r0
                    int r1 = r0.u
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.u = r1
                    goto L18
                L13:
                    vj$a$a$b r0 = new vj$a$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.s
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.u
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r8 = r0.r
                    t21 r8 = (defpackage.t21) r8
                    java.lang.Object r8 = r0.q
                    java.lang.Object r0 = r0.p
                    vj$a$a r0 = (vj.a.C0185a) r0
                    defpackage.g52.b(r9)
                    goto L5e
                L33:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L3b:
                    defpackage.g52.b(r9)
                    p32 r9 = r7.m
                    java.lang.Object r9 = r9.m
                    t21 r9 = (defpackage.t21) r9
                    if (r9 == 0) goto L5d
                    tz r2 = new tz
                    r2.<init>()
                    r9.c(r2)
                    r0.p = r7
                    r0.q = r8
                    r0.r = r9
                    r0.u = r3
                    java.lang.Object r9 = r9.n(r0)
                    if (r9 != r1) goto L5d
                    return r1
                L5d:
                    r0 = r7
                L5e:
                    p32 r9 = r0.m
                    l80 r1 = r0.n
                    p80 r3 = defpackage.p80.UNDISPATCHED
                    vj$a$a$a r4 = new vj$a$a$a
                    vj r2 = r0.o
                    wn0 r0 = r0.p
                    r5 = 0
                    r4.<init>(r2, r0, r8, r5)
                    r5 = 1
                    r6 = 0
                    r2 = 0
                    t21 r8 = defpackage.nh.b(r1, r2, r3, r4, r5, r6)
                    r9.m = r8
                    qu2 r8 = defpackage.qu2.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: vj.a.C0185a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(wn0 wn0Var, n70 n70Var) {
            super(2, n70Var);
            this.t = wn0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = vj.this.new a(this.t, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                l80 l80Var = (l80) this.r;
                p32 p32Var = new p32();
                vj vjVar = vj.this;
                vn0 vn0Var = vjVar.p;
                C0185a c0185a = new C0185a(p32Var, l80Var, vjVar, this.t);
                this.q = 1;
                if (vn0Var.b(c0185a, this) == c) {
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

    public /* synthetic */ vj(bs0 bs0Var, vn0 vn0Var, z70 z70Var, int i, jh jhVar, int i2, sa0 sa0Var) {
        this(bs0Var, vn0Var, (i2 & 4) != 0 ? sh0.m : z70Var, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? jh.SUSPEND : jhVar);
    }

    @Override // defpackage.pj
    protected pj h(z70 z70Var, int i, jh jhVar) {
        return new vj(this.q, this.p, z70Var, i, jhVar);
    }

    @Override // defpackage.tj
    protected Object s(wn0 wn0Var, n70 n70Var) {
        Object b = m80.b(new a(wn0Var, null), n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    public vj(bs0 bs0Var, vn0 vn0Var, z70 z70Var, int i, jh jhVar) {
        super(vn0Var, z70Var, i, jhVar);
        this.q = bs0Var;
    }
}
