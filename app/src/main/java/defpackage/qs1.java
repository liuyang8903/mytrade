package defpackage;

import defpackage.kb2;
import defpackage.ps1;
import defpackage.t21;
import defpackage.v71;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qs1 {
    private final lr0 a;
    private final Object b;
    private final ws1 c;
    private final a50 d;
    private final a50 e;
    private final vn0 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        private final rs1 a;
        private final gt1 b;
        private final t21 c;

        public a(rs1 rs1Var, gt1 gt1Var, t21 t21Var) {
            v11.e(rs1Var, "snapshot");
            v11.e(t21Var, "job");
            this.a = rs1Var;
            this.b = gt1Var;
            this.c = t21Var;
        }

        public final t21 a() {
            return this.c;
        }

        public final rs1 b() {
            return this.a;
        }

        public final gt1 c() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public final class b implements gw0 {
        private final rs1 a;
        final /* synthetic */ qs1 b;

        public b(qs1 qs1Var, rs1 rs1Var) {
            v11.e(rs1Var, "pageFetcherSnapshot");
            this.b = qs1Var;
            this.a = rs1Var;
        }

        @Override // defpackage.gw0
        public void a(lz2 lz2Var) {
            v11.e(lz2Var, "viewportHint");
            this.a.o(lz2Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public final class c implements au2 {
        private final a50 a;
        final /* synthetic */ qs1 b;

        public c(qs1 qs1Var, a50 a50Var) {
            v11.e(a50Var, "retryEventBus");
            this.b = qs1Var;
            this.a = a50Var;
        }

        @Override // defpackage.au2
        public void a() {
            this.a.b(qu2.a);
        }

        @Override // defpackage.au2
        public void b() {
            this.b.l();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ qs1 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ e42 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e42 e42Var, n70 n70Var) {
                super(2, n70Var);
                this.s = e42Var;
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

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
            
                if (r1.a(r7, r6) != r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
            
                return r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
            @Override // defpackage.cc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object x(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = defpackage.w11.c()
                    int r1 = r6.q
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    defpackage.g52.b(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    java.lang.Object r1 = r6.r
                    wn0 r1 = (defpackage.wn0) r1
                    defpackage.g52.b(r7)
                    goto L3a
                L23:
                    defpackage.g52.b(r7)
                    java.lang.Object r7 = r6.r
                    r1 = r7
                    wn0 r1 = (defpackage.wn0) r1
                    e42 r7 = r6.s
                    if (r7 == 0) goto L3d
                    r6.r = r1
                    r6.q = r4
                    java.lang.Object r7 = r7.c(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    d42$a r7 = (d42.a) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    d42$a r5 = d42.a.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = defpackage.ig.a(r4)
                    r6.r = r2
                    r6.q = r3
                    java.lang.Object r7 = r1.a(r7, r6)
                    if (r7 != r0) goto L53
                L52:
                    return r0
                L53:
                    qu2 r7 = defpackage.qu2.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: qs1.d.a.x(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends mk2 implements bs0 {
            Object q;
            int r;
            /* synthetic */ Object s;
            /* synthetic */ boolean t;
            final /* synthetic */ e42 u;
            final /* synthetic */ qs1 v;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* synthetic */ class a extends ms0 implements jr0 {
                a(Object obj) {
                    super(0, obj, qs1.class, "refresh", "refresh()V", 0);
                }

                @Override // defpackage.jr0
                public /* bridge */ /* synthetic */ Object b() {
                    k();
                    return qu2.a;
                }

                public final void k() {
                    ((qs1) this.n).l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e42 e42Var, qs1 qs1Var, n70 n70Var) {
                super(3, n70Var);
                this.u = e42Var;
                this.v = qs1Var;
            }

            public final Object B(a aVar, boolean z, n70 n70Var) {
                b bVar = new b(this.u, this.v, n70Var);
                bVar.s = aVar;
                bVar.t = z;
                return bVar.x(qu2.a);
            }

            @Override // defpackage.bs0
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
                return B((a) obj, ((Boolean) obj2).booleanValue(), (n70) obj3);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x007c  */
            @Override // defpackage.cc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object x(java.lang.Object r15) {
                /*
                    Method dump skipped, instructions count: 308
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: qs1.d.b.x(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class c extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;

            c(n70 n70Var) {
                super(2, n70Var);
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(ps1 ps1Var, n70 n70Var) {
                return ((c) s(ps1Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                c cVar = new c(n70Var);
                cVar.r = obj;
                return cVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                ps1 ps1Var = (ps1) this.r;
                et1 et1Var = et1.a;
                if (et1Var.a(2)) {
                    et1Var.b(2, "Sent " + ps1Var, null);
                }
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: qs1$d$d, reason: collision with other inner class name */
        /* synthetic */ class C0171d implements wn0, js0 {
            final /* synthetic */ wf2 m;

            C0171d(wf2 wf2Var) {
                this.m = wf2Var;
            }

            @Override // defpackage.js0
            public final as0 b() {
                return new ms0(2, this.m, wf2.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.wn0
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object a(xs1 xs1Var, n70 n70Var) {
                Object l = this.m.l(xs1Var, n70Var);
                return l == w11.c() ? l : qu2.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof wn0) && (obj instanceof js0)) {
                    return v11.a(b(), ((js0) obj).b());
                }
                return false;
            }

            public final int hashCode() {
                return b().hashCode();
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class e extends mk2 implements bs0 {
            int q;
            private /* synthetic */ Object r;
            /* synthetic */ Object s;
            final /* synthetic */ qs1 t;
            final /* synthetic */ e42 u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(n70 n70Var, qs1 qs1Var, e42 e42Var) {
                super(3, n70Var);
                this.t = qs1Var;
                this.u = e42Var;
            }

            @Override // defpackage.bs0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object f(wn0 wn0Var, Object obj, n70 n70Var) {
                e eVar = new e(n70Var, this.t, this.u);
                eVar.r = wn0Var;
                eVar.s = obj;
                return eVar.x(qu2.a);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    wn0 wn0Var = (wn0) this.r;
                    a aVar = (a) this.s;
                    vn0 C = bo0.C(this.t.j(aVar.b(), aVar.a(), this.u), new c(null));
                    qs1 qs1Var = this.t;
                    xs1 xs1Var = new xs1(C, new c(qs1Var, qs1Var.e), new b(this.t, aVar.b()), null, 8, null);
                    this.q = 1;
                    if (wn0Var.a(xs1Var, this) == c) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(d42 d42Var, qs1 qs1Var, n70 n70Var) {
            super(2, n70Var);
            this.s = qs1Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wf2 wf2Var, n70 n70Var) {
            return ((d) s(wf2Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            d dVar = new d(null, this.s, n70Var);
            dVar.r = obj;
            return dVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c2 = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wf2 wf2Var = (wf2) this.r;
                vn0 d = ao0.d(bo0.p(ao0.c(bo0.D(this.s.d.a(), new a(null, null)), null, new b(null, this.s, null))), new e(null, this.s, null));
                C0171d c0171d = new C0171d(wf2Var);
                this.q = 1;
                if (d.b(c0171d, this) == c2) {
                    return c2;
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
    static final class e extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        e(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return qs1.this.h(null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class f extends ms0 implements jr0 {
        f(Object obj) {
            super(0, obj, qs1.class, "invalidate", "invalidate()V", 0);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            k();
            return qu2.a;
        }

        public final void k() {
            ((qs1) this.n).k();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class g extends ms0 implements jr0 {
        g(Object obj) {
            super(0, obj, qs1.class, "invalidate", "invalidate()V", 0);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            k();
            return qu2.a;
        }

        public final void k() {
            ((qs1) this.n).k();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class h extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ e42 s;
        final /* synthetic */ rs1 t;
        final /* synthetic */ hi1 u;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a implements wn0 {
            final /* synthetic */ wf2 m;

            a(wf2 wf2Var) {
                this.m = wf2Var;
            }

            @Override // defpackage.wn0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(ps1 ps1Var, n70 n70Var) {
                Object l = this.m.l(ps1Var, n70Var);
                return l == w11.c() ? l : qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ vn0 s;
            final /* synthetic */ vn0 t;
            final /* synthetic */ hi1 u;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            public static final class a extends mk2 implements cs0 {
                int q;
                /* synthetic */ Object r;
                /* synthetic */ Object s;
                /* synthetic */ Object t;
                final /* synthetic */ wf2 u;
                final /* synthetic */ hi1 v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(wf2 wf2Var, n70 n70Var, hi1 hi1Var) {
                    super(4, n70Var);
                    this.v = hi1Var;
                    this.u = wf2Var;
                }

                @Override // defpackage.cs0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object m(Object obj, Object obj2, b20 b20Var, n70 n70Var) {
                    a aVar = new a(this.u, n70Var, this.v);
                    aVar.r = obj;
                    aVar.s = obj2;
                    aVar.t = b20Var;
                    return aVar.x(qu2.a);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        Object obj2 = this.r;
                        Object obj3 = this.s;
                        b20 b20Var = (b20) this.t;
                        wf2 wf2Var = this.u;
                        Object obj4 = (ps1) obj3;
                        x71 x71Var = (x71) obj2;
                        if (b20Var == b20.RECEIVER) {
                            obj4 = new ps1.c(this.v.d(), x71Var);
                        } else if (obj4 instanceof ps1.b) {
                            ps1.b bVar = (ps1.b) obj4;
                            this.v.b(bVar.k());
                            obj4 = ps1.b.e(bVar, null, null, 0, 0, bVar.k(), x71Var, 15, null);
                        } else if (obj4 instanceof ps1.a) {
                            this.v.c(((ps1.a) obj4).c(), v71.c.b.b());
                        } else {
                            if (!(obj4 instanceof ps1.c)) {
                                throw new bo1();
                            }
                            ps1.c cVar = (ps1.c) obj4;
                            this.v.b(cVar.d());
                            obj4 = new ps1.c(cVar.d(), x71Var);
                        }
                        this.q = 1;
                        if (wf2Var.l(obj4, this) == c) {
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
            /* renamed from: qs1$h$b$b, reason: collision with other inner class name */
            public static final class C0172b extends mk2 implements zr0 {
                int q;
                final /* synthetic */ wf2 r;
                final /* synthetic */ vn0 s;
                final /* synthetic */ AtomicInteger t;
                final /* synthetic */ du2 u;
                final /* synthetic */ int v;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: qs1$h$b$b$a */
                public static final class a implements wn0 {
                    final /* synthetic */ du2 m;
                    final /* synthetic */ int n;

                    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                    /* renamed from: qs1$h$b$b$a$a, reason: collision with other inner class name */
                    static final class C0173a extends p70 {
                        /* synthetic */ Object p;
                        int q;

                        C0173a(n70 n70Var) {
                            super(n70Var);
                        }

                        @Override // defpackage.cc
                        public final Object x(Object obj) {
                            this.p = obj;
                            this.q |= Integer.MIN_VALUE;
                            return a.this.a(null, this);
                        }
                    }

                    public a(du2 du2Var, int i) {
                        this.m = du2Var;
                        this.n = i;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
                    
                        if (defpackage.k53.a(r0) != r1) goto L22;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
                    
                        return r1;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
                    
                        if (r7.a(r2, r6, r0) == r1) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // defpackage.wn0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object a(java.lang.Object r6, defpackage.n70 r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof qs1.h.b.C0172b.a.C0173a
                            if (r0 == 0) goto L13
                            r0 = r7
                            qs1$h$b$b$a$a r0 = (qs1.h.b.C0172b.a.C0173a) r0
                            int r1 = r0.q
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.q = r1
                            goto L18
                        L13:
                            qs1$h$b$b$a$a r0 = new qs1$h$b$b$a$a
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.p
                            java.lang.Object r1 = defpackage.w11.c()
                            int r2 = r0.q
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            defpackage.g52.b(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L34:
                            defpackage.g52.b(r7)
                            goto L48
                        L38:
                            defpackage.g52.b(r7)
                            du2 r7 = r5.m
                            int r2 = r5.n
                            r0.q = r4
                            java.lang.Object r6 = r7.a(r2, r6, r0)
                            if (r6 != r1) goto L48
                            goto L50
                        L48:
                            r0.q = r3
                            java.lang.Object r6 = defpackage.k53.a(r0)
                            if (r6 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            qu2 r6 = defpackage.qu2.a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: qs1.h.b.C0172b.a.a(java.lang.Object, n70):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0172b(vn0 vn0Var, AtomicInteger atomicInteger, wf2 wf2Var, du2 du2Var, int i, n70 n70Var) {
                    super(2, n70Var);
                    this.s = vn0Var;
                    this.t = atomicInteger;
                    this.u = du2Var;
                    this.v = i;
                    this.r = wf2Var;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0172b) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0172b(this.s, this.t, this.r, this.u, this.v, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    AtomicInteger atomicInteger;
                    Object c = w11.c();
                    int i = this.q;
                    try {
                        if (i == 0) {
                            g52.b(obj);
                            vn0 vn0Var = this.s;
                            a aVar = new a(this.u, this.v);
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
                        if (atomicInteger.decrementAndGet() == 0) {
                            kb2.a.a(this.r, null, 1, null);
                        }
                        return qu2.a;
                    } finally {
                        if (this.t.decrementAndGet() == 0) {
                            kb2.a.a(this.r, null, 1, null);
                        }
                    }
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            public static final class c extends z41 implements jr0 {
                final /* synthetic */ c30 n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(c30 c30Var) {
                    super(0);
                    this.n = c30Var;
                }

                public final void a() {
                    t21.a.a(this.n, null, 1, null);
                }

                @Override // defpackage.jr0
                public /* bridge */ /* synthetic */ Object b() {
                    a();
                    return qu2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(vn0 vn0Var, vn0 vn0Var2, n70 n70Var, hi1 hi1Var) {
                super(2, n70Var);
                this.s = vn0Var;
                this.t = vn0Var2;
                this.u = hi1Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(wf2 wf2Var, n70 n70Var) {
                return ((b) s(wf2Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                b bVar = new b(this.s, this.t, n70Var, this.u);
                bVar.r = obj;
                return bVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                c30 b;
                Object c2 = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    wf2 wf2Var = (wf2) this.r;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    du2 du2Var = new du2(new a(wf2Var, null, this.u));
                    b = e31.b(null, 1, null);
                    int i2 = 0;
                    vn0[] vn0VarArr = {this.s, this.t};
                    int i3 = 0;
                    while (i3 < 2) {
                        wf2 wf2Var2 = wf2Var;
                        wf2Var = wf2Var2;
                        oh.b(wf2Var, b, null, new C0172b(vn0VarArr[i3], atomicInteger, wf2Var2, du2Var, i2, null), 2, null);
                        i3++;
                        atomicInteger = atomicInteger;
                        i2++;
                        du2Var = du2Var;
                    }
                    c cVar = new c(b);
                    this.q = 1;
                    if (wf2Var.X(cVar, this) == c2) {
                        return c2;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(e42 e42Var, rs1 rs1Var, hi1 hi1Var, n70 n70Var) {
            super(2, n70Var);
            this.s = e42Var;
            this.t = rs1Var;
            this.u = hi1Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wf2 wf2Var, n70 n70Var) {
            return ((h) s(wf2Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            h hVar = new h(this.s, this.t, this.u, n70Var);
            hVar.r = obj;
            return hVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                wf2 wf2Var = (wf2) this.r;
                vn0 a2 = vf2.a(new b(this.s.getState(), this.t.u(), null, this.u));
                a aVar = new a(wf2Var);
                this.q = 1;
                if (a2.b(aVar, this) == c) {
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

    public qs1(lr0 lr0Var, Object obj, ws1 ws1Var, d42 d42Var) {
        v11.e(lr0Var, "pagingSourceFactory");
        v11.e(ws1Var, "config");
        this.a = lr0Var;
        this.b = obj;
        this.c = ws1Var;
        this.d = new a50(null, 1, null);
        this.e = new a50(null, 1, null);
        this.f = vf2.a(new d(d42Var, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.ft1 r5, defpackage.n70 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof qs1.e
            if (r0 == 0) goto L13
            r0 = r6
            qs1$e r0 = (qs1.e) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            qs1$e r0 = new qs1$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.q
            ft1 r5 = (defpackage.ft1) r5
            java.lang.Object r0 = r0.p
            qs1 r0 = (defpackage.qs1) r0
            defpackage.g52.b(r6)
            goto L4c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            defpackage.g52.b(r6)
            lr0 r6 = r4.a
            r0.p = r4
            r0.q = r5
            r0.t = r3
            java.lang.Object r6 = r6.g(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            ft1 r6 = (defpackage.ft1) r6
            if (r6 == r5) goto L86
            qs1$f r1 = new qs1$f
            r1.<init>(r0)
            r6.g(r1)
            if (r5 == 0) goto L62
            qs1$g r1 = new qs1$g
            r1.<init>(r0)
            r5.h(r1)
        L62:
            if (r5 == 0) goto L67
            r5.e()
        L67:
            et1 r5 = defpackage.et1.a
            r0 = 3
            boolean r1 = r5.a(r0)
            if (r1 == 0) goto L85
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Generated new PagingSource "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 0
            r5.b(r0, r1, r2)
        L85:
            return r6
        L86:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs1.h(ft1, n70):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final vn0 j(rs1 rs1Var, t21 t21Var, e42 e42Var) {
        return e42Var == null ? rs1Var.u() : ti.a(t21Var, new h(e42Var, rs1Var, new hi1(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.d.b(Boolean.FALSE);
    }

    public final vn0 i() {
        return this.f;
    }

    public final void l() {
        this.d.b(Boolean.TRUE);
    }
}
