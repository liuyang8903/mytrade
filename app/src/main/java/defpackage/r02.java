package defpackage;

import defpackage.f12;
import defpackage.p02;
import defpackage.p71;
import defpackage.t02;
import defpackage.yc1;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r02 {
    private final Object a;
    private final f12 b;
    private final w02 c;
    private final nr0 d;
    private final yd2 e;
    private final g12 f;
    private final lv0 g;
    private final r01 h;
    private final AtomicBoolean i;
    private final ek j;
    private final t02.a k;
    private final c40 l;
    private final nr0 m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends nw2 implements dw0 {
        int n;
        private /* synthetic */ Object o;
        /* synthetic */ Object p;
        final /* synthetic */ r02 q;
        final /* synthetic */ bd1 r;
        Object s;
        int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s80 s80Var, r02 r02Var, bd1 bd1Var) {
            super(3, s80Var);
            this.q = r02Var;
            this.r = bd1Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00c5, code lost:
        
            if (defpackage.tr0.n(r7, r12, r11) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00c7, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0056, code lost:
        
            if (r5.g(null, r11) == r0) goto L29;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r11.n
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2e
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                defpackage.bf2.b(r12)
                goto Lc8
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1c:
                int r1 = r11.t
                java.lang.Object r5 = r11.s
                no1 r5 = (defpackage.no1) r5
                java.lang.Object r6 = r11.p
                t02$a r6 = (t02.a) r6
                java.lang.Object r7 = r11.o
                or0 r7 = (defpackage.or0) r7
                defpackage.bf2.b(r12)
                goto L59
            L2e:
                defpackage.bf2.b(r12)
                java.lang.Object r12 = r11.o
                r7 = r12
                or0 r7 = (defpackage.or0) r7
                java.lang.Object r12 = r11.p
                java.lang.Number r12 = (java.lang.Number) r12
                int r1 = r12.intValue()
                r02 r12 = r11.q
                t02$a r6 = defpackage.r02.k(r12)
                no1 r5 = t02.a.a(r6)
                r11.o = r7
                r11.p = r6
                r11.s = r5
                r11.t = r1
                r11.n = r3
                java.lang.Object r12 = r5.g(r4, r11)
                if (r12 != r0) goto L59
                goto Lc7
            L59:
                t02 r12 = t02.a.b(r6)     // Catch: java.lang.Throwable -> L7e
                io1 r6 = r12.p()     // Catch: java.lang.Throwable -> L7e
                bd1 r8 = r11.r     // Catch: java.lang.Throwable -> L7e
                yc1 r6 = r6.a(r8)     // Catch: java.lang.Throwable -> L7e
                yc1$c$a r8 = yc1.c.b     // Catch: java.lang.Throwable -> L7e
                yc1$c r9 = r8.a()     // Catch: java.lang.Throwable -> L7e
                boolean r6 = defpackage.k61.a(r6, r9)     // Catch: java.lang.Throwable -> L7e
                r9 = 0
                if (r6 == 0) goto L80
                dx0[] r12 = new defpackage.dx0[r9]     // Catch: java.lang.Throwable -> L7e
                nr0 r12 = defpackage.tr0.x(r12)     // Catch: java.lang.Throwable -> L7e
                r5.e(r4)
                goto Lb9
            L7e:
                r12 = move-exception
                goto Lcb
            L80:
                io1 r6 = r12.p()     // Catch: java.lang.Throwable -> L7e
                bd1 r10 = r11.r     // Catch: java.lang.Throwable -> L7e
                yc1 r6 = r6.a(r10)     // Catch: java.lang.Throwable -> L7e
                boolean r6 = r6 instanceof yc1.a     // Catch: java.lang.Throwable -> L7e
                if (r6 != 0) goto L9b
                io1 r12 = r12.p()     // Catch: java.lang.Throwable -> L7e
                bd1 r6 = r11.r     // Catch: java.lang.Throwable -> L7e
                yc1$c r8 = r8.b()     // Catch: java.lang.Throwable -> L7e
                r12.c(r6, r8)     // Catch: java.lang.Throwable -> L7e
            L9b:
                b83 r12 = defpackage.b83.a     // Catch: java.lang.Throwable -> L7e
                r5.e(r4)
                r02 r12 = r11.q
                r01 r12 = defpackage.r02.e(r12)
                bd1 r5 = r11.r
                nr0 r12 = r12.c(r5)
                if (r1 != 0) goto Laf
                r3 = r9
            Laf:
                nr0 r12 = defpackage.tr0.l(r12, r3)
                r02$e r3 = new r02$e
                r3.<init>(r12, r1)
                r12 = r3
            Lb9:
                r11.o = r4
                r11.p = r4
                r11.s = r4
                r11.n = r2
                java.lang.Object r12 = defpackage.tr0.n(r7, r12, r11)
                if (r12 != r0) goto Lc8
            Lc7:
                return r0
            Lc8:
                b83 r12 = defpackage.b83.a
                return r12
            Lcb:
                r5.e(r4)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: r02.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(or0 or0Var, Object obj, s80 s80Var) {
            b bVar = new b(s80Var, this.q, this.r);
            bVar.o = or0Var;
            bVar.p = obj;
            return bVar.invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements dw0 {
        int n;
        /* synthetic */ Object o;
        /* synthetic */ Object p;
        final /* synthetic */ bd1 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(bd1 bd1Var, s80 s80Var) {
            super(3, s80Var);
            this.q = bd1Var;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            dx0 dx0Var = (dx0) this.o;
            dx0 dx0Var2 = (dx0) this.p;
            return s02.a(dx0Var2, dx0Var, this.q) ? dx0Var2 : dx0Var;
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(dx0 dx0Var, dx0 dx0Var2, s80 s80Var) {
            c cVar = new c(this.q, s80Var);
            cVar.o = dx0Var;
            cVar.p = dx0Var2;
            return cVar.invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d implements or0 {
        final /* synthetic */ bd1 n;

        d(bd1 bd1Var) {
            this.n = bd1Var;
        }

        @Override // defpackage.or0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(dx0 dx0Var, s80 s80Var) {
            Object t = r02.this.t(this.n, dx0Var, s80Var);
            return t == l61.e() ? t : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ int n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: r02$e$a$a, reason: collision with other inner class name */
            public static final class C0167a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0167a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(or0 or0Var, int i) {
                this.m = or0Var;
                this.n = i;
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
                    boolean r0 = r7 instanceof r02.e.a.C0167a
                    if (r0 == 0) goto L13
                    r0 = r7
                    r02$e$a$a r0 = (r02.e.a.C0167a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    r02$e$a$a r0 = new r02$e$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r7)
                    goto L48
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    defpackage.bf2.b(r7)
                    or0 r7 = r5.m
                    gd3 r6 = (defpackage.gd3) r6
                    dx0 r2 = new dx0
                    int r4 = r5.n
                    r2.<init>(r4, r6)
                    r0.n = r3
                    java.lang.Object r6 = r7.a(r2, r0)
                    if (r6 != r1) goto L48
                    return r1
                L48:
                    b83 r6 = defpackage.b83.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: r02.e.a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public e(nr0 nr0Var, int i) {
            this.m = nr0Var;
            this.n = i;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new a(or0Var, this.n), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f extends u80 {
        Object m;
        Object n;
        Object o;
        /* synthetic */ Object p;
        int r;

        f(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return r02.this.r(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class g extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        g(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return r02.this.s(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class h extends u80 {
        int B;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        int x;
        int y;
        /* synthetic */ Object z;

        h(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.z = obj;
            this.B |= Integer.MIN_VALUE;
            return r02.this.t(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class i extends nw2 implements bw0 {
        Object n;
        Object o;
        Object p;
        int q;
        private /* synthetic */ Object r;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ r02 o;
            final /* synthetic */ dr2 p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: r02$i$a$a, reason: collision with other inner class name */
            static final class C0168a implements or0 {
                final /* synthetic */ dr2 m;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: r02$i$a$a$a, reason: collision with other inner class name */
                static final class C0169a extends u80 {
                    /* synthetic */ Object m;
                    int o;

                    C0169a(s80 s80Var) {
                        super(s80Var);
                    }

                    @Override // defpackage.hc
                    public final Object invokeSuspend(Object obj) {
                        this.m = obj;
                        this.o |= Integer.MIN_VALUE;
                        return C0168a.this.a(null, this);
                    }
                }

                C0168a(dr2 dr2Var) {
                    this.m = dr2Var;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
                @Override // defpackage.or0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(defpackage.p02 r5, defpackage.s80 r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof r02.i.a.C0168a.C0169a
                        if (r0 == 0) goto L13
                        r0 = r6
                        r02$i$a$a$a r0 = (r02.i.a.C0168a.C0169a) r0
                        int r1 = r0.o
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.o = r1
                        goto L18
                    L13:
                        r02$i$a$a$a r0 = new r02$i$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.m
                        java.lang.Object r1 = defpackage.l61.e()
                        int r2 = r0.o
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.bf2.b(r6)     // Catch: defpackage.t10 -> L3f
                        goto L3f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        defpackage.bf2.b(r6)
                        dr2 r6 = r4.m     // Catch: defpackage.t10 -> L3f
                        r0.o = r3     // Catch: defpackage.t10 -> L3f
                        java.lang.Object r5 = r6.g(r5, r0)     // Catch: defpackage.t10 -> L3f
                        if (r5 != r1) goto L3f
                        return r1
                    L3f:
                        b83 r5 = defpackage.b83.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: r02.i.a.C0168a.a(p02, s80):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r02 r02Var, dr2 dr2Var, s80 s80Var) {
                super(2, s80Var);
                this.o = r02Var;
                this.p = dr2Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    nr0 j = tr0.j(this.o.j);
                    C0168a c0168a = new C0168a(this.p);
                    this.n = 1;
                    if (j.b(c0168a, this) == e) {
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
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            final /* synthetic */ r02 o;
            final /* synthetic */ ek p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            static final class a implements or0 {
                final /* synthetic */ ek m;

                a(ek ekVar) {
                    this.m = ekVar;
                }

                @Override // defpackage.or0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object a(b83 b83Var, s80 s80Var) {
                    this.m.r(b83Var);
                    return b83.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(r02 r02Var, ek ekVar, s80 s80Var) {
                super(2, s80Var);
                this.o = r02Var;
                this.p = ekVar;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new b(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    nr0 nr0Var = this.o.d;
                    a aVar = new a(this.p);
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
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class c extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ ek p;
            final /* synthetic */ r02 q;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            static final class a implements or0 {
                final /* synthetic */ r02 m;
                final /* synthetic */ w90 n;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: r02$i$c$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C0170a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[bd1.values().length];
                        try {
                            iArr[bd1.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        a = iArr;
                    }
                }

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                static final class b extends u80 {
                    Object m;
                    Object n;
                    Object o;
                    Object p;
                    Object q;
                    Object r;
                    Object s;
                    Object t;
                    /* synthetic */ Object u;
                    int w;

                    b(s80 s80Var) {
                        super(s80Var);
                    }

                    @Override // defpackage.hc
                    public final Object invokeSuspend(Object obj) {
                        this.u = obj;
                        this.w |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(r02 r02Var, w90 w90Var) {
                    this.m = r02Var;
                    this.n = w90Var;
                }

                /* JADX WARN: Code restructure failed: missing block: B:132:0x02f6, code lost:
                
                    if (r1.g(null, r13) == r0) goto L168;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:81:0x040a, code lost:
                
                    if (r1.g(null, r13) == r0) goto L168;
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
                /* JADX WARN: Type inference failed for: r1v1, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v14, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v2, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v3, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v39, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v68, types: [no1] */
                /* JADX WARN: Type inference failed for: r1v86 */
                /* JADX WARN: Type inference failed for: r1v87 */
                /* JADX WARN: Type inference failed for: r1v89 */
                /* JADX WARN: Type inference failed for: r1v90 */
                /* JADX WARN: Type inference failed for: r1v92 */
                /* JADX WARN: Type inference failed for: r1v93 */
                @Override // defpackage.or0
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(defpackage.b83 r13, defpackage.s80 r14) {
                    /*
                        Method dump skipped, instructions count: 1382
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: r02.i.c.a.a(b83, s80):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(ek ekVar, r02 r02Var, s80 s80Var) {
                super(2, s80Var);
                this.p = ekVar;
                this.q = r02Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                c cVar = new c(this.p, this.q, s80Var);
                cVar.o = obj;
                return cVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    w90 w90Var = (w90) this.o;
                    nr0 j = tr0.j(this.p);
                    a aVar = new a(this.q, w90Var);
                    this.n = 1;
                    if (j.b(aVar, this) == e) {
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
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        i(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            i iVar = r02.this.new i(s80Var);
            iVar.r = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00de  */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: r02.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dr2 dr2Var, s80 s80Var) {
            return ((i) create(dr2Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class j extends nw2 implements bw0 {
        Object n;
        Object o;
        int p;
        private /* synthetic */ Object q;

        j(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            j jVar = r02.this.new j(s80Var);
            jVar.q = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
        
            if (r1.a(r2, r6) == r0) goto L17;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r6.p
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                defpackage.bf2.b(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.o
                or0 r1 = (defpackage.or0) r1
                java.lang.Object r2 = r6.n
                no1 r2 = (defpackage.no1) r2
                java.lang.Object r5 = r6.q
                t02$a r5 = (t02.a) r5
                defpackage.bf2.b(r7)
                goto L4d
            L2b:
                defpackage.bf2.b(r7)
                java.lang.Object r7 = r6.q
                r1 = r7
                or0 r1 = (defpackage.or0) r1
                r02 r7 = defpackage.r02.this
                t02$a r5 = defpackage.r02.k(r7)
                no1 r7 = t02.a.a(r5)
                r6.q = r5
                r6.n = r7
                r6.o = r1
                r6.p = r2
                java.lang.Object r2 = r7.g(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                t02 r7 = t02.a.b(r5)     // Catch: java.lang.Throwable -> L73
                io1 r7 = r7.p()     // Catch: java.lang.Throwable -> L73
                ad1 r7 = r7.d()     // Catch: java.lang.Throwable -> L73
                r2.e(r4)
                p02$c r2 = new p02$c
                r2.<init>(r7, r4, r3, r4)
                r6.q = r4
                r6.n = r4
                r6.o = r4
                r6.p = r3
                java.lang.Object r7 = r1.a(r2, r6)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                b83 r7 = defpackage.b83.a
                return r7
            L73:
                r7 = move-exception
                r2.e(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: r02.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((j) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class k extends nw2 implements bw0 {
        int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ r02 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r02 r02Var, s80 s80Var) {
                super(2, s80Var);
                this.p = r02Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, s80Var);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                gd3 gd3Var = (gd3) this.o;
                return qg.a(gd3Var.d() * (-1) > this.p.c.f || gd3Var.c() * (-1) > this.p.c.f);
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(gd3 gd3Var, s80 s80Var) {
                return ((a) create(gd3Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        k(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return r02.this.new k(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 C = tr0.C(r02.this.h.c(bd1.APPEND), r02.this.h.c(bd1.PREPEND));
                a aVar = new a(r02.this, null);
                this.n = 1;
                obj = tr0.u(C, aVar, this);
                if (obj == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            gd3 gd3Var = (gd3) obj;
            if (gd3Var != null) {
                r02 r02Var = r02.this;
                e12 e12Var = e12.a;
                if (e12Var.a(3)) {
                    e12Var.b(3, "Jump triggered on PagingSource " + r02Var.v() + " by " + gd3Var, null);
                }
                r02.this.g.invoke();
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((k) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class l extends nw2 implements bw0 {
        Object n;
        Object o;
        Object p;
        int q;

        l(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return r02.this.new l(s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r6.q
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                defpackage.bf2.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.p
                r02 r1 = (defpackage.r02) r1
                java.lang.Object r3 = r6.o
                no1 r3 = (defpackage.no1) r3
                java.lang.Object r5 = r6.n
                t02$a r5 = (t02.a) r5
                defpackage.bf2.b(r7)
                goto L48
            L2b:
                defpackage.bf2.b(r7)
                r02 r1 = defpackage.r02.this
                t02$a r5 = defpackage.r02.k(r1)
                no1 r7 = t02.a.a(r5)
                r6.n = r5
                r6.o = r7
                r6.p = r1
                r6.q = r3
                java.lang.Object r3 = r7.g(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                t02 r7 = t02.a.b(r5)     // Catch: java.lang.Throwable -> L67
                nr0 r7 = r7.f()     // Catch: java.lang.Throwable -> L67
                r3.e(r4)
                bd1 r3 = defpackage.bd1.PREPEND
                r6.n = r4
                r6.o = r4
                r6.p = r4
                r6.q = r2
                java.lang.Object r7 = defpackage.r02.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                b83 r7 = defpackage.b83.a
                return r7
            L67:
                r7 = move-exception
                r3.e(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: r02.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((l) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class m extends nw2 implements bw0 {
        Object n;
        Object o;
        Object p;
        int q;

        m(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return r02.this.new m(s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r6.q
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                defpackage.bf2.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.p
                r02 r1 = (defpackage.r02) r1
                java.lang.Object r3 = r6.o
                no1 r3 = (defpackage.no1) r3
                java.lang.Object r5 = r6.n
                t02$a r5 = (t02.a) r5
                defpackage.bf2.b(r7)
                goto L48
            L2b:
                defpackage.bf2.b(r7)
                r02 r1 = defpackage.r02.this
                t02$a r5 = defpackage.r02.k(r1)
                no1 r7 = t02.a.a(r5)
                r6.n = r5
                r6.o = r7
                r6.p = r1
                r6.q = r3
                java.lang.Object r3 = r7.g(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                t02 r7 = t02.a.b(r5)     // Catch: java.lang.Throwable -> L67
                nr0 r7 = r7.e()     // Catch: java.lang.Throwable -> L67
                r3.e(r4)
                bd1 r3 = defpackage.bd1.APPEND
                r6.n = r4
                r6.o = r4
                r6.p = r4
                r6.q = r2
                java.lang.Object r7 = defpackage.r02.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                b83 r7 = defpackage.b83.a
                return r7
            L67:
                r7 = move-exception
                r3.e(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: r02.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((m) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public r02(Object obj, f12 f12Var, w02 w02Var, nr0 nr0Var, yd2 yd2Var, g12 g12Var, lv0 lv0Var) {
        c40 b2;
        k61.e(f12Var, "pagingSource");
        k61.e(w02Var, "config");
        k61.e(nr0Var, "retryFlow");
        k61.e(lv0Var, "jumpCallback");
        this.a = obj;
        this.b = f12Var;
        this.c = w02Var;
        this.d = nr0Var;
        this.e = yd2Var;
        this.f = g12Var;
        this.g = lv0Var;
        if (w02Var.f != Integer.MIN_VALUE && !f12Var.b()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.h = new r01();
        this.i = new AtomicBoolean(false);
        this.j = pk.b(-2, null, null, 6, null);
        this.k = new t02.a(w02Var);
        b2 = y71.b(null, 1, null);
        this.l = b2;
        this.m = tr0.F(jj.a(b2, new i(null)), new j(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A(bd1 bd1Var, gd3 gd3Var, s80 s80Var) {
        if (a.a[bd1Var.ordinal()] == 1) {
            Object s = s(s80Var);
            return s == l61.e() ? s : b83.a;
        }
        if (gd3Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.h.a(bd1Var, gd3Var);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(t02 t02Var, bd1 bd1Var, s80 s80Var) {
        yc1 a2 = t02Var.p().a(bd1Var);
        yc1.b bVar = yc1.b.b;
        if (k61.a(a2, bVar)) {
            return b83.a;
        }
        t02Var.p().c(bd1Var, bVar);
        Object g2 = this.j.g(new p02.c(t02Var.p().d(), null), s80Var);
        return g2 == l61.e() ? g2 : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(w90 w90Var) {
        if (this.c.f != Integer.MIN_VALUE) {
            ci.b(w90Var, null, null, new k(null), 3, null);
        }
        ci.b(w90Var, null, null, new l(null), 3, null);
        ci.b(w90Var, null, null, new m(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(nr0 nr0Var, bd1 bd1Var, s80 s80Var) {
        Object b2 = tr0.i(sr0.b(sr0.d(nr0Var, new b(null, this, bd1Var)), new c(bd1Var, null))).b(new d(bd1Var), s80Var);
        return b2 == l61.e() ? b2 : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0170, code lost:
    
        if (r2.g(null, r0) == r1) goto L98;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [no1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [no1] */
    /* JADX WARN: Type inference failed for: r2v35, types: [no1] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v9, types: [no1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(defpackage.s80 r15) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r02.s(s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x036a, code lost:
    
        r0 = r8;
        r8 = r12;
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0464, code lost:
    
        if (r0.g(null, r3) == r4) goto L203;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0336 A[Catch: all -> 0x035a, TRY_LEAVE, TryCatch #6 {all -> 0x035a, blocks: (B:177:0x031d, B:179:0x0336), top: B:176:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0677 A[Catch: all -> 0x0268, TRY_ENTER, TryCatch #5 {all -> 0x0268, blocks: (B:188:0x0234, B:195:0x02e7, B:199:0x024b, B:201:0x025b, B:202:0x026c, B:204:0x0276, B:206:0x028f, B:208:0x0292, B:210:0x02ad, B:213:0x02cb, B:215:0x02e4, B:217:0x0677, B:218:0x067c), top: B:187:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x052d A[Catch: all -> 0x0567, TRY_LEAVE, TryCatch #4 {all -> 0x0567, blocks: (B:72:0x051f, B:74:0x052d), top: B:71:0x051f }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0585 A[Catch: all -> 0x0091, TryCatch #2 {all -> 0x0091, blocks: (B:77:0x055e, B:78:0x056e, B:80:0x0585, B:82:0x0591, B:84:0x0599, B:85:0x05a6, B:86:0x05a0, B:87:0x05a9, B:91:0x05db, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0599 A[Catch: all -> 0x0091, TryCatch #2 {all -> 0x0091, blocks: (B:77:0x055e, B:78:0x056e, B:80:0x0585, B:82:0x0591, B:84:0x0599, B:85:0x05a6, B:86:0x05a0, B:87:0x05a9, B:91:0x05db, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05a0 A[Catch: all -> 0x0091, TryCatch #2 {all -> 0x0091, blocks: (B:77:0x055e, B:78:0x056e, B:80:0x0585, B:82:0x0591, B:84:0x0599, B:85:0x05a6, B:86:0x05a0, B:87:0x05a9, B:91:0x05db, B:144:0x0087, B:147:0x00bd), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [no1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [no1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [no1] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0630 -> B:13:0x0636). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(defpackage.bd1 r19, defpackage.dx0 r20, defpackage.s80 r21) {
        /*
            Method dump skipped, instructions count: 1700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r02.t(bd1, dx0, s80):java.lang.Object");
    }

    private final f12.a x(bd1 bd1Var, Object obj) {
        return f12.a.c.a(bd1Var, obj, bd1Var == bd1.REFRESH ? this.c.d : this.c.a, this.c.c);
    }

    private final String y(bd1 bd1Var, Object obj, f12.b bVar) {
        if (bVar == null) {
            return "End " + bd1Var + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + bd1Var + " with loadKey " + obj + ". Returned " + bVar;
    }

    private final Object z(t02 t02Var, bd1 bd1Var, int i2, int i3) {
        if (i2 == t02Var.j(bd1Var) && !(t02Var.p().a(bd1Var) instanceof yc1.a) && i3 < this.c.b) {
            return bd1Var == bd1.PREPEND ? ((f12.b.a) j20.T(t02Var.m())).k() : ((f12.b.a) j20.e0(t02Var.m())).i();
        }
        return null;
    }

    public final void o(gd3 gd3Var) {
        k61.e(gd3Var, "viewportHint");
        this.h.d(gd3Var);
    }

    public final void p() {
        p71.a.a(this.l, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(defpackage.s80 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof r02.f
            if (r0 == 0) goto L13
            r0 = r6
            r02$f r0 = (r02.f) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            r02$f r0 = new r02$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.p
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.r
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r1 = r0.o
            no1 r1 = (defpackage.no1) r1
            java.lang.Object r2 = r0.n
            t02$a r2 = (t02.a) r2
            java.lang.Object r0 = r0.m
            r02 r0 = (defpackage.r02) r0
            defpackage.bf2.b(r6)
            goto L58
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3e:
            defpackage.bf2.b(r6)
            t02$a r2 = r5.k
            no1 r6 = t02.a.a(r2)
            r0.m = r5
            r0.n = r2
            r0.o = r6
            r0.r = r3
            java.lang.Object r0 = r6.g(r4, r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r0 = r5
            r1 = r6
        L58:
            t02 r6 = t02.a.b(r2)     // Catch: java.lang.Throwable -> L6a
            r01 r0 = r0.h     // Catch: java.lang.Throwable -> L6a
            gd3$a r0 = r0.b()     // Catch: java.lang.Throwable -> L6a
            g12 r6 = r6.g(r0)     // Catch: java.lang.Throwable -> L6a
            r1.e(r4)
            return r6
        L6a:
            r6 = move-exception
            r1.e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r02.r(s80):java.lang.Object");
    }

    public final nr0 u() {
        return this.m;
    }

    public final f12 v() {
        return this.b;
    }

    public final yd2 w() {
        return this.e;
    }
}
