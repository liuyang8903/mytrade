package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class mo0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ cf2 r;
        final /* synthetic */ vn0 s;
        final /* synthetic */ ii1 t;
        final /* synthetic */ Object u;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: mo0$a$a, reason: collision with other inner class name */
        static final class C0118a extends mk2 implements zr0 {
            int q;
            /* synthetic */ int r;

            C0118a(n70 n70Var) {
                super(2, n70Var);
            }

            public final Object B(int i, n70 n70Var) {
                return ((C0118a) s(Integer.valueOf(i), n70Var)).x(qu2.a);
            }

            @Override // defpackage.zr0
            public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
                return B(((Number) obj).intValue(), (n70) obj2);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                C0118a c0118a = new C0118a(n70Var);
                c0118a.r = ((Number) obj).intValue();
                return c0118a;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return ig.a(this.r > 0);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;
            final /* synthetic */ vn0 s;
            final /* synthetic */ ii1 t;
            final /* synthetic */ Object u;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: mo0$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0119a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[af2.values().length];
                    try {
                        iArr[af2.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[af2.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[af2.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(vn0 vn0Var, ii1 ii1Var, Object obj, n70 n70Var) {
                super(2, n70Var);
                this.s = vn0Var;
                this.t = ii1Var;
                this.u = obj;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(af2 af2Var, n70 n70Var) {
                return ((b) s(af2Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                b bVar = new b(this.s, this.t, this.u, n70Var);
                bVar.r = obj;
                return bVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    int i2 = C0119a.a[((af2) this.r).ordinal()];
                    if (i2 == 1) {
                        vn0 vn0Var = this.s;
                        ii1 ii1Var = this.t;
                        this.q = 1;
                        if (vn0Var.b(ii1Var, this) == c) {
                            return c;
                        }
                    } else if (i2 == 3) {
                        Object obj2 = this.u;
                        if (obj2 == te2.a) {
                            this.t.j();
                        } else {
                            this.t.l(obj2);
                        }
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
        a(cf2 cf2Var, vn0 vn0Var, ii1 ii1Var, Object obj, n70 n70Var) {
            super(2, n70Var);
            this.r = cf2Var;
            this.s = vn0Var;
            this.t = ii1Var;
            this.u = obj;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new a(this.r, this.s, this.t, this.u, n70Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        
            if (r8.b(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
        
            if (r8.b(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
        
            if (defpackage.bo0.r(r8, r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
        
            if (defpackage.bo0.h(r8, r1, r7) == r0) goto L28;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r7.q
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                defpackage.g52.b(r8)
                goto L5c
            L21:
                defpackage.g52.b(r8)
                goto L8d
            L25:
                defpackage.g52.b(r8)
                cf2 r8 = r7.r
                cf2$a r1 = defpackage.cf2.a
                cf2 r6 = r1.a()
                if (r8 != r6) goto L3f
                vn0 r8 = r7.s
                ii1 r1 = r7.t
                r7.q = r5
                java.lang.Object r8 = r8.b(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                cf2 r8 = r7.r
                cf2 r1 = r1.b()
                r5 = 0
                if (r8 != r1) goto L69
                ii1 r8 = r7.t
                oh2 r8 = r8.n()
                mo0$a$a r1 = new mo0$a$a
                r1.<init>(r5)
                r7.q = r4
                java.lang.Object r8 = defpackage.bo0.r(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                vn0 r8 = r7.s
                ii1 r1 = r7.t
                r7.q = r3
                java.lang.Object r8 = r8.b(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                cf2 r8 = r7.r
                ii1 r1 = r7.t
                oh2 r1 = r1.n()
                vn0 r8 = r8.a(r1)
                vn0 r8 = defpackage.bo0.k(r8)
                mo0$a$b r1 = new mo0$a$b
                vn0 r3 = r7.s
                ii1 r4 = r7.t
                java.lang.Object r6 = r7.u
                r1.<init>(r3, r4, r6, r5)
                r7.q = r2
                java.lang.Object r8 = defpackage.bo0.h(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                qu2 r8 = defpackage.qu2.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: mo0.a.x(java.lang.Object):java.lang.Object");
        }
    }

    public static final re2 a(ii1 ii1Var) {
        return new h32(ii1Var, null);
    }

    public static final oh2 b(ji1 ji1Var) {
        return new i32(ji1Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r3 == 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final defpackage.bf2 c(defpackage.vn0 r7, int r8) {
        /*
            mj$a r0 = defpackage.mj.a
            int r0 = r0.a()
            int r0 = defpackage.z22.a(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof defpackage.pj
            if (r1 == 0) goto L3c
            r1 = r7
            pj r1 = (defpackage.pj) r1
            vn0 r2 = r1.i()
            if (r2 == 0) goto L3c
            bf2 r7 = new bf2
            int r3 = r1.n
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            jh r4 = r1.o
            jh r5 = defpackage.jh.SUSPEND
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = 0
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            jh r8 = r1.o
            z70 r1 = r1.m
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            bf2 r8 = new bf2
            jh r1 = defpackage.jh.SUSPEND
            sh0 r2 = defpackage.sh0.m
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo0.c(vn0, int):bf2");
    }

    private static final t21 d(l80 l80Var, z70 z70Var, vn0 vn0Var, ii1 ii1Var, cf2 cf2Var, Object obj) {
        return nh.a(l80Var, z70Var, v11.a(cf2Var, cf2.a.a()) ? p80.DEFAULT : p80.UNDISPATCHED, new a(cf2Var, vn0Var, ii1Var, obj, null));
    }

    public static final re2 e(re2 re2Var, zr0 zr0Var) {
        return new qj2(re2Var, zr0Var);
    }

    public static final re2 f(vn0 vn0Var, l80 l80Var, cf2 cf2Var, int i) {
        bf2 c = c(vn0Var, i);
        ii1 a2 = te2.a(i, c.b, c.c);
        return new h32(a2, d(l80Var, c.d, c.a, a2, cf2Var, te2.a));
    }
}
