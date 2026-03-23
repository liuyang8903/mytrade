package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k03 implements i03 {
    public static final a d = new a(null);
    private final f23 b;
    private final d03 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        Object q;
        Object r;
        int s;
        private /* synthetic */ Object t;
        final /* synthetic */ Activity v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, n70 n70Var) {
            super(2, n70Var);
            this.v = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void D(mj mjVar, d23 d23Var) {
            v11.d(d23Var, "info");
            mjVar.y(d23Var);
        }

        @Override // defpackage.zr0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((b) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = k03.this.new b(this.v, n70Var);
            bVar.t = obj;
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
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r9.s
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3a
                if (r1 == r3) goto L2a
                if (r1 != r2) goto L22
                java.lang.Object r1 = r9.r
                wj r1 = (defpackage.wj) r1
                java.lang.Object r4 = r9.q
                t50 r4 = (defpackage.t50) r4
                java.lang.Object r5 = r9.t
                wn0 r5 = (defpackage.wn0) r5
                defpackage.g52.b(r10)     // Catch: java.lang.Throwable -> L1f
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
                java.lang.Object r1 = r9.r
                wj r1 = (defpackage.wj) r1
                java.lang.Object r4 = r9.q
                t50 r4 = (defpackage.t50) r4
                java.lang.Object r5 = r9.t
                wn0 r5 = (defpackage.wn0) r5
                defpackage.g52.b(r10)     // Catch: java.lang.Throwable -> L1f
                goto L76
            L3a:
                defpackage.g52.b(r10)
                java.lang.Object r10 = r9.t
                wn0 r10 = (defpackage.wn0) r10
                jh r1 = defpackage.jh.DROP_OLDEST
                r4 = 4
                r5 = 10
                r6 = 0
                mj r1 = defpackage.xj.b(r5, r1, r6, r4, r6)
                l03 r4 = new l03
                r4.<init>()
                k03 r5 = defpackage.k03.this
                d03 r5 = defpackage.k03.b(r5)
                android.app.Activity r6 = r9.v
                rx1 r7 = new rx1
                r7.<init>()
                r5.a(r6, r7, r4)
                wj r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1f
            L64:
                r9.t = r10     // Catch: java.lang.Throwable -> L1f
                r9.q = r4     // Catch: java.lang.Throwable -> L1f
                r9.r = r1     // Catch: java.lang.Throwable -> L1f
                r9.s = r3     // Catch: java.lang.Throwable -> L1f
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
                d23 r10 = (defpackage.d23) r10     // Catch: java.lang.Throwable -> L1f
                r9.t = r5     // Catch: java.lang.Throwable -> L1f
                r9.q = r4     // Catch: java.lang.Throwable -> L1f
                r9.r = r1     // Catch: java.lang.Throwable -> L1f
                r9.s = r2     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r10 = r5.a(r10, r9)     // Catch: java.lang.Throwable -> L1f
                if (r10 != r0) goto L1d
            L92:
                return r0
            L93:
                k03 r10 = defpackage.k03.this
                d03 r10 = defpackage.k03.b(r10)
                r10.b(r4)
                qu2 r10 = defpackage.qu2.a
                return r10
            L9f:
                k03 r0 = defpackage.k03.this
                d03 r0 = defpackage.k03.b(r0)
                r0.b(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: k03.b.x(java.lang.Object):java.lang.Object");
        }
    }

    public k03(f23 f23Var, d03 d03Var) {
        v11.e(f23Var, "windowMetricsCalculator");
        v11.e(d03Var, "windowBackend");
        this.b = f23Var;
        this.c = d03Var;
    }

    @Override // defpackage.i03
    public vn0 a(Activity activity) {
        v11.e(activity, "activity");
        return bo0.t(new b(activity, null));
    }
}
