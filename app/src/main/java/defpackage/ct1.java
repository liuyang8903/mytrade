package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class ct1 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;
        final /* synthetic */ Executor n;
        final /* synthetic */ lr0 o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ct1$a$a, reason: collision with other inner class name */
        public static final class C0088a implements wn0 {
            final /* synthetic */ wn0 m;
            final /* synthetic */ Executor n;
            final /* synthetic */ lr0 o;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: ct1$a$a$a, reason: collision with other inner class name */
            public static final class C0089a extends p70 {
                /* synthetic */ Object p;
                int q;
                Object r;

                public C0089a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0088a.this.a(null, this);
                }
            }

            public C0088a(wn0 wn0Var, Executor executor, lr0 lr0Var) {
                this.m = wn0Var;
                this.n = executor;
                this.o = lr0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                if (r10.a(r11, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r10, defpackage.n70 r11) {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof ct1.a.C0088a.C0089a
                    if (r0 == 0) goto L13
                    r0 = r11
                    ct1$a$a$a r0 = (ct1.a.C0088a.C0089a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    ct1$a$a$a r0 = new ct1$a$a$a
                    r0.<init>(r11)
                L18:
                    java.lang.Object r11 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r5) goto L35
                    if (r2 != r4) goto L2d
                    defpackage.g52.b(r11)
                    goto L6a
                L2d:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L35:
                    java.lang.Object r10 = r0.r
                    wn0 r10 = (defpackage.wn0) r10
                    defpackage.g52.b(r11)
                    goto L5f
                L3d:
                    defpackage.g52.b(r11)
                    wn0 r11 = r9.m
                    ps1 r10 = (defpackage.ps1) r10
                    java.util.concurrent.Executor r2 = r9.n
                    c80 r2 = defpackage.jk0.b(r2)
                    ct1$b r6 = new ct1$b
                    lr0 r7 = r9.o
                    r6.<init>(r10, r7, r3)
                    r0.r = r11
                    r0.q = r5
                    java.lang.Object r10 = defpackage.nh.c(r2, r6, r0)
                    if (r10 != r1) goto L5c
                    goto L69
                L5c:
                    r8 = r11
                    r11 = r10
                    r10 = r8
                L5f:
                    r0.r = r3
                    r0.q = r4
                    java.lang.Object r10 = r10.a(r11, r0)
                    if (r10 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    qu2 r10 = defpackage.qu2.a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: ct1.a.C0088a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public a(vn0 vn0Var, Executor executor, lr0 lr0Var) {
            this.m = vn0Var;
            this.n = executor;
            this.o = lr0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new C0088a(wn0Var, this.n, this.o), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ ps1 r;
        final /* synthetic */ lr0 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            /* synthetic */ Object r;
            final /* synthetic */ lr0 s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(lr0 lr0Var, n70 n70Var) {
                super(2, n70Var);
                this.s = lr0Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(Object obj, n70 n70Var) {
                return ((a) s(obj, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, n70Var);
                aVar.r = obj;
                return aVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return this.s.g(this.r);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ps1 ps1Var, lr0 lr0Var, n70 n70Var) {
            super(2, n70Var);
            this.r = ps1Var;
            this.s = lr0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new b(this.r, this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return obj;
            }
            g52.b(obj);
            ps1 ps1Var = this.r;
            a aVar = new a(this.s, null);
            this.q = 1;
            Object a2 = ps1Var.a(aVar, this);
            return a2 == c ? c : a2;
        }
    }

    public static final xs1 a(xs1 xs1Var, Executor executor, lr0 lr0Var) {
        v11.e(xs1Var, "<this>");
        v11.e(executor, "executor");
        v11.e(lr0Var, "transform");
        return new xs1(new a(xs1Var.b(), executor, lr0Var), xs1Var.d(), xs1Var.c(), null, 8, null);
    }
}
