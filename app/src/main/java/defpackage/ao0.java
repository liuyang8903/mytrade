package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ao0 {
    private static final Object a = new Object();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ vn0 s;
        final /* synthetic */ bs0 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ao0$a$a, reason: collision with other inner class name */
        static final class C0059a implements wn0 {
            final /* synthetic */ p32 m;
            final /* synthetic */ bs0 n;
            final /* synthetic */ wn0 o;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ao0$a$a$a, reason: collision with other inner class name */
            static final class C0060a extends p70 {
                Object p;
                Object q;
                /* synthetic */ Object r;
                int t;

                C0060a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.r = obj;
                    this.t |= Integer.MIN_VALUE;
                    return C0059a.this.a(null, this);
                }
            }

            C0059a(p32 p32Var, bs0 bs0Var, wn0 wn0Var) {
                this.m = p32Var;
                this.n = bs0Var;
                this.o = wn0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
            
                if (r8.a(r9, r0) == r1) goto L26;
             */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.n70 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof ao0.a.C0059a.C0060a
                    if (r0 == 0) goto L13
                    r0 = r9
                    ao0$a$a$a r0 = (ao0.a.C0059a.C0060a) r0
                    int r1 = r0.t
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.t = r1
                    goto L18
                L13:
                    ao0$a$a$a r0 = new ao0$a$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.r
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.t
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.g52.b(r9)
                    goto L7f
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.q
                    p32 r8 = (defpackage.p32) r8
                    java.lang.Object r2 = r0.p
                    ao0$a$a r2 = (ao0.a.C0059a) r2
                    defpackage.g52.b(r9)
                    goto L66
                L40:
                    defpackage.g52.b(r9)
                    p32 r9 = r7.m
                    java.lang.Object r2 = r9.m
                    java.lang.Object r5 = defpackage.ao0.a()
                    if (r2 != r5) goto L4f
                    r2 = r7
                    goto L69
                L4f:
                    bs0 r2 = r7.n
                    p32 r5 = r7.m
                    java.lang.Object r5 = r5.m
                    r0.p = r7
                    r0.q = r9
                    r0.t = r4
                    java.lang.Object r8 = r2.f(r5, r8, r0)
                    if (r8 != r1) goto L62
                    goto L7e
                L62:
                    r2 = r9
                    r9 = r8
                    r8 = r2
                    r2 = r7
                L66:
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L69:
                    r9.m = r8
                    wn0 r8 = r2.o
                    p32 r9 = r2.m
                    java.lang.Object r9 = r9.m
                    r2 = 0
                    r0.p = r2
                    r0.q = r2
                    r0.t = r3
                    java.lang.Object r8 = r8.a(r9, r0)
                    if (r8 != r1) goto L7f
                L7e:
                    return r1
                L7f:
                    qu2 r8 = defpackage.qu2.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: ao0.a.C0059a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(vn0 vn0Var, bs0 bs0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = vn0Var;
            this.t = bs0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((a) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, this.t, n70Var);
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
                p32 p32Var = new p32();
                p32Var.m = ao0.a;
                vn0 vn0Var = this.s;
                C0059a c0059a = new C0059a(p32Var, this.t, wn0Var);
                this.q = 1;
                if (vn0Var.b(c0059a, this) == c) {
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
        Object q;
        int r;
        private /* synthetic */ Object s;
        final /* synthetic */ Object t;
        final /* synthetic */ vn0 u;
        final /* synthetic */ bs0 v;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a implements wn0 {
            final /* synthetic */ p32 m;
            final /* synthetic */ bs0 n;
            final /* synthetic */ wn0 o;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ao0$b$a$a, reason: collision with other inner class name */
            static final class C0061a extends p70 {
                Object p;
                Object q;
                /* synthetic */ Object r;
                int t;

                C0061a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.r = obj;
                    this.t |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            a(p32 p32Var, bs0 bs0Var, wn0 wn0Var) {
                this.m = p32Var;
                this.n = bs0Var;
                this.o = wn0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
            
                if (r7.a(r8, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r7, defpackage.n70 r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof ao0.b.a.C0061a
                    if (r0 == 0) goto L13
                    r0 = r8
                    ao0$b$a$a r0 = (ao0.b.a.C0061a) r0
                    int r1 = r0.t
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.t = r1
                    goto L18
                L13:
                    ao0$b$a$a r0 = new ao0$b$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.r
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.t
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.g52.b(r8)
                    goto L70
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.q
                    p32 r7 = (defpackage.p32) r7
                    java.lang.Object r2 = r0.p
                    ao0$b$a r2 = (ao0.b.a) r2
                    defpackage.g52.b(r8)
                    goto L5a
                L40:
                    defpackage.g52.b(r8)
                    p32 r8 = r6.m
                    bs0 r2 = r6.n
                    java.lang.Object r5 = r8.m
                    r0.p = r6
                    r0.q = r8
                    r0.t = r4
                    java.lang.Object r7 = r2.f(r5, r7, r0)
                    if (r7 != r1) goto L56
                    goto L6f
                L56:
                    r2 = r8
                    r8 = r7
                    r7 = r2
                    r2 = r6
                L5a:
                    r7.m = r8
                    wn0 r7 = r2.o
                    p32 r8 = r2.m
                    java.lang.Object r8 = r8.m
                    r2 = 0
                    r0.p = r2
                    r0.q = r2
                    r0.t = r3
                    java.lang.Object r7 = r7.a(r8, r0)
                    if (r7 != r1) goto L70
                L6f:
                    return r1
                L70:
                    qu2 r7 = defpackage.qu2.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ao0.b.a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, vn0 vn0Var, bs0 bs0Var, n70 n70Var) {
            super(2, n70Var);
            this.t = obj;
            this.u = vn0Var;
            this.v = bs0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((b) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = new b(this.t, this.u, this.v, n70Var);
            bVar.s = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
        
            if (r7.b(r4, r6) == r0) goto L16;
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
                int r1 = r6.r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.g52.b(r7)
                goto L5b
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.q
                p32 r1 = (defpackage.p32) r1
                java.lang.Object r3 = r6.s
                wn0 r3 = (defpackage.wn0) r3
                defpackage.g52.b(r7)
                goto L44
            L26:
                defpackage.g52.b(r7)
                java.lang.Object r7 = r6.s
                wn0 r7 = (defpackage.wn0) r7
                p32 r1 = new p32
                r1.<init>()
                java.lang.Object r4 = r6.t
                r1.m = r4
                r6.s = r7
                r6.q = r1
                r6.r = r3
                java.lang.Object r3 = r7.a(r4, r6)
                if (r3 != r0) goto L43
                goto L5a
            L43:
                r3 = r7
            L44:
                vn0 r7 = r6.u
                ao0$b$a r4 = new ao0$b$a
                bs0 r5 = r6.v
                r4.<init>(r1, r5, r3)
                r1 = 0
                r6.s = r1
                r6.q = r1
                r6.r = r2
                java.lang.Object r7 = r7.b(r4, r6)
                if (r7 != r0) goto L5b
            L5a:
                return r0
            L5b:
                qu2 r7 = defpackage.qu2.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ao0.b.x(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ vn0 s;
        final /* synthetic */ bs0 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;
            final /* synthetic */ bs0 s;
            final /* synthetic */ rj t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(bs0 bs0Var, rj rjVar, n70 n70Var) {
                super(2, n70Var);
                this.s = bs0Var;
                this.t = rjVar;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(Object obj, n70 n70Var) {
                return ((a) s(obj, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, this.t, n70Var);
                aVar.r = obj;
                return aVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    Object obj2 = this.r;
                    bs0 bs0Var = this.s;
                    rj rjVar = this.t;
                    this.q = 1;
                    if (bs0Var.f(rjVar, obj2, this) == c) {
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
        c(vn0 vn0Var, bs0 bs0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = vn0Var;
            this.t = bs0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wf2 wf2Var, n70 n70Var) {
            return ((c) s(wf2Var, n70Var)).x(qu2.a);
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
                wf2 wf2Var = (wf2) this.r;
                vn0 vn0Var = this.s;
                a aVar = new a(this.t, new rj(wf2Var), null);
                this.q = 1;
                if (bo0.h(vn0Var, aVar, this) == c) {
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

    public static final vn0 b(vn0 vn0Var, bs0 bs0Var) {
        v11.e(vn0Var, "<this>");
        v11.e(bs0Var, "operation");
        return bo0.t(new a(vn0Var, bs0Var, null));
    }

    public static final vn0 c(vn0 vn0Var, Object obj, bs0 bs0Var) {
        v11.e(vn0Var, "<this>");
        v11.e(bs0Var, "operation");
        return bo0.t(new b(obj, vn0Var, bs0Var, null));
    }

    public static final vn0 d(vn0 vn0Var, bs0 bs0Var) {
        v11.e(vn0Var, "<this>");
        v11.e(bs0Var, "transform");
        return vf2.a(new c(vn0Var, bs0Var, null));
    }
}
