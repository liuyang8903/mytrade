package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class c12 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ Executor n;
        final /* synthetic */ nv0 o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: c12$a$a, reason: collision with other inner class name */
        public static final class C0058a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ Executor n;
            final /* synthetic */ nv0 o;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: c12$a$a$a, reason: collision with other inner class name */
            public static final class C0059a extends u80 {
                /* synthetic */ Object m;
                int n;
                Object o;

                public C0059a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0058a.this.a(null, this);
                }
            }

            public C0058a(or0 or0Var, Executor executor, nv0 nv0Var) {
                this.m = or0Var;
                this.n = executor;
                this.o = nv0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                if (r10.a(r11, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r10, defpackage.s80 r11) {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof c12.a.C0058a.C0059a
                    if (r0 == 0) goto L13
                    r0 = r11
                    c12$a$a$a r0 = (c12.a.C0058a.C0059a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    c12$a$a$a r0 = new c12$a$a$a
                    r0.<init>(r11)
                L18:
                    java.lang.Object r11 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r5) goto L35
                    if (r2 != r4) goto L2d
                    defpackage.bf2.b(r11)
                    goto L6a
                L2d:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L35:
                    java.lang.Object r10 = r0.o
                    or0 r10 = (defpackage.or0) r10
                    defpackage.bf2.b(r11)
                    goto L5f
                L3d:
                    defpackage.bf2.b(r11)
                    or0 r11 = r9.m
                    p02 r10 = (defpackage.p02) r10
                    java.util.concurrent.Executor r2 = r9.n
                    m90 r2 = defpackage.ym0.b(r2)
                    c12$b r6 = new c12$b
                    nv0 r7 = r9.o
                    r6.<init>(r10, r7, r3)
                    r0.o = r11
                    r0.n = r5
                    java.lang.Object r10 = defpackage.ai.e(r2, r6, r0)
                    if (r10 != r1) goto L5c
                    goto L69
                L5c:
                    r8 = r11
                    r11 = r10
                    r10 = r8
                L5f:
                    r0.o = r3
                    r0.n = r4
                    java.lang.Object r10 = r10.a(r11, r0)
                    if (r10 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    b83 r10 = defpackage.b83.a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: c12.a.C0058a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var, Executor executor, nv0 nv0Var) {
            this.m = nr0Var;
            this.n = executor;
            this.o = nv0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0058a(or0Var, this.n, this.o), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ p02 o;
        final /* synthetic */ nv0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ nv0 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(nv0 nv0Var, s80 s80Var) {
                super(2, s80Var);
                this.p = nv0Var;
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
                return this.p.invoke(this.o);
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, s80 s80Var) {
                return ((a) create(obj, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p02 p02Var, nv0 nv0Var, s80 s80Var) {
            super(2, s80Var);
            this.o = p02Var;
            this.p = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new b(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            p02 p02Var = this.o;
            a aVar = new a(this.p, null);
            this.n = 1;
            Object a2 = p02Var.a(aVar, this);
            return a2 == e ? e : a2;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final x02 a(x02 x02Var, Executor executor, nv0 nv0Var) {
        k61.e(x02Var, "<this>");
        k61.e(executor, "executor");
        k61.e(nv0Var, "transform");
        return new x02(new a(x02Var.b(), executor, nv0Var), x02Var.d(), x02Var.c(), null, 8, null);
    }
}
