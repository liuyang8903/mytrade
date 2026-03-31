package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ui {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: ui$a$a, reason: collision with other inner class name */
        public static final class C0188a implements or0 {
            final /* synthetic */ or0 m;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: ui$a$a$a, reason: collision with other inner class name */
            public static final class C0189a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0189a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0188a.this.a(null, this);
                }
            }

            public C0188a(or0 or0Var) {
                this.m = or0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.s80 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ui.a.C0188a.C0189a
                    if (r0 == 0) goto L13
                    r0 = r6
                    ui$a$a$a r0 = (ui.a.C0188a.C0189a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    ui$a$a$a r0 = new ui$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.bf2.b(r6)
                    or0 r6 = r4.m
                    bo1 r5 = (defpackage.bo1) r5
                    x02 r5 = r5.b()
                    r0.n = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L45
                    return r1
                L45:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ui.a.C0188a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var) {
            this.m = nr0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0188a(or0Var), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends nw2 implements dw0 {
        int n;
        private /* synthetic */ Object o;
        /* synthetic */ Object p;
        final /* synthetic */ w90 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s80 s80Var, w90 w90Var, j2 j2Var) {
            super(3, s80Var);
            this.q = w90Var;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                or0 or0Var = (or0) this.o;
                bo1 bo1Var = new bo1(this.q, (x02) this.p, null);
                this.n = 1;
                if (or0Var.a(bo1Var, this) == e) {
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
            b bVar = new b(s80Var, this.q, null);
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

        c(s80 s80Var) {
            super(3, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bo1 bo1Var = (bo1) this.o;
                bf2.b(obj);
                return bo1Var;
            }
            bf2.b(obj);
            bo1 bo1Var2 = (bo1) this.o;
            bo1 bo1Var3 = (bo1) this.p;
            this.o = bo1Var3;
            this.n = 1;
            return bo1Var2.c(this) == e ? e : bo1Var3;
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(bo1 bo1Var, bo1 bo1Var2, s80 s80Var) {
            c cVar = new c(s80Var);
            cVar.o = bo1Var;
            cVar.p = bo1Var2;
            return cVar.invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;

        d(j2 j2Var, s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new d(null, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            int i = this.n;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((d) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends nw2 implements dw0 {
        int n;

        e(j2 j2Var, s80 s80Var) {
            super(3, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            int i = this.n;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return b83.a;
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(or0 or0Var, Throwable th, s80 s80Var) {
            return new e(null, s80Var).invokeSuspend(b83.a);
        }
    }

    public static final nr0 a(nr0 nr0Var, w90 w90Var) {
        k61.e(nr0Var, "<this>");
        k61.e(w90Var, "scope");
        return b(nr0Var, w90Var, null);
    }

    public static final nr0 b(nr0 nr0Var, w90 w90Var, j2 j2Var) {
        k61.e(nr0Var, "<this>");
        k61.e(w90Var, "scope");
        return tr0.I(tr0.D(tr0.F(new a(sr0.b(sr0.d(nr0Var, new b(null, w90Var, j2Var)), new c(null))), new d(j2Var, null)), new e(j2Var, null)), w90Var, iq2.a.b(), 1);
    }
}
