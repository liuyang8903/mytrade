package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n50 {
    private static final String a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ vn0 m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: n50$a$a, reason: collision with other inner class name */
        public static final class C0122a implements wn0 {
            final /* synthetic */ wn0 m;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: n50$a$a$a, reason: collision with other inner class name */
            public static final class C0123a extends p70 {
                /* synthetic */ Object p;
                int q;

                public C0123a(n70 n70Var) {
                    super(n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    this.p = obj;
                    this.q |= Integer.MIN_VALUE;
                    return C0122a.this.a(null, this);
                }
            }

            public C0122a(wn0 wn0Var) {
                this.m = wn0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.wn0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.n70 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof n50.a.C0122a.C0123a
                    if (r0 == 0) goto L13
                    r0 = r6
                    n50$a$a$a r0 = (n50.a.C0122a.C0123a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    n50$a$a$a r0 = new n50$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.p
                    java.lang.Object r1 = defpackage.w11.c()
                    int r2 = r0.q
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.g52.b(r6)
                    goto L43
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.g52.b(r6)
                    wn0 r6 = r4.m
                    boolean r2 = r5 instanceof s50.b
                    if (r2 == 0) goto L43
                    r0.q = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L43
                    return r1
                L43:
                    qu2 r5 = defpackage.qu2.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: n50.a.C0122a.a(java.lang.Object, n70):java.lang.Object");
            }
        }

        public a(vn0 vn0Var) {
            this.m = vn0Var;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object b = this.m.b(new C0122a(wn0Var), n70Var);
            return b == w11.c() ? b : qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        /* synthetic */ Object p;
        int q;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            return n50.c(null, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;
        final /* synthetic */ a43 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a43 a43Var, n70 n70Var) {
            super(2, n70Var);
            this.r = a43Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(s50 s50Var, n70 n70Var) {
            return ((c) s(s50Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new c(this.r, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            String str = n50.a;
            a43 a43Var = this.r;
            e91.e().a(str, "Constraints changed for " + a43Var);
            return qu2.a;
        }
    }

    static {
        String i = e91.i("ConstraintTrkngWrkr");
        v11.d(i, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.l23 r4, defpackage.a43 r5, defpackage.n70 r6) {
        /*
            boolean r0 = r6 instanceof n50.b
            if (r0 == 0) goto L13
            r0 = r6
            n50$b r0 = (n50.b) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            n50$b r0 = new n50$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.p
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.g52.b(r6)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.g52.b(r6)
            vn0 r4 = r4.b(r5)
            n50$c r6 = new n50$c
            r2 = 0
            r6.<init>(r5, r2)
            vn0 r4 = defpackage.bo0.C(r4, r6)
            n50$a r5 = new n50$a
            r5.<init>(r4)
            r0.q = r3
            java.lang.Object r6 = defpackage.bo0.q(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            s50$b r6 = (s50.b) r6
            int r4 = r6.a()
            java.lang.Integer r4 = defpackage.ig.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n50.c(l23, a43, n70):java.lang.Object");
    }
}
