package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ga implements t50 {
    public static final t50 a = new ga();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements ww1 {
        static final a a = new a();
        private static final uo0 b = uo0.a("window").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("logSourceMetrics").b(u8.b().c(2).a()).a();
        private static final uo0 d = uo0.a("globalMetrics").b(u8.b().c(3).a()).a();
        private static final uo0 e = uo0.a("appNamespace").b(u8.b().c(4).a()).a();

        private a() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e10 e10Var, xw1 xw1Var) {
            xw1Var.a(b, e10Var.d());
            xw1Var.a(c, e10Var.c());
            xw1Var.a(d, e10Var.b());
            xw1Var.a(e, e10Var.a());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements ww1 {
        static final b a = new b();
        private static final uo0 b = uo0.a("storageMetrics").b(u8.b().c(1).a()).a();

        private b() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(mx0 mx0Var, xw1 xw1Var) {
            xw1Var.a(b, mx0Var.a());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements ww1 {
        static final c a = new c();
        private static final uo0 b = uo0.a("eventsDroppedCount").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("reason").b(u8.b().c(3).a()).a();

        private c() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(xd1 xd1Var, xw1 xw1Var) {
            xw1Var.e(b, xd1Var.a());
            xw1Var.a(c, xd1Var.b());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class d implements ww1 {
        static final d a = new d();
        private static final uo0 b = uo0.a("logSource").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("logEventDropped").b(u8.b().c(2).a()).a();

        private d() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ee1 ee1Var, xw1 xw1Var) {
            xw1Var.a(b, ee1Var.b());
            xw1Var.a(c, ee1Var.a());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class e implements ww1 {
        static final e a = new e();
        private static final uo0 b = uo0.d("clientMetrics");

        private e() {
        }

        @Override // defpackage.ww1
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            he3.a(obj);
            b(null, (xw1) obj2);
        }

        public void b(m72 m72Var, xw1 xw1Var) {
            throw null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class f implements ww1 {
        static final f a = new f();
        private static final uo0 b = uo0.a("currentCacheSizeBytes").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("maxCacheSizeBytes").b(u8.b().c(2).a()).a();

        private f() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(iu2 iu2Var, xw1 xw1Var) {
            xw1Var.e(b, iu2Var.a());
            xw1Var.e(c, iu2Var.b());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class g implements ww1 {
        static final g a = new g();
        private static final uo0 b = uo0.a("startMs").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("endMs").b(u8.b().c(2).a()).a();

        private g() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d23 d23Var, xw1 xw1Var) {
            xw1Var.e(b, d23Var.b());
            xw1Var.e(c, d23Var.a());
        }
    }

    private ga() {
    }

    @Override // defpackage.t50
    public void a(sk0 sk0Var) {
        sk0Var.a(m72.class, e.a);
        sk0Var.a(e10.class, a.a);
        sk0Var.a(d23.class, g.a);
        sk0Var.a(ee1.class, d.a);
        sk0Var.a(xd1.class, c.a);
        sk0Var.a(mx0.class, b.a);
        sk0Var.a(iu2.class, f.a);
    }
}
