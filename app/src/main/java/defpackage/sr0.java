package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sr0 {
    private static final Object a = new Object();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ nr0 p;
        final /* synthetic */ dw0 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: sr0$a$a, reason: collision with other inner class name */
        static final class C0179a implements or0 {
            final /* synthetic */ hd2 m;
            final /* synthetic */ dw0 n;
            final /* synthetic */ or0 o;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: sr0$a$a$a, reason: collision with other inner class name */
            static final class C0180a extends u80 {
                Object m;
                Object n;
                /* synthetic */ Object o;
                int q;

                C0180a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0179a.this.a(null, this);
                }
            }

            C0179a(hd2 hd2Var, dw0 dw0Var, or0 or0Var) {
                this.m = hd2Var;
                this.n = dw0Var;
                this.o = or0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
            
                if (r8.a(r9, r0) == r1) goto L26;
             */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof sr0.a.C0179a.C0180a
                    if (r0 == 0) goto L13
                    r0 = r9
                    sr0$a$a$a r0 = (sr0.a.C0179a.C0180a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    sr0$a$a$a r0 = new sr0$a$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.o
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.q
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.bf2.b(r9)
                    goto L7f
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.n
                    hd2 r8 = (defpackage.hd2) r8
                    java.lang.Object r2 = r0.m
                    sr0$a$a r2 = (sr0.a.C0179a) r2
                    defpackage.bf2.b(r9)
                    goto L66
                L40:
                    defpackage.bf2.b(r9)
                    hd2 r9 = r7.m
                    java.lang.Object r2 = r9.m
                    java.lang.Object r5 = defpackage.sr0.a()
                    if (r2 != r5) goto L4f
                    r2 = r7
                    goto L69
                L4f:
                    dw0 r2 = r7.n
                    hd2 r5 = r7.m
                    java.lang.Object r5 = r5.m
                    r0.m = r7
                    r0.n = r9
                    r0.q = r4
                    java.lang.Object r8 = r2.b(r5, r8, r0)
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
                    or0 r8 = r2.o
                    hd2 r9 = r2.m
                    java.lang.Object r9 = r9.m
                    r2 = 0
                    r0.m = r2
                    r0.n = r2
                    r0.q = r3
                    java.lang.Object r8 = r8.a(r9, r0)
                    if (r8 != r1) goto L7f
                L7e:
                    return r1
                L7f:
                    b83 r8 = defpackage.b83.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: sr0.a.C0179a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nr0 nr0Var, dw0 dw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = nr0Var;
            this.q = dw0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, s80Var);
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
                hd2 hd2Var = new hd2();
                hd2Var.m = sr0.a;
                nr0 nr0Var = this.p;
                C0179a c0179a = new C0179a(hd2Var, this.q, or0Var);
                this.n = 1;
                if (nr0Var.b(c0179a, this) == e) {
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
        Object n;
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Object q;
        final /* synthetic */ nr0 r;
        final /* synthetic */ dw0 s;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements or0 {
            final /* synthetic */ hd2 m;
            final /* synthetic */ dw0 n;
            final /* synthetic */ or0 o;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: sr0$b$a$a, reason: collision with other inner class name */
            static final class C0181a extends u80 {
                Object m;
                Object n;
                /* synthetic */ Object o;
                int q;

                C0181a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            a(hd2 hd2Var, dw0 dw0Var, or0 or0Var) {
                this.m = hd2Var;
                this.n = dw0Var;
                this.o = or0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
            
                if (r7.a(r8, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r7, defpackage.s80 r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof sr0.b.a.C0181a
                    if (r0 == 0) goto L13
                    r0 = r8
                    sr0$b$a$a r0 = (sr0.b.a.C0181a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    sr0$b$a$a r0 = new sr0$b$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.o
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.q
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.bf2.b(r8)
                    goto L70
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.n
                    hd2 r7 = (defpackage.hd2) r7
                    java.lang.Object r2 = r0.m
                    sr0$b$a r2 = (sr0.b.a) r2
                    defpackage.bf2.b(r8)
                    goto L5a
                L40:
                    defpackage.bf2.b(r8)
                    hd2 r8 = r6.m
                    dw0 r2 = r6.n
                    java.lang.Object r5 = r8.m
                    r0.m = r6
                    r0.n = r8
                    r0.q = r4
                    java.lang.Object r7 = r2.b(r5, r7, r0)
                    if (r7 != r1) goto L56
                    goto L6f
                L56:
                    r2 = r8
                    r8 = r7
                    r7 = r2
                    r2 = r6
                L5a:
                    r7.m = r8
                    or0 r7 = r2.o
                    hd2 r8 = r2.m
                    java.lang.Object r8 = r8.m
                    r2 = 0
                    r0.m = r2
                    r0.n = r2
                    r0.q = r3
                    java.lang.Object r7 = r7.a(r8, r0)
                    if (r7 != r1) goto L70
                L6f:
                    return r1
                L70:
                    b83 r7 = defpackage.b83.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: sr0.b.a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, nr0 nr0Var, dw0 dw0Var, s80 s80Var) {
            super(2, s80Var);
            this.q = obj;
            this.r = nr0Var;
            this.s = dw0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = new b(this.q, this.r, this.s, s80Var);
            bVar.p = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
        
            if (r7.b(r4, r6) == r0) goto L16;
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
                int r1 = r6.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r7)
                goto L5b
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.n
                hd2 r1 = (defpackage.hd2) r1
                java.lang.Object r3 = r6.p
                or0 r3 = (defpackage.or0) r3
                defpackage.bf2.b(r7)
                goto L44
            L26:
                defpackage.bf2.b(r7)
                java.lang.Object r7 = r6.p
                or0 r7 = (defpackage.or0) r7
                hd2 r1 = new hd2
                r1.<init>()
                java.lang.Object r4 = r6.q
                r1.m = r4
                r6.p = r7
                r6.n = r1
                r6.o = r3
                java.lang.Object r3 = r7.a(r4, r6)
                if (r3 != r0) goto L43
                goto L5a
            L43:
                r3 = r7
            L44:
                nr0 r7 = r6.r
                sr0$b$a r4 = new sr0$b$a
                dw0 r5 = r6.s
                r4.<init>(r1, r5, r3)
                r1 = 0
                r6.p = r1
                r6.n = r1
                r6.o = r2
                java.lang.Object r7 = r7.b(r4, r6)
                if (r7 != r0) goto L5b
            L5a:
                return r0
            L5b:
                b83 r7 = defpackage.b83.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: sr0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((b) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ nr0 p;
        final /* synthetic */ dw0 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ dw0 p;
            final /* synthetic */ jk q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(dw0 dw0Var, jk jkVar, s80 s80Var) {
                super(2, s80Var);
                this.p = dw0Var;
                this.q = jkVar;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, this.q, s80Var);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    Object obj2 = this.o;
                    dw0 dw0Var = this.p;
                    jk jkVar = this.q;
                    this.n = 1;
                    if (dw0Var.b(jkVar, obj2, this) == e) {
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
            public final Object invoke(Object obj, s80 s80Var) {
                return ((a) create(obj, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(nr0 nr0Var, dw0 dw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = nr0Var;
            this.q = dw0Var;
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
                dr2 dr2Var = (dr2) this.o;
                nr0 nr0Var = this.p;
                a aVar = new a(this.q, new jk(dr2Var), null);
                this.n = 1;
                if (tr0.h(nr0Var, aVar, this) == e) {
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
            return ((c) create(dr2Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final nr0 b(nr0 nr0Var, dw0 dw0Var) {
        k61.e(nr0Var, "<this>");
        k61.e(dw0Var, "operation");
        return tr0.v(new a(nr0Var, dw0Var, null));
    }

    public static final nr0 c(nr0 nr0Var, Object obj, dw0 dw0Var) {
        k61.e(nr0Var, "<this>");
        k61.e(dw0Var, "operation");
        return tr0.v(new b(obj, nr0Var, dw0Var, null));
    }

    public static final nr0 d(nr0 nr0Var, dw0 dw0Var) {
        k61.e(nr0Var, "<this>");
        k61.e(dw0Var, "transform");
        return cr2.a(new c(nr0Var, dw0Var, null));
    }
}
