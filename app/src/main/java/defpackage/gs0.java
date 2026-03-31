package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class gs0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ iq2 o;
        final /* synthetic */ nr0 p;
        final /* synthetic */ lo1 q;
        final /* synthetic */ Object r;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: gs0$a$a, reason: collision with other inner class name */
        static final class C0096a extends nw2 implements bw0 {
            int n;
            /* synthetic */ int o;

            C0096a(s80 s80Var) {
                super(2, s80Var);
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0096a c0096a = new C0096a(s80Var);
                c0096a.o = ((Number) obj).intValue();
                return c0096a;
            }

            @Override // defpackage.bw0
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return o(((Number) obj).intValue(), (s80) obj2);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return qg.a(this.o > 0);
            }

            public final Object o(int i, s80 s80Var) {
                return ((C0096a) create(Integer.valueOf(i), s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ nr0 p;
            final /* synthetic */ lo1 q;
            final /* synthetic */ Object r;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: gs0$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0097a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[gq2.values().length];
                    try {
                        iArr[gq2.m.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[gq2.n.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[gq2.o.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(nr0 nr0Var, lo1 lo1Var, Object obj, s80 s80Var) {
                super(2, s80Var);
                this.p = nr0Var;
                this.q = lo1Var;
                this.r = obj;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                b bVar = new b(this.p, this.q, this.r, s80Var);
                bVar.o = obj;
                return bVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    int i2 = C0097a.a[((gq2) this.o).ordinal()];
                    if (i2 == 1) {
                        nr0 nr0Var = this.p;
                        lo1 lo1Var = this.q;
                        this.n = 1;
                        if (nr0Var.b(lo1Var, this) == e) {
                            return e;
                        }
                    } else if (i2 != 2) {
                        if (i2 != 3) {
                            throw new yv1();
                        }
                        Object obj2 = this.r;
                        if (obj2 == wp2.a) {
                            this.q.e();
                        } else {
                            qg.a(this.q.g(obj2));
                        }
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
            public final Object invoke(gq2 gq2Var, s80 s80Var) {
                return ((b) create(gq2Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(iq2 iq2Var, nr0 nr0Var, lo1 lo1Var, Object obj, s80 s80Var) {
            super(2, s80Var);
            this.o = iq2Var;
            this.p = nr0Var;
            this.q = lo1Var;
            this.r = obj;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, this.p, this.q, this.r, s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        
            if (r8.b(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
        
            if (r8.b(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
        
            if (defpackage.tr0.s(r8, r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
        
            if (defpackage.tr0.h(r8, r1, r7) == r0) goto L28;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r7.n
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
                defpackage.bf2.b(r8)
                goto L5c
            L21:
                defpackage.bf2.b(r8)
                goto L8d
            L25:
                defpackage.bf2.b(r8)
                iq2 r8 = r7.o
                iq2$a r1 = defpackage.iq2.a
                iq2 r6 = r1.a()
                if (r8 != r6) goto L3f
                nr0 r8 = r7.p
                lo1 r1 = r7.q
                r7.n = r5
                java.lang.Object r8 = r8.b(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                iq2 r8 = r7.o
                iq2 r1 = r1.b()
                r5 = 0
                if (r8 != r1) goto L69
                lo1 r8 = r7.q
                lt2 r8 = r8.j()
                gs0$a$a r1 = new gs0$a$a
                r1.<init>(r5)
                r7.n = r4
                java.lang.Object r8 = defpackage.tr0.s(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                nr0 r8 = r7.p
                lo1 r1 = r7.q
                r7.n = r3
                java.lang.Object r8 = r8.b(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                iq2 r8 = r7.o
                lo1 r1 = r7.q
                lt2 r1 = r1.j()
                nr0 r8 = r8.a(r1)
                nr0 r8 = defpackage.tr0.k(r8)
                gs0$a$b r1 = new gs0$a$b
                nr0 r3 = r7.p
                lo1 r4 = r7.q
                java.lang.Object r6 = r7.r
                r1.<init>(r3, r4, r6, r5)
                r7.n = r2
                java.lang.Object r8 = defpackage.tr0.h(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                b83 r8 = defpackage.b83.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: gs0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final up2 a(lo1 lo1Var) {
        return new xc2(lo1Var, null);
    }

    public static final lt2 b(mo1 mo1Var) {
        return new yc2(mo1Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r3 == 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final defpackage.hq2 c(defpackage.nr0 r7, int r8) {
        /*
            ek$a r0 = defpackage.ek.a
            int r0 = r0.a()
            int r0 = defpackage.jc2.a(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof defpackage.hk
            if (r1 == 0) goto L3c
            r1 = r7
            hk r1 = (defpackage.hk) r1
            nr0 r2 = r1.l()
            if (r2 == 0) goto L3c
            hq2 r7 = new hq2
            int r3 = r1.n
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            th r4 = r1.o
            th r5 = defpackage.th.m
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = r6
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            th r8 = r1.o
            f90 r1 = r1.m
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            hq2 r8 = new hq2
            th r1 = defpackage.th.m
            fk0 r2 = defpackage.fk0.m
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs0.c(nr0, int):hq2");
    }

    private static final p71 d(w90 w90Var, f90 f90Var, nr0 nr0Var, lo1 lo1Var, iq2 iq2Var, Object obj) {
        return ai.a(w90Var, f90Var, k61.a(iq2Var, iq2.a.a()) ? aa0.m : aa0.p, new a(iq2Var, nr0Var, lo1Var, obj, null));
    }

    public static final up2 e(up2 up2Var, bw0 bw0Var) {
        return new pv2(up2Var, bw0Var);
    }

    public static final up2 f(nr0 nr0Var, w90 w90Var, iq2 iq2Var, int i) {
        hq2 c = c(nr0Var, i);
        lo1 a2 = wp2.a(i, c.b, c.c);
        return new xc2(a2, d(w90Var, c.d, c.a, a2, iq2Var, wp2.a));
    }
}
