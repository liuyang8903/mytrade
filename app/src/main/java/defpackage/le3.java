package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class le3 implements je3 {
    public static final a d = new a(null);
    private final jg3 b;
    private final ae3 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        Object n;
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ Activity s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, s80 s80Var) {
            super(2, s80Var);
            this.s = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ek ekVar, hg3 hg3Var) {
            k61.d(hg3Var, "info");
            ekVar.r(hg3Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = le3.this.new b(this.s, s80Var);
            bVar.q = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0090, code lost:
        
            if (r5.a(r10, r9) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001a, B:9:0x0064, B:15:0x0076, B:17:0x007e, B:25:0x0036, B:27:0x0060), top: B:2:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:8:0x001d). Please report as a decompilation issue!!! */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r9.p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3a
                if (r1 == r3) goto L2a
                if (r1 != r2) goto L22
                java.lang.Object r1 = r9.o
                ok r1 = (defpackage.ok) r1
                java.lang.Object r4 = r9.n
                a70 r4 = (defpackage.a70) r4
                java.lang.Object r5 = r9.q
                or0 r5 = (defpackage.or0) r5
                defpackage.bf2.b(r10)     // Catch: java.lang.Throwable -> L1f
            L1d:
                r10 = r5
                goto L64
            L1f:
                r10 = move-exception
                goto L9f
            L22:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L2a:
                java.lang.Object r1 = r9.o
                ok r1 = (defpackage.ok) r1
                java.lang.Object r4 = r9.n
                a70 r4 = (defpackage.a70) r4
                java.lang.Object r5 = r9.q
                or0 r5 = (defpackage.or0) r5
                defpackage.bf2.b(r10)     // Catch: java.lang.Throwable -> L1f
                goto L76
            L3a:
                defpackage.bf2.b(r10)
                java.lang.Object r10 = r9.q
                or0 r10 = (defpackage.or0) r10
                th r1 = defpackage.th.n
                r4 = 4
                r5 = 10
                r6 = 0
                ek r1 = defpackage.pk.b(r5, r1, r6, r4, r6)
                me3 r4 = new me3
                r4.<init>()
                le3 r5 = defpackage.le3.this
                ae3 r5 = defpackage.le3.b(r5)
                android.app.Activity r6 = r9.s
                v62 r7 = new v62
                r7.<init>()
                r5.a(r6, r7, r4)
                ok r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1f
            L64:
                r9.q = r10     // Catch: java.lang.Throwable -> L1f
                r9.n = r4     // Catch: java.lang.Throwable -> L1f
                r9.o = r1     // Catch: java.lang.Throwable -> L1f
                r9.p = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r5 = r1.b(r9)     // Catch: java.lang.Throwable -> L1f
                if (r5 != r0) goto L73
                goto L92
            L73:
                r8 = r5
                r5 = r10
                r10 = r8
            L76:
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L1f
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L1f
                if (r10 == 0) goto L93
                java.lang.Object r10 = r1.next()     // Catch: java.lang.Throwable -> L1f
                hg3 r10 = (defpackage.hg3) r10     // Catch: java.lang.Throwable -> L1f
                r9.q = r5     // Catch: java.lang.Throwable -> L1f
                r9.n = r4     // Catch: java.lang.Throwable -> L1f
                r9.o = r1     // Catch: java.lang.Throwable -> L1f
                r9.p = r2     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r10 = r5.a(r10, r9)     // Catch: java.lang.Throwable -> L1f
                if (r10 != r0) goto L1d
            L92:
                return r0
            L93:
                le3 r10 = defpackage.le3.this
                ae3 r10 = defpackage.le3.b(r10)
                r10.b(r4)
                b83 r10 = defpackage.b83.a
                return r10
            L9f:
                le3 r0 = defpackage.le3.this
                ae3 r0 = defpackage.le3.b(r0)
                r0.b(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: le3.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((b) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public le3(jg3 jg3Var, ae3 ae3Var) {
        k61.e(jg3Var, "windowMetricsCalculator");
        k61.e(ae3Var, "windowBackend");
        this.b = jg3Var;
        this.c = ae3Var;
    }

    @Override // defpackage.je3
    public nr0 a(Activity activity) {
        k61.e(activity, "activity");
        return tr0.v(new b(activity, null));
    }
}
