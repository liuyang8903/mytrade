package defpackage;

import defpackage.p02;
import defpackage.p71;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ti {
    private final vq0 a;
    private final lo1 b;
    private final up2 c;
    private final p71 d;
    private final nr0 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: ti$a$a, reason: collision with other inner class name */
        static final class C0183a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;

            C0183a(s80 s80Var) {
                super(2, s80Var);
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0183a c0183a = new C0183a(s80Var);
                c0183a.o = obj;
                return c0183a;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return qg.a(((v21) this.o) != null);
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v21 v21Var, s80 s80Var) {
                return ((C0183a) create(v21Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b implements or0 {
            final /* synthetic */ fd2 m;
            final /* synthetic */ or0 n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: ti$a$b$a, reason: collision with other inner class name */
            static final class C0184a extends u80 {
                Object m;
                Object n;
                /* synthetic */ Object o;
                int q;

                C0184a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return b.this.a(null, this);
                }
            }

            b(fd2 fd2Var, or0 or0Var) {
                this.m = fd2Var;
                this.n = or0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(defpackage.v21 r5, defpackage.s80 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ti.a.b.C0184a
                    if (r0 == 0) goto L13
                    r0 = r6
                    ti$a$b$a r0 = (ti.a.b.C0184a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    ti$a$b$a r0 = new ti$a$b$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.o
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r5 = r0.n
                    v21 r5 = (defpackage.v21) r5
                    java.lang.Object r0 = r0.m
                    ti$a$b r0 = (ti.a.b) r0
                    defpackage.bf2.b(r6)
                    goto L5d
                L31:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L39:
                    defpackage.bf2.b(r6)
                    defpackage.k61.b(r5)
                    int r6 = r5.a()
                    fd2 r2 = r4.m
                    int r2 = r2.m
                    if (r6 <= r2) goto L65
                    or0 r6 = r4.n
                    java.lang.Object r2 = r5.b()
                    r0.m = r4
                    r0.n = r5
                    r0.q = r3
                    java.lang.Object r6 = r6.a(r2, r0)
                    if (r6 != r1) goto L5c
                    return r1
                L5c:
                    r0 = r4
                L5d:
                    fd2 r6 = r0.m
                    int r5 = r5.a()
                    r6.m = r5
                L65:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ti.a.b.a(v21, s80):java.lang.Object");
            }
        }

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = ti.this.new a(s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                or0 or0Var = (or0) this.o;
                fd2 fd2Var = new fd2();
                fd2Var.m = Integer.MIN_VALUE;
                nr0 J = tr0.J(ti.this.c, new C0183a(null));
                b bVar = new b(fd2Var, or0Var);
                this.n = 1;
                if (J.b(bVar, this) == e) {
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
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((a) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ nr0 o;
        final /* synthetic */ ti p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements or0 {
            final /* synthetic */ ti m;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: ti$b$a$a, reason: collision with other inner class name */
            static final class C0185a extends u80 {
                Object m;
                Object n;
                /* synthetic */ Object o;
                int q;

                C0185a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            a(ti tiVar) {
                this.m = tiVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
            
                if (r7.c(r6, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(defpackage.v21 r6, defpackage.s80 r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof ti.b.a.C0185a
                    if (r0 == 0) goto L13
                    r0 = r7
                    ti$b$a$a r0 = (ti.b.a.C0185a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    ti$b$a$a r0 = new ti$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.o
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.q
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.bf2.b(r7)
                    goto L6b
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.n
                    v21 r6 = (defpackage.v21) r6
                    java.lang.Object r2 = r0.m
                    ti$b$a r2 = (ti.b.a) r2
                    defpackage.bf2.b(r7)
                    goto L57
                L40:
                    defpackage.bf2.b(r7)
                    ti r7 = r5.m
                    lo1 r7 = defpackage.ti.b(r7)
                    r0.m = r5
                    r0.n = r6
                    r0.q = r4
                    java.lang.Object r7 = r7.a(r6, r0)
                    if (r7 != r1) goto L56
                    goto L6a
                L56:
                    r2 = r5
                L57:
                    ti r7 = r2.m
                    vq0 r7 = defpackage.ti.c(r7)
                    r2 = 0
                    r0.m = r2
                    r0.n = r2
                    r0.q = r3
                    java.lang.Object r6 = r7.c(r6, r0)
                    if (r6 != r1) goto L6b
                L6a:
                    return r1
                L6b:
                    b83 r6 = defpackage.b83.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ti.b.a.a(v21, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(nr0 nr0Var, ti tiVar, s80 s80Var) {
            super(2, s80Var);
            this.o = nr0Var;
            this.p = tiVar;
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
                nr0 L = tr0.L(this.o);
                a aVar = new a(this.p);
                this.n = 1;
                if (L.b(aVar, this) == e) {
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
    static final class c extends x91 implements nv0 {
        c() {
            super(1);
        }

        public final void a(Throwable th) {
            ti.this.b.g(null);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        Object n;
        int o;
        private /* synthetic */ Object p;

        d(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            d dVar = ti.this.new d(s80Var);
            dVar.p = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:9:0x005a  */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r4.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.n
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.p
                or0 r3 = (defpackage.or0) r3
                defpackage.bf2.b(r5)
                goto L54
            L1a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L22:
                java.lang.Object r1 = r4.p
                or0 r1 = (defpackage.or0) r1
                defpackage.bf2.b(r5)
                goto L43
            L2a:
                defpackage.bf2.b(r5)
                java.lang.Object r5 = r4.p
                r1 = r5
                or0 r1 = (defpackage.or0) r1
                ti r5 = defpackage.ti.this
                vq0 r5 = defpackage.ti.c(r5)
                r4.p = r1
                r4.o = r3
                java.lang.Object r5 = r5.b(r4)
                if (r5 != r0) goto L43
                goto L6c
            L43:
                java.util.List r5 = (java.util.List) r5
                ti r3 = defpackage.ti.this
                p71 r3 = defpackage.ti.a(r3)
                r3.start()
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L54:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6d
                java.lang.Object r5 = r1.next()
                v21 r5 = (defpackage.v21) r5
                r4.p = r3
                r4.n = r1
                r4.o = r2
                java.lang.Object r5 = r3.a(r5, r4)
                if (r5 != r0) goto L54
            L6c:
                return r0
            L6d:
                b83 r5 = defpackage.b83.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ti.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((d) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public ti(nr0 nr0Var, w90 w90Var) {
        p71 b2;
        k61.e(nr0Var, "src");
        k61.e(w90Var, "scope");
        this.a = new vq0();
        lo1 a2 = wp2.a(1, Integer.MAX_VALUE, th.m);
        this.b = a2;
        this.c = tr0.G(a2, new d(null));
        b2 = ci.b(w90Var, null, aa0.n, new b(nr0Var, this, null), 1, null);
        b2.h0(new c());
        this.d = b2;
        this.e = tr0.v(new a(null));
    }

    public final void e() {
        p71.a.a(this.d, null, 1, null);
    }

    public final p02.b f() {
        return this.a.a();
    }

    public final nr0 g() {
        return this.e;
    }
}
