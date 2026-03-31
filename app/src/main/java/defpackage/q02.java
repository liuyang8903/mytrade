package defpackage;

import defpackage.jm2;
import defpackage.p02;
import defpackage.p71;
import defpackage.yc1;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q02 {
    private final nv0 a;
    private final Object b;
    private final w02 c;
    private final y50 d;
    private final y50 e;
    private final nr0 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private final r02 a;
        private final g12 b;
        private final p71 c;

        public a(r02 r02Var, g12 g12Var, p71 p71Var) {
            k61.e(r02Var, "snapshot");
            k61.e(p71Var, "job");
            this.a = r02Var;
            this.b = g12Var;
            this.c = p71Var;
        }

        public final p71 a() {
            return this.c;
        }

        public final r02 b() {
            return this.a;
        }

        public final g12 c() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class b implements t01 {
        private final r02 a;
        final /* synthetic */ q02 b;

        public b(q02 q02Var, r02 r02Var) {
            k61.e(r02Var, "pageFetcherSnapshot");
            this.b = q02Var;
            this.a = r02Var;
        }

        @Override // defpackage.t01
        public void a(gd3 gd3Var) {
            k61.e(gd3Var, "viewportHint");
            this.a.o(gd3Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class c implements i73 {
        private final y50 a;
        final /* synthetic */ q02 b;

        public c(q02 q02Var, y50 y50Var) {
            k61.e(y50Var, "retryEventBus");
            this.b = q02Var;
            this.a = y50Var;
        }

        @Override // defpackage.i73
        public void a() {
            this.a.b(b83.a);
        }

        @Override // defpackage.i73
        public void b() {
            this.b.l();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ q02 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ xd2 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(xd2 xd2Var, s80 s80Var) {
                super(2, s80Var);
                this.p = xd2Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, s80Var);
                aVar.o = obj;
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
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = defpackage.l61.e()
                    int r1 = r6.n
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    defpackage.bf2.b(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    java.lang.Object r1 = r6.o
                    or0 r1 = (defpackage.or0) r1
                    defpackage.bf2.b(r7)
                    goto L3a
                L23:
                    defpackage.bf2.b(r7)
                    java.lang.Object r7 = r6.o
                    r1 = r7
                    or0 r1 = (defpackage.or0) r1
                    xd2 r7 = r6.p
                    if (r7 == 0) goto L3d
                    r6.o = r1
                    r6.n = r4
                    java.lang.Object r7 = r7.c(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    wd2$a r7 = (wd2.a) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    wd2$a r5 = wd2.a.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = defpackage.qg.a(r4)
                    r6.o = r2
                    r6.n = r3
                    java.lang.Object r7 = r1.a(r7, r6)
                    if (r7 != r0) goto L53
                L52:
                    return r0
                L53:
                    b83 r7 = defpackage.b83.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: q02.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(or0 or0Var, s80 s80Var) {
                return ((a) create(or0Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements dw0 {
            Object n;
            int o;
            /* synthetic */ Object p;
            /* synthetic */ boolean q;
            final /* synthetic */ xd2 r;
            final /* synthetic */ q02 s;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* synthetic */ class a extends ow0 implements lv0 {
                a(Object obj) {
                    super(0, obj, q02.class, "refresh", "refresh()V", 0);
                }

                @Override // defpackage.lv0
                public /* bridge */ /* synthetic */ Object invoke() {
                    k();
                    return b83.a;
                }

                public final void k() {
                    ((q02) this.n).l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(xd2 xd2Var, q02 q02Var, s80 s80Var) {
                super(3, s80Var);
                this.r = xd2Var;
                this.s = q02Var;
            }

            @Override // defpackage.dw0
            public /* bridge */ /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
                return o((a) obj, ((Boolean) obj2).booleanValue(), (s80) obj3);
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
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instructions count: 308
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: q02.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object o(a aVar, boolean z, s80 s80Var) {
                b bVar = new b(this.r, this.s, s80Var);
                bVar.p = aVar;
                bVar.q = z;
                return bVar.invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class c extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;

            c(s80 s80Var) {
                super(2, s80Var);
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                c cVar = new c(s80Var);
                cVar.o = obj;
                return cVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                p02 p02Var = (p02) this.o;
                e12 e12Var = e12.a;
                if (e12Var.a(2)) {
                    e12Var.b(2, "Sent " + p02Var, null);
                }
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p02 p02Var, s80 s80Var) {
                return ((c) create(p02Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: q02$d$d, reason: collision with other inner class name */
        /* synthetic */ class C0163d implements or0, lw0 {
            final /* synthetic */ dr2 m;

            C0163d(dr2 dr2Var) {
                this.m = dr2Var;
            }

            @Override // defpackage.lw0
            public final cw0 b() {
                return new ow0(2, this.m, dr2.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.or0
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Object a(x02 x02Var, s80 s80Var) {
                Object g = this.m.g(x02Var, s80Var);
                return g == l61.e() ? g : b83.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof or0) && (obj instanceof lw0)) {
                    return k61.a(b(), ((lw0) obj).b());
                }
                return false;
            }

            public final int hashCode() {
                return b().hashCode();
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class e extends nw2 implements dw0 {
            int n;
            private /* synthetic */ Object o;
            /* synthetic */ Object p;
            final /* synthetic */ q02 q;
            final /* synthetic */ xd2 r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(s80 s80Var, q02 q02Var, xd2 xd2Var) {
                super(3, s80Var);
                this.q = q02Var;
                this.r = xd2Var;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    or0 or0Var = (or0) this.o;
                    a aVar = (a) this.p;
                    nr0 E = tr0.E(this.q.j(aVar.b(), aVar.a(), this.r), new c(null));
                    q02 q02Var = this.q;
                    x02 x02Var = new x02(E, new c(q02Var, q02Var.e), new b(this.q, aVar.b()), null, 8, null);
                    this.n = 1;
                    if (or0Var.a(x02Var, this) == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                return b83.a;
            }

            @Override // defpackage.dw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object b(or0 or0Var, Object obj, s80 s80Var) {
                e eVar = new e(s80Var, this.q, this.r);
                eVar.o = or0Var;
                eVar.p = obj;
                return eVar.invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(wd2 wd2Var, q02 q02Var, s80 s80Var) {
            super(2, s80Var);
            this.p = q02Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            d dVar = new d(null, this.p, s80Var);
            dVar.o = obj;
            return dVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e2 = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                dr2 dr2Var = (dr2) this.o;
                nr0 d = sr0.d(tr0.q(sr0.c(tr0.F(this.p.d.a(), new a(null, null)), null, new b(null, this.p, null))), new e(null, this.p, null));
                C0163d c0163d = new C0163d(dr2Var);
                this.n = 1;
                if (d.b(c0163d, this) == e2) {
                    return e2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dr2 dr2Var, s80 s80Var) {
            return ((d) create(dr2Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        e(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return q02.this.h(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class f extends ow0 implements lv0 {
        f(Object obj) {
            super(0, obj, q02.class, "invalidate", "invalidate()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((q02) this.n).k();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class g extends ow0 implements lv0 {
        g(Object obj) {
            super(0, obj, q02.class, "invalidate", "invalidate()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((q02) this.n).k();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class h extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ xd2 p;
        final /* synthetic */ r02 q;
        final /* synthetic */ io1 r;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements or0 {
            final /* synthetic */ dr2 m;

            a(dr2 dr2Var) {
                this.m = dr2Var;
            }

            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(p02 p02Var, s80 s80Var) {
                Object g = this.m.g(p02Var, s80Var);
                return g == l61.e() ? g : b83.a;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ nr0 p;
            final /* synthetic */ nr0 q;
            final /* synthetic */ io1 r;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            public static final class a extends nw2 implements ew0 {
                int n;
                /* synthetic */ Object o;
                /* synthetic */ Object p;
                /* synthetic */ Object q;
                final /* synthetic */ dr2 r;
                final /* synthetic */ io1 s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(dr2 dr2Var, s80 s80Var, io1 io1Var) {
                    super(4, s80Var);
                    this.s = io1Var;
                    this.r = dr2Var;
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        Object obj2 = this.o;
                        Object obj3 = this.p;
                        b30 b30Var = (b30) this.q;
                        dr2 dr2Var = this.r;
                        Object obj4 = (p02) obj3;
                        ad1 ad1Var = (ad1) obj2;
                        if (b30Var == b30.RECEIVER) {
                            obj4 = new p02.c(this.s.d(), ad1Var);
                        } else if (obj4 instanceof p02.b) {
                            p02.b bVar = (p02.b) obj4;
                            this.s.b(bVar.k());
                            obj4 = p02.b.e(bVar, null, null, 0, 0, bVar.k(), ad1Var, 15, null);
                        } else if (obj4 instanceof p02.a) {
                            this.s.c(((p02.a) obj4).c(), yc1.c.b.b());
                        } else {
                            if (!(obj4 instanceof p02.c)) {
                                throw new yv1();
                            }
                            p02.c cVar = (p02.c) obj4;
                            this.s.b(cVar.d());
                            obj4 = new p02.c(cVar.d(), ad1Var);
                        }
                        this.n = 1;
                        if (dr2Var.g(obj4, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    return b83.a;
                }

                @Override // defpackage.ew0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object h(Object obj, Object obj2, b30 b30Var, s80 s80Var) {
                    a aVar = new a(this.r, s80Var, this.s);
                    aVar.o = obj;
                    aVar.p = obj2;
                    aVar.q = b30Var;
                    return aVar.invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: q02$h$b$b, reason: collision with other inner class name */
            public static final class C0164b extends nw2 implements bw0 {
                int n;
                final /* synthetic */ dr2 o;
                final /* synthetic */ nr0 p;
                final /* synthetic */ AtomicInteger q;
                final /* synthetic */ m73 r;
                final /* synthetic */ int s;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: q02$h$b$b$a */
                public static final class a implements or0 {
                    final /* synthetic */ m73 m;
                    final /* synthetic */ int n;

                    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                    /* renamed from: q02$h$b$b$a$a, reason: collision with other inner class name */
                    static final class C0165a extends u80 {
                        /* synthetic */ Object m;
                        int n;

                        C0165a(s80 s80Var) {
                            super(s80Var);
                        }

                        @Override // defpackage.hc
                        public final Object invokeSuspend(Object obj) {
                            this.m = obj;
                            this.n |= Integer.MIN_VALUE;
                            return a.this.a(null, this);
                        }
                    }

                    public a(m73 m73Var, int i) {
                        this.m = m73Var;
                        this.n = i;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
                    
                        if (defpackage.ol3.a(r0) != r1) goto L22;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
                    
                        return r1;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
                    
                        if (r7.a(r2, r6, r0) == r1) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // defpackage.or0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object a(java.lang.Object r6, defpackage.s80 r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof q02.h.b.C0164b.a.C0165a
                            if (r0 == 0) goto L13
                            r0 = r7
                            q02$h$b$b$a$a r0 = (q02.h.b.C0164b.a.C0165a) r0
                            int r1 = r0.n
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.n = r1
                            goto L18
                        L13:
                            q02$h$b$b$a$a r0 = new q02$h$b$b$a$a
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.m
                            java.lang.Object r1 = defpackage.l61.e()
                            int r2 = r0.n
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            defpackage.bf2.b(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L34:
                            defpackage.bf2.b(r7)
                            goto L48
                        L38:
                            defpackage.bf2.b(r7)
                            m73 r7 = r5.m
                            int r2 = r5.n
                            r0.n = r4
                            java.lang.Object r6 = r7.a(r2, r6, r0)
                            if (r6 != r1) goto L48
                            goto L50
                        L48:
                            r0.n = r3
                            java.lang.Object r6 = defpackage.ol3.a(r0)
                            if (r6 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            b83 r6 = defpackage.b83.a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: q02.h.b.C0164b.a.a(java.lang.Object, s80):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0164b(nr0 nr0Var, AtomicInteger atomicInteger, dr2 dr2Var, m73 m73Var, int i, s80 s80Var) {
                    super(2, s80Var);
                    this.p = nr0Var;
                    this.q = atomicInteger;
                    this.r = m73Var;
                    this.s = i;
                    this.o = dr2Var;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0164b(this.p, this.q, this.o, this.r, this.s, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    AtomicInteger atomicInteger;
                    Object e = l61.e();
                    int i = this.n;
                    try {
                        if (i == 0) {
                            bf2.b(obj);
                            nr0 nr0Var = this.p;
                            a aVar = new a(this.r, this.s);
                            this.n = 1;
                            if (nr0Var.b(aVar, this) == e) {
                                return e;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bf2.b(obj);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            jm2.a.a(this.o, null, 1, null);
                        }
                        return b83.a;
                    } finally {
                        if (this.q.decrementAndGet() == 0) {
                            jm2.a.a(this.o, null, 1, null);
                        }
                    }
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0164b) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            public static final class c extends x91 implements lv0 {
                final /* synthetic */ c40 m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(c40 c40Var) {
                    super(0);
                    this.m = c40Var;
                }

                public final void a() {
                    p71.a.a(this.m, null, 1, null);
                }

                @Override // defpackage.lv0
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return b83.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(nr0 nr0Var, nr0 nr0Var2, s80 s80Var, io1 io1Var) {
                super(2, s80Var);
                this.p = nr0Var;
                this.q = nr0Var2;
                this.r = io1Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                b bVar = new b(this.p, this.q, s80Var, this.r);
                bVar.o = obj;
                return bVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                c40 b;
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    dr2 dr2Var = (dr2) this.o;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    m73 m73Var = new m73(new a(dr2Var, null, this.r));
                    b = y71.b(null, 1, null);
                    int i2 = 0;
                    nr0[] nr0VarArr = {this.p, this.q};
                    int i3 = 0;
                    while (i3 < 2) {
                        dr2 dr2Var2 = dr2Var;
                        dr2Var = dr2Var2;
                        ci.b(dr2Var, b, null, new C0164b(nr0VarArr[i3], atomicInteger, dr2Var2, m73Var, i2, null), 2, null);
                        i3++;
                        atomicInteger = atomicInteger;
                        i2++;
                        m73Var = m73Var;
                    }
                    c cVar = new c(b);
                    this.n = 1;
                    if (dr2Var.S(cVar, this) == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(dr2 dr2Var, s80 s80Var) {
                return ((b) create(dr2Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(xd2 xd2Var, r02 r02Var, io1 io1Var, s80 s80Var) {
            super(2, s80Var);
            this.p = xd2Var;
            this.q = r02Var;
            this.r = io1Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            h hVar = new h(this.p, this.q, this.r, s80Var);
            hVar.o = obj;
            return hVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                dr2 dr2Var = (dr2) this.o;
                nr0 a2 = cr2.a(new b(this.p.getState(), this.q.u(), null, this.r));
                a aVar = new a(dr2Var);
                this.n = 1;
                if (a2.b(aVar, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dr2 dr2Var, s80 s80Var) {
            return ((h) create(dr2Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public q02(nv0 nv0Var, Object obj, w02 w02Var, wd2 wd2Var) {
        k61.e(nv0Var, "pagingSourceFactory");
        k61.e(w02Var, "config");
        this.a = nv0Var;
        this.b = obj;
        this.c = w02Var;
        this.d = new y50(null, 1, null);
        this.e = new y50(null, 1, null);
        this.f = cr2.a(new d(wd2Var, this, null));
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
    public final java.lang.Object h(defpackage.f12 r5, defpackage.s80 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof q02.e
            if (r0 == 0) goto L13
            r0 = r6
            q02$e r0 = (q02.e) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            q02$e r0 = new q02$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.n
            f12 r5 = (defpackage.f12) r5
            java.lang.Object r0 = r0.m
            q02 r0 = (defpackage.q02) r0
            defpackage.bf2.b(r6)
            goto L4c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            defpackage.bf2.b(r6)
            nv0 r6 = r4.a
            r0.m = r4
            r0.n = r5
            r0.q = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            f12 r6 = (defpackage.f12) r6
            if (r6 == r5) goto L86
            q02$f r1 = new q02$f
            r1.<init>(r0)
            r6.g(r1)
            if (r5 == 0) goto L62
            q02$g r1 = new q02$g
            r1.<init>(r0)
            r5.h(r1)
        L62:
            if (r5 == 0) goto L67
            r5.e()
        L67:
            e12 r5 = defpackage.e12.a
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q02.h(f12, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nr0 j(r02 r02Var, p71 p71Var, xd2 xd2Var) {
        return xd2Var == null ? r02Var.u() : jj.a(p71Var, new h(xd2Var, r02Var, new io1(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.d.b(Boolean.FALSE);
    }

    public final nr0 i() {
        return this.f;
    }

    public final void l() {
        this.d.b(Boolean.TRUE);
    }
}
