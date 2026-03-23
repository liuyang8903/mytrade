package defpackage;

import defpackage.ft1;
import defpackage.ps1;
import defpackage.t21;
import defpackage.ts1;
import defpackage.v71;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rs1 {
    private final Object a;
    private final ft1 b;
    private final ws1 c;
    private final vn0 d;
    private final f42 e;
    private final gt1 f;
    private final jr0 g;
    private final ew0 h;
    private final AtomicBoolean i;
    private final mj j;
    private final ts1.a k;
    private final c30 l;
    private final vn0 m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y71.values().length];
            try {
                iArr[y71.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y71.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y71.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends mk2 implements bs0 {
        int q;
        private /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ rs1 t;
        final /* synthetic */ y71 u;
        Object v;
        int w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n70 n70Var, rs1 rs1Var, y71 y71Var) {
            super(3, n70Var);
            this.t = rs1Var;
            this.u = y71Var;
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Object obj, n70 n70Var) {
            b bVar = new b(n70Var, this.t, this.u);
            bVar.r = wn0Var;
            bVar.s = obj;
            return bVar.x(qu2.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00c5, code lost:
        
            if (defpackage.bo0.m(r7, r12, r11) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00c7, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0056, code lost:
        
            if (r5.b(null, r11) == r0) goto L29;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r11.q
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2e
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                defpackage.g52.b(r12)
                goto Lc8
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1c:
                int r1 = r11.w
                java.lang.Object r5 = r11.v
                ki1 r5 = (defpackage.ki1) r5
                java.lang.Object r6 = r11.s
                ts1$a r6 = (ts1.a) r6
                java.lang.Object r7 = r11.r
                wn0 r7 = (defpackage.wn0) r7
                defpackage.g52.b(r12)
                goto L59
            L2e:
                defpackage.g52.b(r12)
                java.lang.Object r12 = r11.r
                r7 = r12
                wn0 r7 = (defpackage.wn0) r7
                java.lang.Object r12 = r11.s
                java.lang.Number r12 = (java.lang.Number) r12
                int r1 = r12.intValue()
                rs1 r12 = r11.t
                ts1$a r6 = defpackage.rs1.k(r12)
                ki1 r5 = ts1.a.a(r6)
                r11.r = r7
                r11.s = r6
                r11.v = r5
                r11.w = r1
                r11.q = r3
                java.lang.Object r12 = r5.b(r4, r11)
                if (r12 != r0) goto L59
                goto Lc7
            L59:
                ts1 r12 = ts1.a.b(r6)     // Catch: java.lang.Throwable -> L7e
                hi1 r6 = r12.p()     // Catch: java.lang.Throwable -> L7e
                y71 r8 = r11.u     // Catch: java.lang.Throwable -> L7e
                v71 r6 = r6.a(r8)     // Catch: java.lang.Throwable -> L7e
                v71$c$a r8 = v71.c.b     // Catch: java.lang.Throwable -> L7e
                v71$c r9 = r8.a()     // Catch: java.lang.Throwable -> L7e
                boolean r6 = defpackage.v11.a(r6, r9)     // Catch: java.lang.Throwable -> L7e
                r9 = 0
                if (r6 == 0) goto L80
                zs0[] r12 = new defpackage.zs0[r9]     // Catch: java.lang.Throwable -> L7e
                vn0 r12 = defpackage.bo0.v(r12)     // Catch: java.lang.Throwable -> L7e
                r5.a(r4)
                goto Lb9
            L7e:
                r12 = move-exception
                goto Lcb
            L80:
                hi1 r6 = r12.p()     // Catch: java.lang.Throwable -> L7e
                y71 r10 = r11.u     // Catch: java.lang.Throwable -> L7e
                v71 r6 = r6.a(r10)     // Catch: java.lang.Throwable -> L7e
                boolean r6 = r6 instanceof v71.a     // Catch: java.lang.Throwable -> L7e
                if (r6 != 0) goto L9b
                hi1 r12 = r12.p()     // Catch: java.lang.Throwable -> L7e
                y71 r6 = r11.u     // Catch: java.lang.Throwable -> L7e
                v71$c r8 = r8.b()     // Catch: java.lang.Throwable -> L7e
                r12.c(r6, r8)     // Catch: java.lang.Throwable -> L7e
            L9b:
                qu2 r12 = defpackage.qu2.a     // Catch: java.lang.Throwable -> L7e
                r5.a(r4)
                rs1 r12 = r11.t
                ew0 r12 = defpackage.rs1.e(r12)
                y71 r5 = r11.u
                vn0 r12 = r12.c(r5)
                if (r1 != 0) goto Laf
                r3 = 0
            Laf:
                vn0 r12 = defpackage.bo0.l(r12, r3)
                rs1$e r3 = new rs1$e
                r3.<init>(r12, r1)
                r12 = r3
            Lb9:
                r11.r = r4
                r11.s = r4
                r11.v = r4
                r11.q = r2
                java.lang.Object r12 = defpackage.bo0.m(r7, r12, r11)
                if (r12 != r0) goto Lc8
            Lc7:
                return r0
            Lc8:
                qu2 r12 = defpackage.qu2.a
                return r12
            Lcb:
                r5.a(r4)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: rs1.b.x(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements bs0 {
        int q;
        /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ y71 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y71 y71Var, n70 n70Var) {
            super(3, n70Var);
            this.t = y71Var;
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(zs0 zs0Var, zs0 zs0Var2, n70 n70Var) {
            c cVar = new c(this.t, n70Var);
            cVar.r = zs0Var;
            cVar.s = zs0Var2;
            return cVar.x(qu2.a);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            zs0 zs0Var = (zs0) this.r;
            zs0 zs0Var2 = (zs0) this.s;
            return ss1.a(zs0Var2, zs0Var, this.t) ? zs0Var2 : zs0Var;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d implements wn0 {
        final /* synthetic */ y71 n;

        d(y71 y71Var) {
            this.n = y71Var;
        }

        @Override // defpackage.wn0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(zs0 zs0Var, n70 n70Var) {
            Object t = rs1.this.t(this.n, zs0Var, n70Var);
            return t == w11.c() ? t : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ int n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a implements wn0 {
            final /* synthetic */ wn0 m;
            final /* synthetic */ int n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: rs1$e$a$a, reason: collision with other inner class name */
            public static final class C0177a extends p70 {
                /* synthetic */ Object p;
                int q;

                public C0177a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(wn0 wn0Var, int i) {
                this.m = wn0Var;
                this.n = i;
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
                    boolean r0 = r7 instanceof rs1.e.a.C0177a
                    if (r0 == 0) goto L13
                    r0 = r7
                    rs1$e$a$a r0 = (rs1.e.a.C0177a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    rs1$e$a$a r0 = new rs1$e$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r7)
                    goto L48
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    defpackage.g52.b(r7)
                    wn0 r7 = r5.m
                    lz2 r6 = (defpackage.lz2) r6
                    zs0 r2 = new zs0
                    int r4 = r5.n
                    r2.<init>(r4, r6)
                    r0.q = r3
                    java.lang.Object r6 = r7.a(r2, r0)
                    if (r6 != r1) goto L48
                    return r1
                L48:
                    qu2 r6 = defpackage.qu2.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: rs1.e.a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public e(vn0 vn0Var, int i) {
            this.m = vn0Var;
            this.n = i;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new a(wn0Var, this.n), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class f extends p70 {
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        int u;

        f(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return rs1.this.r(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class g extends p70 {
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        g(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return rs1.this.s(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class h extends p70 {
        int A;
        int B;
        /* synthetic */ Object C;
        int E;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        Object x;
        Object y;
        Object z;

        h(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return rs1.this.t(null, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class i extends mk2 implements zr0 {
        Object q;
        Object r;
        Object s;
        int t;
        private /* synthetic */ Object u;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            final /* synthetic */ rs1 r;
            final /* synthetic */ wf2 s;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: rs1$i$a$a, reason: collision with other inner class name */
            static final class C0178a implements wn0 {
                final /* synthetic */ wf2 m;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: rs1$i$a$a$a, reason: collision with other inner class name */
                static final class C0179a extends p70 {
                    /* synthetic */ Object p;
                    int r;

                    C0179a(n70 n70Var) {
                        super(n70Var);
                    }

                    @Override // defpackage.cc
                    public final Object x(Object obj) {
                        this.p = obj;
                        this.r |= Integer.MIN_VALUE;
                        return C0178a.this.a(null, this);
                    }
                }

                C0178a(wf2 wf2Var) {
                    this.m = wf2Var;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
                @Override // defpackage.wn0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(defpackage.ps1 r5, defpackage.n70 r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof rs1.i.a.C0178a.C0179a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rs1$i$a$a$a r0 = (rs1.i.a.C0178a.C0179a) r0
                        int r1 = r0.r
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.r = r1
                        goto L18
                    L13:
                        rs1$i$a$a$a r0 = new rs1$i$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.p
                        java.lang.Object r1 = defpackage.w11.c()
                        int r2 = r0.r
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.g52.b(r6)     // Catch: defpackage.y00 -> L3f
                        goto L3f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        defpackage.g52.b(r6)
                        wf2 r6 = r4.m     // Catch: defpackage.y00 -> L3f
                        r0.r = r3     // Catch: defpackage.y00 -> L3f
                        java.lang.Object r5 = r6.l(r5, r0)     // Catch: defpackage.y00 -> L3f
                        if (r5 != r1) goto L3f
                        return r1
                    L3f:
                        qu2 r5 = defpackage.qu2.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: rs1.i.a.C0178a.a(ps1, n70):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(rs1 rs1Var, wf2 wf2Var, n70 n70Var) {
                super(2, n70Var);
                this.r = rs1Var;
                this.s = wf2Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new a(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    vn0 j = bo0.j(this.r.j);
                    C0178a c0178a = new C0178a(this.s);
                    this.q = 1;
                    if (j.b(c0178a, this) == c) {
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
        static final class b extends mk2 implements zr0 {
            int q;
            final /* synthetic */ rs1 r;
            final /* synthetic */ mj s;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            static final class a implements wn0 {
                final /* synthetic */ mj m;

                a(mj mjVar) {
                    this.m = mjVar;
                }

                @Override // defpackage.wn0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object a(qu2 qu2Var, n70 n70Var) {
                    this.m.y(qu2Var);
                    return qu2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(rs1 rs1Var, mj mjVar, n70 n70Var) {
                super(2, n70Var);
                this.r = rs1Var;
                this.s = mjVar;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((b) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new b(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    vn0 vn0Var = this.r.d;
                    a aVar = new a(this.s);
                    this.q = 1;
                    if (vn0Var.b(aVar, this) == c) {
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
        static final class c extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ mj s;
            final /* synthetic */ rs1 t;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            static final class a implements wn0 {
                final /* synthetic */ rs1 m;
                final /* synthetic */ l80 n;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: rs1$i$c$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C0180a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[y71.values().length];
                        try {
                            iArr[y71.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        a = iArr;
                    }
                }

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                static final class b extends p70 {
                    Object p;
                    Object q;
                    Object r;
                    Object s;
                    Object t;
                    Object u;
                    Object v;
                    Object w;
                    /* synthetic */ Object x;
                    int z;

                    b(n70 n70Var) {
                        super(n70Var);
                    }

                    @Override // defpackage.cc
                    public final Object x(Object obj) {
                        this.x = obj;
                        this.z |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(rs1 rs1Var, l80 l80Var) {
                    this.m = rs1Var;
                    this.n = l80Var;
                }

                /* JADX WARN: Code restructure failed: missing block: B:132:0x02f6, code lost:
                
                    if (r1.b(null, r13) == r0) goto L168;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:81:0x040a, code lost:
                
                    if (r1.b(null, r13) == r0) goto L168;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:100:0x0391  */
                /* JADX WARN: Removed duplicated region for block: B:104:0x011b  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x036d  */
                /* JADX WARN: Removed duplicated region for block: B:108:0x036f  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x032a  */
                /* JADX WARN: Removed duplicated region for block: B:128:0x0153  */
                /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x016b  */
                /* JADX WARN: Removed duplicated region for block: B:139:0x02d5  */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:150:0x027c  */
                /* JADX WARN: Removed duplicated region for block: B:151:0x0280  */
                /* JADX WARN: Removed duplicated region for block: B:155:0x01aa  */
                /* JADX WARN: Removed duplicated region for block: B:160:0x01f2  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x025b  */
                /* JADX WARN: Removed duplicated region for block: B:168:0x026e  */
                /* JADX WARN: Removed duplicated region for block: B:173:0x0206  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0529  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x04f6  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x04f1  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x049a  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x049e  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x047c  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x047e  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x043e  */
                /* JADX WARN: Removed duplicated region for block: B:77:0x00c2  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x03f0  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x03e8  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x038d  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
                /* JADX WARN: Type inference failed for: r1v0, types: [int] */
                /* JADX WARN: Type inference failed for: r1v1, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v14, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v2, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v3, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v39, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v68, types: [ki1] */
                /* JADX WARN: Type inference failed for: r1v86 */
                /* JADX WARN: Type inference failed for: r1v87 */
                /* JADX WARN: Type inference failed for: r1v89 */
                /* JADX WARN: Type inference failed for: r1v90 */
                /* JADX WARN: Type inference failed for: r1v92 */
                /* JADX WARN: Type inference failed for: r1v93 */
                @Override // defpackage.wn0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(defpackage.qu2 r13, defpackage.n70 r14) {
                    /*
                        Method dump skipped, instructions count: 1382
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: rs1.i.c.a.a(qu2, n70):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(mj mjVar, rs1 rs1Var, n70 n70Var) {
                super(2, n70Var);
                this.s = mjVar;
                this.t = rs1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((c) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                c cVar = new c(this.s, this.t, n70Var);
                cVar.r = obj;
                return cVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    l80 l80Var = (l80) this.r;
                    vn0 j = bo0.j(this.s);
                    a aVar = new a(this.t, l80Var);
                    this.q = 1;
                    if (j.b(aVar, this) == c) {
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

        i(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wf2 wf2Var, n70 n70Var) {
            return ((i) s(wf2Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            i iVar = rs1.this.new i(n70Var);
            iVar.u = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00de  */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: rs1.i.x(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class j extends mk2 implements zr0 {
        Object q;
        Object r;
        int s;
        private /* synthetic */ Object t;

        j(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((j) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            j jVar = rs1.this.new j(n70Var);
            jVar.t = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
        
            if (r1.a(r2, r6) == r0) goto L17;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r6.s
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                defpackage.g52.b(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.r
                wn0 r1 = (defpackage.wn0) r1
                java.lang.Object r2 = r6.q
                ki1 r2 = (defpackage.ki1) r2
                java.lang.Object r5 = r6.t
                ts1$a r5 = (ts1.a) r5
                defpackage.g52.b(r7)
                goto L4d
            L2b:
                defpackage.g52.b(r7)
                java.lang.Object r7 = r6.t
                r1 = r7
                wn0 r1 = (defpackage.wn0) r1
                rs1 r7 = defpackage.rs1.this
                ts1$a r5 = defpackage.rs1.k(r7)
                ki1 r7 = ts1.a.a(r5)
                r6.t = r5
                r6.q = r7
                r6.r = r1
                r6.s = r2
                java.lang.Object r2 = r7.b(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                ts1 r7 = ts1.a.b(r5)     // Catch: java.lang.Throwable -> L73
                hi1 r7 = r7.p()     // Catch: java.lang.Throwable -> L73
                x71 r7 = r7.d()     // Catch: java.lang.Throwable -> L73
                r2.a(r4)
                ps1$c r2 = new ps1$c
                r2.<init>(r7, r4, r3, r4)
                r6.t = r4
                r6.q = r4
                r6.r = r4
                r6.s = r3
                java.lang.Object r7 = r1.a(r2, r6)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                qu2 r7 = defpackage.qu2.a
                return r7
            L73:
                r7 = move-exception
                r2.a(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rs1.j.x(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class k extends mk2 implements zr0 {
        int q;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;
            final /* synthetic */ rs1 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(rs1 rs1Var, n70 n70Var) {
                super(2, n70Var);
                this.s = rs1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(lz2 lz2Var, n70 n70Var) {
                return ((a) s(lz2Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, n70Var);
                aVar.r = obj;
                return aVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                lz2 lz2Var = (lz2) this.r;
                return ig.a(lz2Var.d() * (-1) > this.s.c.f || lz2Var.c() * (-1) > this.s.c.f);
            }
        }

        k(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((k) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return rs1.this.new k(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                vn0 A = bo0.A(rs1.this.h.c(y71.APPEND), rs1.this.h.c(y71.PREPEND));
                a aVar = new a(rs1.this, null);
                this.q = 1;
                obj = bo0.s(A, aVar, this);
                if (obj == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            lz2 lz2Var = (lz2) obj;
            if (lz2Var != null) {
                rs1 rs1Var = rs1.this;
                et1 et1Var = et1.a;
                if (et1Var.a(3)) {
                    et1Var.b(3, "Jump triggered on PagingSource " + rs1Var.v() + " by " + lz2Var, null);
                }
                rs1.this.g.b();
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class l extends mk2 implements zr0 {
        Object q;
        Object r;
        Object s;
        int t;

        l(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((l) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return rs1.this.new l(n70Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r6.t
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                defpackage.g52.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.s
                rs1 r1 = (defpackage.rs1) r1
                java.lang.Object r3 = r6.r
                ki1 r3 = (defpackage.ki1) r3
                java.lang.Object r5 = r6.q
                ts1$a r5 = (ts1.a) r5
                defpackage.g52.b(r7)
                goto L48
            L2b:
                defpackage.g52.b(r7)
                rs1 r1 = defpackage.rs1.this
                ts1$a r5 = defpackage.rs1.k(r1)
                ki1 r7 = ts1.a.a(r5)
                r6.q = r5
                r6.r = r7
                r6.s = r1
                r6.t = r3
                java.lang.Object r3 = r7.b(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                ts1 r7 = ts1.a.b(r5)     // Catch: java.lang.Throwable -> L67
                vn0 r7 = r7.f()     // Catch: java.lang.Throwable -> L67
                r3.a(r4)
                y71 r3 = defpackage.y71.PREPEND
                r6.q = r4
                r6.r = r4
                r6.s = r4
                r6.t = r2
                java.lang.Object r7 = defpackage.rs1.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                qu2 r7 = defpackage.qu2.a
                return r7
            L67:
                r7 = move-exception
                r3.a(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rs1.l.x(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class m extends mk2 implements zr0 {
        Object q;
        Object r;
        Object s;
        int t;

        m(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((m) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return rs1.this.new m(n70Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r6.t
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                defpackage.g52.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.s
                rs1 r1 = (defpackage.rs1) r1
                java.lang.Object r3 = r6.r
                ki1 r3 = (defpackage.ki1) r3
                java.lang.Object r5 = r6.q
                ts1$a r5 = (ts1.a) r5
                defpackage.g52.b(r7)
                goto L48
            L2b:
                defpackage.g52.b(r7)
                rs1 r1 = defpackage.rs1.this
                ts1$a r5 = defpackage.rs1.k(r1)
                ki1 r7 = ts1.a.a(r5)
                r6.q = r5
                r6.r = r7
                r6.s = r1
                r6.t = r3
                java.lang.Object r3 = r7.b(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                ts1 r7 = ts1.a.b(r5)     // Catch: java.lang.Throwable -> L67
                vn0 r7 = r7.e()     // Catch: java.lang.Throwable -> L67
                r3.a(r4)
                y71 r3 = defpackage.y71.APPEND
                r6.q = r4
                r6.r = r4
                r6.s = r4
                r6.t = r2
                java.lang.Object r7 = defpackage.rs1.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                qu2 r7 = defpackage.qu2.a
                return r7
            L67:
                r7 = move-exception
                r3.a(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rs1.m.x(java.lang.Object):java.lang.Object");
        }
    }

    public rs1(Object obj, ft1 ft1Var, ws1 ws1Var, vn0 vn0Var, f42 f42Var, gt1 gt1Var, jr0 jr0Var) {
        c30 b2;
        v11.e(ft1Var, "pagingSource");
        v11.e(ws1Var, "config");
        v11.e(vn0Var, "retryFlow");
        v11.e(jr0Var, "jumpCallback");
        this.a = obj;
        this.b = ft1Var;
        this.c = ws1Var;
        this.d = vn0Var;
        this.e = f42Var;
        this.f = gt1Var;
        this.g = jr0Var;
        if (ws1Var.f != Integer.MIN_VALUE && !ft1Var.b()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.h = new ew0();
        this.i = new AtomicBoolean(false);
        this.j = xj.b(-2, null, null, 6, null);
        this.k = new ts1.a(ws1Var);
        b2 = e31.b(null, 1, null);
        this.l = b2;
        this.m = bo0.D(ti.a(b2, new i(null)), new j(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A(y71 y71Var, lz2 lz2Var, n70 n70Var) {
        if (a.a[y71Var.ordinal()] == 1) {
            Object s = s(n70Var);
            return s == w11.c() ? s : qu2.a;
        }
        if (lz2Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.h.a(y71Var, lz2Var);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(ts1 ts1Var, y71 y71Var, n70 n70Var) {
        v71 a2 = ts1Var.p().a(y71Var);
        v71.b bVar = v71.b.b;
        if (v11.a(a2, bVar)) {
            return qu2.a;
        }
        ts1Var.p().c(y71Var, bVar);
        Object l2 = this.j.l(new ps1.c(ts1Var.p().d(), null), n70Var);
        return l2 == w11.c() ? l2 : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(l80 l80Var) {
        if (this.c.f != Integer.MIN_VALUE) {
            oh.b(l80Var, null, null, new k(null), 3, null);
        }
        oh.b(l80Var, null, null, new l(null), 3, null);
        oh.b(l80Var, null, null, new m(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(vn0 vn0Var, y71 y71Var, n70 n70Var) {
        Object b2 = bo0.i(ao0.b(ao0.d(vn0Var, new b(null, this, y71Var)), new c(y71Var, null))).b(new d(y71Var), n70Var);
        return b2 == w11.c() ? b2 : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0170, code lost:
    
        if (r2.b(null, r0) == r1) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ki1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ki1] */
    /* JADX WARN: Type inference failed for: r2v35, types: [ki1] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v9, types: [ki1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(defpackage.n70 r15) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.s(n70):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x036c, code lost:
    
        r0 = r8;
        r8 = r12;
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0466, code lost:
    
        if (r0.b(null, r3) == r4) goto L203;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0338 A[Catch: all -> 0x035c, TRY_LEAVE, TryCatch #8 {all -> 0x035c, blocks: (B:177:0x031f, B:179:0x0338), top: B:176:0x031f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0679 A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #5 {all -> 0x0269, blocks: (B:188:0x0234, B:195:0x02e9, B:199:0x024b, B:201:0x025b, B:202:0x026d, B:204:0x0277, B:206:0x0290, B:208:0x0293, B:210:0x02ae, B:213:0x02cd, B:215:0x02e6, B:217:0x0679, B:218:0x067e), top: B:187:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x052f A[Catch: all -> 0x0569, TRY_LEAVE, TryCatch #6 {all -> 0x0569, blocks: (B:72:0x0521, B:74:0x052f), top: B:71:0x0521 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0587 A[Catch: all -> 0x0091, TryCatch #1 {all -> 0x0091, blocks: (B:77:0x0560, B:78:0x0570, B:80:0x0587, B:82:0x0593, B:84:0x059b, B:85:0x05a8, B:86:0x05a2, B:87:0x05ab, B:91:0x05dd, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x059b A[Catch: all -> 0x0091, TryCatch #1 {all -> 0x0091, blocks: (B:77:0x0560, B:78:0x0570, B:80:0x0587, B:82:0x0593, B:84:0x059b, B:85:0x05a8, B:86:0x05a2, B:87:0x05ab, B:91:0x05dd, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05a2 A[Catch: all -> 0x0091, TryCatch #1 {all -> 0x0091, blocks: (B:77:0x0560, B:78:0x0570, B:80:0x0587, B:82:0x0593, B:84:0x059b, B:85:0x05a8, B:86:0x05a2, B:87:0x05ab, B:91:0x05dd, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ki1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ki1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ki1] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0632 -> B:13:0x0638). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(defpackage.y71 r19, defpackage.zs0 r20, defpackage.n70 r21) {
        /*
            Method dump skipped, instructions count: 1702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.t(y71, zs0, n70):java.lang.Object");
    }

    private final ft1.a x(y71 y71Var, Object obj) {
        return ft1.a.c.a(y71Var, obj, y71Var == y71.REFRESH ? this.c.d : this.c.a, this.c.c);
    }

    private final String y(y71 y71Var, Object obj, ft1.b bVar) {
        if (bVar == null) {
            return "End " + y71Var + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + y71Var + " with loadKey " + obj + ". Returned " + bVar;
    }

    private final Object z(ts1 ts1Var, y71 y71Var, int i2, int i3) {
        if (i2 == ts1Var.j(y71Var) && !(ts1Var.p().a(y71Var) instanceof v71.a) && i3 < this.c.b) {
            return y71Var == y71.PREPEND ? ((ft1.b.a) j10.O(ts1Var.m())).l() : ((ft1.b.a) j10.Y(ts1Var.m())).k();
        }
        return null;
    }

    public final void o(lz2 lz2Var) {
        v11.e(lz2Var, "viewportHint");
        this.h.d(lz2Var);
    }

    public final void p() {
        t21.a.a(this.l, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(defpackage.n70 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof rs1.f
            if (r0 == 0) goto L13
            r0 = r6
            rs1$f r0 = (rs1.f) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            rs1$f r0 = new rs1$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.s
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r1 = r0.r
            ki1 r1 = (defpackage.ki1) r1
            java.lang.Object r2 = r0.q
            ts1$a r2 = (ts1.a) r2
            java.lang.Object r0 = r0.p
            rs1 r0 = (defpackage.rs1) r0
            defpackage.g52.b(r6)
            goto L58
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3e:
            defpackage.g52.b(r6)
            ts1$a r2 = r5.k
            ki1 r6 = ts1.a.a(r2)
            r0.p = r5
            r0.q = r2
            r0.r = r6
            r0.u = r3
            java.lang.Object r0 = r6.b(r4, r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r0 = r5
            r1 = r6
        L58:
            ts1 r6 = ts1.a.b(r2)     // Catch: java.lang.Throwable -> L6a
            ew0 r0 = r0.h     // Catch: java.lang.Throwable -> L6a
            lz2$a r0 = r0.b()     // Catch: java.lang.Throwable -> L6a
            gt1 r6 = r6.g(r0)     // Catch: java.lang.Throwable -> L6a
            r1.a(r4)
            return r6
        L6a:
            r6 = move-exception
            r1.a(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.r(n70):java.lang.Object");
    }

    public final vn0 u() {
        return this.m;
    }

    public final ft1 v() {
        return this.b;
    }

    public final f42 w() {
        return this.e;
    }
}
