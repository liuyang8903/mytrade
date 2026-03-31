package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class es0 {
    private static final int a = ly2.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements dw0 {
        int n;
        private /* synthetic */ Object o;
        /* synthetic */ Object p;
        final /* synthetic */ bw0 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(bw0 bw0Var, s80 s80Var) {
            super(3, s80Var);
            this.q = bw0Var;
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
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r5.n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.o
                or0 r1 = (defpackage.or0) r1
                defpackage.bf2.b(r6)
                goto L39
            L22:
                defpackage.bf2.b(r6)
                java.lang.Object r6 = r5.o
                r1 = r6
                or0 r1 = (defpackage.or0) r1
                java.lang.Object r6 = r5.p
                bw0 r4 = r5.q
                r5.o = r1
                r5.n = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.o = r3
                r5.n = r2
                java.lang.Object r6 = r1.a(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                b83 r6 = defpackage.b83.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: es0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(or0 or0Var, Object obj, s80 s80Var) {
            a aVar = new a(this.q, s80Var);
            aVar.o = or0Var;
            aVar.p = obj;
            return aVar.invokeSuspend(b83.a);
        }
    }

    public static final nr0 a(nr0 nr0Var, bw0 bw0Var) {
        return tr0.K(nr0Var, new a(bw0Var, null));
    }

    public static final nr0 b(Iterable iterable) {
        return new qk(iterable, null, 0, null, 14, null);
    }

    public static final nr0 c(nr0... nr0VarArr) {
        return tr0.B(f8.I(nr0VarArr));
    }

    public static final nr0 d(nr0 nr0Var, dw0 dw0Var) {
        return new nk(dw0Var, nr0Var, null, 0, null, 28, null);
    }
}
