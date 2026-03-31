package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class nk extends lk {
    private final dw0 q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ or0 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: nk$a$a, reason: collision with other inner class name */
        static final class C0156a implements or0 {
            final /* synthetic */ hd2 m;
            final /* synthetic */ w90 n;
            final /* synthetic */ nk o;
            final /* synthetic */ or0 p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: nk$a$a$a, reason: collision with other inner class name */
            static final class C0157a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ nk o;
                final /* synthetic */ or0 p;
                final /* synthetic */ Object q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0157a(nk nkVar, or0 or0Var, Object obj, s80 s80Var) {
                    super(2, s80Var);
                    this.o = nkVar;
                    this.p = or0Var;
                    this.q = obj;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0157a(this.o, this.p, this.q, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        dw0 dw0Var = this.o.q;
                        or0 or0Var = this.p;
                        Object obj2 = this.q;
                        this.n = 1;
                        if (dw0Var.b(or0Var, obj2, this) == e) {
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
                    return ((C0157a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: nk$a$a$b */
            static final class b extends u80 {
                Object m;
                Object n;
                Object o;
                /* synthetic */ Object p;
                int r;

                b(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.p = obj;
                    this.r |= Integer.MIN_VALUE;
                    return C0156a.this.a(null, this);
                }
            }

            C0156a(hd2 hd2Var, w90 w90Var, nk nkVar, or0 or0Var) {
                this.m = hd2Var;
                this.n = w90Var;
                this.o = nkVar;
                this.p = or0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof nk.a.C0156a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    nk$a$a$b r0 = (nk.a.C0156a.b) r0
                    int r1 = r0.r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.r = r1
                    goto L18
                L13:
                    nk$a$a$b r0 = new nk$a$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.p
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.r
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r8 = r0.o
                    p71 r8 = (defpackage.p71) r8
                    java.lang.Object r8 = r0.n
                    java.lang.Object r0 = r0.m
                    nk$a$a r0 = (nk.a.C0156a) r0
                    defpackage.bf2.b(r9)
                    goto L5e
                L33:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L3b:
                    defpackage.bf2.b(r9)
                    hd2 r9 = r7.m
                    java.lang.Object r9 = r9.m
                    p71 r9 = (defpackage.p71) r9
                    if (r9 == 0) goto L5d
                    l00 r2 = new l00
                    r2.<init>()
                    r9.e(r2)
                    r0.m = r7
                    r0.n = r8
                    r0.o = r9
                    r0.r = r3
                    java.lang.Object r9 = r9.t(r0)
                    if (r9 != r1) goto L5d
                    return r1
                L5d:
                    r0 = r7
                L5e:
                    hd2 r9 = r0.m
                    w90 r1 = r0.n
                    aa0 r3 = defpackage.aa0.p
                    nk$a$a$a r4 = new nk$a$a$a
                    nk r2 = r0.o
                    or0 r0 = r0.p
                    r5 = 0
                    r4.<init>(r2, r0, r8, r5)
                    r5 = 1
                    r6 = 0
                    r2 = 0
                    p71 r8 = defpackage.ai.b(r1, r2, r3, r4, r5, r6)
                    r9.m = r8
                    b83 r8 = defpackage.b83.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: nk.a.C0156a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(or0 or0Var, s80 s80Var) {
            super(2, s80Var);
            this.q = or0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = nk.this.new a(this.q, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                w90 w90Var = (w90) this.o;
                hd2 hd2Var = new hd2();
                nk nkVar = nk.this;
                nr0 nr0Var = nkVar.p;
                C0156a c0156a = new C0156a(hd2Var, w90Var, nkVar, this.q);
                this.n = 1;
                if (nr0Var.b(c0156a, this) == e) {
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

    public /* synthetic */ nk(dw0 dw0Var, nr0 nr0Var, f90 f90Var, int i, th thVar, int i2, qc0 qc0Var) {
        this(dw0Var, nr0Var, (i2 & 4) != 0 ? fk0.m : f90Var, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? th.m : thVar);
    }

    @Override // defpackage.hk
    protected hk k(f90 f90Var, int i, th thVar) {
        return new nk(this.q, this.p, f90Var, i, thVar);
    }

    @Override // defpackage.lk
    protected Object s(or0 or0Var, s80 s80Var) {
        Object d = x90.d(new a(or0Var, null), s80Var);
        return d == l61.e() ? d : b83.a;
    }

    public nk(dw0 dw0Var, nr0 nr0Var, f90 f90Var, int i, th thVar) {
        super(nr0Var, f90Var, i, thVar);
        this.q = dw0Var;
    }
}
