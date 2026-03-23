package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class ko0 {
    private static final int a = gm2.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements bs0 {
        int q;
        private /* synthetic */ Object r;
        /* synthetic */ Object s;
        final /* synthetic */ zr0 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(zr0 zr0Var, n70 n70Var) {
            super(3, n70Var);
            this.t = zr0Var;
        }

        @Override // defpackage.bs0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object f(wn0 wn0Var, Object obj, n70 n70Var) {
            a aVar = new a(this.t, n70Var);
            aVar.r = wn0Var;
            aVar.s = obj;
            return aVar.x(qu2.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            if (r1.a(r6, r5) == r0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r5.q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.g52.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.r
                wn0 r1 = (defpackage.wn0) r1
                defpackage.g52.b(r6)
                goto L39
            L22:
                defpackage.g52.b(r6)
                java.lang.Object r6 = r5.r
                r1 = r6
                wn0 r1 = (defpackage.wn0) r1
                java.lang.Object r6 = r5.s
                zr0 r4 = r5.t
                r5.r = r1
                r5.q = r3
                java.lang.Object r6 = r4.r(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.r = r3
                r5.q = r2
                java.lang.Object r6 = r1.a(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                qu2 r6 = defpackage.qu2.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ko0.a.x(java.lang.Object):java.lang.Object");
        }
    }

    public static final vn0 a(vn0 vn0Var, zr0 zr0Var) {
        return bo0.I(vn0Var, new a(zr0Var, null));
    }

    public static final vn0 b(Iterable iterable) {
        return new yj(iterable, null, 0, null, 14, null);
    }

    public static final vn0 c(vn0... vn0VarArr) {
        return bo0.z(i8.y(vn0VarArr));
    }

    public static final vn0 d(vn0 vn0Var, bs0 bs0Var) {
        return new vj(bs0Var, vn0Var, null, 0, null, 28, null);
    }
}
