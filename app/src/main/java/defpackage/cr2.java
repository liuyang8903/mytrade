package defpackage;

import defpackage.jm2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class cr2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ bw0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: cr2$a$a, reason: collision with other inner class name */
        static final class C0083a extends nw2 implements bw0 {
            Object n;
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ or0 q;
            final /* synthetic */ bw0 r;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: cr2$a$a$a, reason: collision with other inner class name */
            static final class C0084a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ ek o;
                final /* synthetic */ bw0 p;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: cr2$a$a$a$a, reason: collision with other inner class name */
                static final class C0085a extends nw2 implements bw0 {
                    int n;
                    private /* synthetic */ Object o;
                    final /* synthetic */ ek p;
                    final /* synthetic */ bw0 q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0085a(ek ekVar, bw0 bw0Var, s80 s80Var) {
                        super(2, s80Var);
                        this.p = ekVar;
                        this.q = bw0Var;
                    }

                    @Override // defpackage.hc
                    public final s80 create(Object obj, s80 s80Var) {
                        C0085a c0085a = new C0085a(this.p, this.q, s80Var);
                        c0085a.o = obj;
                        return c0085a;
                    }

                    @Override // defpackage.hc
                    public final Object invokeSuspend(Object obj) {
                        Object e = l61.e();
                        int i = this.n;
                        if (i == 0) {
                            bf2.b(obj);
                            er2 er2Var = new er2((w90) this.o, this.p);
                            bw0 bw0Var = this.q;
                            this.n = 1;
                            if (bw0Var.invoke(er2Var, this) == e) {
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
                        return ((C0085a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0084a(ek ekVar, bw0 bw0Var, s80 s80Var) {
                    super(2, s80Var);
                    this.o = ekVar;
                    this.p = bw0Var;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0084a(this.o, this.p, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    try {
                        if (i == 0) {
                            bf2.b(obj);
                            C0085a c0085a = new C0085a(this.o, this.p, null);
                            this.n = 1;
                            if (x90.d(c0085a, this) == e) {
                                return e;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bf2.b(obj);
                        }
                        jm2.a.a(this.o, null, 1, null);
                    } catch (Throwable th) {
                        this.o.m(th);
                    }
                    return b83.a;
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0084a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0083a(or0 or0Var, bw0 bw0Var, s80 s80Var) {
                super(2, s80Var);
                this.q = or0Var;
                this.r = bw0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0083a c0083a = new C0083a(this.q, this.r, s80Var);
                c0083a.p = obj;
                return c0083a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
            
                if (r6.a(r13, r12) == r0) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007b -> B:6:0x001a). Please report as a decompilation issue!!! */
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = defpackage.l61.e()
                    int r1 = r12.o
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L25
                    if (r1 != r2) goto L1d
                    java.lang.Object r1 = r12.n
                    ok r1 = (defpackage.ok) r1
                    java.lang.Object r5 = r12.p
                    p71 r5 = (defpackage.p71) r5
                    defpackage.bf2.b(r13)
                L1a:
                    r13 = r1
                    r1 = r5
                    goto L52
                L1d:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L25:
                    java.lang.Object r1 = r12.n
                    ok r1 = (defpackage.ok) r1
                    java.lang.Object r5 = r12.p
                    p71 r5 = (defpackage.p71) r5
                    defpackage.bf2.b(r13)
                    goto L63
                L31:
                    defpackage.bf2.b(r13)
                    java.lang.Object r13 = r12.p
                    r5 = r13
                    w90 r5 = (defpackage.w90) r5
                    r13 = 0
                    r1 = 6
                    ek r13 = defpackage.pk.b(r13, r4, r4, r1, r4)
                    cr2$a$a$a r8 = new cr2$a$a$a
                    bw0 r1 = r12.r
                    r8.<init>(r13, r1, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    p71 r1 = defpackage.ai.b(r5, r6, r7, r8, r9, r10)
                    ok r13 = r13.iterator()
                L52:
                    r12.p = r1
                    r12.n = r13
                    r12.o = r3
                    java.lang.Object r5 = r13.b(r12)
                    if (r5 != r0) goto L5f
                    goto L7d
                L5f:
                    r11 = r1
                    r1 = r13
                    r13 = r5
                    r5 = r11
                L63:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto L7e
                    java.lang.Object r13 = r1.next()
                    or0 r6 = r12.q
                    r12.p = r5
                    r12.n = r1
                    r12.o = r2
                    java.lang.Object r13 = r6.a(r13, r12)
                    if (r13 != r0) goto L1a
                L7d:
                    return r0
                L7e:
                    p71.a.a(r5, r4, r3, r4)
                    b83 r13 = defpackage.b83.a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: cr2.a.C0083a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0083a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(bw0 bw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = bw0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                C0083a c0083a = new C0083a((or0) this.o, this.p, null);
                this.n = 1;
                if (x90.d(c0083a, this) == e) {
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

    public static final nr0 a(bw0 bw0Var) {
        k61.e(bw0Var, "block");
        return xr0.b(tr0.v(new a(bw0Var, null)), -2, null, 2, null);
    }
}
