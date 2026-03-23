package defpackage;

import defpackage.ps1;
import defpackage.t21;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class di {
    private final kn0 a;
    private final ii1 b;
    private final re2 c;
    private final t21 d;
    private final vn0 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: di$a$a, reason: collision with other inner class name */
        static final class C0090a extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;

            C0090a(n70 n70Var) {
                super(2, n70Var);
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(my0 my0Var, n70 n70Var) {
                return ((C0090a) s(my0Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                C0090a c0090a = new C0090a(n70Var);
                c0090a.r = obj;
                return c0090a;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return ig.a(((my0) this.r) != null);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b implements wn0 {
            final /* synthetic */ o32 m;
            final /* synthetic */ wn0 n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: di$a$b$a, reason: collision with other inner class name */
            static final class C0091a extends p70 {
                Object p;
                Object q;
                /* synthetic */ Object r;
                int t;

                C0091a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.r = obj;
                    this.t |= Integer.MIN_VALUE;
                    return b.this.a(null, this);
                }
            }

            b(o32 o32Var, wn0 wn0Var) {
                this.m = o32Var;
                this.n = wn0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.wn0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(defpackage.my0 r5, defpackage.n70 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof di.a.b.C0091a
                    if (r0 == 0) goto L13
                    r0 = r6
                    di$a$b$a r0 = (di.a.b.C0091a) r0
                    int r1 = r0.t
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.t = r1
                    goto L18
                L13:
                    di$a$b$a r0 = new di$a$b$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.r
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.t
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r5 = r0.q
                    my0 r5 = (defpackage.my0) r5
                    java.lang.Object r0 = r0.p
                    di$a$b r0 = (di.a.b) r0
                    defpackage.g52.b(r6)
                    goto L5d
                L31:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L39:
                    defpackage.g52.b(r6)
                    defpackage.v11.b(r5)
                    int r6 = r5.a()
                    o32 r2 = r4.m
                    int r2 = r2.m
                    if (r6 <= r2) goto L65
                    wn0 r6 = r4.n
                    java.lang.Object r2 = r5.b()
                    r0.p = r4
                    r0.q = r5
                    r0.t = r3
                    java.lang.Object r6 = r6.a(r2, r0)
                    if (r6 != r1) goto L5c
                    return r1
                L5c:
                    r0 = r4
                L5d:
                    o32 r6 = r0.m
                    int r5 = r5.a()
                    r6.m = r5
                L65:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: di.a.b.a(my0, n70):java.lang.Object");
            }
        }

        a(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((a) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = di.this.new a(n70Var);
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
                o32 o32Var = new o32();
                o32Var.m = Integer.MIN_VALUE;
                vn0 H = bo0.H(di.this.c, new C0090a(null));
                b bVar = new b(o32Var, wn0Var);
                this.q = 1;
                if (H.b(bVar, this) == c) {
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
        final /* synthetic */ vn0 r;
        final /* synthetic */ di s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a implements wn0 {
            final /* synthetic */ di m;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: di$b$a$a, reason: collision with other inner class name */
            static final class C0092a extends p70 {
                Object p;
                Object q;
                /* synthetic */ Object r;
                int t;

                C0092a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.r = obj;
                    this.t |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            a(di diVar) {
                this.m = diVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
            
                if (r7.c(r6, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.wn0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(defpackage.my0 r6, defpackage.n70 r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof di.b.a.C0092a
                    if (r0 == 0) goto L13
                    r0 = r7
                    di$b$a$a r0 = (di.b.a.C0092a) r0
                    int r1 = r0.t
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.t = r1
                    goto L18
                L13:
                    di$b$a$a r0 = new di$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.r
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.t
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.g52.b(r7)
                    goto L6b
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.q
                    my0 r6 = (defpackage.my0) r6
                    java.lang.Object r2 = r0.p
                    di$b$a r2 = (di.b.a) r2
                    defpackage.g52.b(r7)
                    goto L57
                L40:
                    defpackage.g52.b(r7)
                    di r7 = r5.m
                    ii1 r7 = defpackage.di.b(r7)
                    r0.p = r5
                    r0.q = r6
                    r0.t = r4
                    java.lang.Object r7 = r7.a(r6, r0)
                    if (r7 != r1) goto L56
                    goto L6a
                L56:
                    r2 = r5
                L57:
                    di r7 = r2.m
                    kn0 r7 = defpackage.di.c(r7)
                    r2 = 0
                    r0.p = r2
                    r0.q = r2
                    r0.t = r3
                    java.lang.Object r6 = r7.c(r6, r0)
                    if (r6 != r1) goto L6b
                L6a:
                    return r1
                L6b:
                    qu2 r6 = defpackage.qu2.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: di.b.a.a(my0, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(vn0 vn0Var, di diVar, n70 n70Var) {
            super(2, n70Var);
            this.r = vn0Var;
            this.s = diVar;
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
                vn0 J = bo0.J(this.r);
                a aVar = new a(this.s);
                this.q = 1;
                if (J.b(aVar, this) == c) {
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
    static final class c extends z41 implements lr0 {
        c() {
            super(1);
        }

        public final void a(Throwable th) {
            di.this.b.l(null);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends mk2 implements zr0 {
        Object q;
        int r;
        private /* synthetic */ Object s;

        d(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((d) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            d dVar = di.this.new d(n70Var);
            dVar.s = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:9:0x005a  */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r4.r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.q
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.s
                wn0 r3 = (defpackage.wn0) r3
                defpackage.g52.b(r5)
                goto L54
            L1a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L22:
                java.lang.Object r1 = r4.s
                wn0 r1 = (defpackage.wn0) r1
                defpackage.g52.b(r5)
                goto L43
            L2a:
                defpackage.g52.b(r5)
                java.lang.Object r5 = r4.s
                r1 = r5
                wn0 r1 = (defpackage.wn0) r1
                di r5 = defpackage.di.this
                kn0 r5 = defpackage.di.c(r5)
                r4.s = r1
                r4.r = r3
                java.lang.Object r5 = r5.b(r4)
                if (r5 != r0) goto L43
                goto L6c
            L43:
                java.util.List r5 = (java.util.List) r5
                di r3 = defpackage.di.this
                t21 r3 = defpackage.di.a(r3)
                r3.start()
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L54:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6d
                java.lang.Object r5 = r1.next()
                my0 r5 = (defpackage.my0) r5
                r4.s = r3
                r4.q = r1
                r4.r = r2
                java.lang.Object r5 = r3.a(r5, r4)
                if (r5 != r0) goto L54
            L6c:
                return r0
            L6d:
                qu2 r5 = defpackage.qu2.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: di.d.x(java.lang.Object):java.lang.Object");
        }
    }

    public di(vn0 vn0Var, l80 l80Var) {
        t21 b2;
        v11.e(vn0Var, "src");
        v11.e(l80Var, "scope");
        this.a = new kn0();
        ii1 a2 = te2.a(1, Integer.MAX_VALUE, jh.SUSPEND);
        this.b = a2;
        this.c = bo0.E(a2, new d(null));
        b2 = oh.b(l80Var, null, p80.LAZY, new b(vn0Var, this, null), 1, null);
        b2.c0(new c());
        this.d = b2;
        this.e = bo0.t(new a(null));
    }

    public final void e() {
        t21.a.a(this.d, null, 1, null);
    }

    public final ps1.b f() {
        return this.a.a();
    }

    public final vn0 g() {
        return this.e;
    }
}
