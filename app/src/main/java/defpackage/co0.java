package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class co0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vn0 {
        final /* synthetic */ Object[] m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: co0$a$a, reason: collision with other inner class name */
        public static final class C0069a extends p70 {
            /* synthetic */ Object p;
            int q;
            Object s;
            Object t;
            int u;
            int v;

            public C0069a(n70 n70Var) {
                super(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                this.p = obj;
                this.q |= Integer.MIN_VALUE;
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
        @Override // defpackage.vn0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(defpackage.wn0 r7, defpackage.n70 r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof co0.a.C0069a
                if (r0 == 0) goto L13
                r0 = r8
                co0$a$a r0 = (co0.a.C0069a) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                co0$a$a r0 = new co0$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.p
                java.lang.Object r1 = defpackage.w11.c()
                int r2 = r0.q
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r7 = r0.v
                int r2 = r0.u
                java.lang.Object r4 = r0.t
                wn0 r4 = (defpackage.wn0) r4
                java.lang.Object r5 = r0.s
                co0$a r5 = (co0.a) r5
                defpackage.g52.b(r8)
                r8 = r4
                goto L60
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                defpackage.g52.b(r8)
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
                r0.s = r5
                r0.t = r8
                r0.u = r2
                r0.v = r7
                r0.q = r3
                java.lang.Object r4 = r8.a(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                int r2 = r2 + r3
                goto L49
            L62:
                qu2 r7 = defpackage.qu2.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: co0.a.b(wn0, n70):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements vn0 {
        final /* synthetic */ Object m;

        public b(Object obj) {
            this.m = obj;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            Object a = wn0Var.a(this.m, n70Var);
            return a == w11.c() ? a : qu2.a;
        }
    }

    public static final vn0 a(zr0 zr0Var) {
        return new gi(zr0Var, null, 0, null, 14, null);
    }

    public static final vn0 b(zr0 zr0Var) {
        return new v72(zr0Var);
    }

    public static final vn0 c(Object obj) {
        return new b(obj);
    }

    public static final vn0 d(Object... objArr) {
        return new a(objArr);
    }
}
