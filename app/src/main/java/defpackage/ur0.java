package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class ur0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ Object[] m;

        /* renamed from: ur0$a$a, reason: collision with other inner class name */
        public static final class C0191a extends u80 {
            /* synthetic */ Object m;
            int n;
            Object p;
            Object q;
            int r;
            int s;

            public C0191a(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.m = obj;
                this.n |= Integer.MIN_VALUE;
                return a.this.b(null, this);
            }
        }

        public a(Object[] objArr) {
            this.m = objArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005d -> B:10:0x0060). Please report as a decompilation issue!!! */
        @Override // defpackage.nr0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.or0 r7, defpackage.s80 r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof ur0.a.C0191a
                if (r0 == 0) goto L13
                r0 = r8
                ur0$a$a r0 = (ur0.a.C0191a) r0
                int r1 = r0.n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.n = r1
                goto L18
            L13:
                ur0$a$a r0 = new ur0$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.m
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.n
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r7 = r0.s
                int r2 = r0.r
                java.lang.Object r4 = r0.q
                or0 r4 = (defpackage.or0) r4
                java.lang.Object r5 = r0.p
                ur0$a r5 = (ur0.a) r5
                defpackage.bf2.b(r8)
                r8 = r4
                goto L60
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                defpackage.bf2.b(r8)
                java.lang.Object[] r8 = r6.m
                int r8 = r8.length
                r2 = 0
                r5 = r8
                r8 = r7
                r7 = r5
                r5 = r6
            L49:
                if (r2 >= r7) goto L62
                java.lang.Object[] r4 = r5.m
                r4 = r4[r2]
                r0.p = r5
                r0.q = r8
                r0.r = r2
                r0.s = r7
                r0.n = r3
                java.lang.Object r4 = r8.a(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                int r2 = r2 + r3
                goto L49
            L62:
                b83 r7 = defpackage.b83.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ur0.a.b(or0, s80):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements nr0 {
        final /* synthetic */ Object m;

        public b(Object obj) {
            this.m = obj;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object a = or0Var.a(this.m, s80Var);
            return a == l61.e() ? a : b83.a;
        }
    }

    public static final nr0 a(bw0 bw0Var) {
        return new wi(bw0Var, null, 0, null, 14, null);
    }

    public static final nr0 b(bw0 bw0Var) {
        return new li2(bw0Var);
    }

    public static final nr0 c(Object obj) {
        return new b(obj);
    }

    public static final nr0 d(Object... objArr) {
        return new a(objArr);
    }
}
