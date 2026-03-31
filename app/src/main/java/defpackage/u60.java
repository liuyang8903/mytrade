package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u60 {
    private static final String a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: u60$a$a, reason: collision with other inner class name */
        public static final class C0186a implements or0 {
            final /* synthetic */ or0 m;

            /* renamed from: u60$a$a$a, reason: collision with other inner class name */
            public static final class C0187a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0187a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0186a.this.a(null, this);
                }
            }

            public C0186a(or0 or0Var) {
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
                    boolean r0 = r6 instanceof u60.a.C0186a.C0187a
                    if (r0 == 0) goto L13
                    r0 = r6
                    u60$a$a$a r0 = (u60.a.C0186a.C0187a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    u60$a$a$a r0 = new u60$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r6)
                    goto L43
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.bf2.b(r6)
                    or0 r6 = r4.m
                    boolean r2 = r5 instanceof z60.b
                    if (r2 == 0) goto L43
                    r0.n = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L43
                    return r1
                L43:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: u60.a.C0186a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var) {
            this.m = nr0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0186a(or0Var), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        /* synthetic */ Object m;
        int n;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.n |= Integer.MIN_VALUE;
            return u60.c(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        final /* synthetic */ aj3 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(aj3 aj3Var, s80 s80Var) {
            super(2, s80Var);
            this.o = aj3Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new c(this.o, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            String str = u60.a;
            aj3 aj3Var = this.o;
            ge1.e().a(str, "Constraints changed for " + aj3Var);
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(z60 z60Var, s80 s80Var) {
            return ((c) create(z60Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    static {
        String i = ge1.i("ConstraintTrkngWrkr");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.rg3 r4, defpackage.aj3 r5, defpackage.s80 r6) {
        /*
            boolean r0 = r6 instanceof u60.b
            if (r0 == 0) goto L13
            r0 = r6
            u60$b r0 = (u60.b) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            u60$b r0 = new u60$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.bf2.b(r6)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.bf2.b(r6)
            nr0 r4 = r4.d(r5)
            u60$c r6 = new u60$c
            r2 = 0
            r6.<init>(r5, r2)
            nr0 r4 = defpackage.tr0.E(r4, r6)
            u60$a r5 = new u60$a
            r5.<init>(r4)
            r0.n = r3
            java.lang.Object r6 = defpackage.tr0.r(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            z60$b r6 = (z60.b) r6
            int r4 = r6.a()
            java.lang.Integer r4 = defpackage.qg.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u60.c(rg3, aj3, s80):java.lang.Object");
    }
}
